package model.util.schedular;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;
import org.apache.log4j.Logger;
import org.apache.log4j.Level;
//import com.epis.model.util.*;




public class ScheduleEngine implements Runnable
{
    private static ScheduleEngine se = null;
    private static Logger logger = Logger.getLogger(ScheduleEngine.class);
    private static volatile long MILI_OF_SCHEDULE_REFRESH=60000L; // 1 min
    private static volatile  boolean NEED_TO_RUN = false;
    private static volatile  boolean SHUT_DOWN_IN_PROGRESS = false;
    private static volatile long MILI_OF_SCHEDULE_REFRESH_IF_SCH_EMPTY=30000L; // half min
    private Random randGenerator = new Random();
   
    private long engineRunId=0L;
    
    
    
    private ScheduleEngine() {}
    public static synchronized  ScheduleEngine getScheduleEngine(){
      if (se == null){
           se= new ScheduleEngine();
           return se;
      }else {
         return se;
       }
    }
   
  public Boolean startEngine(long minOfScheduleRefresh,long minOfScheduleRefreshIfSchEmpty){
  
        boolean retn=false;
        if(ScheduleEngine.NEED_TO_RUN || ScheduleEngine.SHUT_DOWN_IN_PROGRESS ){
            retn=false;
            //EPISLogger.info("ScheduleEngine.MSG:"+ "Can not start up Schedule Engine while Engine is running or processing Shutdown request...");
            return new Boolean(retn); 
        }
        retn=true;
        Thread  scheduleEngineThread = new Thread(se);
        scheduleEngineThread.setName("Schedule Engine Thread");
        ScheduleEngine.MILI_OF_SCHEDULE_REFRESH=1000*60*minOfScheduleRefresh;
        ScheduleEngine.MILI_OF_SCHEDULE_REFRESH_IF_SCH_EMPTY=1000*60*minOfScheduleRefreshIfSchEmpty;
        ScheduleEngine.NEED_TO_RUN=true; 
        engineRunId=(new Date()).getTime();
        
        //EPISLogger.info("ScheduleEngine.MSG:" + " ### ***********************************************************  ###");
        //EPISLogger.info("ScheduleEngine.MSG:" + " ### ScheduleEngine Started... engineRunId=:"+ engineRunId);
        //EPISLogger.info("ScheduleEngine.MSG:" + " ### ***********************************************************  ###");
        scheduleEngineThread.start();
        
         return new Boolean(retn); 
        
 }
  
