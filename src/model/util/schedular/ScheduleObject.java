package model.util.schedular;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ScheduleObject implements Serializable
{
  private String email_id, schedule_name, schedule_class, schedule_desc, created_by, modified_by,
         module_id, schedule_id, active_flag, min_freq_in_mins, schedule_interval_in_mins;
                                                                 
  private Date created_on, end_datetime, modified_on, start_datetime,executed_on;
  
  private String days,hrs,min,mdays,mhrs,mmin;
  
  private CommonModelBeanUtil commonMBUtil= new CommonModelBeanUtil();
  
  public ScheduleObject()
  {
  }


  public void setEmail_id(String email_id)
  {
    this.email_id = email_id;
  }


  public String getEmail_id()
  {
    return email_id;
  }


  public void setSchedule_name(String schedule_name)
  {
    this.schedule_name = schedule_name;
  }


  public String getSchedule_name()
  {
    return schedule_name;
  }


  public void setSchedule_class(String schedule_class)
  {
    this.schedule_class = schedule_class;
  }


  public String getSchedule_class()
  {
    return schedule_class;
  }


  public void setSchedule_desc(String schedule_desc)
  {
    this.schedule_desc = schedule_desc;
  }


  public String getSchedule_desc()
  {
    return schedule_desc;
  }


  public void setCreated_by(String created_by)
  {
    this.created_by = created_by;
  }


  public String getCreated_by()
  {
    return created_by;
  }


  public void setModified_by(String modified_by)
  {
    this.modified_by = modified_by;
  }


  public String getModified_by()
  {
    return modified_by;
  }


  public void setModule_id(String module_id)
  {
    this.module_id = module_id;
  }


  public String getModule_id()
  {
    return module_id;
  }


  public void setSchedule_id(String schedule_id)
  {
    this.schedule_id = schedule_id;
  }


  public String getSchedule_id()
  {
    return schedule_id;
  }


  public void setActive_flag(String active_flag)
  {
    this.active_flag = active_flag;
  }


  public String getActive_flag()
  {
    return active_flag;
  }


  public void setMin_freq_in_mins(String min_freq_in_mins)
  {
    this.min_freq_in_mins = min_freq_in_mins;
  }


  public String getMin_freq_in_mins()
  {
    return min_freq_in_mins;
  }


 


  public void setCreated_on(Date created_on)
  {
    this.created_on = created_on;
  }


  public Date getCreated_on()
  {
    return created_on;
  }


  public void setEnd_datetime(Date end_datetime)
  {
    this.end_datetime = end_datetime;
  }
  public Date getEnd_datetime()
  {
    return end_datetime;
  }
  public void setEnd_datetime_s(String end_datetime)
  {
    this.end_datetime = commonMBUtil.setDateTimeString(end_datetime);
  }
  public String getEnd_datetime_s()
  {
    return commonMBUtil.getDateTimeString(end_datetime);
  }


  public void setModified_on(Date modified_on)
  {
    this.modified_on = modified_on;
  }


  public Date getModified_on()
  {
    return modified_on;
  }


  public void setStart_datetime(Date start_datetime)
  {
    this.start_datetime = start_datetime;
  }
  public Date getStart_datetime()
  {
    return start_datetime;
  }
  public void setStart_datetime_s(String start_datetime)
  {
    this.start_datetime = commonMBUtil.setDateTimeString(start_datetime);
  }
  public String getStart_datetime_s()
  {
    return commonMBUtil.getDateTimeString(start_datetime);
  }


  public void setSchedule_interval_in_mins(String schedule_interval_in_mins)
  {
    this.schedule_interval_in_mins = schedule_interval_in_mins;
  }


  public String getSchedule_interval_in_mins()
  {
    return schedule_interval_in_mins;
  }


  private String[] getDaysHrMin(String str)
  {
    if(str==null || str.equals(""))str="0";
    int mins = Integer.parseInt(str);
    int intDy=(int)(mins/(60*24));
    
    String d = ""+intDy;
    mins=mins-(intDy*24*60);
    String h = ""+(int)(mins/60);
    String m = ""+mins%60;
    //return new String[]{commonMBUtil.rightPad(h,2,'0'),commonMBUtil.rightPad(m,2,'0')};
    return new String[]{d,commonMBUtil.rightPad(h,2,'0'),commonMBUtil.rightPad(m,2,'0')};
  }
  private String setDaysHrMin(String days,String hr, String mn)
  {
    try
    {
      return ""+( (Integer.parseInt(days)*24*60) + Integer.parseInt(hr)*60+Integer.parseInt(mn));
    }
    catch (Exception e)
    {
      return "0";
    }
  }

// ****************************************************************************
   public void setDays(String days)
  {
    this.days = days;
    this.schedule_interval_in_mins = setDaysHrMin(days,hrs,min);
  }
  public String getDays()
  {
    return getDaysHrMin(schedule_interval_in_mins)[0];
  }


  public void setHrs(String hrs)
  {
    this.hrs = hrs;
    this.schedule_interval_in_mins = setDaysHrMin(days,hrs,min);
  }
  public String getHrs()
  {
    return getDaysHrMin(schedule_interval_in_mins)[1];
  }


  public void setMin(String min)
  {
    this.min = min;
    this.schedule_interval_in_mins = setDaysHrMin(days,hrs,min);
  }
  public String getMin()
  {
    return getDaysHrMin(schedule_interval_in_mins)[2];
  }


// ************************************************************
  
   public void setMdays(String days)
  {
    this.mdays = days;
    this.min_freq_in_mins = setDaysHrMin(mdays,mhrs,mmin);
  }
  public String getMdays()
  {
    return getDaysHrMin(min_freq_in_mins)[0];
  }

  
  public void setMhrs(String mhrs)
  {
    this.mhrs = mhrs;
    this.min_freq_in_mins = setDaysHrMin(mdays,mhrs,mmin);
  }

  public String getMhrs()
  {
    return getDaysHrMin(min_freq_in_mins)[1];
  }


  public void setMmin(String mmin)
  {
    this.mmin = mmin;
    this.min_freq_in_mins = setDaysHrMin(mdays,mhrs,mmin);
  }

  public String getMmin()
  {
    return getDaysHrMin(min_freq_in_mins)[2];
  }

  public List getMinList()
  {
    List list = new ArrayList();
    for(int i=0;i<60;i++)
    {
      list.add(commonMBUtil.rightPad(""+i,2,'0'));
    }
    return list;
  }
  public List getHourList()
  {
    List list = new ArrayList();
    for(int i=0;i<24;i++)
    {
      list.add(commonMBUtil.rightPad(""+i,2,'0'));
    }
    return list;
  }


  public void setExecuted_on(Date executed_on)
  {
    this.executed_on = executed_on;
  }


  public Date getExecuted_on()
  {
    return executed_on;
  }
  
}