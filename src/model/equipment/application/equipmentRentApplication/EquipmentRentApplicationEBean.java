package model.equipment.application.equipmentRentApplication;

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
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@Table(name="EQ_T_RENT_APPL")
public class EquipmentRentApplicationEBean implements IAuditEBean,Serializable{

	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String equip_rent_appl_id;
	
	private String applicant_name,stevedor_agent,zone_id,port_area_flag,equip_type_cd,no_of_equip_req,approved_reject_by,rejection_reason,status,rental_period;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date appl_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date approved_reject_on;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date rent_start_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date rent_end_date;

	String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String statusDesc;
	
	@Transient
	private String portAreaFlagDesc;
	
	@Transient
	private String rentalPeriodDesc;
	
	@Transient
	String equipTypeDesc;
	
	@Transient
	String appl_date_s;
	
	@Transient
	String rent_start_date_s;	
	
	@Transient
	String rent_end_date_s;		

	@Transient
	String stevedor_agent_name;
	
	
	//LOV for Stevedor AGENT
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "stevedor_agent", referencedColumnName = "party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	//LOV for Equipment Type
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean;
	

	public String getStevedor_agent() {
		return stevedor_agent;
	}

	public void setStevedor_agent(String stevedor_agent) {
		this.stevedor_agent = stevedor_agent;
	}


	public String getApproved_reject_by() {
		return approved_reject_by;
	}

	public void setApproved_reject_by(String approved_reject_by) {
		this.approved_reject_by = approved_reject_by;
	}

	public String getRejection_reason() {
		return rejection_reason;
	}

	public void setRejection_reason(String rejection_reason) {
		this.rejection_reason = rejection_reason;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getApproved_reject_on() {
		return approved_reject_on;
	}

	public void setApproved_reject_on(Date approved_reject_on) {
		this.approved_reject_on = approved_reject_on;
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


	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}

	public void setAgentRegistrationEBean(AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}	
	
	public String getStatusDesc() {		
		if(this.status != null)
		{
			if(this.status.equals("S"))
				return "SUBMIT";
			else if(this.status.equals("D"))
				return "DRAFT";
			else if(this.status.equals("A"))
				return "APPROVE";
			else if(this.status.equals("R"))
				return "REJECT";			
			else
				return "...";
		}
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}
		
	public String getStevedor_agent_name() {
		if(this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return stevedor_agent_name;
	}

	public void setStevedor_agent_name(String stevedor_agent_name) {
		this.stevedor_agent_name = stevedor_agent_name;
	}

	public String getEquip_rent_appl_id() {
		return equip_rent_appl_id;
	}

	public void setEquip_rent_appl_id(String equip_rent_appl_id) {
		this.equip_rent_appl_id = equip_rent_appl_id;
	}

	public String getApplicant_name() {
		return applicant_name;
	}

	public void setApplicant_name(String applicant_name) {
		this.applicant_name = applicant_name;
	}

	public String getPort_area_flag() {
		return port_area_flag;
	}

	public void setPort_area_flag(String port_area_flag) {
		this.port_area_flag = port_area_flag;
	}

	public String getEquip_type_cd() {
		return equip_type_cd;
	}

	public void setEquip_type_cd(String equip_type_cd) {
		this.equip_type_cd = equip_type_cd;
	}

	public String getNo_of_equip_req() {
		return no_of_equip_req;
	}

	public void setNo_of_equip_req(String no_of_equip_req) {
		this.no_of_equip_req = no_of_equip_req;
	}

	public Date getAppl_date() {
		return appl_date;
	}

	public void setAppl_date(Date appl_date) {
		this.appl_date = appl_date;
	}

	public Date getRent_start_date() {
		return rent_start_date;
	}

	public void setRent_start_date(Date rent_start_date) {
		this.rent_start_date = rent_start_date;
	}

	public Date getRent_end_date() {
		return rent_end_date;
	}

	public void setRent_end_date(Date rent_end_date) {
		this.rent_end_date = rent_end_date;
	}

	public String getPortAreaFlagDesc() {
		if(this.port_area_flag != null)
		{
			if(this.port_area_flag.equals("I"))
				return "Inside";
			else if(this.port_area_flag.equals("O"))
				return "Outside";			
			else
				return "...";
		}
		return portAreaFlagDesc;
	}

	public void setPortAreaFlagDesc(String portAreaFlagDesc) {
		this.portAreaFlagDesc = portAreaFlagDesc;
	}

	public String getAppl_date_s() {
		return ModelUtil.dateTimeToString(this.appl_date);		
	}

	public void setAppl_date_s(String appl_date_s) {
		this.appl_date = ModelUtil.stringToDateTime(appl_date_s);
	}

	public String getRent_start_date_s() {
		return ModelUtil.dateTimeToString(this.rent_start_date);	
	}

	public void setRent_start_date_s(String rent_start_date_s) {
		this.rent_start_date = ModelUtil.stringToDateTime(rent_start_date_s);	
	}
	
	public String getRent_end_date_s() {
		return ModelUtil.dateTimeToString(this.rent_end_date);	
	}

	public void setRent_end_date_s(String rent_end_date_s) {
		this.rent_end_date = ModelUtil.stringToDateTime(rent_end_date_s);	
	}

	public String getEquipTypeDesc() {
		if(this.equipmentDetailsHeaderEBean != null)
		{
			return this.equipmentDetailsHeaderEBean.getEquip_type_desc();
		}
		return equipTypeDesc;
	}

	public void setEquipTypeDesc(String equipTypeDesc) {
		this.equipTypeDesc = equipTypeDesc;
	}

	public EquipmentDetailsHeaderEBean getEquipmentDetailsHeaderEBean() {
		return equipmentDetailsHeaderEBean;
	}

	public void setEquipmentDetailsHeaderEBean(
			EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean) {
		this.equipmentDetailsHeaderEBean = equipmentDetailsHeaderEBean;
	}

	public String getRental_period() {
		return rental_period;
	}

	public void setRental_period(String rental_period) {
		this.rental_period = rental_period;
	}

	public String getRentalPeriodDesc() {
		if(this.rental_period != null)
		{
			if(this.rental_period.equals("M"))
				return "Monthly";
			else if(this.rental_period.equals("D"))
				return "Daily";			
			else
				return "...";
		}
		return rentalPeriodDesc;
	}

	public void setRentalPeriodDesc(String rentalPeriodDesc) {
		this.rentalPeriodDesc = rentalPeriodDesc;
	}

	
}
