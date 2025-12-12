package model.chlp.transaction.berthWiseGangAllotment;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;
import model.chlp.master.mdop.CHLPModeOfOperationEBean;
import model.chlp.master.shift.CHLPShiftEBean;
import model.equipment.application.equipmentRequisition.EquipmentVcnIndentVWEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.view.CHLPNotAssignedGangViewEBean;

@Entity
@Table(name="CHLP_TH_BRTH_WISE_GNG_ALTMNT")
public class BerthWiseGangAllotmentHeaderEBean implements IAuditEBean, Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String berth_gang_allot_id;
	
	private String indent_code; 
	@Transient private String shipping_agent_name; 
	@Transient private String stevador_agent_name;
	
	private String type_of_indent; 
	@Transient private String type_of_indent_name; 
	private String mode_of_operation; 
	@Transient private String mode_of_operation_name;
	
	private String berth_code; 
	@Transient private String berth_name;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_of_allotment; 
	@Transient private String date_of_allotment_s;
	
	private String shift_id; 
	@Transient private String shift_name; 
	
	private String act_deact_flag; 
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	private String zone_id; 
	private String gang_number;
	private String is_dust_allow;
	private String is_crane_allow;
	private String vcn;
	@Transient private String vessel_name;
	private String hook_point;
	@Transient private String hookPointDesc;
	
	@Temporal(TemporalType.DATE)
	@Transient private Date run_date; 
	@Transient private String run_date_s;
	
// Role Detail
	@OneToMany(mappedBy="header",cascade=CascadeType.ALL)
    private List<BerthWiseGangAllotmetRoleEBean> gangRole;
	
//// Role Detail
//	@OneToMany(mappedBy="header",cascade=CascadeType.ALL)
//    private List<BerthWiseGangRelRoleEBean> relRole;

	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "indent_code", insertable = false, updatable = false)
	private CHLPAgentIndentHeaderEBean indent;

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "shift_id", insertable = false, updatable = false)
	private CHLPShiftEBean shift;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vcn", insertable = false, updatable = false)
	private EquipmentVcnIndentVWEBean vcnView;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "mode_of_operation", insertable = false, updatable = false)
	private CHLPModeOfOperationEBean modeOfOperation;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vcn", referencedColumnName="calinv_vcn", insertable = false, updatable = false)
	private VesselInfoViewEBean vesselView;
	
	
