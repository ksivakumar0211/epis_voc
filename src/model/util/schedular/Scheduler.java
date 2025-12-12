package model.util.schedular;

//import com.epis.model.util.EPISLogger;
//import com.epis.model.util.schedular.exception.CustomScheduleClassNotFound;
//import com.epis.model.util.schedular.exception.RequiredMethodNotFoundException;
//import com.epis.model.util.schedular.exception.SchedulerBaseClassNotExtendedException;

import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;

public class  Scheduler implements Runnable,Schedulable 
{
     private static Logger logger = Logger.getLogger(Scheduler.class);
     public volatile  boolean NEED_TO_RUN = false;
     private String DBScheduleId="";
     private String engineRunId="";
     private String customClasName="";
     private long intervalInMili=0L;
     private Date validFrom,validTo;
     private Date executed_on;
     public String internalScheduleId="";
     private String errMsg="";
     private boolean isScheduleSuccess=false;
  
     public void setCustomClasName(String s){this.customClasName = s;}
     public String getCustomClasName(){return this.customClasName;}
  
     public void setIntervalInSec(long val){
       intervalInMili = val*1000;
     }
     
     public long getIntervalInSec(){
       return intervalInMili/1000;
     }
  
    public  void execute(Object[] obj) throws Exception{
        Object ob= ((Object[])obj)[0];
       // RequiredMethodNotFoundException e = new RequiredMethodNotFoundException(" Class-"+ob+" Method-'public  void execute(Object[] obj)'");
        //errMsg="Error: Required method-'public  void execute(Object[] obj)' not found in Class-"+ob;
        isScheduleSuccess=false;
        //e.printStackTrace();
        //throw e;
    }
    
     public  void stopSchedule()
    { 
        NEED_TO_RUN=false; 
         synchronized(this){
         try {this.notify();}
         catch (Exception e){e.printStackTrace();}
        }
    }
  
