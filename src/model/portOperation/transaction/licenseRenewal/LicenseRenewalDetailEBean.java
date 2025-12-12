package model.portOperation.transaction.licenseRenewal;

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

import model.portOperation.transaction.licenseApplication.LicenseApplicationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@IdClass(LicenseRenewalDetailPK.class)
@Table(name="PO_TD_LICENSE_TR")
public class LicenseRenewalDetailEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;		
	
	@Id private String license_renewal_number; 
	@Id private String license_document_number; 
	@Id private String license_amendment_number; 				
	
	private String ren_application_number; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ren_application_date;
	@Transient
	String ren_application_date_s;
	
	private String ren_fee_flag; 
	private String ren_assess_number; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ren_assess_date;
	@Transient
	String ren_assess_date_s;
	
	private String ren_fees;
	//@Transient private String licenseCategory;
	//@Transient private String licenseCategoryActive;	

	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_from;
	@Transient
	String valid_from_s;

	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_till;
	@Transient
	String valid_till_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ren_license_issue_date;
	@Transient
	String ren_license_issue_date_s;
	
	private String approval_rejection_flag; 
	private String rejection_reason; 
	private String approval_rejection_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date approval_rejection_date;
	@Transient
	String approval_rejection_date_s;
	
	private String status_flag; 
	private String license_closure;
	private String license_activity; 
	private String zone_id;
	
	private String created_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	/* *****************************************
	 * Header-Detail Mapping Start
	 * *****************************************/

	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="license_document_number", referencedColumnName="license_document_number", insertable=false, updatable=false),
			@JoinColumn(name="license_amendment_number", referencedColumnName="license_amendment_number", insertable=false, updatable=false)
				})
    private LicenseApplicationEBean licenseApplicationHeaderEBean;
	
	public LicenseApplicationEBean getLicenseApplicationHeaderEBean() {
		return licenseApplicationHeaderEBean;
	}
	public void setCalinfHeaderEBean(LicenseApplicationEBean licenseApplicationHeaderEBean) {
		this.licenseApplicationHeaderEBean = licenseApplicationHeaderEBean;
	}
	
	/* *******************************************
	 * Header-Detail Mapping End
	 * *******************************************/
	
	
	
	/* *****************************************
	 * Drop Down List Start
	 * *****************************************/
	@Transient
	private String statusDesc;
	
	public String getStatusDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";	
			else 
				if(this.status_flag.equals("S"))
					return "Submit";
				else
					return "...";
		}
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}
	
	@Transient
	private String appRejDesc;
	
	public String getAppRejDesc() {
		if(this.approval_rejection_flag != null)
		{
			if(this.approval_rejection_flag.equals("N"))
				return "Pending";	
			else 
				if(this.approval_rejection_flag.equals("A"))
					return "Approved";
				else 
					if(this.approval_rejection_flag.equals("R"))
						return "Rejected";
				else
					return "...";
		}
		return appRejDesc;
	}

	public void setAppRejDesc(String appRejDesc) {
		this.appRejDesc = appRejDesc;
	}
	
	/*@Transient
	private String concessionDesc;
	
	public String getConcessionDesc() {
		if(this.concession_flag != null)
		{
			if(this.concession_flag.equals("Y"))
				return "Yes";	
			else 
				if(this.concession_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return concessionDesc;
	}

	public void setConcessionDesc(String concessionDesc) {
		this.concessionDesc = concessionDesc;
	}*/
	
	
	
	/****************Date Field - String TypeCast**************************/
	
