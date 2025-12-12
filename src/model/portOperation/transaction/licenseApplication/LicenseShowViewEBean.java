package model.portOperation.transaction.licenseApplication;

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

import model.util.IAuditEBean;
import model.util.ModelUtil;



@Entity
@IdClass(LicenseApplicationPK.class)
@Table(name="PO_TH_LICENSE_TR_VW")
public class LicenseShowViewEBean implements Serializable  {
	
	private static final long serialVersionUID = 1L;		
	
	@Id private String license_document_number;  
	@Id private String license_amendment_number; 				
	
	
	private String application_number; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date application_date;
	@Transient
	String application_date_s;
	
	private String applicant_name; 
	private String license_category;			
	private String license_type; 			
	private String operation; 	
	private String license_area_id;
	private String party; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_from;
	@Transient
	String valid_from_s;

	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_till;
	@Transient
	String valid_till_s;
	
	private String status_flag;
	
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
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
	public String getLicense_category() {
		return license_category;
	}
	public void setLicense_category(String license_category) {
		this.license_category = license_category;
	}
	public String getLicense_type() {
		return license_type;
	}
	public void setLicense_type(String license_type) {
		this.license_type = license_type;
	}
	public String getOperation() {
		return operation;
	}
	public void setOperation(String operation) {
		this.operation = operation;
	}
	public String getLicense_area_id() {
		return license_area_id;
	}
	public void setLicense_area_id(String license_area_id) {
		this.license_area_id = license_area_id;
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
	
	public String getApplication_date_s() {
		return ModelUtil.dateYYYYToString(this.application_date);		
	}

	public void setApplication_date_s(String application_date_s) {
		this.application_date=ModelUtil.stringToDateYYYY(application_date_s);		
	}
	
	public String getValid_from_s() {
		return ModelUtil.dateYYYYToString(this.valid_from);		
	}

	public void setValid_from_s(String valid_from_s) {
		this.valid_from=ModelUtil.stringToDateYYYY(valid_from_s);		
	}
	
	public String getValid_till_s() {
		return ModelUtil.dateYYYYToString(this.valid_till);		
	}

	public void setValid_till_s(String valid_till_s) {
		this.valid_till=ModelUtil.stringToDateYYYY(valid_till_s);		
	}
	
	public String getParty() {
		return party;
	}
	public void setParty(String party) {
		this.party = party;
	}
	
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "operation", insertable = false, updatable = false)
//	private OperationModeViewEBean operationViewEBean;
//	public OperationModeViewEBean getOperationViewEBean() {
//		return operationViewEBean;
//	}
//	public void setOperationViewEBean(OperationModeViewEBean operationViewEBean) {
//		this.operationViewEBean = operationViewEBean;
//	}
	
	
	
}
