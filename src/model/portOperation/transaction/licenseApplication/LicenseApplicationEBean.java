package model.portOperation.transaction.licenseApplication;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.transaction.licenseRenewal.LicenseRenewalDetailEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@IdClass(LicenseApplicationPK.class)
@Table(name="PO_TH_LICENSE_TR")
public class LicenseApplicationEBean implements IAuditEBean, Serializable 
{
	private static final long serialVersionUID = 1L;		
	
	@Id private String license_document_number; 
	@Id private String license_amendment_number; 				
	
	private String application_number; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date application_date;
	@Transient
	String application_date_s;
	
	private String applicant_name; 
	private String contact_no; 
	private String license_category;
	@Transient private String licenseCategory;
	@Transient private String licenseCategoryActive;
	
	private String license_type_id; 
	@Transient private String licenseTypeId;		
	@Transient private String licenseTypeIdActive;
	
	private String id_proof; 	
	private String id_proof_type; 
	@Transient private String locationName;
	@Transient private String locationNameActive;
	
	private String organization_name; 
	private String reg_no;
	
	private String party_code; 
	@Transient private String agentName;
	@Transient private String agentNameActive;
	
	private String license_area_id; 
	@Transient private String permitArea;
	@Transient private String permitAreaActive;
	
	private String operation_code; 
	@Transient private String locationName2;
	@Transient private String locationName2Active;
	
	private String license_purpose; 
	private String license_policy_term; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_from;
	@Transient
	String valid_from_s;

	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_till;
	@Transient
	String valid_till_s;
	
	private String concession_pct; 
	private String concession_flag; 
	private String license_fee_flag;
	private String license_assess_number;
		
	@Temporal(TemporalType.TIMESTAMP)
	private Date license_assess_date;
	@Transient
	String license_assess_date_s;
	
	private String license_fees; 
	private String license_card_number; 
	private String license_assess_amt; // Priyanka Added
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date license_issue_date;
	@Transient
	String license_issue_date_s;

	private String approval_rejection_flag; 
	private String rejection_reason; 
	private String approval_rejection_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date approval_rejection_date;
	@Transient
	String approval_rejection_date_s;
	
	private String surrender_flag; 
	private String surrender_reason;
	@Temporal(TemporalType.TIMESTAMP)
	private Date surrender_dt;
	@Transient
	String surrender_dt_s;
		
	private String termination_flag; 
	private String termination_reason; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date termination_dt;
	@Transient
	String termination_dt_s;
	
					 	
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
	
	///Transient field added for License Surrender-Termination start.
		@Transient String trans_surndr_flag;
		@Temporal(TemporalType.TIMESTAMP)
		@Transient private Date trans_surndr_date;
		@Transient
		String trans_surndr_date_s;
		
		@Transient String trans_surndr_resn;
		@Transient
		private String surndrTermDesc;
	///Transient field added for License Surrender-Termination end.
	
	/* *****************************************
	 * Header-Detail Mapping Start
	 * *****************************************/

		@OneToMany(mappedBy="licenseApplicationHeaderEBean",cascade=CascadeType.ALL)
		private List<LicenseRenewalDetailEBean> licenseRenewalDetailEBean;
		
		
		public List<LicenseRenewalDetailEBean> getLicenseRenewalDetailEBean() {
			return licenseRenewalDetailEBean;
		}
		public void setLicenseRenewalDetailEBean(List<LicenseRenewalDetailEBean> licenseRenewalDetailEBean) {
			this.licenseRenewalDetailEBean = licenseRenewalDetailEBean;
		}
		
	/* *******************************************
	 * Header-Detail Mapping End
	 * *******************************************/
	
	
	
