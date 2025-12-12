package model.railwayOperation.transaction.paymentModeTransfer;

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

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="GN_TH_INVOICE_MODE_TRANSFER")

public class InvoiceModeTransferEBean implements IAuditEBean,Serializable{
	
	private static final long serialVersionUID = 1L;
		
	@Id private String transaction_no;
	@Temporal(TemporalType.DATE)
	private Date transaction_dt;
	@Transient	private String transaction_dt_s;
	private String vcn;
	private String vessel_no;
	private String vessel_name;
	private String bill_no;
	private String ref_assessment_no;	
	@Temporal(TemporalType.DATE)
	private Date ref_assessment_date;
	@Transient	private String ref_assessment_date_s;
	private String ref_cfs_no;
	private String ref_cfs_amend_no;
	private String ref_endorsement_no;	
	@Temporal(TemporalType.DATE)
	private Date ref_endorsement_date;
	@Transient	private String ref_endorsement_date_s;
	private String ref_refund_no;	
	@Temporal(TemporalType.DATE)
	private Date ref_refund_date;
	@Transient	private String ref_refund_date_s;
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
	@Transient	private String ref_assess_inst_date_s;
	private String ref_actual_amt;
	private String ref_actual_st;
	private String ref_actual_edu_cess;
	private String ref_actual_h_edu_cess;
	private String ref_actual_tds;
	private String ref_actual_tot_amt;
	private String ref_actual_dd_cash_chq_flg;
	private String ref_actual_inst_no;	
	@Temporal(TemporalType.DATE)
	private Date ref_actual_inst_date;
	@Transient	private String ref_actual_inst_date_s;
	private String ref_refund_amt;
	private String ref_refund_st;
	private String ref_refund_edu_cess;
	private String ref_refund_h_edu_cess;
	private String ref_refund_tds;
	private String ref_refund_tot_amt;
	private String ref_refund_dd_cash_chq_flg;
	private String ref_refund_inst_no;	
	@Temporal(TemporalType.DATE)
	private Date ref_refund_inst_date;
	@Transient	private String ref_refund_inst_date_s;
	private String reference_no;	
	@Temporal(TemporalType.DATE)
	private Date reference_dt;
	@Transient	private String reference_dt_s;
	private String reference_amt;
	private String reference_st;
	private String reference_edu_cess;
	private String reference_h_edu_cess;
	private String reference_tds;
	private String reference_tot_amt;
	private String reference_dd_cash_chq_flg;
	private String reference_inst_no;
	@Temporal(TemporalType.DATE)
	private Date reference_inst_date;
	@Transient	private String reference_inst_date_s;
	private String payment_mode;
	private String agent_category;
	private String agent_customer_id;
	private String agent_customer_name;
	private String bill_to_party_id;
	private String bill_to_party_desc;
	private String service_code;
	private String sub_service_code;
	private String bank_name;
	private String bank_branch_name;
	private String bank_code_ifsc;
	private String bank_ac_no;
	private String gl_code;
	private String ports_bank_ac_no;
	private String currency_exchange_rate;	
	@Temporal(TemporalType.DATE)
	private Date exchange_dt;
	@Transient	private String exchange_dt_s;
	private String type_of_transaction;	
	@Temporal(TemporalType.DATE)
	private Date msg_generated_on;
	@Transient	private String msg_generated_on_s;
	private String msg_file_name;
	private String payment_realised_flag;	
	@Temporal(TemporalType.DATE)
	private Date payment_realised_on;
	@Transient	private String payment_realised_on_s;
	@Temporal(TemporalType.DATE)
	private Date payment_ack_received_on;
	@Transient	private String payment_ack_received_on_s;
	private String transaction_send_to_sap;	
	@Temporal(TemporalType.DATE)
	private Date transaction_send_on;
	@Transient	private String transaction_send_on_s;
	private String zone_id;
	private String created_by;
	@Temporal(TemporalType.DATE)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.DATE)
	private Date modified_on;
	private String bank_account_type;
	private String ports_bank_name;
	private String ports_bank_branch_name;
	private String ports_bank_code_ifsc;
	private String ports_bank_account_type;
	private String mode_transf_on;
	private String old_mode;
	private String new_mode;
	@Transient private String oldModeDesc;
	@Transient private String newModeDesc;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "transaction_no", insertable = false, updatable = false)
	private CounterPaymentEBean counterEBean;
	
	public String getTransaction_no() {
		return transaction_no;
	}
	public void setTransaction_no(String transaction_no) {
		this.transaction_no = transaction_no;
	}
	public Date getTransaction_dt() {
		return transaction_dt;
	}
	public void setTransaction_dt(Date transaction_dt) {
		this.transaction_dt = transaction_dt;
	}
	public String getTransaction_dt_s() {
		this.transaction_dt_s = ModelUtil.dateYYYYToString(this.transaction_dt);
		return transaction_dt_s;
	}
	public void setTransaction_dt_s(String transaction_dt_s) {
		this.transaction_dt_s = transaction_dt_s;
		this.transaction_dt = ModelUtil.stringToDateYYYY(this.transaction_dt_s);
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
	public String getBill_no() {
		return bill_no;
	}
	public void setBill_no(String bill_no) {
		this.bill_no = bill_no;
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
		this.ref_assessment_date_s = ModelUtil.dateYYYYToString(this.ref_assessment_date);
		return ref_assessment_date_s;
	}
	public void setRef_assessment_date_s(String ref_assessment_date_s) {
		this.ref_assessment_date_s = ref_assessment_date_s;
		this.ref_assessment_date = ModelUtil.stringToDateYYYY(this.ref_assessment_date_s);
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
		this.ref_endorsement_date_s = ModelUtil.dateYYYYToString(this.ref_endorsement_date);
		return ref_endorsement_date_s;
	}
	public void setRef_endorsement_date_s(String ref_endorsement_date_s) {
		this.ref_endorsement_date_s = ref_endorsement_date_s;
		this.ref_endorsement_date = ModelUtil.stringToDateYYYY(this.ref_endorsement_date_s);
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
		this.ref_refund_date_s = ModelUtil.dateYYYYToString(this.ref_refund_date);
		return ref_refund_date_s;
	}
	public void setRef_refund_date_s(String ref_refund_date_s) {
		this.ref_refund_date_s = ref_refund_date_s;
		this.ref_refund_date = ModelUtil.stringToDateYYYY(this.ref_refund_date_s);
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
	public String getRef_assess_inst_date_s() {
		this.ref_assess_inst_date_s = ModelUtil.dateYYYYToString(this.ref_assess_inst_date);
		return ref_assess_inst_date_s;
	}
	public void setRef_assess_inst_date_s(String ref_assess_inst_date_s) {
		this.ref_assess_inst_date_s = ref_assess_inst_date_s;
		this.ref_assess_inst_date = ModelUtil.stringToDateYYYY(this.ref_assess_inst_date_s);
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
		this.ref_actual_inst_date_s = ModelUtil.dateYYYYToString(this.ref_actual_inst_date);
		return ref_actual_inst_date_s;
	}
	public void setRef_actual_inst_date_s(String ref_actual_inst_date_s) {
		this.ref_actual_inst_date_s = ref_actual_inst_date_s;
		this.ref_actual_inst_date = ModelUtil.stringToDateYYYY(this.ref_actual_inst_date_s);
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
	public String getRef_refund_inst_no() {
		return ref_refund_inst_no;
	}
	public void setRef_refund_inst_no(String ref_refund_inst_no) {
		this.ref_refund_inst_no = ref_refund_inst_no;
	}
	public Date getRef_refund_inst_date() {
		return ref_refund_inst_date;
	}
	public void setRef_refund_inst_date(Date ref_refund_inst_date) {
		this.ref_refund_inst_date = ref_refund_inst_date;
	}
	public String getRef_refund_inst_date_s() {
		this.ref_refund_inst_date_s = ModelUtil.dateYYYYToString(this.ref_refund_inst_date);
		return ref_refund_inst_date_s;
	}
	public void setRef_refund_inst_date_s(String ref_refund_inst_date_s) {
		this.ref_refund_inst_date_s = ref_refund_inst_date_s;
		this.ref_refund_inst_date = ModelUtil.stringToDateYYYY(this.ref_refund_inst_date_s);
	}
	public String getReference_no() {
		return reference_no;
	}
	public void setReference_no(String reference_no) {
		this.reference_no = reference_no;
	}
	public Date getReference_dt() {
		return reference_dt;
	}
	public void setReference_dt(Date reference_dt) {
		this.reference_dt = reference_dt;
	}
	public String getReference_dt_s() {
		this.reference_dt_s = ModelUtil.dateYYYYToString(this.reference_dt);
		return reference_dt_s;
	}
	public void setReference_dt_s(String reference_dt_s) {
		this.reference_dt_s = reference_dt_s;
		this.reference_dt = ModelUtil.stringToDateYYYY(this.reference_dt_s);
	}
	public String getReference_amt() {
		return reference_amt;
	}
	public void setReference_amt(String reference_amt) {
		this.reference_amt = reference_amt;
	}
	public String getReference_st() {
		return reference_st;
	}
	public void setReference_st(String reference_st) {
		this.reference_st = reference_st;
	}
	public String getReference_edu_cess() {
		return reference_edu_cess;
	}
	public void setReference_edu_cess(String reference_edu_cess) {
		this.reference_edu_cess = reference_edu_cess;
	}
	public String getReference_h_edu_cess() {
		return reference_h_edu_cess;
	}
	public void setReference_h_edu_cess(String reference_h_edu_cess) {
		this.reference_h_edu_cess = reference_h_edu_cess;
	}
	public String getReference_tds() {
		return reference_tds;
	}
	public void setReference_tds(String reference_tds) {
		this.reference_tds = reference_tds;
	}
	public String getReference_tot_amt() {
		return reference_tot_amt;
	}
	public void setReference_tot_amt(String reference_tot_amt) {
		this.reference_tot_amt = reference_tot_amt;
	}
	public String getReference_dd_cash_chq_flg() {
		return reference_dd_cash_chq_flg;
	}
	public void setReference_dd_cash_chq_flg(String reference_dd_cash_chq_flg) {
		this.reference_dd_cash_chq_flg = reference_dd_cash_chq_flg;
	}
	public String getReference_inst_no() {
		return reference_inst_no;
	}
	public void setReference_inst_no(String reference_inst_no) {
		this.reference_inst_no = reference_inst_no;
	}
	public Date getReference_inst_date() {
		return reference_inst_date;
	}
	public void setReference_inst_date(Date reference_inst_date) {
		this.reference_inst_date = reference_inst_date;
	}
	public String getReference_inst_date_s() {
		this.reference_inst_date_s = ModelUtil.dateYYYYToString(this.reference_inst_date);
		return reference_inst_date_s;
	}
	public void setReference_inst_date_s(String reference_inst_date_s) {
		this.reference_inst_date_s = reference_inst_date_s;
		this.reference_inst_date = ModelUtil.stringToDateYYYY(this.reference_inst_date_s);
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	public String getAgent_customer_id() {
		return agent_customer_id;
	}
	public void setAgent_customer_id(String agent_customer_id) {
		this.agent_customer_id = agent_customer_id;
	}
	public String getAgent_customer_name() {
		return agent_customer_name;
	}
	public void setAgent_customer_name(String agent_customer_name) {
		this.agent_customer_name = agent_customer_name;
	}
	public String getBill_to_party_id() {
		return bill_to_party_id;
	}
	public void setBill_to_party_id(String bill_to_party_id) {
		this.bill_to_party_id = bill_to_party_id;
	}
	public String getBill_to_party_desc() {
		return bill_to_party_desc;
	}
	public void setBill_to_party_desc(String bill_to_party_desc) {
		this.bill_to_party_desc = bill_to_party_desc;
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
	public String getBank_name() {
		return bank_name;
	}
	public void setBank_name(String bank_name) {
		this.bank_name = bank_name;
	}
	public String getBank_branch_name() {
		return bank_branch_name;
	}
	public void setBank_branch_name(String bank_branch_name) {
		this.bank_branch_name = bank_branch_name;
	}
	public String getBank_code_ifsc() {
		return bank_code_ifsc;
	}
	public void setBank_code_ifsc(String bank_code_ifsc) {
		this.bank_code_ifsc = bank_code_ifsc;
	}
	public String getBank_ac_no() {
		return bank_ac_no;
	}
	public void setBank_ac_no(String bank_ac_no) {
		this.bank_ac_no = bank_ac_no;
	}
	public String getGl_code() {
		return gl_code;
	}
	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}
	public String getPorts_bank_ac_no() {
		return ports_bank_ac_no;
	}
	public void setPorts_bank_ac_no(String ports_bank_ac_no) {
		this.ports_bank_ac_no = ports_bank_ac_no;
	}
	public String getCurrency_exchange_rate() {
		return currency_exchange_rate;
	}
	public void setCurrency_exchange_rate(String currency_exchange_rate) {
		this.currency_exchange_rate = currency_exchange_rate;
	}
	public Date getExchange_dt() {
		return exchange_dt;
	}
	public void setExchange_dt(Date exchange_dt) {
		this.exchange_dt = exchange_dt;
	}
	public String getExchange_dt_s() {
		this.exchange_dt_s = ModelUtil.dateYYYYToString(this.exchange_dt);
		return exchange_dt_s;
	}
	public void setExchange_dt_s(String exchange_dt_s) {
		this.exchange_dt_s = exchange_dt_s;
		this.exchange_dt = ModelUtil.stringToDateYYYY(this.exchange_dt_s);
	}
	public String getType_of_transaction() {
		return type_of_transaction;
	}
	public void setType_of_transaction(String type_of_transaction) {
		this.type_of_transaction = type_of_transaction;
	}
	public Date getMsg_generated_on() {
		return msg_generated_on;
	}
	public void setMsg_generated_on(Date msg_generated_on) {
		this.msg_generated_on = msg_generated_on;
	}
	public String getMsg_generated_on_s() {
		this.msg_generated_on_s = ModelUtil.dateYYYYToString(this.msg_generated_on);
		return msg_generated_on_s;
	}
	public void setMsg_generated_on_s(String msg_generated_on_s) {
		this.msg_generated_on_s = msg_generated_on_s;
		this.msg_generated_on = ModelUtil.stringToDateYYYY(this.msg_generated_on_s);
	}
	public String getMsg_file_name() {
		return msg_file_name;
	}
	public void setMsg_file_name(String msg_file_name) {
		this.msg_file_name = msg_file_name;
	}
	public String getPayment_realised_flag() {
		return payment_realised_flag;
	}
	public void setPayment_realised_flag(String payment_realised_flag) {
		this.payment_realised_flag = payment_realised_flag;
	}
	public Date getPayment_realised_on() {
		return payment_realised_on;
	}
	public void setPayment_realised_on(Date payment_realised_on) {
		this.payment_realised_on = payment_realised_on;
	}
	public String getPayment_realised_on_s() {
		this.payment_realised_on_s = ModelUtil.dateYYYYToString(this.payment_realised_on);
		return payment_realised_on_s;
	}
	public void setPayment_realised_on_s(String payment_realised_on_s) {
		this.payment_realised_on_s = payment_realised_on_s;
		this.payment_realised_on = ModelUtil.stringToDateYYYY(this.payment_realised_on_s);
	}
	public Date getPayment_ack_received_on() {
		return payment_ack_received_on;
	}
	public void setPayment_ack_received_on(Date payment_ack_received_on) {
		this.payment_ack_received_on = payment_ack_received_on;
	}
	public String getPayment_ack_received_on_s() {
		this.payment_ack_received_on_s = ModelUtil.dateYYYYToString(this.payment_ack_received_on);
		return payment_ack_received_on_s;
	}
	public void setPayment_ack_received_on_s(String payment_ack_received_on_s) {
		this.payment_ack_received_on_s = payment_ack_received_on_s;
		this.payment_ack_received_on = ModelUtil.stringToDateYYYY(this.payment_ack_received_on_s);
	}
	public String getTransaction_send_to_sap() {
		return transaction_send_to_sap;
	}
	public void setTransaction_send_to_sap(String transaction_send_to_sap) {
		this.transaction_send_to_sap = transaction_send_to_sap;
	}
	public Date getTransaction_send_on() {
		return transaction_send_on;
	}
	public void setTransaction_send_on(Date transaction_send_on) {
		this.transaction_send_on = transaction_send_on;
	}
	public String getTransaction_send_on_s() {
		this.transaction_send_on_s = ModelUtil.dateYYYYToString(this.transaction_send_on);
		return transaction_send_on_s;
	}
	public void setTransaction_send_on_s(String transaction_send_on_s) {
		this.transaction_send_on_s = transaction_send_on_s;
		this.transaction_send_on =  ModelUtil.stringToDateYYYY(this.transaction_send_on_s);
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
	public String getBank_account_type() {
		return bank_account_type;
	}
	public void setBank_account_type(String bank_account_type) {
		this.bank_account_type = bank_account_type;
	}
	public String getPorts_bank_name() {
		return ports_bank_name;
	}
	public void setPorts_bank_name(String ports_bank_name) {
		this.ports_bank_name = ports_bank_name;
	}
	public String getPorts_bank_branch_name() {
		return ports_bank_branch_name;
	}
	public void setPorts_bank_branch_name(String ports_bank_branch_name) {
		this.ports_bank_branch_name = ports_bank_branch_name;
	}
	public String getPorts_bank_code_ifsc() {
		return ports_bank_code_ifsc;
	}
	public void setPorts_bank_code_ifsc(String ports_bank_code_ifsc) {
		this.ports_bank_code_ifsc = ports_bank_code_ifsc;
	}
	public String getPorts_bank_account_type() {
		return ports_bank_account_type;
	}
	public void setPorts_bank_account_type(String ports_bank_account_type) {
		this.ports_bank_account_type = ports_bank_account_type;
	}
	public String getMode_transf_on() {
		return mode_transf_on;
	}
	public void setMode_transf_on(String mode_transf_on) {
		this.mode_transf_on = mode_transf_on;
	}
	public String getOld_mode() {
		return old_mode;
	}
	public void setOld_mode(String old_mode) {
		this.old_mode = old_mode;
	}
	public String getNew_mode() {
		return new_mode;
	}
	public void setNew_mode(String new_mode) {
		this.new_mode = new_mode;
	}
	public String getOldModeDesc() {
		if(this.old_mode != null)
		{
			if(this.old_mode.equalsIgnoreCase("E"))
				return "EDI";
			if(this.old_mode.equalsIgnoreCase("P"))
				return "PCS";
		}
		return oldModeDesc;
	}
	public void setOldModeDesc(String oldModeDesc) {
		this.oldModeDesc = oldModeDesc;
	}
	public String getNewModeDesc() {
		if(this.new_mode != null)
		{
			if(this.new_mode.equalsIgnoreCase("E"))
				return "EDI";
			if(this.new_mode.equalsIgnoreCase("P"))
				return "PCS";
		}
		return newModeDesc;
	}
	public void setNewModeDesc(String newModeDesc) {
		this.newModeDesc = newModeDesc;
	}
	public CounterPaymentEBean getCounterEBean() {
		return counterEBean;
	}
	public void setCounterEBean(CounterPaymentEBean counterEBean) {
		this.counterEBean = counterEBean;
	}
}
