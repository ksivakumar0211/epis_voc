package model.portOperation.transaction.licenseSurrender;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.transaction.licenseApplication.LicenseApplicationPK;
import model.util.ModelUtil;


@Entity
@IdClass(LicenseApplicationPK.class)
@Table(name="PO_TH_LICENSE_TR_VW126")
public class LicenseSurrenderShowViewEBean {
	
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
	
	private String surrender_flag;
	private String surrender_desc; 
	private String surrender_dt; 
//	@Temporal(TemporalType.TIMESTAMP)
//	private Date surrender_dt;
//	@Transient
//	String surrender_dt_s;
	
	private String termination_flag;
	private String termination_desc; 
	private String termination_dt; 
//	@Temporal(TemporalType.TIMESTAMP)
//	private Date termination_dt;
//	@Transient
//	String termination_dt_s;
	
	/* *****************************************
	 * Drop Down List Start
	 * *****************************************/
	@Transient
	private String surrenderDesc;
	
	public String getSurrenderDesc() {
		if(this.surrender_flag != null)
		{
			if(this.surrender_flag.equals("Y"))
				return "Surrender";	
			else 
				if(this.surrender_flag.equals("N"))
					return "Termination";
				else
					return "...";
		}
		return surrenderDesc;
	}

	public void setSurrenderDesc(String surrenderDesc) {
		this.surrenderDesc = surrenderDesc;
	}
	
	@Transient
	private String terminationDesc;
	
	public String getTerminationDesc() {
		if(this.termination_flag != null)
		{
			if(this.termination_flag.equals("Y"))
				return "Yes";	
			else 
				if(this.termination_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return terminationDesc;
	}

	public void setTerminationDesc(String terminationDesc) {
		this.terminationDesc = terminationDesc;
	}
	
	/*@Transient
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
	private String approvalDesc;
	
	public String getApprovalDesc() {
		if(this.approval_rejection_flag != null)
		{
			if(this.approval_rejection_flag.equals("A"))
				return "Approved";	
			else 
				if(this.approval_rejection_flag.equals("R"))
					return "Rejected";
				else
					if(this.approval_rejection_flag.equals("N"))
						return "Pending";
		}
		return approvalDesc;
	}

	public void setApprovalDesc(String approvalDesc) {
		this.approvalDesc = approvalDesc;
	}*/
	
	@Transient
	private String concessionDesc;
	
	public String getConcessionDesc() {
		return concessionDesc;
	}

	public void setConcessionDesc(String concessionDesc) {
		this.concessionDesc = concessionDesc;
	}
	/* *****************************************
	 * Drop Down List End
	 * *****************************************/
	
	
	// Date-field type cast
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

	/*public String getSurrender_dt_s() {
		return ModelUtil.dateYYYYToString(this.surrender_dt);		
	}

	public void setSurrender_dt_s(String surrender_dt_s) {
		this.surrender_dt=ModelUtil.stringToDateYYYY(surrender_dt_s);		
	}
	
	public String getTermination_dt_s() {
		return ModelUtil.dateYYYYToString(this.termination_dt);		
	}

	public void setTermination_dt_s(String termination_dt_s) {
		this.termination_dt=ModelUtil.stringToDateYYYY(termination_dt_s);		
	}*/
	
	///// Getter - setter methods
	
	
	public String getApplication_number() {
		return application_number;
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
	public String getParty() {
		return party;
	}
	public void setParty(String party) {
		this.party = party;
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
	public String getSurrender_flag() {
		return surrender_flag;
	}
	public void setSurrender_flag(String surrender_flag) {
		this.surrender_flag = surrender_flag;
	}
	public String getSurrender_desc() {
		return surrender_desc;
	}
	public void setSurrender_desc(String surrender_desc) {
		this.surrender_desc = surrender_desc;
	}
//	public Date getSurrender_dt() {
//		return surrender_dt;
//	}
//	public void setSurrender_dt(Date surrender_dt) {
//		this.surrender_dt = surrender_dt;
//	}
	public String getTermination_flag() {
		return termination_flag;
	}
	public void setTermination_flag(String termination_flag) {
		this.termination_flag = termination_flag;
	}
	public String getTermination_desc() {
		return termination_desc;
	}
	public void setTermination_desc(String termination_desc) {
		this.termination_desc = termination_desc;
	}
//	public Date getTermination_dt() {
//		return termination_dt;
//	}
//	public void setTermination_dt(Date termination_dt) {
//		this.termination_dt = termination_dt;
//	}

	public String getSurrender_dt() {
		return surrender_dt;
	}

	public void setSurrender_dt(String surrender_dt) {
		this.surrender_dt = surrender_dt;
	}

	public String getTermination_dt() {
		return termination_dt;
	}

	public void setTermination_dt(String termination_dt) {
		this.termination_dt = termination_dt;
	}
	
	

}
