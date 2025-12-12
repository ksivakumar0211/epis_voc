package model.util.schedular;


//import com.epis.model.util.HibernateUtil;

import java.text.SimpleDateFormat;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;

public class ScheduleDBHelper 
{
  private CommonModelUtil commonUtil= new CommonModelUtil();
  public ScheduleDBHelper()
  {
  }
  
  public String[] add(Object bean){
//      try{
//        return commonUtil.add(bean);
//      }catch (Exception e){
//        return commonUtil.getSQLErr(e);
//      }

      try
      {
        int pk = commonUtil.getPK("","GN_M_SCHEDULE","SCHEDULE_ID");
        ScheduleObject ob = (ScheduleObject)bean;
        ob.setSchedule_id(""+pk);
        return commonUtil.add(bean);
      }
      catch (Exception e)
      {
        return commonUtil.getSQLErr(e);
      }

  }
  
  
   public List getList(Object ob)
  {
    String sql = "SELECT S.SCHEDULE_ID,S.SCHEDULE_NAME,S.SCHEDULE_DESC,TO_CHAR(S.START_DATETIME,'DD-MM-RRRR HH24:MI'),TO_CHAR(S.END_DATETIME,'DD-MM-RRRR HH24:MI'),"+
    "FLOOR((TO_NUMBER(S.SCHEDULE_INTERVAL_IN_MINS)/(24*60)))||':'||TO_CHAR(TO_DATE('01/01/2000','dd/mm/yy')+(TO_NUMBER(S.SCHEDULE_INTERVAL_IN_MINS)/(24*60)),'HH24:MI'),"+
    "DECODE(S.ACTIVE_FLAG,'Y','Yes','No') "+
    "FROM GN_M_SCHEDULE S WHERE S.MODULE_ID='"+ob+"' ORDER BY S.SCHEDULE_ID";
    return commonUtil.getSQLList(sql,"schedule_id, schedule_name, schedule_desc, start_datetime, end_datetime, schedule_interval_in_mins, active_flag");
  }
  
  
  public Object getDetail(Object ob)
  {
    return commonUtil.getList("from ScheduleObject where schedule_id='"+ob+"'").get(0);
  }
  
   public String[] edit(Object bean)
  {
      try
      {
        return commonUtil.edit(bean);
      }
      catch (Exception e)
      {
        return commonUtil.getSQLErr(e);
      }
  }
  
