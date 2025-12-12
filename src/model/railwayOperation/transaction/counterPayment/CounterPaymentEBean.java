package model.railwayOperation.transaction.counterPayment;

import java.io.Serializable;
import java.util.ArrayList;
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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.railwayOperation.transaction.paymentModeTransfer.InvoiceModeTransferEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="GN_TH_INVOICE")
public class CounterPaymentEBean implements IAuditEBean,Serializable{
	private static final long serialVersionUID = 1L;
	
	
	@Id private String transaction_no;

	
//added by dipika dated on 7/11/2014 as per new SOR	
	@Transient
	private String foreign_coastal_flag;
//dipika	
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date transaction_dt;
	@Transient
	private String transaction_dt_s;

	/*Added by Debjit for XML generation*/
	@Transient
	private String transDate;
	/*End*/
	//----------------------------------
	@Transient
	private ArrayList<CounterPaymentEBean> cpeList;
	
	public ArrayList<CounterPaymentEBean> getCpeList() {
		return cpeList;
	}
	public void setCpeList(ArrayList<CounterPaymentEBean> cpeList) {
		this.cpeList = cpeList;
	}
	
	//-----------------------------------
	private String vcn;
	private String vessel_no;
	@Transient private String vessel_no_x;
	@Transient private String vessel_no_y;
	
	private String vessel_name;
	private String bill_no;
	private String ref_assessment_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ref_assessment_date;
	@Transient
	private String ref_assessment_date_s;
	
	/*Added by Debjit for XML generation*/
	@Transient
	private String refAssDate;
	/*End*/
	
	private String ref_cfs_no;
	private String ref_cfs_amend_no;
	private String ref_endorsement_no;
	
	@Temporal(TemporalType.DATE)
	private Date ref_endorsement_date;
	@Transient
	private String ref_endorsement_date_s;
	
	/*Added by Debjit for XML generation*/
	@Transient
	private String refEndsDate;
	/*End*/
	
	
	private String ref_refund_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ref_refund_date;
	@Transient
	private String ref_refund_date_s;
	/*Added by Debjit for XML generation*/
	@Transient
	private String refRefundDate;
	/*End*/
	
	
	private String ref_assess_amt;
	private String ref_assess_st;
	private String ref_assess_edu_cess;
	private String ref_assess_h_edu_cess;
	private String ref_assess_tds;
	private String ref_assess_tot_amt;
	private String ref_assess_dd_cash_chq_flg;
	private String ref_assess_inst_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ref_assess_inst_date;
	@Transient
	private String ref_assess_inst_date_s;
	/*Added by Debjit for XML generation*/
	@Transient
	private String refAssInstDate;
	/*End*/
	
	
	
	
	private String ref_actual_amt;
	private String ref_actual_st;
	private String ref_actual_edu_cess;
	private String ref_actual_h_edu_cess;
	private String ref_actual_tds;
	private String ref_actual_tot_amt;
	private String ref_actual_dd_cash_chq_flg;
	private String ref_actual_inst_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ref_actual_inst_date;
	@Transient
	private String ref_actual_inst_date_s;
	/*Added by Debjit for XML generation*/
	@Transient
	private String refActInstDate;
	/*End*/
	
	
	
	private String ref_refund_amt;
	private String ref_refund_st;
	private String ref_refund_edu_cess;
	private String ref_refund_h_edu_cess;
	private String ref_refund_tds;
	private String ref_refund_tot_amt;
	private String ref_refund_dd_cash_chq_flg;
	private String ref_refund_inst_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ref_refund_inst_date;
	@Transient
	private String ref_refund_inst_date_s;
	/*Added by Debjit for XML generation*/
	@Transient
	private String refRefundInstDate;
	/*End*/
	
	
	private String reference_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date reference_dt;
	@Transient
	private String reference_dt_s;
	/*Added by Debjit for XML generation*/
	@Transient
	private String refDate;
	/*End*/
	
	private String reference_amt;
	private String reference_st;
	private String reference_edu_cess;
	private String reference_h_edu_cess;
	private String reference_tds;
	private String reference_tot_amt;
	private String reference_dd_cash_chq_flg;
	private String reference_inst_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date reference_inst_date;
	@Transient
	private String reference_inst_date_s;
	/*Added by Debjit for XML generation*/
	@Transient
	private String refInstDate;
	/*End*/
	
	
	
