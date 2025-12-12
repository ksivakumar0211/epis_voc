/*********************************************************************
*
* File Name:				PermitApplicationApprovalVWForShowEBean.java
* Date of Creation:		    06-July-2012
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

package model.portOperation.transaction.permitApplicationApproval;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name = "PO_T_PERMIT_APPL_TR_1VW")

public class PermitApplicationApprovalVWForShowEBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String application_number; //PK
	@Temporal(TemporalType.TIMESTAMP)
	private Date application_date;
	//	FOR NON - DB Field
	@Transient
	private String application_date_s;
	private String applicant_name; 
	private String permit_category; 
	private String permit_type; 
	private String operation; 
	private String permit_area_id; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_from; 
	//	FOR NON - DB Field
	@Transient
	private String valid_from_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_till; 
	//	FOR NON - DB Field
	@Transient
	private String valid_till_s;
	private String status_flag;
	private String approval_rejection_flag;
	private String permit_document_number; 
	private String permit_amendment_number;
	
	@Transient
	private String statusFlagDesc;
	@Transient
	private String permitCategoryDesc;
	@Transient
	private String permitTypeDesc;
	@Transient
	private String modeOfOperationDesc;
	@Transient
	private String permitAreaDesc;
	@Transient
	private String appRejDesc;
	
	public String getApplication_number() {
		return application_number;
	}
	public void setApplication_number(String application_number) {
		this.application_number = application_number;
	}
	public Date getApplication_date() {
		return application_date;
	}
	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}
	public String getApplicant_name() {
		return applicant_name;
	}
	public void setApplicant_name(String applicant_name) {
		this.applicant_name = applicant_name;
	}
	public String getPermit_category() {
		return permit_category;
	}
	public void setPermit_category(String permit_category) {
		this.permit_category = permit_category;
	}
	public String getPermit_type() {
		return permit_type;
	}
	public void setPermit_type(String permit_type) {
		this.permit_type = permit_type;
	}
	public String getOperation() {
		return operation;
	}
	public void setOperation(String operation) {
		this.operation = operation;
	}
	public String getPermit_area_id() {
		return permit_area_id;
	}
	public void setPermit_area_id(String permit_area_id) {
		this.permit_area_id = permit_area_id;
	}
	public Date getValid_from() {
		return valid_from;
	}
	public void setValid_from(Date valid_from) {
		this.valid_from = valid_from;
	}
	public Date getValid_till() {
		return valid_till;
	}
	public void setValid_till(Date valid_till) {
		this.valid_till = valid_till;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getPermit_document_number() {
		return permit_document_number;
	}
	public void setPermit_document_number(String permit_document_number) {
		this.permit_document_number = permit_document_number;
	}
	public String getPermit_amendment_number() {
		return permit_amendment_number;
	}
	public void setPermit_amendment_number(String permit_amendment_number) {
		this.permit_amendment_number = permit_amendment_number;
	}
	public String getPermitCategoryDesc() {
		return permitCategoryDesc;
	}
	public void setPermitCategoryDesc(String permitCategoryDesc) {
		this.permitCategoryDesc = permitCategoryDesc;
	}
	public String getPermitTypeDesc() {
		return permitTypeDesc;
	}
	public void setPermitTypeDesc(String permitTypeDesc) {
		this.permitTypeDesc = permitTypeDesc;
	}
	public String getModeOfOperationDesc() {
		return modeOfOperationDesc;
	}
	public void setModeOfOperationDesc(String modeOfOperationDesc) {
		this.modeOfOperationDesc = modeOfOperationDesc;
	}
	public String getPermitAreaDesc() {
		return permitAreaDesc;
	}
	public void setPermitAreaDesc(String permitAreaDesc) {
		this.permitAreaDesc = permitAreaDesc;
	}
	public String getApplication_date_s() {
		application_date_s = ModelUtil.dateYYYYToString(this.application_date);
		return application_date_s;
	}
	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date = ModelUtil.stringToDateYYYY(application_date_s);
	}
	public String getValid_from_s() {
		valid_from_s = ModelUtil.dateTimeYYYYToString(this.valid_from);
		return valid_from_s;
	}
	public void setValid_from_s(String valid_from_s) {
		this.valid_from_s = valid_from_s;
		this.valid_from = ModelUtil.stringToDateTimeYYYY(valid_from_s);
	}
	public String getValid_till_s() {
		valid_till_s = ModelUtil.dateTimeYYYYToString(this.valid_till);
		return valid_till_s;
	}
	public void setValid_till_s(String valid_till_s) {
		this.valid_till_s = valid_till_s;
		this.valid_till = ModelUtil.stringToDateTimeYYYY(valid_till_s);
	}
	public String getStatusFlagDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equalsIgnoreCase("D"))
				return "Draft";
			else if(this.status_flag.equalsIgnoreCase("S"))
				return "Submit";
			else
				return "...";
		}
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	public String getApproval_rejection_flag() {
		
		return approval_rejection_flag;
	}
	public void setApproval_rejection_flag(String approval_rejection_flag) {
		this.approval_rejection_flag = approval_rejection_flag;
	}
	public String getAppRejDesc() {
		if(this.approval_rejection_flag != null)
		{
			if(this.approval_rejection_flag.equalsIgnoreCase("A"))
				return "Approved";
			else if(this.approval_rejection_flag.equalsIgnoreCase("R"))
				return "Rejected";
			else
				return "Pending";
		}
		return appRejDesc;
	}
	public void setAppRejDesc(String appRejDesc) {
		this.appRejDesc = appRejDesc;
	}
}
