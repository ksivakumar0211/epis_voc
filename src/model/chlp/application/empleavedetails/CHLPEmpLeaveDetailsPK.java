package model.chlp.application.empleavedetails;

import java.io.Serializable;
import java.util.Date;

public class CHLPEmpLeaveDetailsPK
  implements Serializable
{
  private static final long serialVersionUID = -971286789554271648L;
  private String employee_roll;
  private String leave_id;
  private Date leave_from_date;

  public CHLPEmpLeaveDetailsPK()
  {
  }

  public CHLPEmpLeaveDetailsPK(String employee_roll, String leave_id, Date leave_from_date)
  {
    this.employee_roll = employee_roll;
    this.leave_id = leave_id;
    this.leave_from_date = leave_from_date;
  }

  public String getEmployee_roll()
  {
    return this.employee_roll;
  }

  public void setEmployee_roll(String employee_roll)
  {
    this.employee_roll = employee_roll;
  }

  public String getLeave_id()
  {
    return this.leave_id;
  }

  public void setLeave_id(String leave_id)
  {
    this.leave_id = leave_id;
  }

  public Date getLeave_from_date()
  {
    return this.leave_from_date;
  }

  public void setLeave_from_date(Date leave_from_date)
  {
    this.leave_from_date = leave_from_date;
  }

  public int hashCode() {
    return this.employee_roll.hashCode() + this.leave_id.hashCode() + this.leave_from_date.hashCode();
  }

  public boolean equals(Object obj)
  {
    if (obj == null)
      return false;
    if (obj == this)
      return true;
    if (!(obj instanceof CHLPEmpLeaveDetailsPK)) {
      return false;
    }
    CHLPEmpLeaveDetailsPK pk = (CHLPEmpLeaveDetailsPK)obj;
    return (pk.employee_roll.equals(this.employee_roll)) && (pk.leave_id.equals(this.leave_id)) && (pk.leave_from_date.equals(this.leave_from_date));
  }
}