	private String payment_mode;
	private String agent_category;
	private String agent_customer_id;
	private String agent_customer_name;
	@Transient private String agent_customer_name_desc;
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
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date exchange_dt;
	@Transient
	private String exchange_dt_s;
	/*Added by Debjit for XML generation*/
	@Transient
	private String exchangeDate;
	/*End*/
	
	private String type_of_transaction;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_generated_on;
	@Transient
	private String msg_generated_on_s;
	/*Added by Debjit for XML generation*/
	@Transient
	private String msgGenDate;
	/*End*/
	
	private String msg_file_name;
	private String payment_realised_flag;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date payment_realised_on;
	@Transient
	private String payment_realised_on_s;
	/*Added by Debjit for XML generation*/
	@Transient
	private String payRealzDate;
	/*End*/
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date payment_ack_received_on;
	@Transient
	private String payment_ack_received_on_s;
	/*Added by Debjit for XML generation*/
	@Transient
	private String payAckRecvDate;
	/*End*/
	
	private String transaction_send_to_sap;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date transaction_send_on;
	@Transient
	private String transaction_send_on_s;
	/*Added by Debjit for XML generation*/
	@Transient
	private String tranSendOnDate;
	/*End*/
	
	private String zone_id;
	private String created_by;
	@Temporal(TemporalType.DATE)
	private Date created_on;
	/*Added by Debjit for XML generation*/
	@Transient
	private String creatDate;
	/*End*/
	
	
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	/*Added by Debjit for XML generation*/
	@Transient
	private String ModDate;
	/*End*/
	
	
	private String bank_account_type;
	private String ports_bank_name;
	private String ports_bank_branch_name;
	private String ports_bank_code_ifsc;
	private String ports_bank_account_type;
	private String remarks;
	private String cash_book_ref_no;
	private String second_tran_send_to_sap;
	private String sap_ref_no;
	
	
	//Non-DB fields
	@Transient private String refAssessDdCashChqFlgDesc;
	@Transient private String refActualDdCashChqFlgDesc;
	@Transient private String refRefundDdCashChqFlgDesc;
	@Transient private String referenceDdCashChqFlgDesc;
	//Non-DB fields
	
	/* Achintya Start - 01-OCT-2012; for Service Type required for EDI message generation */
	// NON - DB Field.
	@Transient
	private String serviceType;
	
	
	/* Achintya End - 01-OCT-2012 */
	
	/*Rittwika Start : Extra Field have been added for PCS/PD Account page and other pages on 29-11-2012,7-12-2012*/
	@Transient private String mode_of_payment;
	@Transient private String modeDesc;
	@Transient private String paymentModeDesc;
	@Transient private String paymentRealisationDesc;
	@Transient private String transaction_date_s;
	@Transient private String ref_assessment_dt_s;
	@Transient private String ref_endorsement_dt_s;
	@Transient private String ref_refund_dt_s;
	@Transient private String reference_date_s;
	@Transient private String payment_realised_date_s;
	@Transient private String old_mode;
	@Transient private String new_mode;
	@Transient private String oldModeDesc;
	@Transient private String newModeDesc;
	@Transient private String dummy;
	@Transient private String dummyForPayModeTransfer;
	@Transient private String transactionDateForEdi;
	
	public String getTransactionDateForEdi() {
		return transactionDateForEdi;
	}
	public void setTransactionDateForEdi(String transactionDateForEdi) {
		this.transactionDateForEdi = transactionDateForEdi;
	}

	//added on 10-Jan-2012
	@Transient private String ref_tran_no;
	@Transient private String edi_amt;
	@Transient private String report_type;
	
	//below fields added on 27.06.2013,as instucted by Suman da, Subhabrata da.
	@Transient private Date bill_date;
	@Transient private String bill_date_s;
	@Transient private String report_type_nm;
	