    public static Boolean stopEngine(ScheduleEngine se){ 
    
        boolean retn=false;
        if( (ScheduleEngine.NEED_TO_RUN) && ( ! ScheduleEngine.SHUT_DOWN_IN_PROGRESS) ){
        
             retn=true;
            // EPISLogger.info("ScheduleEngine.MSG:"+ "Stoping Schedule Engine.Please wait untill 'STOP' message displayed...");
             
             ScheduleEngine.SHUT_DOWN_IN_PROGRESS=true; 
             ScheduleEngine.NEED_TO_RUN=false; 
             
              synchronized(se){
                   try{
                     se.notify();
                   }
                   catch (Exception e){
                     e.printStackTrace();
                   }
              }
              return new Boolean(retn); 
        }else{
        
              retn=false;
              //EPISLogger.info("ScheduleEngine.MSG:"+ "Can not Shutdown Schedule Engine while Engine is stopped or processing Shutdown request...");
              return new Boolean(retn); 
        }
       
    }
      public static Integer getScheduleEngineStatus(ScheduleEngine  scheduleEngine){ 
        if(scheduleEngine.NEED_TO_RUN ){
            return new Integer(1);// running
        }else if( (! scheduleEngine.NEED_TO_RUN) && (scheduleEngine.SHUT_DOWN_IN_PROGRESS)){
           return new Integer(-1);// shut down in progress
        }else if( (! scheduleEngine.NEED_TO_RUN) && (!scheduleEngine.SHUT_DOWN_IN_PROGRESS)){
           return new Integer(0);// engine stopped..
        }
        return null;
      }
    public void run() {
   
          List timeList = new ArrayList();
          List threadList = new ArrayList();
          List allThreadCreatedSoFar= new ArrayList();
          boolean isScheduleListEmpty=true;
          long adjustedMiliOfScheduleRefreshe=0L;

          Scheduler sch=null;
          while(ScheduleEngine.NEED_TO_RUN){
          
                //EPISLogger.info("ScheduleEngine.MSG:" + " ----------------------------------------------------------------------------------------");
                //EPISLogger.info("ScheduleEngine.MSG:" + "  ScheduleEngine Started/Refreshed At :"+ ScheduleDBHelper.getFormatedDateTime(new Date()));
                //EPISLogger.info("ScheduleEngine.MSG:" + " ----------------------------------------------------------------------------------------");          
                Date dt1 = new Date(); 
                
                timeList = getSchedule(); // read schedule from DB
                validateSchedule(timeList); 
                if( timeList!= null && timeList.size()>0 ){
                      isScheduleListEmpty=false;
                }
                //******************* if the validity date expire and renewed before next refreshmen t point then this action is required : START ***********************
                
                List deadThreadList = new ArrayList();
                
                for (int i = 0;i <threadList.size();i++) {
                    Scheduler schr = (Scheduler)threadList.get(i);
                    
                    for (int x = 0; x <allThreadCreatedSoFar.size(); x++) {
                         Thread t = (Thread)allThreadCreatedSoFar.get(x);
                         if( t.getName().equals(schr.getCustomClasName()) && (!t.isAlive()) ){
                              deadThreadList.add(schr); // dead schedule  
                         }
                    }
               }      
               
              for (int i = 0;i <deadThreadList.size();i++) { 
                  Scheduler schr1 = (Scheduler)deadThreadList.get(i);
                  for (int j = 0;j <threadList.size();j++) { 
                       Scheduler schr2 = (Scheduler)threadList.get(j);
                       if(schr1.getCustomClasName().equals(schr2.getCustomClasName())){
                          threadList.remove(j);
                       }
                  }
               }
               //******************* if the validity date expire and renewed before next refreshmen t point then this action is required : END ***********************
               
               
                 // issue stop message to all child thread those are not found in new schedule list.
                 List scheduleObjectToServiveInNextRefreshPoint = new ArrayList();
                 List threadToServiveInNextRefreshPoint = new ArrayList();
                 for (int v = 0; v < threadList.size(); v++) {
                          Scheduler scr = (Scheduler)threadList.get(v);
                          boolean found=false;
                          for(int i=0; i< timeList.size() && timeList != null;i++){
                                ScheduleObject so= ((ScheduleObject)timeList.get(i));
                               
                                if( ( so.getSchedule_class().equals(scr.getCustomClasName()) ) && 
                                     ( (scr.getIntervalInSec()/60) == Long.parseLong((so.getSchedule_interval_in_mins()))  ) 
                                  ){
                                          found=true;
                                          scheduleObjectToServiveInNextRefreshPoint.add((ScheduleObject)timeList.get(i));
                                          threadToServiveInNextRefreshPoint.add(scr);
                                          break;
                                }
                        }
                        if(!found) {scr.stopSchedule();}
                 }
            
                for(int x=0; x< scheduleObjectToServiveInNextRefreshPoint.size() && scheduleObjectToServiveInNextRefreshPoint != null;x++){
                   for(int i=0; i< timeList.size() && timeList != null;i++){
                        ScheduleObject obj1 = (ScheduleObject)timeList.get(i);
                        ScheduleObject obj2 = (ScheduleObject)scheduleObjectToServiveInNextRefreshPoint.get(x);
                        if(obj1.getSchedule_class().equals(obj2.getSchedule_class())){
                            timeList.remove(i);
                            break;
                        }
                    }
                }
               
                threadList = threadToServiveInNextRefreshPoint;
                
                for(int i=0; i< timeList.size() && timeList != null;i++){
                     if(timeList.get(i) ==null) continue;

                     int randNum = randGenerator.nextInt(100000);
                     
                      sch=new Scheduler();
                      String intervalInMin = ( (ScheduleObject)timeList.get(i)).getSchedule_interval_in_mins();
                      sch.setCustomClasName(((ScheduleObject)timeList.get(i)).getSchedule_class());
                      sch.setIntervalInSec(Long.parseLong(intervalInMin)*60);
                      sch.setDBScheduleId(((ScheduleObject)timeList.get(i)).getSchedule_id());
                      sch.setEngineRunId(String.valueOf(this.engineRunId));
                      
                      sch.setValidFrom( ( (ScheduleObject)timeList.get(i)).getStart_datetime());
                      sch.setValidTo( ( (ScheduleObject)timeList.get(i)).getEnd_datetime());
                      sch.setExecuted_on( ( (ScheduleObject)timeList.get(i)).getExecuted_on());
                      sch.internalScheduleId= String.valueOf((new Date()).getTime())+"_" + String.valueOf(randNum);
                      
                      sch.NEED_TO_RUN=true;
                      
                      Thread newThred = new Thread(sch);
                      newThred.setName(((ScheduleObject)timeList.get(i)).getSchedule_class());
                    
                      threadList.add(sch);
                      allThreadCreatedSoFar.add(newThred);
                      newThred.start();
               }
              Date dt2 = new Date();
               
               
              long timeDef = dt2.getTime() - dt1.getTime();
              long mod= timeDef % MILI_OF_SCHEDULE_REFRESH;
              adjustedMiliOfScheduleRefreshe = MILI_OF_SCHEDULE_REFRESH - mod;
              
              Date tmp = new Date();
              tmp.setTime(tmp.getTime() + adjustedMiliOfScheduleRefreshe);
              
              //EPISLogger.info("ScheduleEngine.MSG:"+ "Scheduler Engine next Refresh at ..."+ ScheduleDBHelper.getFormatedDateTime(tmp));                   
                synchronized(this){
                     try{
                         if(isScheduleListEmpty){
                              if(NEED_TO_RUN) this.wait(MILI_OF_SCHEDULE_REFRESH_IF_SCH_EMPTY);
                         }else{
                              if(NEED_TO_RUN) this.wait(adjustedMiliOfScheduleRefreshe);
                         }
                    }catch (InterruptedException e){
                          e.printStackTrace();
                    }
                }
           }  // END of  while(ScheduleEngine.NEED_TO_RUN)
           

           // WHILE STOP ENGINE MESSAGE RECEIVED....................
           
           // issue stop message to all the running child thread.
           for (int i = 0; i < threadList.size(); i++) {
                 Scheduler scr = (Scheduler)threadList.get(i);
                 scr.stopSchedule();
           }
           threadList.clear();
           
           
           // chk if any child thread is running brfore terminate- if not then waite.
          
           if(allThreadCreatedSoFar != null && allThreadCreatedSoFar.size()>0){
               int livecount=100;// some ad hok number greter than 0
               while(livecount>0){
                       livecount=0;
                       for (int x = 0; x <allThreadCreatedSoFar.size(); x++) {
                              Thread t = (Thread)allThreadCreatedSoFar.get(x);
                               if(t.isAlive()){
                                    //EPISLogger.info("ScheduleEngine.MSG:"+ t.getName() + " is still running ...");
                                     livecount+=1;
                              }
                       }
                      if(livecount>0 ){
                         try{
                              //EPISLogger.info("ScheduleEngine.MSG:"+ "Waiting for child thread to terminate ... ");
                              
                              long sp = 1000L*10;
                              synchronized(this){
                                   this.wait(sp);
                              }          
                         }catch (InterruptedException e){
                              e.printStackTrace();
                         }
                      }
               }
          }
           ScheduleEngine.SHUT_DOWN_IN_PROGRESS=false; 
          //EPISLogger.info("ScheduleEngine.MSG:"+ " Schedule Engine stopped... :"+ ScheduleDBHelper.getFormatedDateTime(new Date()));
   }
   
