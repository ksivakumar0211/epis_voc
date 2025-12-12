/*********************************************************************
*
* File Name:				RentVacationApprovalShowVWEBean.java
* Date of Creation:		    04-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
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
package model.portOperation.transaction.rentVacationApproval;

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

import model.portOperation.transaction.rentVacationApplication.AllotmentOrderVWEBean95;
import model.portOperation.transaction.rentVacationApplication.RentVacationApplicationPK;

import model.util.ModelUtil;

@Entity
@IdClass(RentVacationApplicationPK.class)
@Table(name="PO_T_RENT_VAC_APP_TR_VW172")
public class RentVacationApprovalShowVWEBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String rent_vac_document_no;
	@Id private String rent_vac_amend_no;
	
	private String rent_req_document_no;
	private String rent_req_amend_no;
	private String application_no;
	
	@Temporal(TemporalType.DATE) private Date application_date;//Date
	@Transient private String application_date_s;
	
	private String applicant_name;
	private String party_name;
	private String party_code;
	private String vacation_reason;
	private String status_flag;
	@Transient String statusFlagDesc;
	private String routed_to;
	private String feedback;
	private String approval_rejection_flag;
	private String rejection_reason;
	
	@Temporal(TemporalType.DATE) private Date approval_rejection_date;//Date
	
	private String approval_rejection_by;
	private String allotment_order_no;
	
	@Temporal(TemporalType.DATE) private Date allotment_order_date;//Date
	@Transient private String allotment_order_date_s;
	
	private String vacation_flag;
	@Transient private String vacationFlagDesc;
	
	private String vacation_order_no;
	
	@Temporal(TemporalType.DATE) private Date vacation_on;//Date

	/*Getter Setters Start*/
	
	public String getRent_vac_document_no() {
		return rent_vac_document_no;
	}

	public void setRent_vac_document_no(String rent_vac_document_no) {
		this.rent_vac_document_no = rent_vac_document_no;
	}

	public String getRent_vac_amend_no() {
		return rent_vac_amend_no;
	}

	public void setRent_vac_amend_no(String rent_vac_amend_no) {
		this.rent_vac_amend_no = rent_vac_amend_no;
	}

	public String getRent_req_document_no() {
		return rent_req_document_no;
	}

	public void setRent_req_document_no(String rent_req_document_no) {
		this.rent_req_document_no = rent_req_document_no;
	}

	public String getRent_req_amend_no() {
		return rent_req_amend_no;
	}

	public void setRent_req_amend_no(String rent_req_amend_no) {
		this.rent_req_amend_no = rent_req_amend_no;
	}

	public String getApplication_no() {
		return application_no;
	}

	public void setApplication_no(String application_no) {
		this.application_no = application_no;
	}

	public Date getApplication_date() {
		return application_date;
	}

	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}

	public String getApplication_date_s() {
		return ModelUtil.dateYYYYToString(this.application_date);
	}

	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date=ModelUtil.stringToDateYYYY(application_date_s);
	}

	public String getApplicant_name() {
		return applicant_name;
	}

	public void setApplicant_name(String applicant_name) {
		this.applicant_name = applicant_name;
	}

	public String getParty_name() {
		return party_name;
	}

	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	
	public String getParty_code() {
		return party_code;
	}

	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}

	public String getVacation_reason() {
		return vacation_reason;
	}

	public void setVacation_reason(String vacation_reason) {
		this.vacation_reason = vacation_reason;
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	
	public String getStatusFlagDesc() {
		if(this.status_flag != null) {
		
			if(this.status_flag.equals("D"))
			return "Draft";
		
			if(this.status_flag.equals("S"))
			return "Submit";
		
			if(this.status_flag.equals("A"))
			return "Approved";
		
			if(this.status_flag.equals("R"))
			return "Rejected";
		
			if(this.status_flag.equals("T"))
			return "Return";
			
			if(this.status_flag.equals("N"))
			return "Pending";
		}
		return statusFlagDesc;
	}
	
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public String getRouted_to() {
		return routed_to;
	}

	public void setRouted_to(String routed_to) {
		this.routed_to = routed_to;
	}

	public String getFeedback() {
		return feedback;
	}

	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}

	public String getApproval_rejection_flag() {
		return approval_rejection_flag;
	}

	public void setApproval_rejection_flag(String approval_rejection_flag) {
		this.approval_rejection_flag = approval_rejection_flag;
	}

	public String getRejection_reason() {
		return rejection_reason;
	}

	public void setRejection_reason(String rejection_reason) {
		this.rejection_reason = rejection_reason;
	}

	public Date getApproval_rejection_date() {
		return approval_rejection_date;
	}

	public void setApproval_rejection_date(Date approval_rejection_date) {
		this.approval_rejection_date = approval_rejection_date;
	}

	public String getApproval_rejection_by() {
		return approval_rejection_by;
	}

	public void setApproval_rejection_by(String approval_rejection_by) {
		this.approval_rejection_by = approval_rejection_by;
	}

	public String getAllotment_order_no() {
		return allotment_order_no;
	}

	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}

	public Date getAllotment_order_date() {
		return allotment_order_date;
	}

	public void setAllotment_order_date(Date allotment_order_date) {
		this.allotment_order_date = allotment_order_date;
	}

	public String getAllotment_order_date_s() {
		return ModelUtil.dateYYYYToString(this.allotment_order_date);
	}
	
	public void setAllotment_order_date_s(String allotment_order_date_s) {
		this.allotment_order_date_s = allotment_order_date_s;
		this.allotment_order_date=ModelUtil.stringToDateYYYY(allotment_order_date_s);
	}

	public String getVacation_flag() {
		return vacation_flag;
	}

	public void setVacation_flag(String vacation_flag) {
		this.vacation_flag = vacation_flag;
	}

	public String getVacation_order_no() {
		return vacation_order_no;
	}
	
	public String getVacationFlagDesc() {
		if(this.vacation_flag != null) {
			
			if(this.vacation_flag.equals("Y"))
			return "Yes";
		
			if(this.vacation_flag.equals("N"))
			return "No";
		}
		return vacationFlagDesc;
	}

	public void setVacationFlagDesc(String vacationFlagDesc) {
		this.vacationFlagDesc = vacationFlagDesc;
	}

	public void setVacation_order_no(String vacation_order_no) {
		this.vacation_order_no = vacation_order_no;
	}

	public Date getVacation_on() {
		return vacation_on;
	}

	public void setVacation_on(Date vacation_on) {
		this.vacation_on = vacation_on;
	}

	/*Getter Setters End*/
	
	/*Look Up Mapping Starts*/
	
	/*For Allotment Order Lookup (starts)*/
		/*@Transient private String ALLOTMENT_ORDER_NO,ALLOTMENT_ORDER_DATE,RENT_REQ_DOCUMENT_NO,RENT_REQ_AMEND_NO,PARTY_CODE;*/
			
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "allotment_order_no", insertable = false, updatable = false)
			
			private AllotmentOrderVWEBean95 allotmentOrderVWEBean;
	/*For Allotment Order Lookup(ends)*/

	/*Look Up Mapping Ends*/		
			
   /*Look Up Getter Setters Start*/
  
	public AllotmentOrderVWEBean95 getAllotmentOrderVWEBean() {
		return allotmentOrderVWEBean;
	}

	public void setAllotmentOrderVWEBean(
		AllotmentOrderVWEBean95 allotmentOrderVWEBean) {
		this.allotmentOrderVWEBean = allotmentOrderVWEBean;
	}
	
}
