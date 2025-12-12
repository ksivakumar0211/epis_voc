package model.portOperation.transaction.weighmentAssessment;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;


import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.PortAssessmentPaymentModeViewEBean;

@Entity
@IdClass(WeighmentAssessmenPK.class)
@Table(name="PO_TH_WEIGHMENT_ASSESS")
public class WeighmentAssessmentEBean implements IAuditEBean,Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	 @Id private String ref_assessment_no;
	 @Temporal(TemporalType.DATE)
	 private Date ref_assessment_date; 
	 @Id private String ref_cfs_no; 
	 private String ref_cfs_amend_no; 
	 private String vcn; 
	 private String vessel_no; 
	 private String vessel_name; 
	 private String appl_name; 
	 private String appl_no; 
	 private String appl_type; 
	 private String bill_no; 
	 private String assess_qty_in_ton; 
	 private String rate_of_weighment; 
	 private String ref_assess_amt; 
	 private String ref_assess_st; 
	 private String ref_assess_edu_cess; 
	 private String ref_assess_h_edu_cess; 
	 private String ref_assess_tds; 
	 private String ref_assess_tot_amt; 
	 private String ref_assess_dd_cash_chq_flg; 
	 private String ref_assess_inst_no;
	 @Temporal(TemporalType.DATE)
	 private Date ref_assess_inst_date; 
	 private String payment_mode; 
	 
	 @Transient	 private String payment_mode_desc_s; // New field added by prosenjit on 28.01.2013 
	 
	 private String agent_customer_id; 
	 private String bill_to_party_id; 
	 private String service_code; 
	 private String sub_service_code; 
	 private String gl_code; 
	 private String type_of_transaction; 
	 private String zone_id; 
	 private String created_by; 
	 @Temporal(TemporalType.TIMESTAMP)
	 private Date created_on; 
	 private String modified_by; 
	 @Temporal(TemporalType.TIMESTAMP)
	 private Date modified_on; 
	 private String status_flag; 
	 private String endorsed_flag;
	 
	 //Added by Rittwika for Generation of Report on 4-12-2012
	 @Transient String dummy;
	 
	 @Transient
	 private String payment_mode_desc,appl_name_desc,appl_type_desc,agent_customer_name,bill_to_party_name,service_code_name,ref_assessment_date_s,ref_assess_inst_date_s;
	 
	    @NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "agent_customer_id", insertable = false, updatable = false)
		private AgentRegistrationEBean agentCustomer;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "bill_to_party_id", insertable = false, updatable = false)
		private AgentRegistrationEBean billToParty;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "payment_mode", insertable = false, updatable = false)
		private PortAssessmentPaymentModeViewEBean payment;
	 
	public String getPayment_mode_desc() {
		if(this.payment != null)
			return this.payment.getDescript();
		return payment_mode_desc;
		
	}
	public void setPayment_mode_desc(String payment_mode_desc) {
		this.payment_mode_desc = payment_mode_desc;
	}
	public String getRef_assessment_no() {
		return ref_assessment_no;
	}
	public void setRef_assessment_no(String ref_assessment_no) {
		this.ref_assessment_no = ref_assessment_no;
	}
	public Date getRef_assessment_date() {
		return ref_assessment_date;
	}
	public void setRef_assessment_date(Date ref_assessment_date) {
		this.ref_assessment_date = ref_assessment_date;
	}
	public String getRef_cfs_no() {
		return ref_cfs_no;
	}
	public void setRef_cfs_no(String ref_cfs_no) {
		this.ref_cfs_no = ref_cfs_no;
	}
	public String getRef_cfs_amend_no() {
		return ref_cfs_amend_no;
	}
	public void setRef_cfs_amend_no(String ref_cfs_amend_no) {
		this.ref_cfs_amend_no = ref_cfs_amend_no;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getAppl_name() {
		return appl_name;
	}
	public void setAppl_name(String appl_name) {
		this.appl_name = appl_name;
	}
	public String getAppl_no() {
		return appl_no;
	}
	public void setAppl_no(String appl_no) {
		this.appl_no = appl_no;
	}
	public String getAppl_type() {
		return appl_type;
	}
	public void setAppl_type(String appl_type) {
		this.appl_type = appl_type;
	}
	public String getBill_no() {
		return bill_no;
	}
	public void setBill_no(String bill_no) {
		this.bill_no = bill_no;
	}
	public String getAssess_qty_in_ton() {
		return assess_qty_in_ton;
	}
	public void setAssess_qty_in_ton(String assess_qty_in_ton) {
		this.assess_qty_in_ton = assess_qty_in_ton;
	}
	public String getRate_of_weighment() {
		return rate_of_weighment;
	}
	public void setRate_of_weighment(String rate_of_weighment) {
		this.rate_of_weighment = rate_of_weighment;
	}
	public String getRef_assess_amt() {
		return ref_assess_amt;
	}
	public void setRef_assess_amt(String ref_assess_amt) {
		this.ref_assess_amt = ref_assess_amt;
	}
	public String getRef_assess_st() {
		return ref_assess_st;
	}
	public void setRef_assess_st(String ref_assess_st) {
		this.ref_assess_st = ref_assess_st;
	}
	public String getRef_assess_edu_cess() {
		return ref_assess_edu_cess;
	}
	public void setRef_assess_edu_cess(String ref_assess_edu_cess) {
		this.ref_assess_edu_cess = ref_assess_edu_cess;
	}
	public String getRef_assess_h_edu_cess() {
		return ref_assess_h_edu_cess;
	}
	public void setRef_assess_h_edu_cess(String ref_assess_h_edu_cess) {
		this.ref_assess_h_edu_cess = ref_assess_h_edu_cess;
	}
	public String getRef_assess_tds() {
		return ref_assess_tds;
	}
	public void setRef_assess_tds(String ref_assess_tds) {
		this.ref_assess_tds = ref_assess_tds;
	}
	public String getRef_assess_tot_amt() {
		return ref_assess_tot_amt;
	}
	public void setRef_assess_tot_amt(String ref_assess_tot_amt) {
		this.ref_assess_tot_amt = ref_assess_tot_amt;
	}
	public String getRef_assess_dd_cash_chq_flg() {
		return ref_assess_dd_cash_chq_flg;
	}
	public void setRef_assess_dd_cash_chq_flg(String ref_assess_dd_cash_chq_flg) {
		this.ref_assess_dd_cash_chq_flg = ref_assess_dd_cash_chq_flg;
	}
	public String getRef_assess_inst_no() {
		return ref_assess_inst_no;
	}
	public void setRef_assess_inst_no(String ref_assess_inst_no) {
		this.ref_assess_inst_no = ref_assess_inst_no;
	}
	public Date getRef_assess_inst_date() {
		return ref_assess_inst_date;
	}
	public void setRef_assess_inst_date(Date ref_assess_inst_date) {
		this.ref_assess_inst_date = ref_assess_inst_date;
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public String getAgent_customer_id() {
		return agent_customer_id;
	}
	public void setAgent_customer_id(String agent_customer_id) {
		this.agent_customer_id = agent_customer_id;
	}
	public String getBill_to_party_id() {
		return bill_to_party_id;
	}
	public void setBill_to_party_id(String bill_to_party_id) {
		this.bill_to_party_id = bill_to_party_id;
	}
	public String getService_code() {
		return service_code;
	}
	public void setService_code(String service_code) {
		this.service_code = service_code;
	}
	public String getSub_service_code() {
		return sub_service_code;
	}
	public void setSub_service_code(String sub_service_code) {
		this.sub_service_code = sub_service_code;
	}
	public String getGl_code() {
		return gl_code;
	}
	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}
	public String getType_of_transaction() {
		return type_of_transaction;
	}
	public void setType_of_transaction(String type_of_transaction) {
		this.type_of_transaction = type_of_transaction;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getEndorsed_flag() {
		return endorsed_flag;
	}
	public void setEndorsed_flag(String endorsed_flag) {
		this.endorsed_flag = endorsed_flag;
	}
	public String getAppl_name_desc() {
		return appl_name_desc;
	}
	public void setAppl_name_desc(String appl_name_desc) {
		this.appl_name_desc = appl_name_desc;
	}
	public String getAppl_type_desc() {
		if(this.appl_type != null)
		{
			if(this.appl_type.equals("I"))
				return "Import";
			if(this.appl_type.equals("E"))
				return "Export";
			if(this.appl_type.equals("T"))
				return "Transhipment";
		}
		return appl_type_desc;
	}
	public void setAppl_type_desc(String appl_type_desc) {
		this.appl_type_desc = appl_type_desc;
	}
	public String getAgent_customer_name() {
		if(this.agentCustomer != null)
			return this.agentCustomer.getAgent_nm();
		return agent_customer_name;
	}
	public void setAgent_customer_name(String agent_customer_name) {
		this.agent_customer_name = agent_customer_name;
	}
	public String getBill_to_party_name() {
		if(this.billToParty != null)
			return this.billToParty.getAgent_nm();
		return bill_to_party_name;
		
	}
	public void setBill_to_party_name(String bill_to_party_name) {
		this.bill_to_party_name = bill_to_party_name;
	}
	public String getService_code_name() {
		 return service_code_name;
	    }
	public void setService_code_name(String service_code_name) {
		this.service_code_name = service_code_name;
	}
	public String getRef_assessment_date_s() {
	   ref_assessment_date_s=ModelUtil.dateYYYYToString(this.ref_assessment_date);
	   return ref_assessment_date_s;
	}
	public void setRef_assessment_date_s(String ref_assessment_date_s) {
		this.ref_assessment_date_s = ref_assessment_date_s;
		this.ref_assessment_date=ModelUtil.stringToDateYYYY(ref_assessment_date_s);
	}
	public String getRef_assess_inst_date_s() {
		ref_assess_inst_date_s=ModelUtil.dateYYYYToString(this.ref_assess_inst_date);
		return ref_assess_inst_date_s;
	}
	public void setRef_assess_inst_date_s(String ref_assess_inst_date_s) {
		this.ref_assess_inst_date_s = ref_assess_inst_date_s;
		this.ref_assess_inst_date=ModelUtil.stringToDateYYYY(ref_assess_inst_date_s);
	}
	public AgentRegistrationEBean getAgentCustomer() {
		return agentCustomer;
	}
	public void setAgentCustomer(AgentRegistrationEBean agentCustomer) {
		this.agentCustomer = agentCustomer;
	}
	public AgentRegistrationEBean getBillToParty() {
		return billToParty;
	}
	public void setBillToParty(AgentRegistrationEBean billToParty) {
		this.billToParty = billToParty;
	}
	public PortAssessmentPaymentModeViewEBean getPayment() {
		return payment;
	}
	public void setPayment(PortAssessmentPaymentModeViewEBean payment) {
		this.payment = payment;
	}
	public String getDummy() {
		return "yes";
	}
	public void setDummy(String dummy) {
		this.dummy = "yes";
	}
	
	/* ***************************************************
	 * Drop Down List Added by Prosenjit on 26.01.2013.
	 * ***************************************************/
	@Transient
	private String statusDesc;
	
	public String getStatusDesc() {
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
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}
	public String getPayment_mode_desc_s() {
		return payment_mode_desc_s;
	}
	public void setPayment_mode_desc_s(String payment_mode_desc_s) {
		this.payment_mode_desc_s = payment_mode_desc_s;
	}
	
}
