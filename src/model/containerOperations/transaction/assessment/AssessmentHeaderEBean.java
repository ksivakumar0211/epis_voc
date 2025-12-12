package model.containerOperations.transaction.assessment;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.PortAssessmentPaymentModeViewEBean;

@Entity
@Table(name = "CT_TH_ENDORSEMENT")
public class AssessmentHeaderEBean implements IAuditEBean, Serializable{
	
	  private static final long serialVersionUID = 1L;
	@Id
	private String assessment_no;
	private String total_assessment_amount; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date assessment_date;
	@Transient
	private String assessment_date_s;
	private String cont_log_srlno;
	private String log_sheet_no;
	private String container_no;
	private String vcn;
	private String agent_cd;
	private String agent_name;
	private String invoice_no;
	@Temporal(TemporalType.TIMESTAMP)
	private Date invoice_date;
	@Transient
	private String invoice_date_s;
	private String billing_mode_flag;
	private String currency;
	private String remarks; 
	private String edu_cess_charge;
	private String higher_edu_cess_charge;
	
	private String service_tax_amt;
	private String less_tds_amt;
	private String per_penalty;
	private String penalty_amt;
	private String grand_amt; 
	
	@Transient 
	private String expected_in_date_time_s;
	
	@Transient 
	private String expected_out_date_time_s;
	
// Ayan Start
	
	private String payment_mode;
	@Transient private String payment_mode_desc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "payment_mode", insertable = false, updatable = false)
	private PortAssessmentPaymentModeViewEBean payment;

// Ayan End
	
	public String getExpected_in_date_time_s() {
		return expected_in_date_time_s;
	}

	public void setExpected_in_date_time_s(String expected_in_date_time_s) {
		this.expected_in_date_time_s = expected_in_date_time_s;
	}

	public String getExpected_out_date_time_s() {
		return expected_out_date_time_s;
	}

	public void setExpected_out_date_time_s(String expected_out_date_time_s) {
		this.expected_out_date_time_s = expected_out_date_time_s;
	}

	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;

	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private String created_by;
	
	private String vessel_number;
	private String vessel_name;
	
	@Transient
	private String total_actual_amount,total_refund_amount;
	
	@OneToMany(mappedBy="assessmentHeaderEBeans",fetch = FetchType.EAGER,cascade=CascadeType.ALL)
	private List<AssessmentDetailEBean>   assessmentDetailEBeans;
	
	public String getAssessment_no() {
		return assessment_no;
	}

	public void setAssessment_no(String assessment_no) {
		this.assessment_no = assessment_no;
	}

	public String getTotal_assessment_amount() {
		return total_assessment_amount;
	}

	public void setTotal_assessment_amount(String total_assessment_amount) {
		this.total_assessment_amount = total_assessment_amount;
	}

	public Date getAssessment_date() {
		return assessment_date;
	}

	public void setAssessment_date(Date assessment_date) {
		this.assessment_date = assessment_date;
	}

	public String getAssessment_date_s() {
		assessment_date_s=ModelUtil.dateTimeYYYYToString(assessment_date);
		return assessment_date_s;
	}

	public void setAssessment_date_s(String assessment_date_s) {
		
		this.assessment_date_s = assessment_date_s;
		this.assessment_date=ModelUtil.stringToDateTimeYYYY(assessment_date_s);
		
	
	}

	public String getCont_log_srlno() {
		return cont_log_srlno;
	}

	public void setCont_log_srlno(String cont_log_srlno) {
		this.cont_log_srlno = cont_log_srlno;
	}

	public String getLog_sheet_no() {
		return log_sheet_no;
	}

	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getInvoice_no() {
		return invoice_no;
	}

	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}

	public Date getInvoice_date() {
		return invoice_date;
	}

	public void setInvoice_date(Date invoice_date) {
		this.invoice_date = invoice_date;
	}

	public String getInvoice_date_s() {
		return invoice_date_s;
	}

	public void setInvoice_date_s(String invoice_date_s) {
		this.invoice_date_s = invoice_date_s;
	}

	public String getBilling_mode_flag() {
		return billing_mode_flag;
	}

	public void setBilling_mode_flag(String billing_mode_flag) {
		this.billing_mode_flag = billing_mode_flag;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Override
	public String getCreated_by() {
		return created_by;
	}

	@Override
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	@Override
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

	public String getAgent_name() {
		return agent_name;
	}

	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}

	public List<AssessmentDetailEBean> getAssessmentDetailEBeans() {
		return assessmentDetailEBeans;
	}

	public void setAssessmentDetailEBeans(
			List<AssessmentDetailEBean> assessmentDetailEBeans) {
		this.assessmentDetailEBeans = assessmentDetailEBeans;
	}

	public String getVessel_number() {
		return vessel_number;
	}

	public void setVessel_number(String vessel_number) {
		this.vessel_number = vessel_number;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getTotal_actual_amount() {
		return total_actual_amount;
	}

	public void setTotal_actual_amount(String total_actual_amount) {
		this.total_actual_amount = total_actual_amount;
	}

	public String getTotal_refund_amount() {
		return total_refund_amount;
	}

	public void setTotal_refund_amount(String total_refund_amount) {
		this.total_refund_amount = total_refund_amount;
	}

	public String getService_tax_amt() {
		return service_tax_amt;
	}

	public void setService_tax_amt(String service_tax_amt) {
		this.service_tax_amt = service_tax_amt;
	}

	public String getLess_tds_amt() {
		return less_tds_amt;
	}

	public void setLess_tds_amt(String less_tds_amt) {
		this.less_tds_amt = less_tds_amt;
	}

	public String getPer_penalty() {
		return per_penalty;
	}

	public void setPer_penalty(String per_penalty) {
		this.per_penalty = per_penalty;
	}

	public String getPenalty_amt() {
		return penalty_amt;
	}

	public void setPenalty_amt(String penalty_amt) {
		this.penalty_amt = penalty_amt;
	}

	public String getGrand_amt() {
		return grand_amt;
	}

	public void setGrand_amt(String grand_amt) {
		this.grand_amt = grand_amt;
	}

	public String getEdu_cess_charge() {
		return edu_cess_charge;
	}

	public void setEdu_cess_charge(String edu_cess_charge) {
		this.edu_cess_charge = edu_cess_charge;
	}

	public String getHigher_edu_cess_charge() {
		return higher_edu_cess_charge;
	}

	public void setHigher_edu_cess_charge(String higher_edu_cess_charge) {
		this.higher_edu_cess_charge = higher_edu_cess_charge;
	}

	public String getPayment_mode() {
		return payment_mode;
	}

	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}

	public String getPayment_mode_desc() {
		if(this.payment != null)
			return this.payment.getDescript();
		return payment_mode_desc;
	}

	public void setPayment_mode_desc(String payment_mode_desc) {
		this.payment_mode_desc = payment_mode_desc;
	}

	public PortAssessmentPaymentModeViewEBean getPayment() {
		return payment;
	}

	public void setPayment(PortAssessmentPaymentModeViewEBean payment) {
		this.payment = payment;
	}
	
	
}
