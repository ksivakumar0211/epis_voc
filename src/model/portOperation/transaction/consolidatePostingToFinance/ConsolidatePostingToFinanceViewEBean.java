/*********************************************************************
*
* File Name:				ConsolidatePostingToFinanceViewEBean.java
* Date of Creation:		    31-OCT-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent a view in a database.  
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

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="PO_CASH_POSTING_FINANCE_VW")
public class ConsolidatePostingToFinanceViewEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String appl_document_no;
	
	private String appl_type;
	private String document_category;
	private String applicant_name;
	private String fee_amt;
	private String st_amt;
	private String edu_cess;
	private String h_edu_cess;
	private String tds_amt;
	private String total_amount;
	private String appl_card_no;
	
	// NON - DB Field.
	@Transient
	private String applTypeDesc;
	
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
	public String getTotal_amount() {
		return total_amount;
	}
	public void setTotal_amount(String total_amount) {
		this.total_amount = total_amount;
	}
	public String getAppl_card_no() {
		return appl_card_no;
	}
	public void setAppl_card_no(String appl_card_no) {
		this.appl_card_no = appl_card_no;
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
