/*********************************************************************
*
* File Name:				CHLPModeOfOperationEBean.java
* Date of Creation:		    19-JUN-2012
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
package model.chlp.master.mdop;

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

import model.chlp.application.agentIndent.CHLPAgentInfoDetailEBean;
import model.chlp.transaction.berthWiseGangAllotment.BerthWiseGangAllotmentHeaderEBean;
import model.chlp.transaction.berthWiseGangAllotment.BerthWiseGangAllotmetRoleEBean;
import model.portOperation.master.permitLicenseTollRate.PermitLicenseTollRateEBean;
import model.portOperation.transaction.gateIn.GateInEBean;
import model.portOperation.transaction.trafficIncentiveGeneration.TrafficIncentiveGenerationStEBean;
import model.util.IAuditEBean;
import model.vessel.transaction.noticeToVacateBerth.NoticeToVacateBerthEBean;

@Entity
@Table(name="chlp_m_mode_of_operation") 
public class CHLPModeOfOperationEBean implements IAuditEBean,Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2272837125632936223L;
	
	@Id private String mode_of_operation_id; //PK
	private String mode_of_operation;
	private String act_deact_flag;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	@Transient
	private String actDeactFlagDesc;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "designation_id")
	@Transient private BerthWiseGangAllotmentHeaderEBean gangAllot;
	
	/* Achintya Start - Mapped with GateInEBean */
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "mode_of_operation_id")
	@Transient private GateInEBean gateInEBean;
		
	/* Achintya End */
	
	// Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "mode_of_operation_id")
	@Transient private CHLPAgentInfoDetailEBean indentDetail;
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "mode_of_operation_id")
//	@Transient private TrafficIncentiveGenerationStEBean incentive;
	
	// Ayan End
	
	// Prosenjit Start //
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "mode_of_operation_id")
	@Transient private PermitLicenseTollRateEBean permitTollEBean;
	
	//This Transient field is added for LOV in Port-operation master page.
	@Transient
	private String actDactDesc;
	
	public String getActDactDesc() {
		if(this.act_deact_flag != null)
		{
			if(this.act_deact_flag.equals("Y"))
				return "Yes";
			 else 
				 if(this.act_deact_flag.equals("N"))
						return "No";
				else
					return "...";
		}
		return actDactDesc;
	}

	public void setActDactDesc(String actDactDesc) {
		this.actDactDesc = actDactDesc;
	}
	// Prosenjit End //
	
	/**
	 * @return the mode_of_operation_id
	 */
	public String getMode_of_operation_id() {
		return mode_of_operation_id;
	}

	/**
	 * @param mode_of_operation_id the mode_of_operation_id to set
	 */
	public void setMode_of_operation_id(String mode_of_operation_id) {
		this.mode_of_operation_id = mode_of_operation_id;
	}

	/**
	 * @return the mode_of_operation
	 */
	public String getMode_of_operation() {
		return mode_of_operation;
	}

	/**
	 * @param mode_of_operation the mode_of_operation to set
	 */
	public void setMode_of_operation(String mode_of_operation) {
		this.mode_of_operation = mode_of_operation;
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
    	
	/* Only Used for CHD - Call Point Operation */
	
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
	
    /* Only Used for CHD - Call Point Operation */
	
	@Override
	public String getCreated_by() {
		// TODO Auto-generated method stub
		return created_by;
	}

	@Override
	public void setCreated_by(String created_by) {
		// TODO Auto-generated method stub
		this.created_by = created_by;
	}

	@Override
	public String getModified_by() {
		// TODO Auto-generated method stub
		return modified_by;
	}

	@Override
	public void setModified_by(String modified_by) {
		// TODO Auto-generated method stub
		this.modified_by = modified_by;
	}

	@Override
	public Date getCreated_on() {
		// TODO Auto-generated method stub
		return created_on;
	}

	@Override
	public void setCreated_on(Date created_on) {
		// TODO Auto-generated method stub
		this.created_on = created_on;
	}

	@Override
	public Date getModified_on() {
		// TODO Auto-generated method stub
		return modified_on;
	}

	@Override
	public void setModified_on(Date modified_on) {
		// TODO Auto-generated method stub
		this.modified_on = modified_on;
	}

	public BerthWiseGangAllotmentHeaderEBean getGangAllot() {
		return gangAllot;
	}

	public void setGangAllot(BerthWiseGangAllotmentHeaderEBean gangAllot) {
		this.gangAllot = gangAllot;
	}

	public GateInEBean getGateInEBean() {
		return gateInEBean;
	}

	public void setGateInEBean(GateInEBean gateInEBean) {
		this.gateInEBean = gateInEBean;
	}

	public CHLPAgentInfoDetailEBean getIndentDetail() {
		return indentDetail;
	}

	public void setIndentDetail(CHLPAgentInfoDetailEBean indentDetail) {
		this.indentDetail = indentDetail;
	}

	public PermitLicenseTollRateEBean getPermitTollEBean() {
		return permitTollEBean;
	}

	public void setPermitTollEBean(PermitLicenseTollRateEBean permitTollEBean) {
		this.permitTollEBean = permitTollEBean;
	}

//	public TrafficIncentiveGenerationStEBean getIncentive() {
//		return incentive;
//	}
//
//	public void setIncentive(TrafficIncentiveGenerationStEBean incentive) {
//		this.incentive = incentive;
//	}

}