//	@NotFound(action=NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "berth_code", insertable = false, updatable = false)
//	private LocationPositionEBean locationPosition;

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumns
	(
	  {
	 	@JoinColumn(name="indent_code",referencedColumnName="indent_code",insertable=false, updatable=false),
	 	@JoinColumn(name="gang_number",referencedColumnName="gang_number",insertable=false, updatable=false)
	  }
	)
	private CHLPNotAssignedGangViewEBean gangView;
	
	public String getBerth_gang_allot_id() {
		return berth_gang_allot_id;
	}

	public void setBerth_gang_allot_id(String berth_gang_allot_id) {
		this.berth_gang_allot_id = berth_gang_allot_id;
	}

	public String getIndent_code() {
		return indent_code;
	}

	public void setIndent_code(String indent_code) {
		this.indent_code = indent_code;
	}

	public String getType_of_indent() {
		if(this.type_of_indent != null)
		{
		  if(this.type_of_indent.equalsIgnoreCase("N"))
			this.type_of_indent="STEVEDORE";
		  if(this.type_of_indent.equalsIgnoreCase("S"))
			this.type_of_indent="SHORE";
		  if(this.type_of_indent.equalsIgnoreCase("L"))
			this.type_of_indent="CASUAL LABOUR";			
		}else{
			this.type_of_indent = "...";
		}
		return type_of_indent;
	}

	public void setType_of_indent(String type_of_indent) {
		this.type_of_indent = type_of_indent;
	}

	public String getMode_of_operation() {
		return mode_of_operation;
	}

	public void setMode_of_operation(String mode_of_operation) {
		this.mode_of_operation = mode_of_operation;
	}

	public String getBerth_code() {
		return berth_code;
	}

	public void setBerth_code(String berth_code) {
		this.berth_code = berth_code;
	}

	public String getBerth_name() {
		if(this.gangView != null)
			return this.gangView.getPosition_name();
		return berth_name;
	}

	public void setBerth_name(String berth_name) {
		this.berth_name = berth_name;
	}

	public Date getDate_of_allotment() {
		return date_of_allotment;
	}

	public void setDate_of_allotment(Date date_of_allotment) {
		this.date_of_allotment = date_of_allotment;
	}

	public String getDate_of_allotment_s() {
		date_of_allotment_s=ModelUtil.dateTimeYYYYToString(this.date_of_allotment);
		return date_of_allotment_s;
	}

	public void setDate_of_allotment_s(String date_of_allotment_s) {
		this.date_of_allotment_s = date_of_allotment_s;
		this.date_of_allotment=ModelUtil.stringToDateTimeYYYY(date_of_allotment_s);
	}

	public String getShift_id() {
		return shift_id;
	}

	public void setShift_id(String shift_id) {
		this.shift_id = shift_id;
	}

	public String getShift_name() {
		if(this.shift != null)
			return this.shift.getShift_name();
		return shift_name;
	}

	public void setShift_name(String shift_name) {
		this.shift_name = shift_name;
	}

	public String getAct_deact_flag() {
		return act_deact_flag;
	}

	public void setAct_deact_flag(String act_deact_flag) {
		this.act_deact_flag = act_deact_flag;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getGang_number() {
		return gang_number;
	}

	public void setGang_number(String gang_number) {
		this.gang_number = gang_number;
	}

	public CHLPShiftEBean getShift() {
		return shift;
	}

	public void setShift(CHLPShiftEBean shift) {
		this.shift = shift;
	}

	public List<BerthWiseGangAllotmetRoleEBean> getGangRole() {
		return gangRole;
	}

	public void setGangRole(List<BerthWiseGangAllotmetRoleEBean> gangRole) {
		this.gangRole = gangRole;
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setGangRoleDetails(BerthWiseGangAllotmetRoleEBean role) {
		gangRole=new ArrayList();
		this.gangRole.add(role);
	}

//	public List<BerthWiseGangRelRoleEBean> getRelRole() {
//		return relRole;
//	}
//
//	public void setRelRole(List<BerthWiseGangRelRoleEBean> relRole) {
//		this.relRole = relRole;
//	}
//	
//	public void setRelRoleDetails(BerthWiseGangRelRoleEBean rel) {
//		relRole=new ArrayList();
//		this.relRole.add(rel);
//	}

	public String getIs_dust_allow() {
		return is_dust_allow;
	}

	public void setIs_dust_allow(String is_dust_allow) {
		this.is_dust_allow = is_dust_allow;
	}

	public String getIs_crane_allow() {
		return is_crane_allow;
	}

	public void setIs_crane_allow(String is_crane_allow) {
		this.is_crane_allow = is_crane_allow;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public CHLPAgentIndentHeaderEBean getIndent() {
		return indent;
	}

	public void setIndent(CHLPAgentIndentHeaderEBean indent) {
		this.indent = indent;
	}

	public String getShipping_agent_name() {
		if(this.indent != null)
			return this.indent.getSa_agent_name();
		return shipping_agent_name;
	}

	public void setShipping_agent_name(String shipping_agent_name) {
		this.shipping_agent_name = shipping_agent_name;
	}

	public String getStevador_agent_name() {
		if(this.indent != null)
			return this.indent.getStevedor_agent_name();
		return stevador_agent_name;
	}

	public void setStevador_agent_name(String stevador_agent_name) {
		this.stevador_agent_name = stevador_agent_name;
	}

	public EquipmentVcnIndentVWEBean getVcnView() {
		return vcnView;
	}

	public void setVcnView(EquipmentVcnIndentVWEBean vcnView) {
		this.vcnView = vcnView;
	}

	public String getVessel_name() {
		if(this.vesselView != null)
			return this.vesselView.getVessel_name();
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getMode_of_operation_name() {
		if(this.modeOfOperation != null)
			return this.modeOfOperation.getMode_of_operation();
		return mode_of_operation_name;
	}

	public void setMode_of_operation_name(String mode_of_operation_name) {
		this.mode_of_operation_name = mode_of_operation_name;
	}

	public CHLPModeOfOperationEBean getModeOfOperation() {
		return modeOfOperation;
	}

	public void setModeOfOperation(CHLPModeOfOperationEBean modeOfOperation) {
		this.modeOfOperation = modeOfOperation;
	}

	public String getType_of_indent_name() {
		return type_of_indent_name;
	}

	public void setType_of_indent_name(String type_of_indent_name) {
		this.type_of_indent_name = type_of_indent_name;
	}

	public String getHook_point() {
		return hook_point;
	}

	public void setHook_point(String hook_point) {
		this.hook_point = hook_point;
	}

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

	public void setHookPointDesc(String hookPointDesc) {
		this.hookPointDesc = hookPointDesc;
	}

	public CHLPNotAssignedGangViewEBean getGangView() {
		return gangView;
	}

	public void setGangView(CHLPNotAssignedGangViewEBean gangView) {
		this.gangView = gangView;
	}

	public VesselInfoViewEBean getVesselView() {
		return vesselView;
	}

	public void setVesselView(VesselInfoViewEBean vesselView) {
		this.vesselView = vesselView;
	}

	public Date getRun_date() {
		return run_date;
	}

	public void setRun_date(Date run_date) {
		this.run_date = run_date;
	}

	public String getRun_date_s() {
		run_date_s=ModelUtil.dateYYYYToString(this.run_date);
		return run_date_s;
	}

	public void setRun_date_s(String run_date_s) {
		this.run_date=ModelUtil.stringToDateYYYY(run_date_s);
		this.run_date_s = run_date_s;
	}
	
	

}
