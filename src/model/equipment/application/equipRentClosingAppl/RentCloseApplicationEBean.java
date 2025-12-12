package model.equipment.application.equipRentClosingAppl;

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

import model.agent.master.registration.AgentRegistrationEBean;
import model.equipment.transaction.rentalOrderGeneration.RentOrderDetailEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="EQ_T_RENT_CLOSE_APPL")
public class RentCloseApplicationEBean implements IAuditEBean,Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String rent_close_appl_id;
	
	private String equip_rent_order_no,rent_order_srl_no,applicant_name,stevedor_agent;
	
	private String zone_id,status,approved_reject_by,rejection_reason,pay_Flag,closed_by,bank_flag;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date close_appl_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date effective_closing_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date approved_reject_on;
	
	@Temporal(TemporalType.DATE)
	private Date rent_close_date;
	
    String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String statusDesc;
	
	@Transient
	private String payFlagDesc;
	
	@Transient
	private String bankFlagDesc;
	
	@Transient
	String close_appl_date_s;
	
	@Transient
	String effective_closing_date_s;
	
	@Transient
	String approved_reject_on_s;
	
	@Transient
	String rent_close_date_s;
	
	@Transient
	String stevedor_agent_name;
	
	@Transient
	String equipTypeDesc;
	
	@Transient
	String equip_no;
	
	//LOV for STEVEDOR AGENT
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "stevedor_agent", referencedColumnName = "party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	//LOV for VCN
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumns({@JoinColumn(name="equip_rent_order_no",referencedColumnName="equip_rent_order_no",insertable=false, updatable=false),
		@JoinColumn(name="rent_order_srl_no", referencedColumnName="rent_order_srl_no", insertable=false, updatable=false)})	
	private RentOrderDetailEBean rentOrderDetailEBean;

	public String getRent_close_appl_id() {
		return rent_close_appl_id;
	}

	public void setRent_close_appl_id(String rent_close_appl_id) {
		this.rent_close_appl_id = rent_close_appl_id;
	}

	public String getEquip_rent_order_no() {
		return equip_rent_order_no;
	}

	public void setEquip_rent_order_no(String equip_rent_order_no) {
		this.equip_rent_order_no = equip_rent_order_no;
	}

	public String getRent_order_srl_no() {
		return rent_order_srl_no;
	}

	public void setRent_order_srl_no(String rent_order_srl_no) {
		this.rent_order_srl_no = rent_order_srl_no;
	}

	public String getApplicant_name() {
		return applicant_name;
	}

	public void setApplicant_name(String applicant_name) {
		this.applicant_name = applicant_name;
	}

	public String getStevedor_agent() {
		return stevedor_agent;
	}

	public void setStevedor_agent(String stevedor_agent) {
		this.stevedor_agent = stevedor_agent;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	public String getPay_Flag() {
		return pay_Flag;
	}

	public void setPay_Flag(String pay_Flag) {
		this.pay_Flag = pay_Flag;
	}

	public String getClosed_by() {
		return closed_by;
	}

	public void setClosed_by(String closed_by) {
		this.closed_by = closed_by;
	}

	public Date getClose_appl_date() {
		return close_appl_date;
	}

	public void setClose_appl_date(Date close_appl_date) {
		this.close_appl_date = close_appl_date;
	}

	public Date getEffective_closing_date() {
		return effective_closing_date;
	}

	public void setEffective_closing_date(Date effective_closing_date) {
		this.effective_closing_date = effective_closing_date;
	}

	public Date getApproved_reject_on() {
		return approved_reject_on;
	}

	public void setApproved_reject_on(Date approved_reject_on) {
		this.approved_reject_on = approved_reject_on;
	}

	public Date getRent_close_date() {
		return rent_close_date;
	}

	public void setRent_close_date(Date rent_close_date) {
		this.rent_close_date = rent_close_date;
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

	public String getStatusDesc() {
		if(this.status != null)
		{
			if(this.status.equals("S"))
				return "SUBMIT";
			else if(this.status.equals("D"))
				return "DRAFT";
			else if(this.status.equals("A"))
				return "APPROVED";
			else if(this.status.equals("R"))
				return "REJECT";
			else if(this.status.equals("T"))
				return "TO BE CANCEL";
			else if(this.status.equals("C"))
				return "CANCELLED";
			else if(this.status.equals("N"))
				return "CANCEL REJECTED";
			else
				return "...";
		}
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}

	public String getPayFlagDesc() {
		if(this.pay_Flag!= null)
		{
			if(this.pay_Flag.equals("R"))
				return "Refund";
			else if(this.pay_Flag.equals("P"))
				return "Payment Pending";
			else if(this.pay_Flag.equals("N"))
				return "Not Applicable";			
			else
				return "...";
		}
		return payFlagDesc;
	}

	public void setPayFlagDesc(String payFlagDesc) {
		this.payFlagDesc = payFlagDesc;
	}

	public String getClose_appl_date_s() {
		return ModelUtil.dateTimeToString(this.close_appl_date);
	}

	public void setClose_appl_date_s(String close_appl_date_s) {
		this.close_appl_date = ModelUtil.stringToDateTime(close_appl_date_s);
	}

	public String getEffective_closing_date_s() {
		return ModelUtil.dateTimeToString(this.effective_closing_date);			
	}

	public void setEffective_closing_date_s(String effective_closing_date_s) {
		this.effective_closing_date = ModelUtil.stringToDateTime(effective_closing_date_s);
	}

	public String getApproved_reject_on_s() {
		return ModelUtil.dateTimeToString(this.approved_reject_on);			
	}

	public void setApproved_reject_on_s(String approved_reject_on_s) {
		this.approved_reject_on = ModelUtil.stringToDateTime(approved_reject_on_s);
	}

	public String getRent_close_date_s() {
		return ModelUtil.dateToString(this.rent_close_date);
	}

	public void setRent_close_date_s(String rent_close_date_s) {
		this.rent_close_date = ModelUtil.stringToDate(rent_close_date_s);		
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

	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}

	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}	
	
	public String getEquipTypeDesc() {
		if(this.rentOrderDetailEBean != null)
		{
			return this.rentOrderDetailEBean.getEquipTypeDesc();
		}
		return equipTypeDesc;
	}

	public void setEquipTypeDesc(String equipTypeDesc) {
		this.equipTypeDesc = equipTypeDesc;
	}

	public String getEquip_no() {
		if(this.rentOrderDetailEBean != null)
		{
			return this.rentOrderDetailEBean.getEquip_no();
		}
		return equip_no;
	}

	public void setEquip_no(String equip_no) {
		this.equip_no = equip_no;
	}

	public RentOrderDetailEBean getRentOrderDetailEBean() {
		return rentOrderDetailEBean;
	}

	public void setRentOrderDetailEBean(RentOrderDetailEBean rentOrderDetailEBean) {
		this.rentOrderDetailEBean = rentOrderDetailEBean;
	}

	public String getBank_flag() {		
		return bank_flag;
	}

	public void setBank_flag(String bank_flag) {
		this.bank_flag = bank_flag;
	}

	public String getBankFlagDesc() {
		if(this.bank_flag != null)
		{
			if(this.bank_flag.equals("Y"))
				return "Yes";
			else if(this.bank_flag.equals("N"))
				return "No";
			else
				return "...";
		}
		return bankFlagDesc;
	}

	public void setBankFlagDesc(String bankFlagDesc) {
		this.bankFlagDesc = bankFlagDesc;
	}
    
	
	
	
}
