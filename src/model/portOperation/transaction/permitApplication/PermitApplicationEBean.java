/*********************************************************************
*
* File Name:				PermitApplicationEBean.java
* Date of Creation:		    02-JULY-2012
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

package model.portOperation.transaction.permitApplication;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.transaction.permitRenewal.PermitRenewalEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@IdClass(PermitApplicationPK.class)
@Table(name="PO_TH_PERMIT_TR") 

public class PermitApplicationEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	
	@Id private String permit_document_number; 
	@Id private String permit_amendment_number;	//Composite PK
	
	private String application_number; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date application_date;
	//	FOR NON - DB Field
	@Transient
	private String application_date_s;
	
	private String applicant_name; 
	private String contact_no;
	private String permit_category; 
	private String permit_type_id; 
	private String operation_code; 
	private String vehicle_no; 
	private String vehicle_type; 
	private String vehicle_agent; 
	private String id_proof; 
	private String id_proof_type; 
	private String organization_name; 
	private String party_code; 
	private String reg_no; 
	private String permit_area_id; 
	private String visit_purpose; 
	private String permit_policy_term; 
	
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
	
	private String concession_flag; 
	private String concession_pct; 
	private String permit_fee_flag; 
	private String permit_assess_number;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date permit_assess_date;
	//	FOR NON - DB Field
	@Transient
	private String permit_assess_date_s;
	
	private String permit_fees; 
	private String license_document_number; 
	private String permit_card_number;
	private String permit_assess_amt; // Priyanka Added
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date permit_issue_date;
	//	FOR NON - DB Field
	@Transient
	private String permit_issue_date_s;
	
	private String approval_rejection_flag; 
	private String rejection_reason;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date approval_rejection_date;
	//	FOR NON - DB Field
	@Transient
	private String approval_rejection_date_s;
	
	private String approval_rejection_by; 
	private String surrender_flag;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date surrender_dt;
	//	FOR NON - DB Field
	@Transient
	private String surrender_dt_s;
	
	private String surrender_reason; 
	private String termination_flag; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date termination_dt;
	//	FOR NON - DB Field
	@Transient
	private String termination_dt_s;
	
	private String termination_reason; 
	private String free_flag; 
	private String status_flag; 
	private String permit_appl_closure; 
	private String permit_appl_activity; 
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
	private String consFlagDesc;
	@Transient
	private String permitCategoryDesc;
	@Transient
	private String permitTypeDesc;
	@Transient
	private String modeOfOperationDesc;
	@Transient
	private String vehTypeDesc;
	@Transient
	private String idProofTypeDesc;
	@Transient
	private String agName;
	@Transient
	private String permitAreaDesc;
	@Transient
	private String appRejDesc;
	
	//Transient field added for Permit Surrender-Termination start.
	@Transient private String trans_surndr_flag;
	@Temporal(TemporalType.TIMESTAMP)
	@Transient private Date trans_surndr_date;
	@Transient private String trans_surndr_date_s;
	@Transient private String trans_surndr_resn;
	@Transient private String surndrTermDesc;
	//Transient field added for Permit Surrender-Termination end.
	
	
	/* ***************************************************
	 * Mapping for PermitRenewalDetail Starts Here
	 * ***************************************************/
		
	@OneToMany(mappedBy="permitApplicationHdr",cascade=CascadeType.ALL)
	private List<PermitRenewalEBean> permitRenewalDtl;
	
	public List<PermitRenewalEBean> getPermitRenewalDtl() {
		return permitRenewalDtl;
	}
	public void setPermitRenewalDtl(List<PermitRenewalEBean> permitRenewalDtl) {
		this.permitRenewalDtl = permitRenewalDtl;
	}
	
	/* ****************************************************
	 * Mapping for PermitRenewalDetail Ends Here
	 * ****************************************************/
	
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
	public String getApplication_date_s() {
		application_date_s = ModelUtil.dateYYYYToString(this.application_date);
		return application_date_s;
	}
	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date = ModelUtil.stringToDateYYYY(application_date_s);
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
	public String getPermit_category() {
		return permit_category;
	}
	public void setPermit_category(String permit_category) {
		this.permit_category = permit_category;
	}
	public String getPermit_type_id() {
		return permit_type_id;
	}
	public void setPermit_type_id(String permit_type_id) {
		this.permit_type_id = permit_type_id;
	}
	public String getOperation_code() {
		return operation_code;
	}
	public void setOperation_code(String operation_code) {
		this.operation_code = operation_code;
	}
	public String getVehicle_no() {
		return vehicle_no;
	}
	public void setVehicle_no(String vehicle_no) {
		this.vehicle_no = vehicle_no;
	}
	public String getVehicle_type() {
		return vehicle_type;
	}
	public void setVehicle_type(String vehicle_type) {
		this.vehicle_type = vehicle_type;
	}
	public String getVehicle_agent() {
		return vehicle_agent;
	}
	public void setVehicle_agent(String vehicle_agent) {
		this.vehicle_agent = vehicle_agent;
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
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public String getReg_no() {
		return reg_no;
	}
	public void setReg_no(String reg_no) {
		this.reg_no = reg_no;
	}
	public String getPermit_area_id() {
		return permit_area_id;
	}
	public void setPermit_area_id(String permit_area_id) {
		this.permit_area_id = permit_area_id;
	}
	public String getVisit_purpose() {
		return visit_purpose;
	}
	public void setVisit_purpose(String visit_purpose) {
		this.visit_purpose = visit_purpose;
	}
	public String getPermit_policy_term() {
		return permit_policy_term;
	}
	public void setPermit_policy_term(String permit_policy_term) {
		this.permit_policy_term = permit_policy_term;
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
	public String getConcession_flag() {
		return concession_flag;
	}
	public void setConcession_flag(String concession_flag) {
		this.concession_flag = concession_flag;
	}
	public String getConcession_pct() {
		return concession_pct;
	}
	public void setConcession_pct(String concession_pct) {
		this.concession_pct = concession_pct;
	}
	public String getPermit_fee_flag() {
		return permit_fee_flag;
	}
	public void setPermit_fee_flag(String permit_fee_flag) {
		this.permit_fee_flag = permit_fee_flag;
	}
	public String getPermit_assess_number() {
		return permit_assess_number;
	}
	public void setPermit_assess_number(String permit_assess_number) {
		this.permit_assess_number = permit_assess_number;
	}
	public Date getPermit_assess_date() {
		return permit_assess_date;
	}
	public void setPermit_assess_date(Date permit_assess_date) {
		this.permit_assess_date = permit_assess_date;
	}
	public String getPermit_assess_date_s() {
		this.permit_assess_date_s = ModelUtil.dateYYYYToString(this.permit_assess_date);
		return permit_assess_date_s;
	}
	public void setPermit_assess_date_s(String permit_assess_date_s) {
		this.permit_assess_date_s = permit_assess_date_s;
		this.permit_assess_date = ModelUtil.stringToDateYYYY(permit_assess_date_s);
	}
	public String getPermit_fees() {
		return permit_fees;
	}
	public void setPermit_fees(String permit_fees) {
		this.permit_fees = permit_fees;
	}
	public String getLicense_document_number() {
		return license_document_number;
	}
	public void setLicense_document_number(String license_document_number) {
		this.license_document_number = license_document_number;
	}
	public String getPermit_card_number() {
		return permit_card_number;
	}
	public void setPermit_card_number(String permit_card_number) {
		this.permit_card_number = permit_card_number;
	}
	public Date getPermit_issue_date() {
		return permit_issue_date;
	}
	public void setPermit_issue_date(Date permit_issue_date) {
		this.permit_issue_date = permit_issue_date;
	}
	public String getPermit_issue_date_s() {
		this.permit_issue_date_s = ModelUtil.dateYYYYToString(this.permit_issue_date);
		return permit_issue_date_s;
	}
	public void setPermit_issue_date_s(String permit_issue_date_s) {
		this.permit_issue_date_s = permit_issue_date_s;
		this.permit_issue_date = ModelUtil.stringToDateYYYY(permit_issue_date_s);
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
		this.approval_rejection_date_s = ModelUtil.dateYYYYToString(this.approval_rejection_date);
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
	public String getSurrender_dt_s() {
		this.surrender_dt_s = ModelUtil.dateYYYYToString(this.surrender_dt);
		return surrender_dt_s;
	}
	public void setSurrender_dt_s(String surrender_dt_s) {
		this.surrender_dt_s = surrender_dt_s;
		this.surrender_dt = ModelUtil.stringToDateYYYY(surrender_dt_s);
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
	public String getTermination_dt_s() {
		this.termination_dt_s = ModelUtil.dateTimeYYYYToString(this.termination_dt);
		return termination_dt_s;
	}
	public void setTermination_dt_s(String termination_dt_s) {
		this.termination_dt_s = termination_dt_s;
		this.termination_dt = ModelUtil.stringToDateTimeYYYY(termination_dt_s);
	}
	public String getTermination_reason() {
		return termination_reason;
	}
	public void setTermination_reason(String termination_reason) {
		this.termination_reason = termination_reason;
	}
	public String getFree_flag() {
		return free_flag;
	}
	public void setFree_flag(String free_flag) {
		this.free_flag = free_flag;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getPermit_appl_closure() {
		return permit_appl_closure;
	}
	public void setPermit_appl_closure(String permit_appl_closure) {
		this.permit_appl_closure = permit_appl_closure;
	}
	public String getPermit_appl_activity() {
		return permit_appl_activity;
	}
	public void setPermit_appl_activity(String permit_appl_activity) {
		this.permit_appl_activity = permit_appl_activity;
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
			else if(this.status_flag.equalsIgnoreCase("A"))
				return "Approve";
			else
				return "...";
		}
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	public String getConsFlagDesc() {
		if(this.concession_flag != null)
		{
			if(this.concession_flag.equalsIgnoreCase("Y"))
				return "Yes";
			else if (this.concession_flag.equalsIgnoreCase("N"))
				return "No";
			else
				return "...";
		}
		return consFlagDesc;
	}
	public void setConsFlagDesc(String consFlagDesc) {
		this.consFlagDesc = consFlagDesc;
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
	public String getVehTypeDesc() {
		return vehTypeDesc;
	}
	public void setVehTypeDesc(String vehTypeDesc) {
		this.vehTypeDesc = vehTypeDesc;
	}
	public String getIdProofTypeDesc() {
		return idProofTypeDesc;
	}
	public void setIdProofTypeDesc(String idProofTypeDesc) {
		this.idProofTypeDesc = idProofTypeDesc;
	}
	public String getAgName() {
		return agName;
	}
	public void setAgName(String agName) {
		this.agName = agName;
	}
	public String getPermitAreaDesc() {
		return permitAreaDesc;
	}
	public void setPermitAreaDesc(String permitAreaDesc) {
		this.permitAreaDesc = permitAreaDesc;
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
	public String getSurrenderDesc() {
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
	public String getTrans_surndr_date_s() {
		this.trans_surndr_date_s = ModelUtil.dateYYYYToString(trans_surndr_date);
		return trans_surndr_date_s;
	}
	public void setTrans_surndr_date_s(String trans_surndr_date_s) {
		this.trans_surndr_date_s = trans_surndr_date_s;
		this.trans_surndr_date = ModelUtil.stringToDateYYYY(trans_surndr_date_s);
	}
	public String getTrans_surndr_resn() {
		return trans_surndr_resn;
	}
	public void setTrans_surndr_resn(String trans_surndr_resn) {
		this.trans_surndr_resn = trans_surndr_resn;
	}
	public String getPermit_assess_amt() {
		return permit_assess_amt;
	}
	public void setPermit_assess_amt(String permit_assess_amt) {
		this.permit_assess_amt = permit_assess_amt;
	}
	public String getSurndrTermDesc() {
		return surndrTermDesc;
	}
	public void setSurndrTermDesc(String surndrTermDesc) {
		this.surndrTermDesc = surndrTermDesc;
	}
}
