/*********************************************************************
*
* File Name:				ConsolidatePostingToFinanceHeaderEBean.java
* Date of Creation:		    26-OCT-2012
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


package model.portOperation.transaction.consolidatePostingToFinance;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_TH_FINANCE_POST")
public class ConsolidatePostingToFinanceHeaderEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String reference_no; // PK.
	
	@Temporal(TemporalType.DATE)
	private Date reference_dt;
	// NON - DB Field
	@Transient
	String reference_dt_s;
	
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
	// NON - DB Field
	@Transient
	String reference_inst_date_s;
	
	private String appl_category;
	private String bill_no;
	private String payment_mode;
	private String agent_category;
	private String agent_customer_id;
	private String agent_customer_name;
	private String bill_to_party_id;
	private String bill_to_party_desc;
	private String service_code;
	private String sub_service_code;
	private String gl_code;
	private String type_of_transaction;
	private String zone_id;
	private String status_flag;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	//NON-DB Field
	@Transient
	private String statusFlagDesc;
	
	/* *****************************************
	 * Detail Part 
	 * *****************************************/	
	@OneToMany(mappedBy="consolidatePostingToFinanceHeaderEBean",cascade=CascadeType.ALL)
	private List<ConsolidatePostingToFinanceDetailEBean> consolidatePostingToFinanceDetails;
	
	/* *****************************************
	 * Detail Part 
	 * *****************************************/
	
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
		return ModelUtil.dateYYYYToString(this.reference_dt);
//		return reference_dt_s;
	}
	public void setReference_dt_s(String reference_dt_s) {
		this.reference_dt = ModelUtil.stringToDateYYYY(reference_dt_s);
		this.reference_dt_s = reference_dt_s;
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
		return ModelUtil.dateYYYYToString(this.reference_inst_date);
//		return reference_inst_date_s;
	}
	public void setReference_inst_date_s(String reference_inst_date_s) {
		this.reference_inst_date = ModelUtil.stringToDateYYYY(reference_inst_date_s);
		this.reference_inst_date_s = reference_inst_date_s;
	}
	public String getAppl_category() {
		return appl_category;
	}
	public void setAppl_category(String appl_category) {
		this.appl_category = appl_category;
	}
	public String getBill_no() {
		return bill_no;
	}
	public void setBill_no(String bill_no) {
		this.bill_no = bill_no;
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
	public List<ConsolidatePostingToFinanceDetailEBean> getConsolidatePostingToFinanceDetails() {
		return consolidatePostingToFinanceDetails;
	}
	public void setConsolidatePostingToFinanceDetails(
			List<ConsolidatePostingToFinanceDetailEBean> consolidatePostingToFinanceDetails) {
		this.consolidatePostingToFinanceDetails = consolidatePostingToFinanceDetails;
	}
	public String getStatusFlagDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";
			else if(this.status_flag.equals("S"))
				return "Submit";
		}
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
}// End of EBean Class.
