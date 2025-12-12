package model.chlp.application.empleavedetails;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import model.chlp.master.employee.CHLPEmployeeEBean;
import model.chlp.master.leave.CHLPLeaveEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(CHLPEmpLeaveDetailsPK.class)
@Table(name="CHLP_T_EMPLOYEE_LEAVE_DTLS")
public class CHLPEmpLeaveDetailsEBean
  implements IAuditEBean, Serializable
{
  private static final long serialVersionUID = 7199719215695682093L;

  @Id
  private String employee_roll;

  @Id
  private String leave_id;

  @Id
  @Temporal(TemporalType.TIMESTAMP)
  private Date leave_from_date;
  @Transient private String leave_from_date_s;

  @Temporal(TemporalType.TIMESTAMP)
  private Date leave_to_date;
  @Transient private String leave_to_date_s;
  
  private String is_approved;
  private String act_deact_flag;
  private String created_by;

  @Temporal(TemporalType.TIMESTAMP)
  private Date created_on;
  private String modified_by;

  @Temporal(TemporalType.TIMESTAMP)
  private Date modified_on;
  private String zone_id;

  @Transient
  private String actDeactFlagDesc;

  @Transient
  private String isApprovedDesc;

  @Transient
  private String leave_description;

  @ManyToOne
  @JoinColumns({@javax.persistence.JoinColumn(name="employee_roll", referencedColumnName="employee_roll", insertable=false, updatable=false)})
  private CHLPEmployeeEBean empEBean;

//  @ManyToOne
//  @JoinColumns({@javax.persistence.JoinColumn(name="leave_id", referencedColumnName="leave_id", insertable=false, updatable=false)})
//  private CHLPLeaveEBean leaveEBean;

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

  public String getLeave_from_date_s() {
    return ModelUtil.dateYYYYToString(this.leave_from_date);
  }

  public void setLeave_from_date_s(String leave_from_date_s) {
    this.leave_from_date = ModelUtil.stringToDateYYYY(leave_from_date_s);
    this.leave_from_date_s=leave_from_date_s;
  }

  public Date getLeave_to_date()
  {
    return this.leave_to_date;
  }

  public void setLeave_to_date(Date leave_to_date)
  {
    this.leave_to_date = leave_to_date;
  }

  public String getLeave_to_date_s() {
    return ModelUtil.dateYYYYToString(this.leave_to_date);
  }

  public void setLeave_to_date_s(String leave_to_date_s) {
    this.leave_to_date = ModelUtil.stringToDateYYYY(leave_to_date_s);
    this.leave_to_date_s=leave_to_date_s;
  }

  public String getIs_approved()
  {
    return this.is_approved;
  }

  public void setIs_approved(String is_approved)
  {
    this.is_approved = is_approved;
  }

  public String getLeave_description()
  {
//    if (this.leaveEBean != null) {
//      return this.leaveEBean.getLeave_description();
//    }
    return this.leave_description;
  }

  public void setLeave_description(String leave_description)
  {
    this.leave_description = leave_description;
  }

  public String getAct_deact_flag()
  {
    return this.act_deact_flag;
  }

  public void setAct_deact_flag(String act_deact_flag)
  {
    this.act_deact_flag = act_deact_flag;
  }

  public String getActDeactFlagDesc()
  {
    if (this.act_deact_flag != null)
    {
      if (this.act_deact_flag.equals("N")) {
        return "Yes";
      }
      if (this.act_deact_flag.equals("Y")) {
        return "No";
      }
      return "...";
    }

    return this.actDeactFlagDesc;
  }

  public void setActDeactFlagDesc(String actDeactFlagDesc)
  {
    this.actDeactFlagDesc = actDeactFlagDesc;
  }

  public String getIsApprovedDesc()
  {
    if (this.is_approved != null)
    {
      if (this.is_approved.equals("Y")) {
        return "Yes";
      }
      if (this.is_approved.equals("N")) {
        return "No";
      }
      return "...";
    }

    return this.isApprovedDesc;
  }

  public void setIsApprovedDesc(String isApprovedDesc)
  {
    this.isApprovedDesc = isApprovedDesc;
  }

  public CHLPEmployeeEBean getEmpEBean()
  {
    return this.empEBean;
  }

  public void setEmpEBean(CHLPEmployeeEBean empEBean)
  {
    this.empEBean = empEBean;
  }

//  public CHLPLeaveEBean getLeaveEBean()
//  {
//    return this.leaveEBean;
//  }
//
//  public void setLeaveEBean(CHLPLeaveEBean leaveEBean)
//  {
//    this.leaveEBean = leaveEBean;
//  }

  public String getCreated_by()
  {
    return this.created_by;
  }

  public void setCreated_by(String created_by)
  {
    this.created_by = created_by;
  }

  public String getModified_by()
  {
    return this.modified_by;
  }

  public void setModified_by(String modified_by)
  {
    this.modified_by = modified_by;
  }

  public Date getCreated_on()
  {
    return this.created_on;
  }

  public void setCreated_on(Date created_on)
  {
    this.created_on = created_on;
  }

  public Date getModified_on()
  {
    return this.modified_on;
  }

  public void setModified_on(Date modified_on)
  {
    this.modified_on = modified_on;
  }

  public String getZone_id()
  {
    return this.zone_id;
  }

  public void setZone_id(String zone_id)
  {
    this.zone_id = zone_id;
  }
}