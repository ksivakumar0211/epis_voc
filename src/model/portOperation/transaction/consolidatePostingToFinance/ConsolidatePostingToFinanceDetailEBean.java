/*********************************************************************
*
* File Name:				ConsolidatePostingToFinanceDetailEBean.java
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

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;

@Entity
@IdClass(ConsolidatePostingToFinanceDetailPK.class)
@Table(name="PO_TD_FINANCE_POST")
public class ConsolidatePostingToFinanceDetailEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String reference_no, reference_dtl_serial; /* Composite PK. */
	
	private String appl_type;
	private String document_category;
	private String appl_document_no;
	private String applicant_name;
	private String fee_amt;
	private String st_amt;
	private String edu_cess;
	private String h_edu_cess;
	private String tds_amt;
	private String tot_assess_amt;
	private String appl_card_no;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	// NON - DB Field.
	@Transient
	private String applTypeDesc;
		
	/* *****************************************
	 * Header Part 
	 * *****************************************/
	@ManyToOne
	@JoinColumns(
			{@JoinColumn(name="reference_no", insertable=false, updatable=false)}
			)
    private ConsolidatePostingToFinanceHeaderEBean consolidatePostingToFinanceHeaderEBean;
	/* *****************************************
	 * Header Part 
	 * *****************************************/
	
	public String getReference_no() {
		return reference_no;
	}
	public void setReference_no(String reference_no) {
		this.reference_no = reference_no;
	}
	public String getReference_dtl_serial() {
		return reference_dtl_serial;
	}
	public void setReference_dtl_serial(String reference_dtl_serial) {
		this.reference_dtl_serial = reference_dtl_serial;
	}
	public String getAppl_type() {
		return appl_type;
	}
	public void setAppl_type(String appl_type) {
		this.appl_type = appl_type;
	}
	public String getDocument_category() {
		return document_category;
	}
	public void setDocument_category(String document_category) {
		this.document_category = document_category;
	}
	public String getAppl_document_no() {
		return appl_document_no;
	}
	public void setAppl_document_no(String appl_document_no) {
		this.appl_document_no = appl_document_no;
	}
	public String getApplicant_name() {
		return applicant_name;
	}
	public void setApplicant_name(String applicant_name) {
		this.applicant_name = applicant_name;
	}
	public String getFee_amt() {
		return fee_amt;
	}
	public void setFee_amt(String fee_amt) {
		this.fee_amt = fee_amt;
	}
	public String getSt_amt() {
		return st_amt;
	}
	public void setSt_amt(String st_amt) {
		this.st_amt = st_amt;
	}
	public String getEdu_cess() {
		return edu_cess;
	}
	public void setEdu_cess(String edu_cess) {
		this.edu_cess = edu_cess;
	}
	public String getH_edu_cess() {
		return h_edu_cess;
	}
	public void setH_edu_cess(String h_edu_cess) {
		this.h_edu_cess = h_edu_cess;
	}
	public String getTds_amt() {
		return tds_amt;
	}
	public void setTds_amt(String tds_amt) {
		this.tds_amt = tds_amt;
	}
	public String getTot_assess_amt() {
		return tot_assess_amt;
	}
	public void setTot_assess_amt(String tot_assess_amt) {
		this.tot_assess_amt = tot_assess_amt;
	}
	public String getAppl_card_no() {
		return appl_card_no;
	}
	public void setAppl_card_no(String appl_card_no) {
		this.appl_card_no = appl_card_no;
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
	public ConsolidatePostingToFinanceHeaderEBean getConsolidatePostingToFinanceHeaderEBean() {
		return consolidatePostingToFinanceHeaderEBean;
	}
	public void setConsolidatePostingToFinanceHeaderEBean(
			ConsolidatePostingToFinanceHeaderEBean consolidatePostingToFinanceHeaderEBean) {
		this.consolidatePostingToFinanceHeaderEBean = consolidatePostingToFinanceHeaderEBean;
	}
	public String getApplTypeDesc() {
		if(this.appl_type != null)
		{
			if(this.appl_type.equals("P"))
				return "Permit";
			else if(this.appl_type.equals("L"))
				return "Gate Pass License";
			else if(this.appl_type.equals("T"))
				return "Toll";
		}
		return applTypeDesc;
	}
	public void setApplTypeDesc(String applTypeDesc) {
		this.applTypeDesc = applTypeDesc;
	}
}
