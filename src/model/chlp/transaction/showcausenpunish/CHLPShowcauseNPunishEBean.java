/*********************************************************************
*
* File Name:				CHLPShowcauseNPunishEBean.java
* Date of Creation:		    26-MAY-2012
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
package model.chlp.transaction.showcausenpunish;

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

import model.chlp.transaction.nextdaypriority.CHLPLongAbsentEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="CHLP_T_LNG_SHOWCUS_N_PUNISH")
public class CHLPShowcauseNPunishEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6545862102712726002L;
	
	@Id private String showcause_id; //PK
	
	private String long_absent_id;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date show_cause_date;
	
	private String reason_for_absent;
	private String action;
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
	private String is_action_taken;
	@Transient
	private String employee_roll;	
	
	
    @JoinColumn(name = "long_absent_id", referencedColumnName = "long_absent_id",insertable=false, updatable=false)
    @ManyToOne
    private CHLPLongAbsentEBean  longAbsentEBean;

    
	/**
	 * @return the showcause_id
	 */
	public String getShowcause_id() {
		return showcause_id;
	}

	/**
	 * @param showcause_id the showcause_id to set
	 */
	public void setShowcause_id(String showcause_id) {
		this.showcause_id = showcause_id;
	}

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
	 * @return the show_cause_date
	 */
	public Date getShow_cause_date() {
		return show_cause_date;
	}

	/**
	 * @param show_cause_date the show_cause_date to set
	 */
	public void setShow_cause_date(Date show_cause_date) {
		this.show_cause_date = show_cause_date;
	}

	public String getShow_cause_date_s() {
		return ModelUtil.dateYYYYToString(this.show_cause_date);
	}

	public void setShow_cause_date_s(String show_cause_date_s) {
		this.show_cause_date = ModelUtil.stringToDateYYYY(show_cause_date_s);
	}

	/**
	 * @return the reason_for_absent
	 */
	public String getReason_for_absent() {
		return reason_for_absent;
	}

	/**
	 * @param reason_for_absent the reason_for_absent to set
	 */
	public void setReason_for_absent(String reason_for_absent) {
		this.reason_for_absent = reason_for_absent;
	}
	
	/**
	 * @return the action
	 */
	public String getAction() {
		return action;
	}

	/**
	 * @param action the action to set
	 */
	public void setAction(String action) {
		this.action = action;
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
	 * @return the longAbsentEBean
	 */
	public CHLPLongAbsentEBean getLongAbsentEBean() {
		return longAbsentEBean;
	}

	/**
	 * @param longAbsentEBean the longAbsentEBean to set
	 */
	public void setLongAbsentEBean(CHLPLongAbsentEBean longAbsentEBean) {
		this.longAbsentEBean = longAbsentEBean;
	}
	
	/**
	 * @return the employee_roll
	 */
	public String getEmployee_roll() {
		if(this.longAbsentEBean != null){
			return this.longAbsentEBean.getEmployee_roll();
		}		
		return employee_roll;
	}

	/**
	 * @param employee_roll the employee_roll to set
	 */
	public void setEmployee_roll(String employee_roll) {
		this.employee_roll = employee_roll;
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
	
}