	public String getReport_type() {
		return report_type;
	}
	public void setReport_type(String report_type) {
		this.report_type = report_type;
	}
	public String getRef_tran_no() {
		return ref_tran_no;
	}
	public void setRef_tran_no(String ref_tran_no) {
		this.ref_tran_no = ref_tran_no;
	}
	public String getEdi_amt() {
		return edi_amt;
	}
	public void setEdi_amt(String edi_amt) {
		this.edi_amt = edi_amt;
	}
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "transaction_no", insertable = false, updatable = false)
	private InvoiceModeTransferEBean invoiceModeTransferEBean;
	
	public InvoiceModeTransferEBean getInvoiceModeTransferEBean() {
		return invoiceModeTransferEBean;
	}
	public void setInvoiceModeTransferEBean(
			InvoiceModeTransferEBean invoiceModeTransferEBean) {
		this.invoiceModeTransferEBean = invoiceModeTransferEBean;
	}
	public String getMode_of_payment() {
		return mode_of_payment;
	}
	public void setMode_of_payment(String mode_of_payment) {
		this.mode_of_payment = mode_of_payment;
	}
	public String getModeDesc() {
		if(this.mode_of_payment != null)
		{
			if(this.mode_of_payment.equalsIgnoreCase("P"))
				return "PCS";
			if(this.mode_of_payment.equalsIgnoreCase("D"))
				return "PD";
		}
		return modeDesc;
	}
	public void setModeDesc(String modeDesc) {
		this.modeDesc = modeDesc;
	}
	public String getTransaction_date_s() {
		transaction_date_s=ModelUtil.dateYYYYToString(this.transaction_dt);
		return transaction_date_s;
	}
	public void setTransaction_date_s(String transaction_date_s) {
		this.transaction_date_s = transaction_date_s;
		this.transaction_dt=ModelUtil.stringToDateYYYY(this.transaction_date_s);
	}	
	public String getRef_assessment_dt_s() {
		ref_assessment_dt_s=ModelUtil.dateYYYYToString(this.ref_assessment_date);
		return ref_assessment_dt_s;
	}
	public void setRef_assessment_dt_s(String ref_assessment_dt_s) {
		this.ref_assessment_dt_s = ref_assessment_dt_s;
		this.ref_assessment_date=ModelUtil.stringToDateYYYY(this.ref_assessment_dt_s);
	}
	public String getRef_endorsement_dt_s() {
		ref_endorsement_dt_s=ModelUtil.dateYYYYToString(this.ref_endorsement_date);
		return ref_endorsement_dt_s;
	}
	public void setRef_endorsement_dt_s(String ref_endorsement_dt_s) {
		this.ref_endorsement_dt_s = ref_endorsement_dt_s;
		this.ref_endorsement_date=ModelUtil.stringToDateYYYY(this.ref_endorsement_dt_s);
	}
	public String getRef_refund_dt_s() {
		ref_refund_dt_s=ModelUtil.dateYYYYToString(this.ref_refund_date);
		return ref_refund_dt_s;
	}
	public void setRef_refund_dt_s(String ref_refund_dt_s) {
		this.ref_refund_dt_s = ref_refund_dt_s;
		this.ref_refund_date=ModelUtil.stringToDateYYYY(this.ref_refund_dt_s);
	}
	public String getReference_date_s() {
		reference_date_s=ModelUtil.dateYYYYToString(this.reference_dt);
		return reference_date_s;
	}
	public void setReference_date_s(String reference_date_s) {
		this.reference_date_s = reference_date_s;
		this.reference_dt=ModelUtil.stringToDateYYYY(this.reference_date_s);
	}
	public String getPaymentModeDesc() {
		if(this.payment_mode != null)
		{
			if(this.payment_mode.equalsIgnoreCase("E"))
				return "EDI";
			if(this.payment_mode.equalsIgnoreCase("P"))
				return "PCS";
			if(this.payment_mode.equalsIgnoreCase("S"))
				return "DD/Cheque";
		}
		return paymentModeDesc;
	}
	public void setPaymentModeDesc(String paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
	public String getPaymentRealisationDesc() {
		if(this.payment_realised_flag != null)
		{
			if(this.payment_realised_flag.equals("Y"))
				return "Yes";
			if(this.payment_realised_flag.equals("N"))
				return "No";
		}
		return paymentRealisationDesc;
	}
	public void setPaymentRealisationDesc(String paymentRealisationDesc) {
		this.paymentRealisationDesc = paymentRealisationDesc;
	}
	public String getOld_mode() {
		if(this.invoiceModeTransferEBean != null)
		{
			return this.invoiceModeTransferEBean.getOld_mode();
		}
		return old_mode;
	}
	public void setOld_mode(String old_mode) {
		this.old_mode = old_mode;
	}
	public String getNew_mode() {
		if(this.invoiceModeTransferEBean != null)
		{
			return this.invoiceModeTransferEBean.getNew_mode();
		}
		return new_mode;
	}
	public void setNew_mode(String new_mode) {
		this.new_mode = new_mode;
	}
	
	public String getOldModeDesc() {
		if(this.invoiceModeTransferEBean != null)
		{
			return this.invoiceModeTransferEBean.getOldModeDesc();
		}
		return oldModeDesc;
	}
	public void setOldModeDesc(String oldModeDesc) {
		this.oldModeDesc = oldModeDesc;
	}
	public String getNewModeDesc() {
		if(this.invoiceModeTransferEBean != null)
		{
			return this.invoiceModeTransferEBean.getNewModeDesc();
		}
		return newModeDesc;
	}
	public void setNewModeDesc(String newModeDesc) {
		this.newModeDesc = newModeDesc;
	}
	public String getPayment_realised_date_s() {
	//	this.payment_realised_date_s =ModelUtil.dateYYYYToString(payment_realised_on);dateTimeYYYYToString
		this.payment_realised_date_s =ModelUtil.dateTimeYYYYToString(payment_realised_on);
		return payment_realised_date_s;
	}
	public void setPayment_realised_date_s(String payment_realised_date_s) {
		this.payment_realised_date_s = payment_realised_date_s;
	//	this.payment_realised_on = ModelUtil.stringToDateYYYY(payment_realised_date_s);
		this.payment_realised_on = ModelUtil.stringToDateTimeYYYY(payment_realised_date_s);
		
	//	this.resource_indent_date = ModelUtil.stringToDateTime(resource_indent_date_s);	
	}
	/*Rittwika End : 29-11-2012,7-12-2012 */
		
	public String getTransDate() {
		return transDate;
	}
	public void setTransDate(String transDate) {
		this.transDate = transDate;
	}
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
	public Date getPayment_ack_received_on() {
		return payment_ack_received_on;
	}
	public void setPayment_ack_received_on(Date payment_ack_received_on) {
		this.payment_ack_received_on = payment_ack_received_on;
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
	public String getTransaction_dt_s() {
		transaction_dt_s=ModelUtil.dateYYYYToString(this.transaction_dt);
		return transaction_dt_s;
	}
	public void setTransaction_dt_s(String transaction_dt_s) {
		this.transaction_dt_s = transaction_dt_s;
		this.transaction_dt=ModelUtil.stringToDateYYYY(this.transaction_dt_s);
	}
		
	public String getRef_assessment_date_s() {
		ref_assessment_date_s=ModelUtil.dateTimeYYYYToString(this.ref_assessment_date);
		return ref_assessment_date_s;
	}
	public void setRef_assessment_date_s(String ref_assessment_date_s) {
		this.ref_assessment_date_s = ref_assessment_date_s;
		this.ref_assessment_date=ModelUtil.stringToDateTimeYYYY(this.ref_assessment_date_s);
	}
	public String getRef_endorsement_date_s() {
		ref_endorsement_date_s=ModelUtil.dateTimeYYYYToString(this.ref_endorsement_date);
		return ref_endorsement_date_s;
	}
	public void setRef_endorsement_date_s(String ref_endorsement_date_s) {
		this.ref_endorsement_date_s = ref_endorsement_date_s;
		this.ref_endorsement_date=ModelUtil.stringToDateTimeYYYY(this.ref_endorsement_date_s);
	}
	public String getRef_refund_date_s() {
		ref_refund_date_s=ModelUtil.dateTimeYYYYToString(this.ref_refund_date);
		return ref_refund_date_s;
	}
	public void setRef_refund_date_s(String ref_refund_date_s) {
		this.ref_refund_date_s = ref_refund_date_s;
		this.ref_refund_date=ModelUtil.stringToDateTimeYYYY(this.ref_refund_date_s);
	}
	public String getRef_assess_inst_date_s() {
		ref_assess_inst_date_s=ModelUtil.dateTimeYYYYToString(this.ref_assess_inst_date);
		return ref_assess_inst_date_s;
	}
	public void setRef_assess_inst_date_s(String ref_assess_inst_date_s) {
		this.ref_assess_inst_date_s = ref_assess_inst_date_s;
		this.ref_assess_inst_date=ModelUtil.stringToDateTimeYYYY(this.ref_assess_inst_date_s);
	}
	public String getRef_actual_inst_date_s() {
		ref_actual_inst_date_s=ModelUtil.dateTimeYYYYToString(this.ref_actual_inst_date);
		return ref_actual_inst_date_s;
	}
	public void setRef_actual_inst_date_s(String ref_actual_inst_date_s) {
		this.ref_actual_inst_date_s = ref_actual_inst_date_s;
		this.ref_actual_inst_date=ModelUtil.stringToDateTimeYYYY(this.ref_actual_inst_date_s);
	}
	public String getRef_refund_inst_date_s() {
		ref_refund_inst_date_s=ModelUtil.dateTimeYYYYToString(this.ref_refund_inst_date);
		return ref_refund_inst_date_s;
	}
	public void setRef_refund_inst_date_s(String ref_refund_inst_date_s) {
		this.ref_refund_inst_date_s = ref_refund_inst_date_s;
		this.ref_refund_inst_date=ModelUtil.stringToDateTimeYYYY(this.ref_refund_inst_date_s);
	}
	public String getReference_inst_date_s() {
		reference_inst_date_s=ModelUtil.dateTimeYYYYToString(reference_inst_date);
		return reference_inst_date_s;
	}
	public void setReference_inst_date_s(String reference_inst_date_s) {
		this.reference_inst_date_s = reference_inst_date_s;
		this.reference_inst_date=ModelUtil.stringToDateTimeYYYY(this.reference_inst_date_s);
	}
	public String getExchange_dt_s() {
		exchange_dt_s=ModelUtil.dateTimeYYYYToString(exchange_dt);
		return exchange_dt_s;
	}
	public void setExchange_dt_s(String exchange_dt_s) {
		this.exchange_dt_s = exchange_dt_s;
		this.exchange_dt=ModelUtil.stringToDateTimeYYYY(this.exchange_dt_s);
	}
	public String getMsg_generated_on_s() {
		msg_generated_on_s=ModelUtil.dateTimeYYYYToString(msg_generated_on);
		return msg_generated_on_s;
	}
	public void setMsg_generated_on_s(String msg_generated_on_s) {
		this.msg_generated_on_s = msg_generated_on_s;
		this.msg_generated_on=ModelUtil.stringToDateTimeYYYY(this.msg_generated_on_s);
	}
	public String getPayment_realised_on_s() {
		payment_realised_on_s=ModelUtil.dateTimeYYYYToString(payment_realised_on);
		return payment_realised_on_s;
	}
	public void setPayment_realised_on_s(String payment_realised_on_s) {
		this.payment_realised_on_s = payment_realised_on_s;
		this.payment_realised_on=ModelUtil.stringToDateTimeYYYY(this.payment_realised_on_s);
	}
	public String getPayment_ack_received_on_s() {
		payment_ack_received_on_s=ModelUtil.dateTimeYYYYToString(payment_ack_received_on);
		return payment_ack_received_on_s;
	}
	public void setPayment_ack_received_on_s(String payment_ack_received_on_s) {
		this.payment_ack_received_on_s = payment_ack_received_on_s;
		this.payment_ack_received_on=ModelUtil.stringToDateTimeYYYY(this.payment_ack_received_on_s);
	}
	public String getTransaction_send_on_s() {
		transaction_send_on_s=ModelUtil.dateTimeYYYYToString(transaction_send_on);
		return transaction_send_on_s;
	}
	public void setTransaction_send_on_s(String transaction_send_on_s) {
		this.transaction_send_on_s = transaction_send_on_s;
		this.transaction_send_on=ModelUtil.stringToDateTimeYYYY(this.transaction_send_on_s);
	}
	public String getReference_dt_s() {
		reference_dt_s=ModelUtil.dateTimeYYYYToString(reference_dt);
		return reference_dt_s;
	}
	public void setReference_dt_s(String reference_dt_s) {
		this.reference_dt_s = reference_dt_s;
		this.reference_dt=ModelUtil.stringToDateTimeYYYY(this.reference_dt_s);
	}
	public String getRefAssessDdCashChqFlgDesc() {
		if(this.ref_assess_dd_cash_chq_flg != null)
		{
			if(this.ref_assess_dd_cash_chq_flg.equals("D"))
				return "DD";
			if(this.ref_assess_dd_cash_chq_flg.equals("C"))
				return "Cash";
			if(this.ref_assess_dd_cash_chq_flg.equals("Q"))
				return "Cheque";
			else
				return "...";
		}
		return refAssessDdCashChqFlgDesc;
	}
	public void setRefAssessDdCashChqFlgDesc(String refAssessDdCashChqFlgDesc) {
		this.refAssessDdCashChqFlgDesc = refAssessDdCashChqFlgDesc;
	}
	public String getRefActualDdCashChqFlgDesc() {
		if(this.ref_actual_dd_cash_chq_flg != null)
		{
			if(this.ref_actual_dd_cash_chq_flg.equals("D"))
				return "DD"; 
			if(this.ref_actual_dd_cash_chq_flg.equals("C"))
				return "Cash";
			if(this.ref_actual_dd_cash_chq_flg.equals("Q"))
				return "Cheque";
			else
				return "...";
		}
		return refActualDdCashChqFlgDesc;
	}
	public void setRefActualDdCashChqFlgDesc(String refActualDdCashChqFlgDesc) {
		this.refActualDdCashChqFlgDesc = refActualDdCashChqFlgDesc;
	}
	public String getRefRefundDdCashChqFlgDesc() {
		if(this.ref_refund_dd_cash_chq_flg != null)
		{
			if(this.ref_refund_dd_cash_chq_flg.equals("D"))
				return "DD";
			if(this.ref_refund_dd_cash_chq_flg.equals("C"))
				return "Cash";
			if(this.ref_refund_dd_cash_chq_flg.equals("Q"))
				return "Cheque";
			else
				return "...";
		}
		return refRefundDdCashChqFlgDesc;
	}
	public void setRefRefundDdCashChqFlgDesc(String refRefundDdCashChqFlgDesc) {
		this.refRefundDdCashChqFlgDesc = refRefundDdCashChqFlgDesc;
	}
	public String getReferenceDdCashChqFlgDesc() {
		if(this.reference_dd_cash_chq_flg != null)
		{
			if(this.reference_dd_cash_chq_flg.equals("D"))
				return "DD";
			if(this.reference_dd_cash_chq_flg.equals("C"))
				return "Cash";
			if(this.reference_dd_cash_chq_flg.equals("Q"))
				return "Cheque";
			else
				return "...";
		}
		return referenceDdCashChqFlgDesc;
	}
	public void setReferenceDdCashChqFlgDesc(String referenceDdCashChqFlgDesc) {
		this.referenceDdCashChqFlgDesc = referenceDdCashChqFlgDesc;
	}
	public String getServiceType() {
		/*String serType = "";
		if(this.ref_cfs_no != null)
		{
			serType = this.ref_cfs_no;
		}
		else if(this.ref_assessment_no != null)
		{
			serType = this.ref_assessment_no;
		}
		if(serType != null)
			return serType.substring(serType.length() - 5);
		else
			return "";*/
	    return serviceType;
	}
	public String getDummy() {
		return dummy;
	}
	public void setDummy(String dummy) {
		this.dummy = dummy;
	}
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}
	public String getRefAssDate() {
		return refAssDate;
	}
	public void setRefAssDate(String refAssDate) {
		this.refAssDate = refAssDate;
	}
	public String getRefEndsDate() {
		return refEndsDate;
	}
	public void setRefEndsDate(String refEndsDate) {
		this.refEndsDate = refEndsDate;
	}
	public String getRefRefundDate() {
		return refRefundDate;
	}
	public void setRefRefundDate(String refRefundDate) {
		this.refRefundDate = refRefundDate;
	}

	public String getRefAssInstDate() {
		return refAssInstDate;
	}
	public void setRefAssInstDate(String refAssInstDate) {
		this.refAssInstDate = refAssInstDate;
	}
	public String getRefActInstDate() {
		return refActInstDate;
	}
	public void setRefActInstDate(String refActInstDate) {
		this.refActInstDate = refActInstDate;
	}
	public String getRefRefundInstDate() {
		return refRefundInstDate;
	}
	public void setRefRefundInstDate(String refRefundInstDate) {
		this.refRefundInstDate = refRefundInstDate;
	}
	public String getRefDate() {
		return refDate;
	}
	public void setRefDate(String refDate) {
		this.refDate = refDate;
	}
	public String getRefInstDate() {
		return refInstDate;
	}
	public void setRefInstDate(String refInstDate) {
		this.refInstDate = refInstDate;
	}
	public String getExchangeDate() {
		return exchangeDate;
	}
	public void setExchangeDate(String exchangeDate) {
		this.exchangeDate = exchangeDate;
	}
	public String getMsgGenDate() {
		return msgGenDate;
	}
	public void setMsgGenDate(String msgGenDate) {
		this.msgGenDate = msgGenDate;
	}
	public String getPayRealzDate() {
		return payRealzDate;
	}
	public void setPayRealzDate(String payRealzDate) {
		this.payRealzDate = payRealzDate;
	}
	public String getPayAckRecvDate() {
		return payAckRecvDate;
	}
	public void setPayAckRecvDate(String payAckRecvDate) {
		this.payAckRecvDate = payAckRecvDate;
	}
	public String getTranSendOnDate() {
		return tranSendOnDate;
	}
	public void setTranSendOnDate(String tranSendOnDate) {
		this.tranSendOnDate = tranSendOnDate;
	}
	public String getCreatDate() {
		return creatDate;
	}
	public void setCreatDate(String creatDate) {
		this.creatDate = creatDate;
	}
	public String getModDate() {
		return ModDate;
	}
	public void setModDate(String modDate) {
		ModDate = modDate;
	}
	public String getDummyForPayModeTransfer() {
		return dummyForPayModeTransfer;
	}
	public void setDummyForPayModeTransfer(String dummyForPayModeTransfer) {
		this.dummyForPayModeTransfer = dummyForPayModeTransfer;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getCash_book_ref_no() {
		return cash_book_ref_no;
	}
	public void setCash_book_ref_no(String cash_book_ref_no) {
		this.cash_book_ref_no = cash_book_ref_no;
	}
	public String getSecond_tran_send_to_sap() {
		return second_tran_send_to_sap;
	}
	public void setSecond_tran_send_to_sap(String second_tran_send_to_sap) {
		this.second_tran_send_to_sap = second_tran_send_to_sap;
	}
	public String getSap_ref_no() {
		return sap_ref_no;
	}
	
	public void setSap_ref_no(String sap_ref_no) {
		this.sap_ref_no = sap_ref_no;
	}
	
	public Date getBill_date() {
		return bill_date;
	}
	public void setBill_date(Date bill_date) {
		this.bill_date = bill_date;
	}
	/*public String getBill_date_s() {
		return ModelUtil.dateTimeHHMMSSYYYYToString(this.bill_date);		
	}

	public void setBill_date_s(String bill_date_s) {
		this.bill_date=ModelUtil.stringToDateTimeHHMMSSYYYY(bill_date_s);	
		this.bill_date_s = bill_date_s;
	}*/
	public String getBill_date_s() {
		return bill_date_s;
	}
	public void setBill_date_s(String bill_date_s) {
		this.bill_date_s = bill_date_s;
	}
	public String getReport_type_nm() {
		return report_type_nm;
	}
	public void setReport_type_nm(String report_type_nm) {
		this.report_type_nm = report_type_nm;
	}
	public String getVessel_no_x() {
		return vessel_no_x;
	}
	public void setVessel_no_x(String vessel_no_x) {
		this.vessel_no_x = vessel_no_x;
	}
	public String getVessel_no_y() {
		return vessel_no_y;
	}
	public void setVessel_no_y(String vessel_no_y) {
		this.vessel_no_y = vessel_no_y;
	}
	public String getAgent_customer_name_desc() {
		return agent_customer_name_desc;
	}
	public void setAgent_customer_name_desc(String agent_customer_name_desc) {
		this.agent_customer_name_desc = agent_customer_name_desc;
	}
	
//added by dipika dated on 7/11/2014 as per new SOR	(CHDEdigenSBean)	
	
	public String getForeign_coastal_flag() {
		return foreign_coastal_flag;
	}
	public void setForeign_coastal_flag(String foreign_coastal_flag) {
		this.foreign_coastal_flag = foreign_coastal_flag;
	}
	// dipika 	
}
