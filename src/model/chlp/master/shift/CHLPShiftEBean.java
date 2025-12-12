/*********************************************************************
*
* File Name:				CHLPShiftEBean.java
* Date of Creation:		    02-MAY-2012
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
package model.chlp.master.shift;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;
import model.chlp.transaction.incentive.IncentiveEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;
import model.portOperation.transaction.shiftWiseGateOperation.ShiftWiseGateOperationEBean;
import model.portOperation.transaction.trafficIncentiveGeneration.TrafficIncentiveGenerationStEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="chlp_m_shift") 
public class CHLPShiftEBean implements IAuditEBean, Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = -2704432150891755057L;
	
	@Id private String shift_id; //PK
	private String shift_name;

	@Temporal(TemporalType.TIMESTAMP)
	private Date shift_start;
	@Temporal(TemporalType.TIMESTAMP)
	private Date shift_end;
		
	private String act_deact_flag;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	@Transient
	private String actDeactFlagDesc;

	@Transient
	private String showStartTime;
	@Transient
	private String showEndTime;
	
	@Transient private String shift_start_s;
	@Transient private String shift_end_s;
	//Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "shift_id")
	@Transient private CargoLogSheetHdrEBean cargoLogSheetForShift;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "shift_id")
	@Transient private CHLPAgentIndentHeaderEBean workingShift;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "shift_id")
	@Transient private CHLPAgentIndentHeaderEBean shiftAsked;
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "shift_id")
	@Transient private IncentiveEBean incent;
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "shift_id")
//	@Transient private TrafficIncentiveGenerationStEBean incentive;
	
	//Ayan End
	
	// Prosenjit start on 27.09.2012.
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "shift_id")
	@Transient private ShiftWiseGateOperationEBean shiftWiseGateOpEBeanForGateId;
	
	public ShiftWiseGateOperationEBean getShiftWiseGateOpEBeanForGateId() {
		return shiftWiseGateOpEBeanForGateId;
	}
	public void setShiftWiseGateOpEBeanForGateId(
			ShiftWiseGateOperationEBean shiftWiseGateOpEBeanForGateId) {
		this.shiftWiseGateOpEBeanForGateId = shiftWiseGateOpEBeanForGateId;
	}
	// Prosenjit end on 27.09.2012.
	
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
	 * @return the shift_name
	 */
	public String getShift_name() {
		return shift_name;
	}

	/**
	 * @param shift_name the shift_name to set
	 */
	public void setShift_name(String shift_name) {
		this.shift_name = shift_name;
	}

	/**
	 * @return the shift_start
	 */
	public Date getShift_start() {
		return shift_start;
	}

	/**
	 * @param shift_start the shift_start to set
	 */
	public void setShift_start(Date shift_start) {
		this.shift_start = shift_start;
	}

	public String getShift_start_s() {
		return ModelUtil.dateTimeToString(this.shift_start);
	}

	public void setShift_start_s(String shift_start_s) {
		this.shift_start=ModelUtil.stringToDateTime(shift_start_s);
	}
	
	/**
	 * @return the shift_end
	 */
	public Date getShift_end() {
		return shift_end;
	}

	/**
	 * @param shift_end the shift_end to set
	 */
	public void setShift_end(Date shift_end) {
		this.shift_end = shift_end;
	}

	public String getShift_end_s() {
		return ModelUtil.dateTimeToString(this.shift_end);
	}

	public void setShift_end_s(String shift_end_s) {
		this.shift_end=ModelUtil.stringToDateTime(shift_end_s);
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
	 * @return the showStartTime
	 */
	public String getShowStartTime() {
		return showStartTime;
	}

	/**
	 * @param showStartTime the showStartTime to set
	 */
	public void setShowStartTime(String showStartTime) {
		this.showStartTime = showStartTime;
	}

	/**
	 * @return the showEndTime
	 */
	public String getShowEndTime() {
		return showEndTime;
	}

	/**
	 * @param showEndTime the showEndTime to set
	 */
	public void setShowEndTime(String showEndTime) {
		this.showEndTime = showEndTime;
	}

	public CargoLogSheetHdrEBean getCargoLogSheetForShift() {
		return cargoLogSheetForShift;
	}

	public void setCargoLogSheetForShift(CargoLogSheetHdrEBean cargoLogSheetForShift) {
		this.cargoLogSheetForShift = cargoLogSheetForShift;
	}

	public CHLPAgentIndentHeaderEBean getWorkingShift() {
		return workingShift;
	}

	public void setWorkingShift(CHLPAgentIndentHeaderEBean workingShift) {
		this.workingShift = workingShift;
	}

	public CHLPAgentIndentHeaderEBean getShiftAsked() {
		return shiftAsked;
	}

	public void setShiftAsked(CHLPAgentIndentHeaderEBean shiftAsked) {
		this.shiftAsked = shiftAsked;
	}

	
	public IncentiveEBean getIncent() {
		return incent;
	}

	public void setIncent(IncentiveEBean incent) {
		this.incent = incent;
	}
//	public TrafficIncentiveGenerationStEBean getIncentive() {
//		return incentive;
//	}
//	public void setIncentive(TrafficIncentiveGenerationStEBean incentive) {
//		this.incentive = incentive;
//	}

}
