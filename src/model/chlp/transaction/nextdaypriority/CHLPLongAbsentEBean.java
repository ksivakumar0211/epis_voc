/*********************************************************************
*
* File Name:				CHLPLongAbsentEBean.java
* Date of Creation:		    25-MAY-2012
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
package model.chlp.transaction.nextdaypriority;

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

import model.chlp.master.department.CHLPDepartmentEBean;
import model.chlp.master.employee.CHLPEmployeeEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="CHLP_T_EMP_LONG_ABSENT_DTLS")
public class CHLPLongAbsentEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7146789924664800372L;
	
	@Id private String long_absent_id; //PK
	private String employee_roll;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date absent_from_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date absent_to_date;
	
	private String is_action_taken;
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
	private String isActionTakenDesc;

	@Transient
	String absent_from_date_s;	
	@Transient
	String absent_to_date_s;	
	

    @JoinColumn(name = "employee_roll", referencedColumnName = "employee_roll",insertable=false, updatable=false)
    @ManyToOne
    private CHLPEmployeeEBean  empEBean;
	
    
	/**
	 * @return the long_absent_id
	 */
	public String getLong_absent_id() {
		return long_absent_id;
	}

	/**
	 * @param long_absent_id the long_absent_id to set
	 */
	public void setLong_absent_id(String long_absent_id) {
		this.long_absent_id = long_absent_id;
	}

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
	 * @return the absent_from_date
	 */
	public Date getAbsent_from_date() {
		return absent_from_date;
	}

	/**
	 * @param absent_from_date the absent_from_date to set
	 */
	public void setAbsent_from_date(Date absent_from_date) {
		this.absent_from_date = absent_from_date;
	}

	public String getAbsent_from_date_s() {
		return ModelUtil.dateYYYYToString(this.absent_from_date);
	}

	public void setAbsent_from_date_s(String absent_from_date_s) {
		this.absent_from_date = ModelUtil.stringToDateYYYY(absent_from_date_s);
		this.absent_from_date_s = absent_from_date_s;
	}

	/**
	 * @return the absent_to_date
	 */
	public Date getAbsent_to_date() {
		return absent_to_date;
	}

	/**
	 * @param absent_to_date the absent_to_date to set
	 */
	public void setAbsent_to_date(Date absent_to_date) {
		this.absent_to_date = absent_to_date;
	}

	public String getAbsent_to_date_s() {
		return ModelUtil.dateYYYYToString(this.absent_to_date);
	}

	public void setAbsent_to_date_s(String absent_to_date_s) {
		this.absent_to_date = ModelUtil.stringToDateYYYY(absent_to_date_s);
		this.absent_to_date_s = absent_to_date_s;
	}

	/**
	 * @return the is_action_taken
	 */
	public String getIs_action_taken() {
		return is_action_taken;
	}

	/**
	 * @param is_action_taken the is_action_taken to set
	 */
	public void setIs_action_taken(String is_action_taken) {
		this.is_action_taken = is_action_taken;
	}

	/**
	 * @return the isActionTakenDesc
	 */
	public String getIsActionTakenDesc() {
		
		if(this.is_action_taken != null)
		{
			if(this.is_action_taken.equals("Y"))
				return "Yes";
			else 
				if(this.is_action_taken.equals("N"))
					return "No";
				else
					return "...";
		}
		
		return isActionTakenDesc;
	}

	/**
	 * @param isActionTakenDesc the isActionTakenDesc to set
	 */
	public void setIsActionTakenDesc(String isActionTakenDesc) {
		this.isActionTakenDesc = isActionTakenDesc;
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
