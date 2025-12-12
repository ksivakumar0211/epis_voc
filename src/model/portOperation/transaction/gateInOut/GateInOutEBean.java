package model.portOperation.transaction.gateInOut;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.transaction.gateIn.GateInPartyViewEBean;
import model.portOperation.transaction.gateIn.GateInVehicleTypeViewEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_T_GATE_IN_OUT_TR") 
public class GateInOutEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String gate_inout_document_no;
	
	private String gate_inout_document_type;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_inout_time; 
	@Transient String gate_inout_time_s; 
	@Transient String cargo_release_id_desc;
	@Transient String ia_ea_no_desc;
	@Transient String item_no_desc;
	
	@Transient String cargo_admision_doc_no_desc;
	@Transient String ea_no_desc;
	@Transient String doc_item_no_desc;
	
	private String gate_inout_flag;
	@Transient String gateInoutFlagDesc;
	
	private String gate_id;
	private String shift_id;					//new field added on 19.12.2012
	@Transient String gateName;
	//@Transient String gateOperationDate;
	@Transient String ShiftName;
	
	
	private String gate_supervisor;
	private String gate_sentry;
	
	private String gate_in_person;
	private String gate_in_contact_no;
	private String purpose_of_visit;
	private String vehicle_no;
	
	private String vehicle_type;
	@Transient String vehicleTypeDesc; 
	
	private String vehicle_agent;
	private String party_code;
	@Transient String agentName;
	
	private String permit_no;
	@Transient String permitType;
	@Transient String personVehicle;
	
	private String container_no;
	private String sical_doc_id;
	private String status_flag;
	@Transient String statusFlagDesc;
	
	private String zone_id;
	private String chit_id;
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	
	/**************** Date Field - String TypeCast start **************************/
	
	public String getGate_inout_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.gate_inout_time);		
	}
	
	public void setGate_inout_time_s(String gate_inout_time_s) {
		this.gate_inout_time_s = gate_inout_time_s;
		this.gate_inout_time=ModelUtil.stringToDateTimeYYYY(gate_inout_time_s);	
	}
	/**************** Date Field - String TypeCast end **************************/
	
	
	/* *****************************************
	 * Drop Down List Start
	 * *****************************************/	
	public String getGateInoutFlagDesc() {
		if(this.gate_inout_flag != null)
		{
//			if(this.gate_inout_flag.equals("S"))
//				return "--Select--";	
//			else 
				if(this.gate_inout_flag.equals("I"))
					return "In";	
				else 
					if(this.gate_inout_flag.equals("O"))
						return "Out";
					else
						return "...";
		}
		return gateInoutFlagDesc;
	}
	public void setGateInoutFlagDesc(String gateInoutFlagDesc) {
		this.gateInoutFlagDesc = gateInoutFlagDesc;
	}
	
	public String getStatusFlagDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";	
			else 
				if(this.status_flag.equals("S"))
					return "Submit";
				else
					return "...";
		}
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	/* *****************************************
	 * Drop Down List End
	 * *****************************************/
	
	/****** One-to-one mapping for LOV fields **********/
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "ShiftName", insertable = false, updatable = false)
	@JoinColumns({
		@JoinColumn(name="gate_id", referencedColumnName="gate_id", insertable=false, updatable=false),
		@JoinColumn(name="shift_id", referencedColumnName="shift", insertable=false, updatable=false),
		@JoinColumn(name="gate_inout_time", referencedColumnName="gate_operation_date", insertable=false, updatable=false)
			})
	private GateInoutIdViewEBean gateInoutIdViewEBean;
	public GateInoutIdViewEBean getGateInoutIdViewEBean() {
		return gateInoutIdViewEBean;
	}
	public void setGateInoutIdViewEBean(GateInoutIdViewEBean gateInoutIdViewEBean) {
		this.gateInoutIdViewEBean = gateInoutIdViewEBean;
	}
	
	public String getShiftName() {
		if (this.gateInoutIdViewEBean != null)
		{
			return this.gateInoutIdViewEBean.getShift_name();
		}
		return ShiftName;
	}

	public void setShiftName(String shiftName) {
		ShiftName = shiftName;
	}

	public String getGateName() {
		if (this.gateInoutIdViewEBean != null)
		{
			return this.gateInoutIdViewEBean.getGate_name();
		}
		return gateName;
	}
	public void setGateName(String gateName) {
		this.gateName = gateName;
	}
	
	/*public String getGateOperationDate() {
		return gateOperationDate;
	}

	public void setGateOperationDate(String gateOperationDate) {
		this.gateOperationDate = gateOperationDate;
	}*/

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_code", insertable = false, updatable = false)
	private GateInPartyViewEBean gateInoutPartyVwEBean;
	public GateInPartyViewEBean getGateInoutPartyVwEBean() {
		return gateInoutPartyVwEBean;
	}
	public void setGateInoutPartyVwEBean(GateInPartyViewEBean gateInoutPartyVwEBean) {
		this.gateInoutPartyVwEBean = gateInoutPartyVwEBean;
	}
	public String getAgentName() {
		if (this.gateInoutPartyVwEBean != null)
		{
			return this.gateInoutPartyVwEBean.getAgent_nm();
		}
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vehicle_type", insertable = false, updatable = false)
	private GateInVehicleTypeViewEBean gateVehicleEBean;
	
	public GateInVehicleTypeViewEBean getGateVehicleEBean() {
		return gateVehicleEBean;
	}

	public void setGateVehicleEBean(GateInVehicleTypeViewEBean gateVehicleEBean) {
		this.gateVehicleEBean = gateVehicleEBean;
	}

	public String getVehicleTypeDesc() {
		if (this.gateVehicleEBean != null)
		{
			return this.gateVehicleEBean.getVeh_type();
		}
		return vehicleTypeDesc;
	}
	public void setVehicleTypeDesc(String vehicleTypeDesc) {
		this.vehicleTypeDesc = vehicleTypeDesc;
	}
	
	
	///LOV field added on 31.10.2012 by Prosenjit,as instructed by Suman da.
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "permit_no", insertable = false, updatable = false)
	private GateInoutPermitNoVwEBean gatePermitEBean;
	
	public GateInoutPermitNoVwEBean getGatePermitEBean() {
		return gatePermitEBean;
	}
	public void setGatePermitEBean(GateInoutPermitNoVwEBean gatePermitEBean) {
		this.gatePermitEBean = gatePermitEBean;
	}

	public String getPermitType() {
		if (this.gatePermitEBean != null)
		{
			return this.gatePermitEBean.getDocument_type();
		}
		return permitType;
	}
	public void setPermitType(String permitType) {
		this.permitType = permitType;
	}
	
	/* New field added by Soumita for LOV */
	public String getPersonVehicle() {
		if (this.gatePermitEBean != null)
		{
			return this.gatePermitEBean.getPerson_vehicle();
		}
		return personVehicle;
	}

	public void setPersonVehicle(String personVehicle) {
		this.personVehicle = personVehicle;
	}

	/****** End of One-to-one mapping for Shift LOV fields **********/
	
	
	// Get-set methods.
	public String getGate_inout_document_no() {
		return gate_inout_document_no;
	}
	public void setGate_inout_document_no(String gate_inout_document_no) {
		this.gate_inout_document_no = gate_inout_document_no;
	}
	public String getGate_inout_document_type() {
		return gate_inout_document_type;
	}
	public void setGate_inout_document_type(String gate_inout_document_type) {
		this.gate_inout_document_type = gate_inout_document_type;
	}
	public Date getGate_inout_time() {
		return gate_inout_time;
	}
	public void setGate_inout_time(Date gate_inout_time) {
		this.gate_inout_time = gate_inout_time;
	}
	public String getGate_inout_flag() {
		return gate_inout_flag;
	}
	public void setGate_inout_flag(String gate_inout_flag) {
		this.gate_inout_flag = gate_inout_flag;
	}
	public String getGate_id() {
		return gate_id;
	}
	public void setGate_id(String gate_id) {
		this.gate_id = gate_id;
	}
	public String getGate_supervisor() {
		return gate_supervisor;
	}
	public void setGate_supervisor(String gate_supervisor) {
		this.gate_supervisor = gate_supervisor;
	}
	public String getGate_sentry() {
		return gate_sentry;
	}
	public void setGate_sentry(String gate_sentry) {
		this.gate_sentry = gate_sentry;
	}
	public String getGate_in_person() {
		return gate_in_person;
	}
	public void setGate_in_person(String gate_in_person) {
		this.gate_in_person = gate_in_person;
	}
	public String getGate_in_contact_no() {
		return gate_in_contact_no;
	}
	public void setGate_in_contact_no(String gate_in_contact_no) {
		this.gate_in_contact_no = gate_in_contact_no;
	}
	public String getPurpose_of_visit() {
		return purpose_of_visit;
	}
	public void setPurpose_of_visit(String purpose_of_visit) {
		this.purpose_of_visit = purpose_of_visit;
	}
	public String getVehicle_no() {
		return vehicle_no;
	}
	public void setVehicle_no(String vehicle_no) {
		this.vehicle_no = vehicle_no;
	}
	public String getVehicle_type() {
		return vehicle_type;
	}
	public void setVehicle_type(String vehicle_type) {
		this.vehicle_type = vehicle_type;
	}
	public String getVehicle_agent() {
		return vehicle_agent;
	}
	public void setVehicle_agent(String vehicle_agent) {
		this.vehicle_agent = vehicle_agent;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public String getPermit_no() {
		return permit_no;
	}
	public void setPermit_no(String permit_no) {
		this.permit_no = permit_no;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getContainer_no() {
		return container_no;
	}
	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}
	public String getSical_doc_id() {
		return sical_doc_id;
	}
	public void setSical_doc_id(String sical_doc_id) {
		this.sical_doc_id = sical_doc_id;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	
	public String getChit_id() {
		return chit_id;
	}

	public void setChit_id(String chit_id) {
		this.chit_id = chit_id;
	}

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "chit_id", insertable = false, updatable = false)
	private DeliveryOrderVW199EBean deliveryOrderVW199EBean;
	
	
	public DeliveryOrderVW199EBean getDeliveryOrderVW199EBean() {
		return deliveryOrderVW199EBean;
	}

	public void setDeliveryOrderVW199EBean(
			DeliveryOrderVW199EBean deliveryOrderVW199EBean) {
		this.deliveryOrderVW199EBean = deliveryOrderVW199EBean;
	}

	public String getCargo_release_id_desc() {
		if (this.deliveryOrderVW199EBean != null)
		{
			return this.deliveryOrderVW199EBean.getCargo_release_id();
		}
		return cargo_release_id_desc;
	}

	public void setCargo_release_id_desc(String cargo_release_id_desc) {
		this.cargo_release_id_desc = cargo_release_id_desc;
	}

	public String getIa_ea_no_desc() {
		if (this.deliveryOrderVW199EBean != null)
		{
			return this.deliveryOrderVW199EBean.getIa_ea_no();
		}
		return ia_ea_no_desc;
	}

	public void setIa_ea_no_desc(String ia_ea_no_desc) {
		this.ia_ea_no_desc = ia_ea_no_desc;
	}

	public String getItem_no_desc() {
		if (this.deliveryOrderVW199EBean != null)
		{
			return this.deliveryOrderVW199EBean.getItem_no();
		}
		return ia_ea_no_desc;
	}

	public void setItem_no_desc(String ia_ea_no_desc) {
		this.ia_ea_no_desc = ia_ea_no_desc;
	}

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "chit_id", insertable = false, updatable = false)
	private DockChallanVW198EBean dockChallanVW198EBean;


	public String getCargo_admision_doc_no_desc() {
		if (this.dockChallanVW198EBean != null)
		{
			return this.dockChallanVW198EBean.getCargo_admision_doc_no();
		}
		return cargo_admision_doc_no_desc;
	}

	public void setCargo_admision_doc_no_desc(String cargo_admision_doc_no_desc) {
		this.cargo_admision_doc_no_desc = cargo_admision_doc_no_desc;
	}

	public String getEa_no_desc() {
		if (this.dockChallanVW198EBean != null)
		{
			return this.dockChallanVW198EBean.getEa_no();
		}
		return ea_no_desc;
	}

	public void setEa_no_desc(String ea_no_desc) {
		this.ea_no_desc = ea_no_desc;
	}

	public String getDoc_item_no_desc() {
		if (this.dockChallanVW198EBean != null)
		{
			return this.dockChallanVW198EBean.getItem_no();
		}
		return doc_item_no_desc;
	}

	public void setDoc_item_no_desc(String doc_item_no_desc) {
		this.doc_item_no_desc = doc_item_no_desc;
	}

	public DockChallanVW198EBean getDockChallanVW198EBean() {
		return dockChallanVW198EBean;
	}

	public void setDockChallanVW198EBean(DockChallanVW198EBean dockChallanVW198EBean) {
		this.dockChallanVW198EBean = dockChallanVW198EBean;
	}

	public String getShift_id() {
		return shift_id;
	}

	public void setShift_id(String shift_id) {
		this.shift_id = shift_id;
	}
	
	

}
