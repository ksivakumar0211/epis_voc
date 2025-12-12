package model.portOperation.transaction.gateOut;


import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;

import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;



import model.portOperation.transaction.gateIn.GateInModeOfOperationViewEBean;
import model.portOperation.transaction.gateIn.GateInPartyViewEBean;
import model.portOperation.transaction.gateIn.GateInVehicleTypeViewEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_GATE_OUT_TR")
public class GateOutEBean implements IAuditEBean, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String gate_out_document_no;
	private String gate_out_document_type;
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_out_time;
	private String gate_id;
	private String gate_supervisor;
	private String gate_sentry;
	private String operation_code;
	private String gate_out_person;
	private String gate_out_contact_no;
	private String purpose_of_visit;
	private String vehicle_no;
	private String vehicle_type;
	private String vehicle_agent;
	private String party_code;
	private String permit_no;
	private String status_flag;
	private String zone_id;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String container_no;
	private String sical_doc_id;


	@Transient
	private String statusFlagDesc,gate_out_time_s,created_on_s,modified_on_s,operationType,vehicleTypeDesc,agentName;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "operation_code", insertable = false, updatable = false)
	private GateInModeOfOperationViewEBean  gateInModeOfOperationViewEBean ;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vehicle_type", insertable = false, updatable = false)
	private GateInVehicleTypeViewEBean  gateInVehicleTypeViewEBean ;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_code", insertable = false, updatable = false)
	private GateInPartyViewEBean  gateInPartyViewEBean ;
	
	public String getOperationType() {
		if(this.gateInModeOfOperationViewEBean != null)
		{
			return this.gateInModeOfOperationViewEBean.getMode_of_operation_id();
		}
		return operationType;
	}
	public void setOperationType(String operationCodeDesc) {
		this.operationType = operationCodeDesc;
	}
	public String getVehicleTypeDesc() {
		if(this.gateInVehicleTypeViewEBean != null)
		{
			return this.gateInVehicleTypeViewEBean.getVeh_type_id();
		}
		return vehicleTypeDesc;
	}
	public void setVehicleTypeDesc(String vehicleTypeDesc) {
		this.vehicleTypeDesc = vehicleTypeDesc;
	}
	
	public String getAgentName() {
		if(this.gateInPartyViewEBean != null)
		{
			return this.gateInPartyViewEBean.getParty_cd();
		}
		return agentName;
	}
	public void setAgentName(String partyCodeDesc) {
		this.agentName = partyCodeDesc;
	}
	
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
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
	
	public String getOperation_code() {
		return operation_code;
	}
	public void setOperation_code(String operation_code) {
		this.operation_code = operation_code;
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
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	

	public String getCreated_on_s() {
		return ModelUtil.dateTimeYYYYToString(this.created_on);
		
	}
	public void setCreated_on_s(String created_on_s) {
		this.created_on=ModelUtil.stringToDateTimeYYYY(created_on_s);
		
	}
	public String getModified_on_s() {
		return ModelUtil.dateTimeYYYYToString(this.modified_on);
		
	}
	public void setModified_on_s(String modified_on_s) {
		this.modified_on=ModelUtil.stringToDateTimeYYYY(modified_on_s);
		
	}
	
	public String getGate_out_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.gate_out_time);
		
	}
	public void setGate_out_time_s(String gate_out_time_s) {
		this.gate_out_time=ModelUtil.stringToDateTimeYYYY(gate_out_time_s);
		
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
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
	public String getGate_out_document_no() {
		return gate_out_document_no;
	}
	public void setGate_out_document_no(String gate_out_document_no) {
		this.gate_out_document_no = gate_out_document_no;
	}
	public String getGate_out_document_type() {
		return gate_out_document_type;
	}
	public void setGate_out_document_type(String gate_out_document_type) {
		this.gate_out_document_type = gate_out_document_type;
	}
	public Date getGate_out_time() {
		return gate_out_time;
	}
	public void setGate_out_time(Date gate_out_time) {
		this.gate_out_time = gate_out_time;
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
	public String getGate_out_person() {
		return gate_out_person;
	}
	public void setGate_out_person(String gate_out_person) {
		this.gate_out_person = gate_out_person;
	}
	public String getGate_out_contact_no() {
		return gate_out_contact_no;
	}
	public void setGate_out_contact_no(String gate_out_contact_no) {
		this.gate_out_contact_no = gate_out_contact_no;
	}
	public String getPurpose_of_visit() {
		return purpose_of_visit;
	}
	public void setPurpose_of_visit(String purpose_of_visit) {
		this.purpose_of_visit = purpose_of_visit;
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
	public GateInModeOfOperationViewEBean getGateInModeOfOperationViewEBean() {
		return gateInModeOfOperationViewEBean;
	}
	public void setGateInModeOfOperationViewEBean(
			GateInModeOfOperationViewEBean gateInModeOfOperationViewEBean) {
		this.gateInModeOfOperationViewEBean = gateInModeOfOperationViewEBean;
	}
	public GateInVehicleTypeViewEBean getGateInVehicleTypeViewEBean() {
		return gateInVehicleTypeViewEBean;
	}
	public void setGateInVehicleTypeViewEBean(
			GateInVehicleTypeViewEBean gateInVehicleTypeViewEBean) {
		this.gateInVehicleTypeViewEBean = gateInVehicleTypeViewEBean;
	}
	public GateInPartyViewEBean getGateInPartyViewEBean() {
		return gateInPartyViewEBean;
	}
	public void setGateInPartyViewEBean(GateInPartyViewEBean gateInPartyViewEBean) {
		this.gateInPartyViewEBean = gateInPartyViewEBean;
	}
	
	
	


}
