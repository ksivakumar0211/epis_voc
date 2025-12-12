package model.util.schedular;
import java.io.Serializable;
import java.util.Date;

public class ScheduleReport implements Serializable
{
  String engine_run_id, schedule_name, schedule_class, error_msg, schedule_id, success_status, engine_start_date, start_time_s, end_time_s;
  String color="";
  Date start_time, end_time;
  public ScheduleReport(){}

  public void setEngine_run_id(String engine_run_id){this.engine_run_id = engine_run_id;}
  public String getEngine_run_id(){return engine_run_id;}

  public void setSchedule_name(String schedule_name){this.schedule_name = schedule_name;}
  public String getSchedule_name(){return schedule_name;}

  public void setSchedule_class(String schedule_class){this.schedule_class = schedule_class;}
  public String getSchedule_class(){return schedule_class;}

  public void setError_msg(String error_msg){this.error_msg = error_msg;}
  public String getError_msg(){return error_msg;}

  public void setSchedule_id(String schedule_id){this.schedule_id = schedule_id;}
  public String getSchedule_id(){return schedule_id;}

  public void setSuccess_status(String success_status){
  this.success_status = success_status;
  if(success_status.toUpperCase().equals("S"))
    color="BLUE";
  else
   color="RED";
  }
  public String getSuccess_status(){return success_status;}

  public void setEngine_start_date(String engine_start_date){this.engine_start_date = engine_start_date;}
  public String getEngine_start_date(){return engine_start_date;}

  public void setStart_time(Date start_time){this.start_time = start_time;}
  public Date getStart_time(){return start_time;}

  public void setEnd_time(Date end_time){this.end_time = end_time;}
  public Date getEnd_time(){return end_time;}


  public void setStart_time_s(String start_time_s)
  {
    this.start_time_s = start_time_s;
  }


  public String getStart_time_s()
  {
    return start_time_s;
  }


  public void setEnd_time_s(String end_time_s)
  {
    this.end_time_s = end_time_s;
  }


  public String getEnd_time_s()
  {
    return end_time_s;
  }


  public void setColor(String color)
  {
    this.color = color;
  }


  public String getColor()
  {
    return color;
  }

}