  public String[] delete(Object bean)
  {
    return commonUtil.delete(bean);
  }

  
  public Object getAllSchedule()
  {
        String sqlHdr = 
                     " SELECT "+
                             " SCHEDULE_ID, SCHEDULE_NAME, EMAIL_ID, SCHEDULE_DESC, SCHEDULE_CLASS, MODULE_ID, CREATED_BY, MODIFIED_BY, ACTIVE_FLAG, "+
                             " MIN_FREQ_IN_MINS, SCHEDULE_INTERVAL_IN_MINS,EXECUTED_ON "+
                     " FROM " + 
                              " GN_M_SCHEDULE S " +
                     " WHERE " + 
                              "S.ACTIVE_FLAG='Y' AND SYSDATE BETWEEN START_DATETIME AND END_DATETIME" ;
    
        String attrib = "schedule_id, schedule_name, email_id, schedule_desc, schedule_class, module_id, created_by, modified_by,"+
                 "active_flag, min_freq_in_mins, schedule_interval_in_mins,executed_on";
                 
       Object schList = commonUtil.getNativeSQLList(sqlHdr,attrib,false,ScheduleObject.class );

       return schList;
  }
   public String[] logReport(ScheduleReport sr)
  {
      try{
             String engineRunId= sr.getEngine_run_id();
             String sID= sr.getSchedule_id();
             
             Date ds = sr.getStart_time();
             String ds_s = getFormatedDateTime(ds);
             
             Date de = sr.getEnd_time();
             String de_s = getFormatedDateTime(de);
             
             String ss = sr.getSuccess_status();
             String em = sr.getError_msg();
       
             String sqlHdr = 
                " INSERT INTO GN_T_SCHEDULE_RPT "+
                " ( ENGINE_RUN_ID,SCHEDULE_ID,START_TIME,END_TIME,SUCCESS_STATUS,ERROR_MSG)"+
                " VALUES('"+engineRunId+"','"+sID+"',TO_DATE('"+ds_s+"','MM/DD/RRRR HH24:MI:SS'),TO_DATE('"+de_s+"','MM/DD/RRRR HH24:MI:SS'),'"+ss+"','"+em+"')";
         
          //Session session = HibernateUtil.getSessionFactory().openSession();
             Session session = null;
          session.createSQLQuery(sqlHdr).executeUpdate();
          session.close();
      }catch(Exception e)
      {
          e.printStackTrace();
          System.out.println(" *** ERROR found while loggin report for schedule ID ["+sr.getSchedule_id()+"] in DB Table(GN_T_SCHEDULE_RPT) in class..ScheduleDBHelper.java ");
          //EPISLogger.info("ScheduleEngine : " + " *** ERROR found while loggin report in DB Table(GN_T_SCHEDULE_RPT) in class..ScheduleDBHelper.java" );
          return new String[]{"BD Error in inserting Schedule Report in Table...."};
      }


     return null;
 
  }
  public static String getFormatedDateTime(Date d)
  {
       SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy kk:mm:ss "); 
       String dt_s = formatter.format(d);
       return dt_s;       
  }
   public Object getReport(Object ob)
  {
        Object[] obj=(Object[])ob;
        String sql = "SELECT ENGINE_RUN_ID,SCHEDULE_NAME,SCHEDULE_CLASS,ERROR_MSG,SCHEDULE_ID,SUCCESS_STATUS,"+
                     "TO_CHAR(ENGINE_START_DATE,'DD-MM-RRRR HH24:MI:SS'), TO_CHAR(START_TIME,'DD-MM-RRRR HH24:MI:SS'),"+
                     "TO_CHAR(END_TIME,'DD-MM-RRRR HH24:MI:SS')  FROM GN_SCHEDULE_REPORT_VIEW "+
                     " WHERE SCHEDULE_ID='"+obj[0]+"' AND ENGINE_RUN_ID='"+obj[1]+"'";
        String attrib="engine_run_id,schedule_name,schedule_class,error_msg,schedule_id,success_status,"+
                      "engine_start_date,start_time_s,end_time_s";
                      
        List l =  commonUtil.getNativeSQLList(sql,attrib,ScheduleReport.class );
        ScheduleReport hdr= new ScheduleReport();
            if(l!=null && l.size()>0)
            {
              hdr.setSchedule_name(((ScheduleReport)l.get(0)).getSchedule_name());
              hdr.setSchedule_id(((ScheduleReport)l.get(0)).getSchedule_id());
              hdr.setEngine_run_id(((ScheduleReport)l.get(0)).getEngine_run_id());
              hdr.setEngine_start_date(((ScheduleReport)l.get(0)).getEngine_start_date());
            }
      
     Object[] objTmp = {hdr,l};
      return objTmp;
  }
  public Object updateScheduleToSetFirstExecutionTime(String scheduleId,Date dt){
  
   String dt_s = getFormatedDateTime(dt);
  
    try{
            String sqlHdr = 
                  " UPDATE GN_M_SCHEDULE SET EXECUTED_ON =TO_DATE('"+dt_s+"','MM/DD/RRRR HH24:MI:SS')"+
                  " WHERE SCHEDULE_ID='"+scheduleId+"'";
           
            //Session session = HibernateUtil.getSessionFactory().openSession();
            Session session = null;
            session.createSQLQuery(sqlHdr).executeUpdate();
            session.close();
        }catch(Exception e){
            e.printStackTrace();
            System.out.println(" *** ERROR found while setting first execution date/time in DB Table(GN_M_SCHEDULE) for schedule id "+scheduleId+" in class..ScheduleDBHelper.java ");
            //EPISLogger.info("ScheduleEngine : " + " *** ERROR found while setting first execution date/time in DB Table(GN_M_SCHEDULE) for schedule id "+scheduleId+" in class..ScheduleDBHelper.java " );
            return new String[]{"BD Error in setting first execution date/time in DB Table(GN_M_SCHEDULE) for schedule id "+scheduleId+"...."};
        }
      return null;
    }
}