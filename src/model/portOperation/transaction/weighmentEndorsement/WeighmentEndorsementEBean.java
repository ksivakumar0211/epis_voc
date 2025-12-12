package model.portOperation.transaction.weighmentEndorsement;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.PortAssessmentPaymentModeViewEBean;

@Entity 
@Table(name="PO_TH_WEIGHMENT_ENDORSE" )
public class WeighmentEndorsementEBean implements IAuditEBean, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String ref_endorsement_no;//1
	
	private Date ref_endorsement_date; 
	@Transient private String ref_endorsement_date_s;//2
	
	private String ref_refund_no;//3
	
	private Date ref_refund_date; 
	@Transient private String ref_refund_date_s;//4
	
	private String ref_assessment_no;//5
	
	private Date ref_assessment_date; 
	@Transient private String ref_assessment_date_s;//6
	
	private String ref_cfs_no;//7
	private String ref_cfs_amend_no;//8
	private String vcn; //9
	private String vessel_no;//10
	private String vessel_name;//11
	
	private String appl_name;//12
	@Transient private String appl_name_desc;
	
	private String appl_no;//13
	
	private String appl_type;//14
	@Transient private String appl_type_desc;
	
	private String bill_no;//15
	private String assess_qty_in_ton;//16
	private String rate_assess;//17
	private String ref_assess_amt;//18
	private String ref_assess_st;//19
	private String ref_assess_edu_cess;//20
	private String ref_assess_h_edu_cess;//21
	private String ref_assess_tds;//22
	private String ref_assess_tot_amt;//23
	
	private String ref_assess_dd_cash_chq_flg;//24
	@Transient private String ref_assess_dd_cash_chq_flg_desc;
	
	private String ref_assess_inst_no;//25
	
	private Date ref_assess_inst_date; 
	@Transient private String ref_assess_inst_date_s;//26
	
	private String actual_qty_in_ton;//27
	private String rate_actual;//28
	private String ref_actual_amt;//29
	private String ref_actual_st;//30
	private String ref_actual_edu_cess;//31
	
	private String ref_actual_h_edu_cess;//32
	private String ref_actual_tds;//33
	private String ref_actual_tot_amt;//34
	
	private String ref_actual_dd_cash_chq_flg;//35
	@Transient private String ref_actual_dd_cash_chq_flg_desc;

	private String ref_actual_inst_no;//36
	
	private Date ref_actual_inst_date;//37
	@Transient private String ref_actual_inst_date_s;
	
	private String ref_refund_amt;//38
	private String ref_refund_st;//39
	private String ref_refund_edu_cess;//40
	private String ref_refund_h_edu_cess;//41
	
	private String ref_refund_tds;//42
	private String ref_refund_tot_amt;//43
	
	private String ref_refund_dd_cash_chq_flg;//44
	@Transient private String ref_refund_dd_cash_chq_flg_desc;
	
	private Date ref_refund_inst_date;//45
	@Transient private String ref_refund_inst_date_s;
	
	private String ref_refund_inst_no;//46
	
	private String payment_mode;//47
	@Transient private String payment_mode_desc;
	@Transient private String payment_mode_desc_s; 		// New field added by prosenjit on 28.01.2013 
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "payment_mode", insertable = false, updatable = false)
	private PortAssessmentPaymentModeViewEBean payment;
	private String agent_customer_id;//48
	@Transient private String agent_customer_name;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_customer_id", insertable = false, updatable = false)
	private AgentRegistrationEBean agentCustomer;
	
	private String bill_to_party_id;//49
	@Transient private String bill_to_party_name;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "bill_to_party_id", insertable = false, updatable = false)
	private AgentRegistrationEBean billToParty;
	
	private String service_code;//50
	@Transient private String service_code_name;
	
	private String sub_service_code;//51
	@Transient private String sub_service_code_name;
	private String gl_code;//52
	private String type_of_transaction;//53
	private String zone_id;//54
	
	private String created_by;//55
	private Date created_on;//56
	
	private String modified_by;//57
	private Date modified_on;//58
	
	private String status_flag;//59
	@Transient private String status_flag_desc;
	
	private String endorsed_flag;//60
	@Transient private String endorsed_flag_desc;
	
	//Added by Rittwika for Generation of Report on 4-12-2012
	@Transient String dummy;
	
	//Getter and Setter Methods starts
	
	public String getRef_endorsement_no() {
		return ref_endorsement_no;
	}
	public void setRef_endorsement_no(String ref_endorsement_no) {
		this.ref_endorsement_no = ref_endorsement_no;
	}
	public Date getRef_endorsement_date() {
		return ref_endorsement_date;
	}
	public void setRef_endorsement_date(Date ref_endorsement_date) {
		this.ref_endorsement_date = ref_endorsement_date;
	}
	public String getRef_endorsement_date_s() {
		ref_endorsement_date_s=ModelUtil.dateYYYYToString(this.ref_endorsement_date);
		return ref_endorsement_date_s;
		
	}
	public void setRef_endorsement_date_s(String ref_endorsement_date_s) {
		this.ref_endorsement_date_s = ref_endorsement_date_s;
		this.ref_endorsement_date=ModelUtil.stringToDateYYYY(ref_endorsement_date_s);
		
	}
	public String getRef_refund_no() {
		return ref_refund_no;
	}
	public void setRef_refund_no(String ref_refund_no) {
		this.ref_refund_no = ref_refund_no;
	}
	public Date getRef_refund_date() {
		return ref_refund_date;
	}
	public void setRef_refund_date(Date ref_refund_date) {
		this.ref_refund_date = ref_refund_date;
	}
	public String getRef_refund_date_s() {
		ref_refund_date_s=ModelUtil.dateTimeYYYYToString(this.ref_refund_date);
		return ref_refund_date_s;
	}
	public void setRef_refund_date_s(String ref_refund_date_s) {
		this.ref_refund_date_s = ref_refund_date_s;
		this.ref_refund_date=ModelUtil.stringToDateTimeYYYY(ref_refund_date_s);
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
	public String getRef_assessment_date_s() {
		ref_assessment_date_s=ModelUtil.dateTimeYYYYToString(this.ref_assessment_date);
		return ref_assessment_date_s;
	}
	public void setRef_assessment_date_s(String ref_assessment_date_s) {
		this.ref_assessment_date_s = ref_assessment_date_s;
		this.ref_assessment_date=ModelUtil.stringToDateTimeYYYY(ref_assessment_date_s);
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
	public String getAppl_name_desc() {
		if(this.appl_name != null)
		{
			if(this.appl_name.equals("IA_EA"))
				return "Import/Export Application";
		}
		return appl_name_desc;
	}
	public void setAppl_name_desc(String appl_name_desc) {
		this.appl_name_desc = appl_name_desc;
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
	public String getRate_assess() {
		return rate_assess;
	}
	public void setRate_assess(String rate_assess) {
		this.rate_assess = rate_assess;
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
	public String getRef_assess_dd_cash_chq_flg_desc() {
		return ref_assess_dd_cash_chq_flg_desc;
	}
	public void setRef_assess_dd_cash_chq_flg_desc(
			String ref_assess_dd_cash_chq_flg_desc) {
		this.ref_assess_dd_cash_chq_flg_desc = ref_assess_dd_cash_chq_flg_desc;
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
	public String getRef_assess_inst_date_s() {
		ref_assess_inst_date_s=ModelUtil.dateTimeYYYYToString(this.ref_assess_inst_date);
		return ref_assess_inst_date_s;
	}
	public void setRef_assess_inst_date_s(String ref_assess_inst_date_s) {
		this.ref_assess_inst_date_s = ref_assess_inst_date_s;
		this.ref_assess_inst_date=ModelUtil.stringToDateTimeYYYY(ref_assess_inst_date_s);
	}
	public String getActual_qty_in_ton() {
		return actual_qty_in_ton;
	}
	public void setActual_qty_in_ton(String actual_qty_in_ton) {
		this.actual_qty_in_ton = actual_qty_in_ton;
	}
	public String getRate_actual() {
		return rate_actual;
	}
	public void setRate_actual(String rate_actual) {
		this.rate_actual = rate_actual;
	}
	public String getRef_actual_amt() {
		return ref_actual_amt;
	}
	public void setRef_actual_amt(String ref_actual_amt) {
		this.ref_actual_amt = ref_actual_amt;
	}
	public String getRef_actual_st() {
		return ref_actual_st;
	}
	public void setRef_actual_st(String ref_actual_st) {
		this.ref_actual_st = ref_actual_st;
	}
	public String getRef_actual_edu_cess() {
		return ref_actual_edu_cess;
	}
	public void setRef_actual_edu_cess(String ref_actual_edu_cess) {
		this.ref_actual_edu_cess = ref_actual_edu_cess;
	}
	public String getRef_actual_h_edu_cess() {
		return ref_actual_h_edu_cess;
	}
	public void setRef_actual_h_edu_cess(String ref_actual_h_edu_cess) {
		this.ref_actual_h_edu_cess = ref_actual_h_edu_cess;
	}
	public String getRef_actual_tds() {
		return ref_actual_tds;
	}
	public void setRef_actual_tds(String ref_actual_tds) {
		this.ref_actual_tds = ref_actual_tds;
	}
	public String getRef_actual_tot_amt() {
		return ref_actual_tot_amt;
	}
	public void setRef_actual_tot_amt(String ref_actual_tot_amt) {
		this.ref_actual_tot_amt = ref_actual_tot_amt;
	}
	public String getRef_actual_dd_cash_chq_flg() {
		return ref_actual_dd_cash_chq_flg;
	}
	public void setRef_actual_dd_cash_chq_flg(String ref_actual_dd_cash_chq_flg) {
		this.ref_actual_dd_cash_chq_flg = ref_actual_dd_cash_chq_flg;
	}
	public String getRef_actual_dd_cash_chq_flg_desc() {
		return ref_actual_dd_cash_chq_flg_desc;
	}
	public void setRef_actual_dd_cash_chq_flg_desc(
			String ref_actual_dd_cash_chq_flg_desc) {
		this.ref_actual_dd_cash_chq_flg_desc = ref_actual_dd_cash_chq_flg_desc;
	}
	public String getRef_actual_inst_no() {
		return ref_actual_inst_no;
	}
	public void setRef_actual_inst_no(String ref_actual_inst_no) {
		this.ref_actual_inst_no = ref_actual_inst_no;
	}
	public Date getRef_actual_inst_date() {
		return ref_actual_inst_date;
	}
	public void setRef_actual_inst_date(Date ref_actual_inst_date) {
		this.ref_actual_inst_date = ref_actual_inst_date;
	}
	public String getRef_actual_inst_date_s() {
		ref_actual_inst_date_s=ModelUtil.dateTimeYYYYToString(this.ref_actual_inst_date);
		return ref_actual_inst_date_s;
	}
	public void setRef_actual_inst_date_s(String ref_actual_inst_date_s) {
		this.ref_actual_inst_date_s = ref_actual_inst_date_s;
		this.ref_actual_inst_date=ModelUtil.stringToDateTimeYYYY(ref_actual_inst_date_s);
	}
	public String getRef_refund_amt() {
		return ref_refund_amt;
	}
	public void setRef_refund_amt(String ref_refund_amt) {
		this.ref_refund_amt = ref_refund_amt;
	}
	public String getRef_refund_st() {
		return ref_refund_st;
	}
	public void setRef_refund_st(String ref_refund_st) {
		this.ref_refund_st = ref_refund_st;
	}
	public String getRef_refund_edu_cess() {
		return ref_refund_edu_cess;
	}
	public void setRef_refund_edu_cess(String ref_refund_edu_cess) {
		this.ref_refund_edu_cess = ref_refund_edu_cess;
	}
	public String getRef_refund_h_edu_cess() {
		return ref_refund_h_edu_cess;
	}
	public void setRef_refund_h_edu_cess(String ref_refund_h_edu_cess) {
		this.ref_refund_h_edu_cess = ref_refund_h_edu_cess;
	}
	public String getRef_refund_tds() {
		return ref_refund_tds;
	}
	public void setRef_refund_tds(String ref_refund_tds) {
		this.ref_refund_tds = ref_refund_tds;
	}
	public String getRef_refund_tot_amt() {
		return ref_refund_tot_amt;
	}
	public void setRef_refund_tot_amt(String ref_refund_tot_amt) {
		this.ref_refund_tot_amt = ref_refund_tot_amt;
	}
	public String getRef_refund_dd_cash_chq_flg() {
		return ref_refund_dd_cash_chq_flg;
	}
	public void setRef_refund_dd_cash_chq_flg(String ref_refund_dd_cash_chq_flg) {
		this.ref_refund_dd_cash_chq_flg = ref_refund_dd_cash_chq_flg;
	}
	public String getRef_refund_dd_cash_chq_flg_desc() {
		return ref_refund_dd_cash_chq_flg_desc;
	}
	public void setRef_refund_dd_cash_chq_flg_desc(
			String ref_refund_dd_cash_chq_flg_desc) {
		this.ref_refund_dd_cash_chq_flg_desc = ref_refund_dd_cash_chq_flg_desc;
	}
	public Date getRef_refund_inst_date() {
		return ref_refund_inst_date;
	}
	public void setRef_refund_inst_date(Date ref_refund_inst_date) {
		this.ref_refund_inst_date = ref_refund_inst_date;
	}
	public String getRef_refund_inst_date_s() {
		ref_refund_inst_date_s=ModelUtil.dateTimeYYYYToString(this.ref_refund_inst_date);
		return ref_refund_inst_date_s;
	}
	public void setRef_refund_inst_date_s(String ref_refund_inst_date_s) {
		this.ref_refund_inst_date_s = ref_refund_inst_date_s;
		this.ref_refund_inst_date=ModelUtil.stringToDateTimeYYYY(ref_refund_inst_date_s);
	}
	public String getRef_refund_inst_no() {
		return ref_refund_inst_no;
	}
	public void setRef_refund_inst_no(String ref_refund_inst_no) {
		this.ref_refund_inst_no = ref_refund_inst_no;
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
	public String getStatus_flag_desc() {
		return status_flag_desc;
	}
	public void setStatus_flag_desc(String status_flag_desc) {
		this.status_flag_desc = status_flag_desc;
	}
	public String getEndorsed_flag() {
		return endorsed_flag;
	}
	public void setEndorsed_flag(String endorsed_flag) {
		this.endorsed_flag = endorsed_flag;
	}
	public String getEndorsed_flag_desc() {
		return endorsed_flag_desc;
	}
	public void setEndorsed_flag_desc(String endorsed_flag_desc) {
		this.endorsed_flag_desc = endorsed_flag_desc;
	}
	public String getPayment_mode_desc() {
		if(this.payment != null)
			return this.payment.getDescript();
		return payment_mode_desc;
	}
	public void setPayment_mode_desc(String payment_mode_desc) {
		this.payment_mode_desc = payment_mode_desc;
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
	public PortAssessmentPaymentModeViewEBean getPayment() {
		return payment;
	}
	public void setPayment(PortAssessmentPaymentModeViewEBean payment) {
		this.payment = payment;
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
	public String getSub_service_code_name() {
		return sub_service_code_name;
	}
	public void setSub_service_code_name(String sub_service_code_name) {
		this.sub_service_code_name = sub_service_code_name;
	}
	
	public String getDummy() {
		return "yes";
	}
	public void setDummy(String dummy) {
		this.dummy = "yes";
	}
	//Getter and Setter Methods ends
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
