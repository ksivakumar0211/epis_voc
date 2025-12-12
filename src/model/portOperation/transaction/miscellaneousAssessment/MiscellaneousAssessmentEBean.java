/*********************************************************************
*
* File Name:				MiscellaneousAssessmentEBean.java
* Date of Creation:		    05-NOV-2012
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


package model.portOperation.transaction.miscellaneousAssessment;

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
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.PortAssessmentPaymentModeViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_TH_MISC_ASSESSMENT")
public class MiscellaneousAssessmentEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String misc_assessment_no; // PK.
	
	@Temporal(TemporalType.DATE)
	private Date misc_assessment_date;
	// NON-DB Field
	@Transient
	String misc_assessment_date_s;
	
	private String bill_no;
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
	// NON-DB Field
	@Transient
	String ref_assess_inst_date_s;
	
	private String payment_mode;
	private String agent_customer_id;
	private String bill_to_party_id;
	private String service_code;
	private String sub_service_code;
	private String gl_code;
	@Transient String gl_code_desc;
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "agent_code", insertable = false, updatable = false)
	@Transient private GLCodeEBean glCodeEBean;
	
	private String type_of_transaction;
	private String zone_id;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String status_flag;
	private String payment_flag;
	private String dr_cr_flag;
	private String particulars;
	
	// NON-DB Field
	@Transient
	private String statusFlagDesc,drCrFlagDesc,billToPartyIdDesc,paymentModeDesc;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="bill_to_party_id",insertable=false,updatable=false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="payment_mode",insertable=false,updatable=false)
	private PortAssessmentPaymentModeViewEBean portAssPaymentModeViewEBean;
	
	/** Transient GL Code Description has been added by Prosenjit on 20.11.2012,as instructed by Subhabrata da. **/
	public String getGl_code_desc() {
		if (this.glCodeEBean != null)
		{
			return this.glCodeEBean.getGl_description();
		}
		return gl_code_desc;
	}
	public void setGl_code_desc(String gl_code_desc) {
		this.gl_code_desc = gl_code_desc;
	}
	
	public GLCodeEBean getGlCodeEBean() {
		return glCodeEBean;
	}
	public void setGlCodeEBean(GLCodeEBean glCodeEBean) {
		this.glCodeEBean = glCodeEBean;
	}
	/** End of addition **/
	
	
	public String getMisc_assessment_no() {
		return misc_assessment_no;
	}
	public void setMisc_assessment_no(String misc_assessment_no) {
		this.misc_assessment_no = misc_assessment_no;
	}
	public Date getMisc_assessment_date() {
		return misc_assessment_date;
	}
	public void setMisc_assessment_date(Date misc_assessment_date) {
		this.misc_assessment_date = misc_assessment_date;
	}
	public String getMisc_assessment_date_s() {
		return ModelUtil.dateYYYYToString(this.misc_assessment_date);
//		return misc_assessment_date_s;
	}
	public void setMisc_assessment_date_s(String misc_assessment_date_s) {
		this.misc_assessment_date = ModelUtil.stringToDateYYYY(misc_assessment_date_s);
		this.misc_assessment_date_s = misc_assessment_date_s;
	}
	public String getBill_no() {
		return bill_no;
	}
	public void setBill_no(String bill_no) {
		this.bill_no = bill_no;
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
		return ModelUtil.dateYYYYToString(this.ref_assess_inst_date);
//		return ref_assess_inst_date_s;
	}
	public void setRef_assess_inst_date_s(String ref_assess_inst_date_s) {
		this.ref_assess_inst_date = ModelUtil.stringToDateYYYY(ref_assess_inst_date_s);
		this.ref_assess_inst_date_s = ref_assess_inst_date_s;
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
	public String getPayment_flag() {
		return payment_flag;
	}
	public void setPayment_flag(String payment_flag) {
		this.payment_flag = payment_flag;
	}
	public String getDr_cr_flag() {
		return dr_cr_flag;
	}
	public void setDr_cr_flag(String dr_cr_flag) {
		this.dr_cr_flag = dr_cr_flag;
	}	
	public String getStatusFlagDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";
			else if(this.status_flag.equals("S"))
				return "Submit";
			else
				return "...";
		}
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	public String getDrCrFlagDesc() {
		if(this.dr_cr_flag != null)
		{
			if(this.dr_cr_flag.equals("D"))
				return "Debit Note";
			else if(this.dr_cr_flag.equals("C"))
				return "Credit Note";
		}
		return drCrFlagDesc;
	}
	public void setDrCrFlagDesc(String drCrFlagDesc) {
		this.drCrFlagDesc = drCrFlagDesc;
	}
	public String getPaymentModeDesc() {
		if(this.portAssPaymentModeViewEBean != null)
		{
			return this.portAssPaymentModeViewEBean.getDescript();
		}
		return paymentModeDesc;
	}
	public void setPaymentModeDesc(String paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
	public String getBillToPartyIdDesc() {
		if(this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return billToPartyIdDesc;
	}
	public void setBillToPartyIdDesc(String billToPartyIdDesc) {
		this.billToPartyIdDesc = billToPartyIdDesc;
	}
	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}
	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}
	public PortAssessmentPaymentModeViewEBean getPortAssPaymentModeViewEBean() {
		return portAssPaymentModeViewEBean;
	}
	public void setPortAssPaymentModeViewEBean(
			PortAssessmentPaymentModeViewEBean portAssPaymentModeViewEBean) {
		this.portAssPaymentModeViewEBean = portAssPaymentModeViewEBean;
	}
	public String getParticulars() {
		return particulars;
	}
	public void setParticulars(String particulars) {
		this.particulars = particulars;
	}
}// End of EBean class.
