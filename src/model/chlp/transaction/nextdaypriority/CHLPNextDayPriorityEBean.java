/*********************************************************************
*
* File Name:				CHLPNextDayPriorityEBean.java
* Date of Creation:		    13-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent form bean data.  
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
package model.chlp.transaction.nextdaypriority;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.chlp.master.designation.CHLPDesignationEBean;
import model.chlp.master.employee.CHLPEmployeeEBean;
import model.chlp.master.shift.CHLPShiftEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(CHLPNextDayPriorityPK.class)
@Table(name="CHLP_T_NEXT_DAY_PRIORITY_DTLS")
public class CHLPNextDayPriorityEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2579663336327889268L;
	
	/* Composite PK */
	@Id private String employee_roll, shift_id;
	@Id 
	@Temporal(TemporalType.TIMESTAMP)	
	private Date priority_gen_date;
	/* Composite PK */
	
	private String designation_id;
	
	@Transient
	private String designation_name;	
	
	@Transient
	private String shift_name;
	
	@Transient
	String priority_gen_date_s;	
	
	@Temporal(TemporalType.DATE)	
	private Date roll_call_date;
	
	@Transient
	String roll_call_date_s;			
	
	private String no_of_working_days;
	private String priority_srl;
	private String priority_type;
	private String zone_id;
	private String act_deact_flag;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)	
	private Date created_on;
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)	
	private Date modified_on;
	
	@Transient
	private String priorityType;			
	
	@Transient
	private String roll_no;		


	@ManyToOne
	@JoinColumns({@JoinColumn(name="employee_roll",referencedColumnName="employee_roll",insertable=false, updatable=false)})
	private CHLPEmployeeEBean empEBean;

	@ManyToOne
	@JoinColumns({@JoinColumn(name="designation_id",referencedColumnName="designation_id",insertable=false, updatable=false)})
	private CHLPDesignationEBean desigEBean;

	@ManyToOne
	@JoinColumns({@JoinColumn(name="shift_id",referencedColumnName="shift_id",insertable=false, updatable=false)})
	private CHLPShiftEBean shiftEBean;
	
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
	 * @return the shift_id
	 */
	public String getShift_id() {
		return shift_id;
	}

	/**
	 * @param shift_id the shift_id to set
	 */
	public void setShift_id(String shift_id) {
		this.shift_id = shift_id;
	}

	/**
	 * @return the priority_gen_date
	 */
	public Date getPriority_gen_date() {
		return priority_gen_date;
	}

	/**
	 * @param priority_gen_date the priority_gen_date to set
	 */
	public void setPriority_gen_date(Date priority_gen_date) {
		this.priority_gen_date = priority_gen_date;
	}
	
	public String getPriority_gen_date_s() {
		return ModelUtil.dateYYYYToString(this.priority_gen_date);
	}

	public void setPriority_gen_date_s(String priority_gen_date_s) {
		this.priority_gen_date = ModelUtil.stringToDateYYYY(priority_gen_date_s);
		this.priority_gen_date_s = priority_gen_date_s;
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
		if(this.desigEBean != null){
			return this.desigEBean.getDesignation_name();
		}		
		return designation_name;
	}

	/**
	 * @param designation_name the designation_name to set
	 */
	public void setDesignation_name(String designation_name) {
		this.designation_name = designation_name;
	}

	/**
	 * @return the shift_name
	 */
	public String getShift_name() {
		if(this.shiftEBean != null){
			return this.shiftEBean.getShift_name();
		}				
		return shift_name;
	}

	/**
	 * @param shift_name the shift_name to set
	 */
	public void setShift_name(String shift_name) {
		this.shift_name = shift_name;
	}

	/**
	 * @return the roll_call_date
	 */
	public Date getRoll_call_date() {
		return roll_call_date;
	}

	/**
	 * @param roll_call_date the roll_call_date to set
	 */
	public void setRoll_call_date(Date roll_call_date) {
		this.roll_call_date = roll_call_date;
	}

	public String getRoll_call_date_s() {
		return ModelUtil.dateYYYYToString(this.roll_call_date);
	}

	public void setRoll_call_date_s(String roll_call_date_s) {
		this.roll_call_date = ModelUtil.stringToDateYYYY(roll_call_date_s);
		this.roll_call_date_s = roll_call_date_s;
	}

	/**
	 * @return the no_of_working_days
	 */
	public String getNo_of_working_days() {
		return no_of_working_days;
	}

	/**
	 * @param no_of_working_days the no_of_working_days to set
	 */
	public void setNo_of_working_days(String no_of_working_days) {
		this.no_of_working_days = no_of_working_days;
	}

	/**
	 * @return the priority_srl
	 */
	public String getPriority_srl() {
		return priority_srl;
	}

	/**
	 * @param priority_srl the priority_srl to set
	 */
	public void setPriority_srl(String priority_srl) {
		this.priority_srl = priority_srl;
	}

	/**
	 * @return the priority_type
	 */
	public String getPriority_type() {
		return priority_type;
	}

	/**
	 * @param priority_type the priority_type to set
	 */
	public void setPriority_type(String priority_type) {
		this.priority_type = priority_type;
	}

	/**
	 * @return the priorityType
	 */
	public String getPriorityType() {

		if(this.priority_type != null)
		{
			if(this.priority_type.equals("1"))
				return "FIRST";
			else 
				if(this.priority_type.equals("2"))
					return "SECOND";
				    
				else
					  return "...";
		}
		
		return priorityType;
	}

	/**
	 * @param priorityType the priorityType to set
	 */
	public void setPriorityType(String priorityType) {
		this.priorityType = priorityType;
	}

	/**
	 * @return the zone_id
	 */
	public String getZone_id() {
		return zone_id;
	}

	/**
	 * @param zone_id the zone_id to set
	 */
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
	 * @return the empEBean
	 */
	public CHLPEmployeeEBean getEmpEBean() {
		return empEBean;
	}

	/**
	 * @param empEBean the empEBean to set
	 */
	public void setEmpEBean(CHLPEmployeeEBean empEBean) {
		this.empEBean = empEBean;
	}

	/**
	 * @return the desigEBean
	 */
	public CHLPDesignationEBean getDesigEBean() {
		return desigEBean;
	}

	/**
	 * @param desigEBean the desigEBean to set
	 */
	public void setDesigEBean(CHLPDesignationEBean desigEBean) {
		this.desigEBean = desigEBean;
	}

	/**
	 * @return the shiftEBean
	 */
	public CHLPShiftEBean getShiftEBean() {
		return shiftEBean;
	}

	/**
	 * @param shiftEBean the shiftEBean to set
	 */
	public void setShiftEBean(CHLPShiftEBean shiftEBean) {
		this.shiftEBean = shiftEBean;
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

}
