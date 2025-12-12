package model.util;

import java.util.Hashtable;

import model.util.schedular.CommonModelUtil;

public class LookupHandler 
{
  private CommonModelUtil cutil = new CommonModelUtil();
  public LookupHandler(){}
  
  public Hashtable lookupScheduleName(String[] param)
  {
    String sql = "SELECT SCHEDULE_NAME,SCHEDULE_ID  FROM GN_M_SCHEDULE ORDER BY 1";
    Hashtable data = new Hashtable();
    data.put("data",cutil.getSQLList(sql));
    data.put("headers","Schedule Name,Sch Id");
    return data;
  }
  public Hashtable lookupEngineStartDate(String[] param)
  {
    String sql = "SELECT DISTINCT TO_CHAR(V.ENGINE_START_DATE,'DD-MM-RRRR HH24:MI:SS'),V.ENGINE_RUN_ID FROM GN_SCHEDULE_REPORT_VIEW V "+
                 " WHERE V.SCHEDULE_ID ='"+param[0]+"' ORDER BY V.ENGINE_RUN_ID DESC";
    Hashtable data = new Hashtable();
    data.put("data",cutil.getSQLList(sql));
    data.put("headers","Engine Start Date");
    return data;
  }
}