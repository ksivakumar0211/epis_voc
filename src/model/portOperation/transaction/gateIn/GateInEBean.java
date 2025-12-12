/*********************************************************************
*
* File Name:				GateInEBean.java
* Date of Creation:		    03-JUL-2012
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

package model.portOperation.transaction.gateIn;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.chlp.master.mdop.CHLPModeOfOperationEBean;
import model.portOperation.master.vehicleTypeMaster.VehicleTypeMasterEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_T_GATE_IN_TR")
public class GateInEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String gate_in_document_no; // PK.
	
	private String gate_in_document_type;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_in_time;
	// NON - DB Field
	@Transient
	String gate_in_time_s;
	
	private String gate_id;
	private String gate_supervisor;
	private String gate_sentry;
	private String operation_code;
	private String gate_in_person;
	private String gate_in_contact_no;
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
	
	// NON - DB Field
	@Transient
	private String operationType,vehicleTypeDesc,agentName;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="operation_code",insertable=false,updatable=false)
	private CHLPModeOfOperationEBean chlpModeOfOperationEBean;
	
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="vehicle_type",insertable=false,updatable=false)
	private VehicleTypeMasterEBean vehicleTypeMasterEBean;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="party_code",insertable=false,updatable=false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	
	public String getGate_in_document_no() {
		return gate_in_document_no;
	}
	public void setGate_in_document_no(String gate_in_document_no) {
		this.gate_in_document_no = gate_in_document_no.trim();
	}
	public String getGate_in_document_type() {
		return gate_in_document_type;
	}
	public void setGate_in_document_type(String gate_in_document_type) {
		this.gate_in_document_type = gate_in_document_type.trim();
	}
	public Date getGate_in_time() {
		return gate_in_time;
	}
	public void setGate_in_time(Date gate_in_time) {
		this.gate_in_time = gate_in_time;
	}
	public String getGate_in_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.gate_in_time);
//		return gate_in_time_s;
	}
	public void setGate_in_time_s(String gate_in_time_s) {
		this.gate_in_time = ModelUtil.stringToDateTime(gate_in_time_s);
		this.gate_in_time_s = gate_in_time_s;
	}
	public String getGate_id() {
		return gate_id;
	}
	public void setGate_id(String gate_id) {
		this.gate_id = gate_id.trim();
	}
	public String getGate_supervisor() {
		return gate_supervisor;
	}
	public void setGate_supervisor(String gate_supervisor) {
		this.gate_supervisor = gate_supervisor.trim();
	}
	public String getGate_sentry() {
		return gate_sentry;
	}
	public void setGate_sentry(String gate_sentry) {
		this.gate_sentry = gate_sentry.trim();
	}
	public String getOperation_code() {
		return operation_code;
	}
	public void setOperation_code(String operation_code) {
		this.operation_code = operation_code.trim();
	}
	public String getGate_in_person() {
		return gate_in_person;
	}
	public void setGate_in_person(String gate_in_person) {
		this.gate_in_person = gate_in_person.trim();
	}
	public String getGate_in_contact_no() {
		return gate_in_contact_no;
	}
	public void setGate_in_contact_no(String gate_in_contact_no) {
		this.gate_in_contact_no = gate_in_contact_no.trim();
	}
	public String getPurpose_of_visit() {
		return purpose_of_visit;
	}
	public void setPurpose_of_visit(String purpose_of_visit) {
		this.purpose_of_visit = purpose_of_visit.trim();
	}
	public String getVehicle_no() {
		return vehicle_no;
	}
	public void setVehicle_no(String vehicle_no) {
		this.vehicle_no = vehicle_no.trim();
	}
	public String getVehicle_type() {
		return vehicle_type;
	}
	public void setVehicle_type(String vehicle_type) {
		this.vehicle_type = vehicle_type.trim();
	}
	public String getVehicle_agent() {
		return vehicle_agent;
	}
	public void setVehicle_agent(String vehicle_agent) {
		this.vehicle_agent = vehicle_agent.trim();
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code.trim();
	}
	public String getPermit_no() {
		return permit_no;
	}
	public void setPermit_no(String permit_no) {
		this.permit_no = permit_no.trim();
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag.trim();
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id.trim();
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
	public String getContainer_no() {
		return container_no;
	}
	public void setContainer_no(String container_no) {
		this.container_no = container_no.trim();
	}
	public String getSical_doc_id() {
		return sical_doc_id;
	}
	public void setSical_doc_id(String sical_doc_id) {
		this.sical_doc_id = sical_doc_id.trim();
	}
	public String getOperationType() {
		if(this.chlpModeOfOperationEBean != null)
		{
			return this.chlpModeOfOperationEBean.getMode_of_operation();
		}
		return operationType;
	}
	public void setOperationType(String operationType) {
		this.operationType = operationType;
	}
	public String getVehicleTypeDesc() {
		if(this.vehicleTypeMasterEBean != null)
		{
			return this.vehicleTypeMasterEBean.getVeh_type();
		}
		return vehicleTypeDesc;
	}
	public void setVehicleTypeDesc(String vehicleTypeDesc) {
		this.vehicleTypeDesc = vehicleTypeDesc;
	}
	public String getAgentName() {
		if(this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public CHLPModeOfOperationEBean getChlpModeOfOperationEBean() {
		return chlpModeOfOperationEBean;
	}
	public void setChlpModeOfOperationEBean(
			CHLPModeOfOperationEBean chlpModeOfOperationEBean) {
		this.chlpModeOfOperationEBean = chlpModeOfOperationEBean;
	}
	public VehicleTypeMasterEBean getVehicleTypeMasterEBean() {
		return vehicleTypeMasterEBean;
	}
	public void setVehicleTypeMasterEBean(
			VehicleTypeMasterEBean vehicleTypeMasterEBean) {
		this.vehicleTypeMasterEBean = vehicleTypeMasterEBean;
	}
	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}
	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}
}
