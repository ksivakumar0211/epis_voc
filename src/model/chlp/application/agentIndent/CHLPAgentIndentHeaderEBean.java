/*********************************************************************
*
* File Name:				CHLPAgentIndentHeaderEBean.java
* Date of Creation:		    21-JUN-2012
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
package model.chlp.application.agentIndent;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.chlp.master.datum.CHLPCommodityDatumEBean;
import model.chlp.master.shift.CHLPShiftEBean;
import model.chlp.transaction.advanceLevyCharge.AdvanceLevyChargeVCNForIndentViewEBean;
import model.chlp.transaction.berthWiseGangAllotment.BerthWiseGangAllotmentHeaderEBean;
import model.equipment.application.equipmentRequisition.EquipmentVcnIndentVWEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.CHLPModeOfOperationZoneBViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="CHLP_TH_AGENT_INDENT_INFO")
public class CHLPAgentIndentHeaderEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -9144928382246999853L;
	@Id private String indent_code;
	
	private String sa_agent;
	@Transient private String sa_agent_name;
	
	private String vcn;
	@Transient private String vessel_name;		
	
	private String vessel_res_no;
	
	private String manning_scale_id;
	@Transient private String actDeactFlagDesc;
//	@Transient private String manning_cargo_type;
	@Transient private String cargo_cd_desc;
//	@Transient private String type;
	
	private String shift_asked;
	@Transient private String shift_asked_name;
	
	private String working_shift;
	@Transient private String working_shift_name;
	
	private String reason_for_shift_change;
	private String no_of_shift_worked;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_date_of_work;
	@Transient String expected_date_of_work_s;	
	@Transient String expected_date_of_work_ss;	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date actual_date_of_work;
	@Transient String actual_date_of_work_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date indent_received_date_time;
	@Transient String indent_received_date_time_s;
	
	private String working_zone;
	@Transient String working_zone_name;
	
	private String position_cd;
	@Transient private String position_name;
	
	private String no_of_gang_demanded;
	private String no_of_gang_worked;
	private String reason_change_in_gang_number;
	private String indent_forwarding_person_name;
	private String indent_receiving_employee_code;
	
	private String is_reliever;
	@Transient private String isRelieverDesc;
	
	private String hook_point;
	@Transient private String hookPointDesc;
	@Transient private String hook;
	
	private String zone_id;
	
	private String act_deact_flag;
	@Transient private String cargo_cd;
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String type_of_indent;
	@Transient private String typeOfIndentDesc;
	
	private String stevedor_agent;
	@Transient private String stevedor_agent_name;
	
	private String commodity_id;
	@Transient private String commodity_name;
	
	
	@Transient private String zone;
	
	private String  qty;
	private String  type_of_operation;
	
	private String  mode_of_operation_id;
	@Transient private String mode_of_operation_name;
	
	@Transient private String no_of_casual_labour;// Added for Casual Labour Page
	@Transient private String levy_code;
	
	private String levy_cd;
	private String barge_vessel_flg;
	
	// Again cargo_cd for New Lookup
	@Transient private String cargoCd;
	@Transient private String cargoDesc;
	
	//LOV for VCN
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="vcn",referencedColumnName="calinv_vcn",insertable=false, updatable=false)
	private EquipmentVcnIndentVWEBean equipmentVcnIndentVWEBean;
	
	//LOV for STEVEDOR AGENT
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "stevedor_agent", referencedColumnName = "party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="levy_cd",referencedColumnName="tran_no",insertable=false, updatable=false)
	private AdvanceLevyChargeVCNForIndentViewEBean vcnForIndent;

//	//LOV for MANNING_SCALE_ID
//	@NotFound(action=NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "manning_scale_id", referencedColumnName = "manning_scale_id", insertable = false, updatable = false)
//	private CHLPCargoManningScaleHeaderEBean manningEBean;

	//LOV for VCN wise Cargo & MANNING_SCALE_ID
//	@NotFound(action=NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "vcn", referencedColumnName = "vcn", insertable = false, updatable = false)
//	private CHLPVCNWiseCargoViewEBean vcnwiseCargoEBean;
	

//	@ManyToOne
//	@JoinColumn(name = "working_zone", referencedColumnName = "zone_id", insertable = false, updatable = false)
//    private ZoneEBean zoneEBean;	

	// Ayan Start
	
	// Detail Mapping
	@OneToMany(mappedBy="indentHeader",cascade=CascadeType.ALL)
	@OrderBy("gang_number ASC")
    private List<CHLPAgentInfoDetailEBean> indentDetail;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "indent_code")
	@Transient private BerthWiseGangAllotmentHeaderEBean gangHeader;


	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "working_shift", insertable = false, updatable = false)
	private CHLPShiftEBean workingShift;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "shift_asked", insertable = false, updatable = false)
	private CHLPShiftEBean shiftAsked;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "working_zone", insertable = false, updatable = false)
	private ZoneEBean workingZone;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="commodity_id",referencedColumnName="commodity_id",insertable=false, updatable=false)
	private CHLPCommodityDatumEBean commodityBean;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="mode_of_operation_id",referencedColumnName="mode_of_operation_id",insertable=false, updatable=false)
	private CHLPModeOfOperationZoneBViewEBean modeOfOperation;
	
	// Ayan End
	
	
	
	
	/**
	 * @return the indent_code
	 */
	public String getIndent_code() {
		return indent_code;
	}

	/**
	 * @param indent_code the indent_code to set
	 */
	public void setIndent_code(String indent_code) {
		this.indent_code = indent_code;
	}

	/**
	 * @return the sa_agent
	 */
	public String getSa_agent() {
		return sa_agent;
	}

	/**
	 * @param sa_agent the sa_agent to set
	 */
	public void setSa_agent(String sa_agent) {
		this.sa_agent = sa_agent;
	}

	/**
	 * @return the vcn
	 */
	public String getVcn() {
		return vcn;
	}

	/**
	 * @param vcn the vcn to set
	 */
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	/**
	 * @return the vessel_res_no
	 */
	public String getVessel_res_no() {
		return vessel_res_no;
	}

	/**
	 * @param vessel_res_no the vessel_res_no to set
	 */
	public void setVessel_res_no(String vessel_res_no) {
		this.vessel_res_no = vessel_res_no;
	}

	/**
	 * @return the manning_scale_id
	 */
	public String getManning_scale_id() {
		return manning_scale_id;
	}

	/**
	 * @param manning_scale_id the manning_scale_id to set
	 */
	public void setManning_scale_id(String manning_scale_id) {
		this.manning_scale_id = manning_scale_id;
	}

	/**
	 * @return the cargo_cd
	 */
	public String getCargo_cd() {
		return cargo_cd;
	}

	/**
	 * @param cargo_cd the cargo_cd to set
	 */
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	/**
	 * @return the shift_asked
	 */
	public String getShift_asked() {
		return shift_asked;
	}

	/**
	 * @param shift_asked the shift_asked to set
	 */
	public void setShift_asked(String shift_asked) {
		this.shift_asked = shift_asked;
	}

	/**
	 * @return the working_shift
	 */
	public String getWorking_shift() {
		return working_shift;
	}

	/**
	 * @param working_shift the working_shift to set
	 */
	public void setWorking_shift(String working_shift) {
		this.working_shift = working_shift;
	}

	/**
	 * @return the reason_for_shift_change
	 */
	public String getReason_for_shift_change() {
		return reason_for_shift_change;
	}

	/**
	 * @param reason_for_shift_change the reason_for_shift_change to set
	 */
	public void setReason_for_shift_change(String reason_for_shift_change) {
		this.reason_for_shift_change = reason_for_shift_change;
	}

	/**
	 * @return the no_of_shift_worked
	 */
	public String getNo_of_shift_worked() {
		return no_of_shift_worked;
	}

	/**
	 * @param no_of_shift_worked the no_of_shift_worked to set
	 */
	public void setNo_of_shift_worked(String no_of_shift_worked) {
		this.no_of_shift_worked = no_of_shift_worked;
	}

	/**
	 * @return the expected_date_of_work
	 */
	public Date getExpected_date_of_work() {
		return expected_date_of_work;
	}

	/**
	 * @param expected_date_of_work the expected_date_of_work to set
	 */
	public void setExpected_date_of_work(Date expected_date_of_work) {
		this.expected_date_of_work = expected_date_of_work;
	}

	public String getExpected_date_of_work_s() {
		return ModelUtil.dateYYYYToString(this.expected_date_of_work);
	}

	public void setExpected_date_of_work_s(String expected_date_of_work_s) {
		this.expected_date_of_work = ModelUtil.stringToDateYYYY(expected_date_of_work_s);
//		this.expected_date_of_work_s = expected_date_of_work_s;
	}

	/**
	 * @return the actual_date_of_work
	 */
	public Date getActual_date_of_work() {
		return actual_date_of_work;
	}

	/**
	 * @param actual_date_of_work the actual_date_of_work to set
	 */
	public void setActual_date_of_work(Date actual_date_of_work) {
		this.actual_date_of_work = actual_date_of_work;
	}

	public String getActual_date_of_work_s() {
		return ModelUtil.dateYYYYToString(this.actual_date_of_work);
	}

	public void setActual_date_of_work_s(String actual_date_of_work_s) {
		this.actual_date_of_work = ModelUtil.stringToDateYYYY(actual_date_of_work_s);
		this.actual_date_of_work_s = actual_date_of_work_s;
	}

	/**
	 * @return the indent_received_date_time
	 */
	public Date getIndent_received_date_time() {
		return indent_received_date_time;
	}

	/**
	 * @param indent_received_date_time the indent_received_date_time to set
	 */
	public void setIndent_received_date_time(Date indent_received_date_time) {
		this.indent_received_date_time = indent_received_date_time;
	}

	public String getIndent_received_date_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.indent_received_date_time);
	}

	public void setIndent_received_date_time_s(String indent_received_date_time_s) {
		this.indent_received_date_time = ModelUtil.stringToDateTimeYYYY(indent_received_date_time_s);
		this.indent_received_date_time_s = indent_received_date_time_s;
	}

	/**
	 * @return the working_zone
	 */
	public String getWorking_zone() {
		return working_zone;
	}

	/**
	 * @param working_zone the working_zone to set
	 */
	public void setWorking_zone(String working_zone) {
		this.working_zone = working_zone;
	}
	
	/**
	 * @return the zone
	 */
	public String getZone() {
//		if(this.zoneEBean != null)
//			return this.zoneEBean.getZone();
		return zone;
	}

	/**
	 * @param zone the zone to set
	 */
	public void setZone(String zone) {
		this.zone = zone;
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
		return position_name;
	}

	/**
	 * @param position_name the position_name to set
	 */
	public void setPosition_name(String position_name) {
		this.position_name = position_name;
	}

	/**
	 * @return the no_of_gang_demanded
	 */
	public String getNo_of_gang_demanded() {
		return no_of_gang_demanded;
	}

	/**
	 * @param no_of_gang_demanded the no_of_gang_demanded to set
	 */
	public void setNo_of_gang_demanded(String no_of_gang_demanded) {
		this.no_of_gang_demanded = no_of_gang_demanded;
	}

	/**
	 * @return the no_of_gang_worked
	 */
	public String getNo_of_gang_worked() {
		return no_of_gang_worked;
	}

	/**
	 * @param no_of_gang_worked the no_of_gang_worked to set
	 */
	public void setNo_of_gang_worked(String no_of_gang_worked) {
		this.no_of_gang_worked = no_of_gang_worked;
	}

	/**
	 * @return the reason_change_in_gang_number
	 */
	public String getReason_change_in_gang_number() {
		return reason_change_in_gang_number;
	}

	/**
	 * @param reason_change_in_gang_number the reason_change_in_gang_number to set
	 */
	public void setReason_change_in_gang_number(String reason_change_in_gang_number) {
		this.reason_change_in_gang_number = reason_change_in_gang_number;
	}

	/**
	 * @return the indent_forwarding_person_name
	 */
	public String getIndent_forwarding_person_name() {
		return indent_forwarding_person_name;
	}

	/**
	 * @param indent_forwarding_person_name the indent_forwarding_person_name to set
	 */
	public void setIndent_forwarding_person_name(
			String indent_forwarding_person_name) {
		this.indent_forwarding_person_name = indent_forwarding_person_name;
	}

	/**
	 * @return the indent_receiving_employee_code
	 */
	public String getIndent_receiving_employee_code() {
		return indent_receiving_employee_code;
	}

	/**
	 * @param indent_receiving_employee_code the indent_receiving_employee_code to set
	 */
	public void setIndent_receiving_employee_code(
			String indent_receiving_employee_code) {
		this.indent_receiving_employee_code = indent_receiving_employee_code;
	}

	/**
	 * @return the is_reliever
	 */
	public String getIs_reliever() {
		return is_reliever;
	}

	/**
	 * @param is_reliever the is_reliever to set
	 */
	public void setIs_reliever(String is_reliever) {
		this.is_reliever = is_reliever;
	}

	/**
	 * @return the hook_point
	 */
	public String getHook_point() {
		return hook_point;
	}

	/**
	 * @param hook_point the hook_point to set
	 */
	public void setHook_point(String hook_point) {
		this.hook_point = hook_point;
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
	 * @return the type_of_indent
	 */
	public String getType_of_indent() {
		return type_of_indent;
	}

	/**
	 * @param type_of_indent the type_of_indent to set
	 */
	public void setType_of_indent(String type_of_indent) {
		this.type_of_indent = type_of_indent;
	}

	/**
	 * @return the typeOfIndentDesc
	 */
	public String getTypeOfIndentDesc() {
		if(this.type_of_indent != null)
		{
			if(this.type_of_indent.equals("N"))
				return "Stevedore";
			else 
				if(this.type_of_indent.equals("S"))
					return "Shore";
				else 
					if(this.type_of_indent.equals("L"))
						return "Casual Labour";
				else
					return "...";
		}		
		return typeOfIndentDesc;
	}

	/**
	 * @param typeOfIndentDesc the typeOfIndentDesc to set
	 */
	public void setTypeOfIndentDesc(String typeOfIndentDesc) {
		this.typeOfIndentDesc = typeOfIndentDesc;
	}

	/**
	 * @return the stevedor_agent
	 */
	public String getStevedor_agent() {
		return stevedor_agent;
	}

	/**
	 * @param stevedor_agent the stevedor_agent to set
	 */
	public void setStevedor_agent(String stevedor_agent) {
		this.stevedor_agent = stevedor_agent;
	}

	/**
	 * @return the sa_agent_name
	 */
	public String getSa_agent_name() {
		if(this.vcnForIndent != null)
		{
			return this.vcnForIndent.getShipping_agent_nm();
		}		
		return sa_agent_name;
	}

	/**
	 * @param sa_agent_name the sa_agent_name to set
	 */
	public void setSa_agent_name(String sa_agent_name) {
		this.sa_agent_name = sa_agent_name;
	}
	
	/**
	 * @return the vessel_name
	 */
	public String getVessel_name() {
		if(this.vcnForIndent != null)
		{
			return this.vcnForIndent.getVessel_name();
		}				
		return vessel_name;
	}

	/**
	 * @param vessel_name the vessel_name to set
	 */
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	/**
	 * @return the stevedor_agent_name
	 */
	public String getStevedor_agent_name() {
		if(this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}		
		return stevedor_agent_name;
	}

	/**
	 * @param stevedor_agent_name the stevedor_agent_name to set
	 */
	public void setStevedor_agent_name(String stevedor_agent_name) {
		this.stevedor_agent_name = stevedor_agent_name;
	}

	/**
	 * @return the manning_cargo_type
	 */
//	public String getManning_cargo_type() {
//		if(this.manningEBean != null)
//			return this.manningEBean.getManning_cargo_type();	
//		return manning_cargo_type;
//	}

	/**
	 * @param manning_cargo_type the manning_cargo_type to set
	 */
//	public void setManning_cargo_type(String manning_cargo_type) {
//		this.manning_cargo_type = manning_cargo_type;
//	}
	
	/**
	 * @return the cargo_cd_desc
	 */
	public String getCargo_cd_desc() {		
		if(this.commodityBean != null)
			return this.commodityBean.getCargo_cd_desc();			
		return cargo_cd_desc;
	}

	/**
	 * @param cargo_cd_desc the cargo_cd_desc to set
	 */
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}

	/**
	 * @return the manningEBean
	 */
