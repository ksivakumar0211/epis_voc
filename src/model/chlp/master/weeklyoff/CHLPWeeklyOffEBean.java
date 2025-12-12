/*********************************************************************
*
* File Name:				CHLPWeeklyOffEBean.java
* Date of Creation:		    15-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.chlp.master.weeklyoff;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.chlp.master.designation.CHLPDesignationEBean;
import model.chlp.master.employee.CHLPEmployeeEBean;
import model.util.IAuditEBean;

@Entity
@Table(name = "chlp_m_yearly_weekly_off_dtls")
public class CHLPWeeklyOffEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7801136704884248614L;
	@Id private String employee_roll; // PK
	
	private String day_of_the_week;
	
	private String designation_id;
	@Transient
	private String designation_name;
	
	@Transient
	private String employee_name;
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date off_batch_start_day;

	private String act_deact_flag;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String roll_no;
	
	
	@Transient
	private String actDeactFlagDesc;	
	
	@Transient
	private String dayOfTheWeekDesc;	

	@NotFound(action=NotFoundAction.IGNORE)  // Added by Ayan
    @JoinColumn(name = "employee_roll", referencedColumnName = "employee_roll",insertable=false, updatable=false)
    @ManyToOne
    private CHLPEmployeeEBean employeeEBean;

	@NotFound(action=NotFoundAction.IGNORE) // Added by Ayan
    @JoinColumn(name = "designation_id", referencedColumnName = "designation_id",insertable=false, updatable=false)
    @ManyToOne
    private CHLPDesignationEBean  desigantionEBean;
     
	/**
	 * @return the employee_roll
	 */
	public String getEmployee_roll() {
		return employee_roll;
	}

	/**
	 * @param employee_roll the employee_roll to set
	 */
	public void setEmployee_roll(String employee_roll) {
		this.employee_roll = employee_roll;
	}

	/**
	 * @return the day_of_the_week
	 */
	public String getDay_of_the_week() {
		return day_of_the_week;
	}

	/**
	 * @param day_of_the_week the day_of_the_week to set
	 */
	public void setDay_of_the_week(String day_of_the_week) {
		this.day_of_the_week = day_of_the_week;
	}
	
	/**
	 * @return the employeeEBean
	 */
	public CHLPEmployeeEBean getEmployeeEBean() {
		return employeeEBean;
	}

	/**
	 * @param employeeEBean the employeeEBean to set
	 */
	public void setEmployeeEBean(CHLPEmployeeEBean employeeEBean) {
		this.employeeEBean = employeeEBean;
	}

	/**
	 * @return the desigantionEBean
	 */
	public CHLPDesignationEBean getDesigantionEBean() {
		return desigantionEBean;
	}

	/**
	 * @param desigantionEBean the desigantionEBean to set
	 */
	public void setDesigantionEBean(CHLPDesignationEBean desigantionEBean) {
		this.desigantionEBean = desigantionEBean;
	}

	/**
	 * @return the designation_id
	 */
	public String getDesignation_id() {
		return designation_id;
	}

	/**
	 * @param designation_id the designation_id to set
	 */
	public void setDesignation_id(String designation_id) {
		this.designation_id = designation_id;
	}

	/**
	 * @return the designation_name
	 */
	public String getDesignation_name() {
		if(this.desigantionEBean != null)
		return this.desigantionEBean.getDesignation_name();
		else
		return designation_name;
	}

	/**
	 * @param designation_name the designation_name to set
	 */
	public void setDesignation_name(String designation_name) {
		this.designation_name = designation_name;
	}

	/**
	 * @return the off_batch_start_day
	 */
	public Date getOff_batch_start_day() {
		return off_batch_start_day;
	}

	/**
	 * @param off_batch_start_day the off_batch_start_day to set
	 */
	public void setOff_batch_start_day(Date off_batch_start_day) {
		this.off_batch_start_day = off_batch_start_day;
	}

//	public String getOff_batch_start_day_s() {
//		return ModelUtil.dateTimeToString(this.off_batch_start_day);
//	}
//
//	public void setOff_batch_start_day_s(String off_batch_start_day_s) {
//		this.off_batch_start_day = ModelUtil.stringToDateTime(off_batch_start_day_s);
//	}

	/**
	 * @return the act_deact_flag
	 */
	public String getAct_deact_flag() {
		return act_deact_flag;
	}

	/**
	 * @param act_deact_flag the act_deact_flag to set
	 */
	public void setAct_deact_flag(String act_deact_flag) {
		this.act_deact_flag = act_deact_flag;
	}

	/**
	 * @return the actDeactFlagDesc
	 */
	public String getActDeactFlagDesc() {
		
		if(this.act_deact_flag != null)
		{
			if(this.act_deact_flag.equals("N"))
				return "Yes";
			else 
				if(this.act_deact_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		
		return actDeactFlagDesc;
	}

	/**
	 * @param actDeactFlagDesc the actDeactFlagDesc to set
	 */
	public void setActDeactFlagDesc(String actDeactFlagDesc) {
		this.actDeactFlagDesc = actDeactFlagDesc;
	}

	/**
	 * @return the dayOfTheWeekDesc
	 */
	public String getDayOfTheWeekDesc() {
		return dayOfTheWeekDesc;
	}

	/**
	 * @param dayOfTheWeekDesc the dayOfTheWeekDesc to set
	 */
	public void setDayOfTheWeekDesc(String dayOfTheWeekDesc) {
		this.dayOfTheWeekDesc = dayOfTheWeekDesc;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getCreated_by()
	 */
	@Override
	public String getCreated_by() {
		// TODO Auto-generated method stub
		return created_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setCreated_by(java.lang.String)
	 */
	@Override
	public void setCreated_by(String created_by) {
		// TODO Auto-generated method stub
		this.created_by = created_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getModified_by()
	 */
	@Override
	public String getModified_by() {
		// TODO Auto-generated method stub
		return modified_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setModified_by(java.lang.String)
	 */
	@Override
	public void setModified_by(String modified_by) {
		// TODO Auto-generated method stub
		this.modified_by = modified_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getCreated_on()
	 */
	@Override
	public Date getCreated_on() {
		// TODO Auto-generated method stub
		return created_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setCreated_on(java.util.Date)
	 */
	@Override
	public void setCreated_on(Date created_on) {
		// TODO Auto-generated method stub
		this.created_on = created_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getModified_on()
	 */
	@Override
	public Date getModified_on() {
		// TODO Auto-generated method stub
		return modified_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setModified_on(java.util.Date)
	 */
	@Override
	public void setModified_on(Date modified_on) {
		// TODO Auto-generated method stub
		this.modified_on = modified_on;
	}

	/**
	 * @return the roll_no
	 */
	public String getRoll_no() {
		return roll_no;
	}

	/**
	 * @param roll_no the roll_no to set
	 */
	public void setRoll_no(String roll_no) {
		this.roll_no = roll_no;
	}

	/**
	 * @return the employee_name
	 */
	public String getEmployee_name() {
		if(this.employeeEBean != null)
		return this.employeeEBean.getEmployee_name();
		else		
		return employee_name;
	}

	/**
	 * @param employee_name the employee_name to set
	 */
	public void setEmployee_name(String employee_name) {
		this.employee_name = employee_name;
	}

}