   private List getSchedule(){
        List timeList = new ArrayList();
        ScheduleDBHelper dbHelper = new ScheduleDBHelper();
        timeList= (ArrayList) dbHelper.getAllSchedule();
        return timeList;
   }

  private  void validateSchedule(List timeList)
  {
     timeList= (ArrayList)timeList;
     ArrayList newTimeList = new ArrayList();
     for(int i=0; i< timeList.size() && timeList != null;i++){
           boolean valid = false;   
           ScheduleObject obj1 = (ScheduleObject)timeList.get(i);
           if(obj1.getSchedule_interval_in_mins()!= null){
                  try{
                      long l = Long.parseLong(obj1.getSchedule_interval_in_mins());
                      if(l>0)valid = true;   
                 }catch (NumberFormatException e){ }
                 if(valid) newTimeList.add((ScheduleObject)timeList.get(i));
           }
    }
    timeList=newTimeList;
  }

  public void setMILI_OF_SCHEDULE_REFRESH_IF_SCH_EMPTY(long MILI_OF_SCHEDULE_REFRESH_IF_SCH_EMPTY)
  {
    this.MILI_OF_SCHEDULE_REFRESH_IF_SCH_EMPTY = MILI_OF_SCHEDULE_REFRESH_IF_SCH_EMPTY;
  }


  public long getMILI_OF_SCHEDULE_REFRESH_IF_SCH_EMPTY()
  {
    return MILI_OF_SCHEDULE_REFRESH_IF_SCH_EMPTY;
  }


  public static void setNEED_TO_RUN(boolean NEED_TO_RUN)
  {
    NEED_TO_RUN = NEED_TO_RUN;
  }


  public static boolean isNEED_TO_RUN()
  {
    return NEED_TO_RUN;
  }
}