//	public CHLPCargoManningScaleHeaderEBean getManningEBean() {
//		return manningEBean;
//	}

	/**
	 * @param manningEBean the manningEBean to set
	 */
//	public void setManningEBean(CHLPCargoManningScaleHeaderEBean manningEBean) {
//		this.manningEBean = manningEBean;
//	}

	/**
	 * @return the type
	 */
//	public String getType() {		
//		if(this.vcnwiseCargoEBean != null)	{
//			if(this.vcnwiseCargoEBean.getType().equalsIgnoreCase("I"))			
//				return "Import";
//			else
//				 if(this.vcnwiseCargoEBean.getType().equalsIgnoreCase("E"))
//					 return "Export";
//				 else
//					 return "...";
//		}	
//		return type;
//	}

	/**
	 * @param type the type to set
	 */
//	public void setType(String type) {
//		this.type = type;
//	}

	/**
	 * @return the equipmentVcnIndentVWEBean
	 */
	public EquipmentVcnIndentVWEBean getEquipmentVcnIndentVWEBean() {
		return equipmentVcnIndentVWEBean;
	}

	/**
	 * @param equipmentVcnIndentVWEBean the equipmentVcnIndentVWEBean to set
	 */
	public void setEquipmentVcnIndentVWEBean(
			EquipmentVcnIndentVWEBean equipmentVcnIndentVWEBean) {
		this.equipmentVcnIndentVWEBean = equipmentVcnIndentVWEBean;
	}

	/**
	 * @return the agentRegistrationEBean
	 */
	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}

	/**
	 * @param agentRegistrationEBean the agentRegistrationEBean to set
	 */
	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}

	
	/**
	 * @return the zoneEBean
	 */
