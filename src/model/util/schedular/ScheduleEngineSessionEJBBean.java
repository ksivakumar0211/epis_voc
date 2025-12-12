package model.util.schedular;

import java.util.Date;
import java.util.List;
import javax.ejb.SessionBean;
import javax.ejb.SessionContext;

public class ScheduleEngineSessionEJBBean implements SessionBean 
{
  //private CommonModelUtil cutil;
 
 // public void ejbCreate(){cutil = new CommonModelUtil();}
  public void ejbActivate(){}
  public void ejbPassivate(){}
  public void ejbRemove(){}
  public void setSessionContext(SessionContext ctx){}
  
  public Object startScheduleEngine(long minOfScheduleRefresh,long minOfScheduleRefreshIfSchEmpty){
       ScheduleEngine  scheduleEngine = ScheduleEngine.getScheduleEngine();
       Boolean rtn = scheduleEngine.startEngine(minOfScheduleRefresh,minOfScheduleRefreshIfSchEmpty);
       return rtn;
  }
  
  public Object stopScheduleEngine(){
       ScheduleEngine  scheduleEngine = ScheduleEngine.getScheduleEngine();
       Boolean rtn = scheduleEngine.stopEngine(scheduleEngine);
       return rtn;
  }
  
   public Object getScheduleEngineStatus(){
       ScheduleEngine  scheduleEngine = ScheduleEngine.getScheduleEngine();
       Object rtn = scheduleEngine.getScheduleEngineStatus(scheduleEngine);
       return rtn;
  }

  public String[] add(Object bean)
  {
      /*
	  try
      {
        int pk = cutil.getPK("","GN_M_SCHEDULE","SCHEDULE_ID");
        ScheduleObject ob = (ScheduleObject)bean;
        ob.setSchedule_id(""+pk);
        return cutil.add(bean);
      }
      catch (Exception e)
      {
        return cutil.getSQLErr(e);
      }
	  */
       ScheduleDBHelper dbHelper = new ScheduleDBHelper();
       return dbHelper.add(bean);
  }

  public List getList(Object ob)
  {
      //    String sql = "SELECT S.SCHEDULE_ID,S.SCHEDULE_NAME,S.SCHEDULE_DESC,TO_CHAR(S.START_DATETIME,'DD-MM-RRRR HH24:MI'),TO_CHAR(S.END_DATETIME,'DD-MM-RRRR HH24:MI'),S.SCHEDULE_INTERVAL_IN_MINS,"+
      //    "DECODE(S.ACTIVE_FLAG,'Y','Yes','No') "+
      //    "FROM GN_M_SCHEDULE S WHERE S.MODULE_ID='"+ob+"' ORDER BY S.SCHEDULE_ID";
      //    return cutil.getSQLList(sql,"schedule_id, schedule_name, schedule_desc, start_datetime, end_datetime, schedule_interval_in_mins, active_flag");
      
       ScheduleDBHelper dbHelper = new ScheduleDBHelper();
       return dbHelper.getList(ob);
  }

  public Object getDetail(Object ob)
  {
    //return cutil.getList("from ScheduleObject where schedule_id='"+ob+"'").get(0);
    ScheduleDBHelper dbHelper = new ScheduleDBHelper();
    return dbHelper.getDetail(ob);
  }
  
  public String[] edit(Object bean)
  {
      //      try
      //      {
      //        return cutil.edit(bean);
      //      }
      //      catch (Exception e)
      //      {
      //        return cutil.getSQLErr(e);
      //      }
      
          ScheduleDBHelper dbHelper = new ScheduleDBHelper();
          return dbHelper.edit(bean);
  }
  
  public String[] delete(Object bean)
  {
     // return cutil.delete(bean);
      ScheduleDBHelper dbHelper = new ScheduleDBHelper();
      return dbHelper.delete(bean);
  }

  public Object getReport(Object ob)
  {
    //return cutil.getList("from ScheduleObject where schedule_id='"+ob+"'").get(0);
    ScheduleDBHelper dbHelper = new ScheduleDBHelper();
    return dbHelper.getReport(ob);
  }
}