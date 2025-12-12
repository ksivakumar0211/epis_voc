/*********************************************************************
*
* File Name:				PermitRenewalEBean.java
* Date of Creation:		    09-JULY-2012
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

package model.portOperation.transaction.permitRenewal;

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

import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderEBean;
import model.portOperation.transaction.permitApplication.PermitApplicationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(PermitRenewalPK.class)
@Table(name="PO_TD_PERMIT_TR") 

public class PermitRenewalEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String permit_renewal_number; 
	@Id private String permit_document_number; 
	@Id private String permit_amendment_number;  //Composite PK
	
	private String ren_application_number;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ren_application_date;
	//	FOR NON - DB Field
	@Transient
	private String ren_application_date_s;
	
	private String ren_fee_flag; 
	private String ren_assess_number; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ren_assess_date; 
	//	FOR NON - DB Field
	@Transient
	private String ren_assess_date_s;
	
	private String ren_fees;
	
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
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ren_permit_issue_date; 
	//	FOR NON - DB Field
	@Transient
	private String ren_permit_issue_date_s;
	
	private String approval_rejection_flag;
	private String rejection_reason; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date approval_rejection_date; 
	//	FOR NON - DB Field
	@Transient
	private String approval_rejection_date_s;
	
	private String approval_rejection_by; 
	private String status_flag; 
	private String permit_closure; 
	private String permit_activity; 
	private String zone_id;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String statusFlagDesc;
	@Transient
	private String appRejDtlDesc;	
	
	/* ********************************************************************
	 * Mapping For PermitApplicationHeader with Composite PK Starts Here
	 * ********************************************************************/
	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="permit_document_number", referencedColumnName="permit_document_number", insertable=false, updatable=false),
			@JoinColumn(name="permit_amendment_number", referencedColumnName="permit_amendment_number", insertable=false, updatable=false)
				})
    private PermitApplicationEBean permitApplicationHdr;
	
	public PermitApplicationEBean getPermitApplicationHdr() {
		return permitApplicationHdr;
	}
	public void setPermitApplicationHdr(PermitApplicationEBean permitApplicationHdr) {
		this.permitApplicationHdr = permitApplicationHdr;
	}
	/* ********************************************************************
	 * Mapping For PermitApplicationHeader with Composite PK Ends Here
	 * ********************************************************************/
	
	public String getPermit_renewal_number() {
		return permit_renewal_number;
	}
	public void setPermit_renewal_number(String permit_renewal_number) {
		this.permit_renewal_number = permit_renewal_number;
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
	public String getRen_application_number() {
		return ren_application_number;
	}
	public void setRen_application_number(String ren_application_number) {
		this.ren_application_number = ren_application_number;
	}
	public Date getRen_application_date() {
		return ren_application_date;
	}
	public void setRen_application_date(Date ren_application_date) {
		this.ren_application_date = ren_application_date;
	}
	public String getRen_application_date_s() {
		ren_application_date_s = ModelUtil.dateYYYYToString(this.ren_application_date);
		return ren_application_date_s;
	}
	public void setRen_application_date_s(String ren_application_date_s) {
		this.ren_application_date_s = ren_application_date_s;
		this.ren_application_date = ModelUtil.stringToDateYYYY(ren_application_date_s);
	}
	public String getRen_fee_flag() {
		return ren_fee_flag;
	}
	public void setRen_fee_flag(String ren_fee_flag) {
		this.ren_fee_flag = ren_fee_flag;
	}
	public String getRen_assess_number() {
		return ren_assess_number;
	}
	public void setRen_assess_number(String ren_assess_number) {
		this.ren_assess_number = ren_assess_number;
	}
	public Date getRen_assess_date() {
		return ren_assess_date;
	}
	public void setRen_assess_date(Date ren_assess_date) {
		this.ren_assess_date = ren_assess_date;
	}
	public String getRen_assess_date_s() {
		ren_assess_date_s = ModelUtil.dateYYYYToString(this.ren_assess_date);
		return ren_assess_date_s;
	}
	public void setRen_assess_date_s(String ren_assess_date_s) {
		this.ren_assess_date_s = ren_assess_date_s;
		this.ren_assess_date = ModelUtil.stringToDateYYYY(ren_assess_date_s);
	}
	public String getRen_fees() {
		return ren_fees;
	}
	public void setRen_fees(String ren_fees) {
		this.ren_fees = ren_fees;
	}
	public Date getValid_from() {
		return valid_from;
	}
	public void setValid_from(Date valid_from) {
		this.valid_from = valid_from;
	}
	public String getValid_from_s() {
		valid_from_s = ModelUtil.dateTimeYYYYToString(this.valid_from);
		return valid_from_s;
	}
	public void setValid_from_s(String valid_from_s) {
		this.valid_from_s = valid_from_s;
		this.valid_from = ModelUtil.stringToDateTimeYYYY(valid_from_s);
	}
	public Date getValid_till() {
		return valid_till;
	}
	public void setValid_till(Date valid_till) {
		this.valid_till = valid_till;
	}
	public String getValid_till_s() {
		valid_till_s = ModelUtil.dateTimeYYYYToString(this.valid_till);
		return valid_till_s;
	}
	public void setValid_till_s(String valid_till_s) {
		this.valid_till_s = valid_till_s;
		this.valid_till = ModelUtil.stringToDateTimeYYYY(valid_till_s);
	}
	public Date getRen_permit_issue_date() {
		return ren_permit_issue_date;
	}
	public void setRen_permit_issue_date(Date ren_permit_issue_date) {
		this.ren_permit_issue_date = ren_permit_issue_date;
	}
	public String getRen_permit_issue_date_s() {
		return ren_permit_issue_date_s;
	}
	public void setRen_permit_issue_date_s(String ren_permit_issue_date_s) {
		this.ren_permit_issue_date_s = ren_permit_issue_date_s;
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
	public String getApproval_rejection_date_s() {
		approval_rejection_date_s = ModelUtil.dateYYYYToString(approval_rejection_date);
		return approval_rejection_date_s;
	}
	public void setApproval_rejection_date_s(String approval_rejection_date_s) {
		this.approval_rejection_date_s = approval_rejection_date_s;
		this.approval_rejection_date = ModelUtil.stringToDateYYYY(approval_rejection_date_s);
	}
	public String getApproval_rejection_by() {
		return approval_rejection_by;
	}
	public void setApproval_rejection_by(String approval_rejection_by) {
		this.approval_rejection_by = approval_rejection_by;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getPermit_closure() {
		return permit_closure;
	}
	public void setPermit_closure(String permit_closure) {
		this.permit_closure = permit_closure;
	}
	public String getPermit_activity() {
		return permit_activity;
	}
	public void setPermit_activity(String permit_activity) {
		this.permit_activity = permit_activity;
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
	public String getAppRejDtlDesc() {
		if(this.approval_rejection_flag != null)
		{
			if(this.approval_rejection_flag.equalsIgnoreCase("A"))
				return "Approved";
			else if(this.approval_rejection_flag.equalsIgnoreCase("R"))
				return "Rejected";
			else
				return "Pending";
		}
		return appRejDtlDesc;
	}
	public void setAppRejDtlDesc(String appRejDtlDesc) {
		this.appRejDtlDesc = appRejDtlDesc;
	}
}