//	public ZoneEBean getZoneEBean() {
//		return zoneEBean;
//	}
//
//	/**
//	 * @param zoneEBean the zoneEBean to set
//	 */
//	public void setZoneEBean(ZoneEBean zoneEBean) {
//		this.zoneEBean = zoneEBean;
//	}

	/**
	 * @return the vcnwiseCargoEBean
	 */
//	public CHLPVCNWiseCargoViewEBean getVcnwiseCargoEBean() {
//		return vcnwiseCargoEBean;
//	}
//
//	/**
//	 * @param vcnwiseCargoEBean the vcnwiseCargoEBean to set
//	 */
//	public void setVcnwiseCargoEBean(CHLPVCNWiseCargoViewEBean vcnwiseCargoEBean) {
//		this.vcnwiseCargoEBean = vcnwiseCargoEBean;
//	}

	/**
	 * @return the actDeactFlagDesc
	 */
	public String getActDeactFlagDesc() {
		if(this.act_deact_flag != null)
		{
			if(this.act_deact_flag.equalsIgnoreCase("N"))
				return "Yes";
			else 
				if(this.act_deact_flag.equalsIgnoreCase("Y"))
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
	 * @return the isRelieverDesc
	 */
	public String getIsRelieverDesc() {
		if(this.is_reliever != null)
		{
			if(this.is_reliever.equalsIgnoreCase("Y"))
				return "Yes";
			else 
				if(this.is_reliever.equalsIgnoreCase("N"))
					return "No";
				else
					return "...";
		}		
		return isRelieverDesc;
	}

	/**
	 * @param isRelieverDesc the isRelieverDesc to set
	 */
	public void setIsRelieverDesc(String isRelieverDesc) {
		this.isRelieverDesc = isRelieverDesc;
	}

	/**
	 * @return the hookPointDesc
	 */
	public String getHookPointDesc() {
		if(this.hook_point != null)
		{
			if(this.hook_point.equalsIgnoreCase("H"))
				return "Hook Point";
			else 
				if(this.hook_point.equalsIgnoreCase("C"))
					return "C&F";
				else
					return "...";
		}				
		return hookPointDesc;
	}

	/**
	 * @param hookPointDesc the hookPointDesc to set
	 */
	public void setHookPointDesc(String hookPointDesc) {
		this.hookPointDesc = hookPointDesc;
	}

	/**
	 * @return the qty
	 */
	public String getQty() {
		return qty;
	}

	/**
	 * @param qty the qty to set
	 */
	public void setQty(String qty) {
		this.qty = qty;
	}

	/**
	 * @return the type_of_operation
	 */
	public String getType_of_operation() {
		return type_of_operation;
	}

	/**
	 * @param type_of_operation the type_of_operation to set
	 */
	public void setType_of_operation(String type_of_operation) {
		this.type_of_operation = type_of_operation;
	}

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
	 * @return the mode_of_operation_name
	 */
//	public String getMode_of_operation_name() {
//		return mode_of_operation_name;
//	}
//
//	/**
//	 * @param mode_of_operation_name the mode_of_operation_name to set
//	 */
//	public void setMode_of_operation_name(String mode_of_operation_name) {
//		this.mode_of_operation_name = mode_of_operation_name;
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

	public BerthWiseGangAllotmentHeaderEBean getGangHeader() {
		return gangHeader;
	}

	public void setGangHeader(BerthWiseGangAllotmentHeaderEBean gangHeader) {
		this.gangHeader = gangHeader;
	}

	public List<CHLPAgentInfoDetailEBean> getIndentDetail() {
		return indentDetail;
	}

	public void setIndentDetail(List<CHLPAgentInfoDetailEBean> indentDetail) {
		this.indentDetail = indentDetail;
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void setIndentDetails(CHLPAgentInfoDetailEBean det) {
		indentDetail=new ArrayList();
		this.indentDetail.add(det);
	}

	public String getShift_asked_name() {
		if(this.shiftAsked != null)
			return this.shiftAsked.getShift_name();
		return shift_asked_name;
	}

	public void setShift_asked_name(String shift_asked_name) {
		this.shift_asked_name = shift_asked_name;
	}

	public String getWorking_shift_name() {
		if(this.workingShift != null)
			return this.workingShift.getShift_name();
		return working_shift_name;
	}

	public void setWorking_shift_name(String working_shift_name) {
		this.working_shift_name = working_shift_name;
	}

	public String getWorking_zone_name() {
		if(this.workingZone != null)
			return this.workingZone.getZone();
		return working_zone_name;
	}

	public void setWorking_zone_name(String working_zone_name) {
		this.working_zone_name = working_zone_name;
	}

	public String getCommodity_name() {
		if(this.commodityBean != null)
			return this.commodityBean.getName_of_commodity();
		return commodity_name;
	}

	public void setCommodity_name(String commodity_name) {
		this.commodity_name = commodity_name;
	}

	public String getCommodity_id() {
		return commodity_id;
	}

	public void setCommodity_id(String commodity_id) {
		this.commodity_id = commodity_id;
	}

	public ZoneEBean getWorkingZone() {
		return workingZone;
	}

	public void setWorkingZone(ZoneEBean workingZone) {
		this.workingZone = workingZone;
	}

	public CHLPShiftEBean getWorkingShift() {
		return workingShift;
	}

	public void setWorkingShift(CHLPShiftEBean workingShift) {
		this.workingShift = workingShift;
	}

	public CHLPShiftEBean getShiftAsked() {
		return shiftAsked;
	}

	public void setShiftAsked(CHLPShiftEBean shiftAsked) {
		this.shiftAsked = shiftAsked;
	}

	public CHLPCommodityDatumEBean getCommodityBean() {
		return commodityBean;
	}

	public void setCommodityBean(CHLPCommodityDatumEBean commodityBean) {
		this.commodityBean = commodityBean;
	}

	public String getNo_of_casual_labour() {
		return no_of_casual_labour;
	}

	public void setNo_of_casual_labour(String no_of_casual_labour) {
		this.no_of_casual_labour = no_of_casual_labour;
	}

	public String getMode_of_operation_name() {
		if(this.modeOfOperation != null)
			return this.modeOfOperation.getMode_of_operation();
		return mode_of_operation_name;
	}

	public void setMode_of_operation_name(String mode_of_operation_name) {
		this.mode_of_operation_name = mode_of_operation_name;
	}

	public CHLPModeOfOperationZoneBViewEBean getModeOfOperation() {
		return modeOfOperation;
	}

	public void setModeOfOperation(CHLPModeOfOperationZoneBViewEBean modeOfOperation) {
		this.modeOfOperation = modeOfOperation;
	}

	public String getLevy_code() {
		return levy_code;
	}

	public void setLevy_code(String levy_code) {
		this.levy_code = levy_code;
	}

	public String getCargoCd() {
		return cargoCd;
	}

	public void setCargoCd(String cargoCd) {
		this.cargoCd = cargoCd;
	}

	public String getCargoDesc() {
		return cargoDesc;
	}

	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}

	public String getLevy_cd() {
		return levy_cd;
	}

	public void setLevy_cd(String levy_cd) {
		this.levy_cd = levy_cd;
	}

	public String getExpected_date_of_work_ss() {
		return expected_date_of_work_ss;
	}

	public void setExpected_date_of_work_ss(String expected_date_of_work_ss) {
		this.expected_date_of_work_ss = expected_date_of_work_ss;
	}

	public String getHook() {
		return hook;
	}

	public void setHook(String hook) {
		this.hook = hook;
	}

	public AdvanceLevyChargeVCNForIndentViewEBean getVcnForIndent() {
		return vcnForIndent;
	}

	public void setVcnForIndent(AdvanceLevyChargeVCNForIndentViewEBean vcnForIndent) {
		this.vcnForIndent = vcnForIndent;
	}

	public String getBarge_vessel_flg() {
		return barge_vessel_flg;
	}

	public void setBarge_vessel_flg(String barge_vessel_flg) {
		this.barge_vessel_flg = barge_vessel_flg;
	}

}