	/************ One-to-One mapping start **************/
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "license_category", insertable = false, updatable = false)
	private LicenseCategoryViewEBean licenseCatViewEBean;			
	public LicenseCategoryViewEBean getLicenseCatViewEBean() {
		return licenseCatViewEBean;
	}
	public void setLicenseCatViewEBean(LicenseCategoryViewEBean licenseCatViewEBean) {
		this.licenseCatViewEBean = licenseCatViewEBean;
	}
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "license_type_id", insertable = false, updatable = false)
	private LicenseTypeViewEBean licenseTypeViewEBean;		
	public LicenseTypeViewEBean getLicenseTypeViewEBean() {
		return licenseTypeViewEBean;
	}
	public void setLicenseTypeViewEBean(LicenseTypeViewEBean licenseTypeViewEBean) {
		this.licenseTypeViewEBean = licenseTypeViewEBean;
	}
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "id_proof_type", insertable = false, updatable = false)
	private IdProofViewEBean60 idProofViewEBean60;		
	public IdProofViewEBean60 getIdProofViewEBean60() {
		return idProofViewEBean60;
	}
	public void setIdProofViewEBean60(IdProofViewEBean60 locationViewEBean) {
		this.idProofViewEBean60 = locationViewEBean;
	}
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_code", insertable = false, updatable = false)
	private PartyView1EBean59 partyViewEBean;
	public PartyView1EBean59 getPartyViewEBean() {
		return partyViewEBean;
	}
	public void setPartyViewEBean(PartyView1EBean59 partyViewEBean) {
		this.partyViewEBean = partyViewEBean;
	}
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "license_area_id", insertable = false, updatable = false)
	private PermitAreaView1EBean62 permitViewEBean;
	public PermitAreaView1EBean62 getPermitViewEBean() {
		return permitViewEBean;
	}
	public void setPermitViewEBean(PermitAreaView1EBean62 permitViewEBean) {
		this.permitViewEBean = permitViewEBean;
	}
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "operation_code", insertable = false, updatable = false)
	private OperationModeViewEBean61 operationViewEBean;
	public OperationModeViewEBean61 getOperationViewEBean() {
		return operationViewEBean;
	}
	public void setOperationViewEBean(OperationModeViewEBean61 operationViewEBean) {
		this.operationViewEBean = operationViewEBean;
	}

	/************ One-to-One mapping end **************/
	
	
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
					if(this.status_flag.equals("A"))
						return "Approve";
				else
					return "...";
		}
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}
	
	@Transient
	private String concessionDesc;
	
	public String getConcessionDesc() {
		if(this.concession_flag != null)
		{
			if(this.concession_flag.equals("S"))
				return "--Select--";
			else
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
	}
	
	
	
	/*public String getSurrenderDesc() {
		if(this.trans_surndr_flag != null)
		{
			if(this.trans_surndr_flag.equals("S"))
				return "Surrender";	
			else 
				if(this.trans_surndr_flag.equals("T"))
					return "Termination";
				else
					return "...";
		}
		return surndrTermDesc;
	}

	public void setSurrenderDesc(String surndrTermDesc) {
		this.surndrTermDesc = surndrTermDesc;
	}*/
	
	/*@Transient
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
	}*/
	/* *****************************************
	 * Drop Down List End
	 * *****************************************/
	
	
	
	
	/****************Date Field - String TypeCast**************************/
	
//	public String getExpected_arrival_date_s() {
//		return ModelUtil.dateTimeToString(this.expected_arrival_date);		
//	}
//
//	public void setExpected_arrival_date_s(String expected_arrival_date_s) {
//		this.expected_arrival_date=ModelUtil.stringToDateTime(expected_arrival_date_s);		
//	}
	
	public String getTrans_surndr_date_s() {
		return ModelUtil.dateYYYYToString(this.trans_surndr_date);		
	}

	public void setTrans_surndr_date_s(String trans_surndr_date_s) {
		this.trans_surndr_date=ModelUtil.stringToDateYYYY(trans_surndr_date_s);		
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
	
	public String getSurrender_dt_s() {
		return ModelUtil.dateYYYYToString(this.surrender_dt);		
	}

	public void setSurrender_dt_s(String surrender_dt_s) {
		this.surrender_dt=ModelUtil.stringToDateYYYY(surrender_dt_s);		
	}
	
	public String getTermination_dt_s() {
		return ModelUtil.dateYYYYToString(this.termination_dt);		
	}

	public void setTermination_dt_s(String termination_s) {
		this.termination_dt=ModelUtil.stringToDateYYYY(termination_s);		
	}
	
	public String getLicense_assess_date_s() {
		return ModelUtil.dateYYYYToString(this.license_assess_date);		
	}

	public void setLicense_assess_date_s(String license_assess_date_s) {
		this.license_assess_date=ModelUtil.stringToDateYYYY(license_assess_date_s);		
	}
	
	public String getLicense_issue_date_s() {
		return ModelUtil.dateYYYYToString(this.license_issue_date);		
	}

	public void setLicense_issue_date_s(String license_issue_date_s) {
		this.license_issue_date=ModelUtil.stringToDateYYYY(license_issue_date_s);		
	}
	
	public String getApproval_rejection_date_s() {
		return ModelUtil.dateYYYYToString(this.approval_rejection_date);		
	}

	public void setApproval_rejection_date_s(String approval_rejection_date_s) {
		this.approval_rejection_date=ModelUtil.stringToDateYYYY(approval_rejection_date_s);		
	}
	
	
	/////////////// Get-set methods start for Transient LOV fields //////////////
		
	public String getLicenseCategory() {
		if (this.licenseCatViewEBean != null)
		{
			return this.licenseCatViewEBean.getLicense_category();
		}
		return licenseCategory;
	}
	public void setLicenseCategory(String licenseCategory) {
		this.licenseCategory = licenseCategory;
	}	
	public String getLicenseCategoryActive() {
		if (this.licenseCatViewEBean != null)
		{
			return this.licenseCatViewEBean.getActive_flag();
		}
		return licenseCategoryActive;
	}
	public void setLicenseCategoryActive(String licenseCategoryActive) {
		this.licenseCategoryActive = licenseCategoryActive;
	}	
	//----------------------------------------------
	public String getLicenseTypeId() {
		if (this.licenseTypeViewEBean != null)
		{
			return this.licenseTypeViewEBean.getLicense_type();
		}
		return licenseTypeId;
	}
	public void setLicenseTypeId(String licenseTypeId) {
		this.licenseTypeId = licenseTypeId;
	}	
	public String getLicenseTypeIdActive() {
		if (this.licenseTypeViewEBean != null)
		{
			return this.licenseTypeViewEBean.getActive_flag();
		}
		return licenseTypeIdActive;
	}
	public void setLicenseTypeIdActive(String licenseTypeIdActive) {
		this.licenseTypeIdActive = licenseTypeIdActive;
	}	
	//----------------------------------------------	
	public String getLocationName() {
		if (this.idProofViewEBean60 != null)
		{
			return this.idProofViewEBean60.getId_proof();
		}
		return locationName;
	}
	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}	
	public String getLocationNameActive() {
		if (this.idProofViewEBean60 != null)
		{
			return this.idProofViewEBean60.getActive_flag();
		}
		return locationNameActive;
	}
	public void setLocationNameActive(String locationNameActive) {
		this.locationNameActive = locationNameActive;
	}
	//----------------------------------------------	
	public String getAgentName() {
		if (this.partyViewEBean != null)
		{
			return this.partyViewEBean.getAgent_nm();
		}
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}		
	public String getAgentNameActive() {
		if (this.partyViewEBean != null)
		{
			return this.partyViewEBean.getActive_flag();
		}
		return agentNameActive;
	}
	public void setAgentNameActive(String agentNameActive) {
		this.agentNameActive = agentNameActive;
	}	
	//----------------------------------------------	
	public String getPermitArea() {
		if (this.permitViewEBean != null)
		{
			return this.permitViewEBean.getPermit_area();
		}
		return permitArea;
	}
	public void setPermitArea(String permitArea) {
		this.permitArea = permitArea;
	}		
	public String getPermitAreaActive() {
		if (this.permitViewEBean != null)
		{
			return this.permitViewEBean.getActive_flag();
		}
		return permitAreaActive;
	}
	public void setPermitAreaActive(String permitAreaActive) {
		this.permitAreaActive = permitAreaActive;
	}	
	//----------------------------------------------	
	public String getLocationName2() {
		if (this.operationViewEBean != null)
		{
			return this.operationViewEBean.getMode_of_operation();
		}
		return locationName2;
	}
	public void setLocationName2(String locationName2) {
		this.locationName2 = locationName2;
	}	
	public String getLocationName2Active() {
		if (this.operationViewEBean != null)
		{
			return this.operationViewEBean.getActive_flag();
		}
		return locationName2Active;
	}
	public void setLocationName2Active(String locationName2Active) {
		this.locationName2Active = locationName2Active;
	}
	
	/////////////// Get-set methods END for Transient LOV fields //////////////
	
	
	//--------------- Getter-Setter methods -----------------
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
	public String getContact_no() {
		return contact_no;
	}
	public void setContact_no(String contact_no) {
		this.contact_no = contact_no;
	}
	public String getLicense_category() {
		return license_category;
	}
	public void setLicense_category(String license_category) {
		this.license_category = license_category;
	}
	public String getLicense_type_id() {
		return license_type_id;
	}
	public void setLicense_type_id(String license_type_id) {
		this.license_type_id = license_type_id;
	}
	public String getId_proof() {
		return id_proof;
	}
	public void setId_proof(String id_proof) {
		this.id_proof = id_proof;
	}
	public String getId_proof_type() {
		return id_proof_type;
	}
	public void setId_proof_type(String id_proof_type) {
		this.id_proof_type = id_proof_type;
	}
	public String getOrganization_name() {
		return organization_name;
	}
	public void setOrganization_name(String organization_name) {
		this.organization_name = organization_name;
	}
	public String getReg_no() {
		return reg_no;
	}
	public void setReg_no(String reg_no) {
		this.reg_no = reg_no;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public String getLicense_area_id() {
		return license_area_id;
	}
	public void setLicense_area_id(String license_area_id) {
		this.license_area_id = license_area_id;
	}
	public String getOperation_code() {
		return operation_code;
	}
	public void setOperation_code(String operation_code) {
		this.operation_code = operation_code;
	}
	public String getLicense_purpose() {
		return license_purpose;
	}
	public void setLicense_purpose(String license_purpose) {
		this.license_purpose = license_purpose;
	}
	public String getLicense_policy_term() {
		return license_policy_term;
	}
	public void setLicense_policy_term(String license_policy_term) {
		this.license_policy_term = license_policy_term;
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
	public String getConcession_flag() {
		return concession_flag;
	}
	public void setConcession_flag(String concession_flag) {
		this.concession_flag = concession_flag;
	}
	public String getSurrender_flag() {
		return surrender_flag;
	}
	public void setSurrender_flag(String surrender_flag) {
		this.surrender_flag = surrender_flag;
	}
	public Date getSurrender_dt() {
		return surrender_dt;
	}
	public void setSurrender_dt(Date surrender_dt) {
		this.surrender_dt = surrender_dt;
	}
	public String getSurrender_reason() {
		return surrender_reason;
	}
	public void setSurrender_reason(String surrender_reason) {
		this.surrender_reason = surrender_reason;
	}
	public String getTermination_flag() {
		return termination_flag;
	}
	public void setTermination_flag(String termination_flag) {
		this.termination_flag = termination_flag;
	}
	public Date getTermination_dt() {
		return termination_dt;
	}
	public void setTermination_dt(Date termination_dt) {
		this.termination_dt = termination_dt;
	}
	public String getApproval_rejection_by() {
		return approval_rejection_by;
	}
	public void setApproval_rejection_by(String approval_rejection_by) {
		this.approval_rejection_by = approval_rejection_by;
	}
	public String getConcession_pct() {
		return concession_pct;
	}
	public void setConcession_pct(String concession_pct) {
		this.concession_pct = concession_pct;
	}
	public String getLicense_fee_flag() {
		return license_fee_flag;
	}
	public void setLicense_fee_flag(String license_fee_flag) {
		this.license_fee_flag = license_fee_flag;
	}
	public String getLicense_assess_number() {
		return license_assess_number;
	}
	public void setLicense_assess_number(String license_assess_number) {
		this.license_assess_number = license_assess_number;
	}
	public Date getLicense_assess_date() {
		return license_assess_date;
	}
	public void setLicense_assess_date(Date license_assess_date) {
		this.license_assess_date = license_assess_date;
	}
	public String getLicense_fees() {
		return license_fees;
	}
	public void setLicense_fees(String license_fees) {
		this.license_fees = license_fees;
	}
	public String getLicense_card_number() {
		return license_card_number;
	}
	public void setLicense_card_number(String license_card_number) {
		this.license_card_number = license_card_number;
	}
	public Date getLicense_issue_date() {
		return license_issue_date;
	}
	public void setLicense_issue_date(Date license_issue_date) {
		this.license_issue_date = license_issue_date;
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
	public String getTermination_reason() {
		return termination_reason;
	}
	public void setTermination_reason(String termination_reason) {
		this.termination_reason = termination_reason;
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
	public String getTrans_surndr_flag() {
		return trans_surndr_flag;
	}
	public void setTrans_surndr_flag(String trans_surndr_flag) {
		this.trans_surndr_flag = trans_surndr_flag;
	}
	public Date getTrans_surndr_date() {
		return trans_surndr_date;
	}
	public void setTrans_surndr_date(Date trans_surndr_date) {
		this.trans_surndr_date = trans_surndr_date;
	}
	public String getTrans_surndr_resn() {
		return trans_surndr_resn;
	}
	public void setTrans_surndr_resn(String trans_surndr_resn) {
		this.trans_surndr_resn = trans_surndr_resn;
	}
	public String getSurndrTermDesc() {
		return surndrTermDesc;
	}
	public void setSurndrTermDesc(String surndrTermDesc) {
		this.surndrTermDesc = surndrTermDesc;
	}
	public String getLicense_assess_amt() {
		return license_assess_amt;
	}
	public void setLicense_assess_amt(String license_assess_amt) {
		this.license_assess_amt = license_assess_amt;
	}
	
	
	
	
}