     public void run() {
              Scheduler sch=null;
              long adjustedIntervalInMili=0L;
              boolean isFirstTimeExecuted=true;
              while(NEED_TO_RUN){
              
                   Date dtSTART = new Date(); // Schedule Iterator start time ************
                   dtSTART=removeMilisecondComponentFromDate(dtSTART);

                   Date from =this.getValidFrom();
                   Date to = this.getValidTo();
                   if( this.getValidFrom().before(dtSTART) && this.getValidTo().after(dtSTART) ){ // that is valid date range
                          if(this.getExecuted_on()!= null){
                                long haltTime = ( (dtSTART.getTime() - this.getExecuted_on().getTime())%intervalInMili);
                                if(haltTime>0){
                                   long newHaltTime=intervalInMili-haltTime;
//
                                    synchronized(this){
                                       try{this.wait(newHaltTime);}
                                       catch (InterruptedException e){e.printStackTrace();}
                                    }
                                    if(!NEED_TO_RUN) break;
                                    
                                    dtSTART = new Date();
                                    dtSTART=removeMilisecondComponentFromDate(dtSTART);
                                }
                         }
                      
                         // valid time,so continue
                   }else{
                      // EPISLogger.info("ScheduleEngine.MSG"+ "customClasName = "+customClasName +  " Terminating due to valid date/time span expired " + "F:"+from+" To:"+to+" Cur:"+ ScheduleDBHelper.getFormatedDateTime(dtSTART));
                       break;                     
                   }
                   boolean classFound=true;
                   try{
                          String ss="";
                          Class c=Class.forName(customClasName);
                          try{ sch=(Scheduler)c.newInstance();}
                          catch (InstantiationException e){e.printStackTrace();classFound=false;}
                          catch (IllegalAccessException e){e.printStackTrace();classFound=false;}
                          catch (ClassCastException e){  
/*                            SchedulerBaseClassNotExtendedException ex= 
                                 new SchedulerBaseClassNotExtendedException("Class "+customClasName +".java should extends com.epis.model.util.schedular.Schedular.java"); 
*/                            errMsg="Error: Class" + customClasName +".java should extends com.epis.model.util.schedular.Schedular.java"; 
                           
                            isScheduleSuccess=false;
                            e.printStackTrace();
                            classFound=false;
                         }
                    }
                    catch (ClassNotFoundException e){
                      //CustomScheduleClassNotFound ex= new CustomScheduleClassNotFound(" Class "+customClasName+".java Not Found");
                      e.printStackTrace();
                      classFound=false;
                      errMsg="Error: "+"Class "+customClasName +".java not found";
                    }
				            Date dtCustStart= new Date(); // Start time Of custom code.. *****
                    if(classFound){
                         try
                         {
                             Object[] obj={customClasName};
                             sch.internalScheduleId=this.internalScheduleId;
                            // EPISLogger.info("ScheduleEngine.MSG: User Schedule Class " + customClasName + " is just invoked..." );
                             sch.execute(obj);
                             errMsg="Message: "+"Schedule Successfully Executed";
                             isScheduleSuccess=true;
                             
                         }catch (Exception e){
                         
                              e = new Exception("Error/Exception in class "+ customClasName+".java");
                              errMsg="Error: "+"Error/Exception in class "+ customClasName+".java";
                              isScheduleSuccess=false;
                              e.printStackTrace();
                         }
                    }else{
                        isScheduleSuccess=false;
                        errMsg="Error: "+"Class "+ customClasName+".java not found";
                    }
                    Date dtCustEnd= new Date(); // end time of custom code execution time ends here..    
                          
                    ScheduleReport sr = new ScheduleReport();
                    sr.setError_msg(errMsg);
                    sr.setStart_time(dtCustStart);
                    sr.setEnd_time(dtCustEnd);
                    sr.setSuccess_status((isScheduleSuccess)?"S":"F");
                    sr.setSchedule_id(this.DBScheduleId);
                    sr.setEngine_run_id(this.engineRunId);
                   
                    try{logReport(sr);}
                    catch (Exception e){
                      //EPISLogger.info("ScheduleEngine.ERR:"+ "customClasName = "+customClasName + 
                      //"Unable to write log due to DB Connection Error.Schedule start time>>"+dtCustStart+",Schedule End time>>"+dtCustEnd+",Status>>"+sr.getSuccess_status()+",Message>>"+errMsg);              
           
                    }
                    if(this.getExecuted_on()== null){
                          // This block will execute only once for a schedule 
                          // which is running first time , for setting schedule first execution time
                          if(isFirstTimeExecuted){
                              try{Object obb = updateScheduleToSetFirstExecutionTime(DBScheduleId,dtCustStart);}
                              catch (Exception e){
                                   //EPISLogger.info("ScheduleEngine.ERR:"+ "customClasName = "+customClasName +" unable to update first execution time");              
                              }
                              this.setExecuted_on(null);
                        }
                        isFirstTimeExecuted=false;
                    }

					          Date dtEND = new Date(); // Schedule Iterator END time ************
                    dtEND=removeMilisecondComponentFromDate(dtEND);
                    
                    long timeDef = dtEND.getTime() - dtSTART.getTime();
                    long mod= timeDef % intervalInMili;
                    adjustedIntervalInMili = intervalInMili - mod;
                    
                    Date tmp = new Date();
                    tmp.setTime(dtCustStart.getTime() + adjustedIntervalInMili);
                    
                    //EPISLogger.info("ScheduleEngine.MSG:"+ "customClasName = "+customClasName +",Executed On>>"+ScheduleDBHelper.getFormatedDateTime(dtCustStart)+",Message>>"+errMsg);              
                    synchronized(this){
                          try{ if(NEED_TO_RUN) this.wait(adjustedIntervalInMili);}
                          catch (InterruptedException e){e.printStackTrace();}
                    }
                     if(!NEED_TO_RUN) break;
               } // End while
    }

  private void logReport(ScheduleReport sr){
       ScheduleDBHelper dbHelper = new ScheduleDBHelper();
       String[] rtn= dbHelper.logReport(sr);
    
  }

  private Object updateScheduleToSetFirstExecutionTime(String DBScheduleId,Date dt){
    ScheduleDBHelper dbHelper = new ScheduleDBHelper();
    Object rtn= dbHelper.updateScheduleToSetFirstExecutionTime(DBScheduleId,dt);
    return rtn;
  }
  public void setDBScheduleId(String DBScheduleId)
  {
    this.DBScheduleId = DBScheduleId;
  }


  public String getDBScheduleId()
  {
    return DBScheduleId;
  }


  public void setEngineRunId(String engineRunId)
  {
    this.engineRunId = engineRunId;
  }


  public String getEngineRunId()
  {
    return engineRunId;
  }


  public void setValidFrom(Date validFrom)
  {
    this.validFrom = validFrom;
  }


  public Date getValidFrom()
  {
    return validFrom;
  }


  public void setValidTo(Date validTo)
  {
    this.validTo = validTo;
  }


  public Date getValidTo()
  {
    return validTo;
  }
  public void setExecuted_on(Date executed_on)
  {
    this.executed_on = executed_on;
  }


  public Date getExecuted_on()
  {
    return executed_on;
  }
  
  private Date removeMilisecondComponentFromDate(Date date) {
  
    if(date == null) {
      throw new IllegalArgumentException("The argument 'date' cannot be null.");
    }
    Calendar calendar = Calendar.getInstance();
    calendar.setLenient(false);
    calendar.setTime(date);
    calendar.set(Calendar.MILLISECOND, 0);
    return calendar.getTime();
  }

}