//	public String getExpected_arrival_date_s() {
//		return ModelUtil.dateTimeToString(this.expected_arrival_date);		
//	}
//
//	public void setExpected_arrival_date_s(String expected_arrival_date_s) {
//		this.expected_arrival_date=ModelUtil.stringToDateTime(expected_arrival_date_s);		
//	}
	
	/*public String getRen_application_date_s() {
		return ModelUtil.dateYYYYToString(this.ren_application_date);		
	}

	public void setRen_application_date_s(String ren_application_dateapplication_date_s) {
		this.ren_application_date=ModelUtil.stringToDateYYYY(ren_application_date_s);		
	}*/
	
	public String getValid_from_s() {
		valid_from_s = ModelUtil.dateYYYYToString(this.valid_from);	
		return valid_from_s;
	}

	public void setValid_from_s(String valid_from_s) {
		this.valid_from_s = valid_from_s;
		this.valid_from=ModelUtil.stringToDateYYYY(valid_from_s);		
	}
	
	public String getValid_till_s() {
		valid_till_s = ModelUtil.dateYYYYToString(this.valid_till);		
		return valid_till_s;
	}

	public void setValid_till_s(String valid_till_s) {
		this.valid_till_s = valid_till_s;
		this.valid_till=ModelUtil.stringToDateYYYY(valid_till_s);			
	}
	
	/*public String getRen_assess_date_s() {
		return ModelUtil.dateYYYYToString(this.ren_assess_date);		
	}

	public void setRen_assess_date_s(String ren_assess_date_s) {
		this.ren_assess_date=ModelUtil.stringToDateYYYY(ren_assess_date_s);		
	}
	
	public String getRen_license_issue_date_s() {
		return ModelUtil.dateYYYYToString(this.ren_license_issue_date);		
	}

	public void setRen_license_issue_date_s(String ren_license_issue_date_s) {
		this.ren_license_issue_date=ModelUtil.stringToDateYYYY(ren_license_issue_date_s);		
	}*/	
	
	public String getApproval_rejection_date_s() {
		return ModelUtil.dateYYYYToString(this.approval_rejection_date);		
	}

	public void setApproval_rejection_date_s(String approval_rejection_date_s) {
		this.approval_rejection_date=ModelUtil.stringToDateYYYY(approval_rejection_date_s);		
	}
	
	public String getRen_application_date_s() {
		ren_application_date_s = ModelUtil.dateYYYYToString(this.ren_application_date);		
		return ren_application_date_s;
	}

	public void setRen_application_date_s(String ren_application_date_s) {
		this.ren_application_date_s = ren_application_date_s;
		this.ren_application_date = ModelUtil.stringToDateYYYY(ren_application_date_s);		
	}
	
	/*public String getRen_application_date_s() {
		return ren_application_date_s;
	}
	public void setRen_application_date_s(String ren_application_date_s) {
		this.ren_application_date_s = ren_application_date_s;
	}*/
	public String getRen_assess_date_s() {
		return ren_assess_date_s;
	}
	public void setRen_assess_date_s(String ren_assess_date_s) {
		this.ren_assess_date_s = ren_assess_date_s;
	}
	public String getRen_license_issue_date_s() {
		return ren_license_issue_date_s;
	}
	public void setRen_license_issue_date_s(String ren_license_issue_date_s) {
		this.ren_license_issue_date_s = ren_license_issue_date_s;
	}
	//--------------- Getter-Setter methods -----------------
	public String getLicense_renewal_number() {
		return license_renewal_number;
	}
	public void setLicense_renewal_number(String license_renewal_number) {
		this.license_renewal_number = license_renewal_number;
	}
	public String getLicense_document_number() {
		return license_document_number;
	}
	public void setLicense_document_number(String license_document_number) {
		this.license_document_number = license_document_number;
	}
	public String getLicense_amendment_number() {
		return license_amendment_number;
	}
	public void setLicense_amendment_number(String license_amendment_number) {
		this.license_amendment_number = license_amendment_number;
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
	public Date getValid_till() {
		return valid_till;
	}
	public void setValid_till(Date valid_till) {
		this.valid_till = valid_till;
	}
	public Date getRen_license_issue_date() {
		return ren_license_issue_date;
	}
	public void setRen_license_issue_date(Date ren_license_issue_date) {
		this.ren_license_issue_date = ren_license_issue_date;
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
	public String getApproval_rejection_by() {
		return approval_rejection_by;
	}
	public void setApproval_rejection_by(String approval_rejection_by) {
		this.approval_rejection_by = approval_rejection_by;
	}
	public Date getApproval_rejection_date() {
		return approval_rejection_date;
	}
	public void setApproval_rejection_date(Date approval_rejection_date) {
		this.approval_rejection_date = approval_rejection_date;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getLicense_closure() {
		return license_closure;
	}
	public void setLicense_closure(String license_closure) {
		this.license_closure = license_closure;
	}
	public String getLicense_activity() {
		return license_activity;
	}
	public void setLicense_activity(String license_activity) {
		this.license_activity = license_activity;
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
	
	

}
