/*********************************************************************
*
* File Name:				CHLPDaywiseBerthPriorityEBean.java
* Date of Creation:		    21-MAY-2012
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
package model.chlp.master.daywiseberthpriority;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.vessel.master.location.LocationPositionEBean;

@Entity
@IdClass(CHLPDaywiseBerthPriorityPK.class)
@Table(name="CHLP_M_DAY_WISE_BRTH_PRIORITY")
public class CHLPDaywiseBerthPriorityEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3165038714324390211L;
	
	@Id private String day_of_the_week, position_cd;  /* Composite PK */
	
	private String priority_srl_no;
	private String act_deact_flag;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	@Transient
	private String actDeactFlagDesc;	
	
	@Transient
	private String dayOfTheWeekDesc;
	
	@Transient
	private String position_name;	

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
	 * @return the position_cd
	 */
	public String getPosition_cd() {
		return position_cd;
	}

	/**
	 * @param position_cd the position_cd to set
	 */
	public void setPosition_cd(String position_cd) {
		this.position_cd = position_cd;
	}

	/**
	 * @return the position_name
	 */
	public String getPosition_name() {
//		if(this.locPosEBean != null){
//			return this.locPosEBean.getPosition_name();
//		}
		return position_name;
	}

	/**
	 * @param position_name the position_name to set
	 */
	public void setPosition_name(String position_name) {
		this.position_name = position_name;
	}

	/**
	 * @return the priority_srl_no
	 */
	public String getPriority_srl_no() {
		return priority_srl_no;
	}

	/**
	 * @param priority_srl_no the priority_srl_no to set
	 */
	public void setPriority_srl_no(String priority_srl_no) {
		this.priority_srl_no = priority_srl_no;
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


	/**
	 * @return the locPosEBean
	 */
//	public LocationPositionEBean getLocPosEBean() {
//		return locPosEBean;
//	}

	/**
	 * @param locPosEBean the locPosEBean to set
	 */
//	public void setLocPosEBean(LocationPositionEBean locPosEBean) {
//		this.locPosEBean = locPosEBean;
//	}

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
