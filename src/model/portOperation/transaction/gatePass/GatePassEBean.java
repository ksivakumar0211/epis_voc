package model.portOperation.transaction.gatePass;


import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;

import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;



import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_GATE_PASS_TR")
public class GatePassEBean implements IAuditEBean, Serializable{
	
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String gate_pass_document_number;
	private String gate_pass_holder;
	private String contact_no;
	private String gate_pass_category;
	@Transient
	private String gatePassCategoryDesc;
	@Transient private String activeFlagDescGatepass;
	
	
	private String gate_pass_type_id;
	private String operation_code;
	private String vehicle_no;
	private String vehicle_type;
	@Transient
	private String vehicleTypeDesc;
	
	private String vehicle_agent;
	private String party_code;
	private String reg_no;
	
	private String gate_pass_area_id;
	@Transient
	private String gatePassAreaDesc;
	
	private String movement_type_id;
	private String gate_no;
	private String id_type;
	private String movement_details;
	private String gate_pass_policy_term;
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_pass_issue_date;
	@Temporal(TemporalType.TIMESTAMP)
	private Date driving_license_validity_date;
	
	@Transient
	private String driving_license_validity_date_s;
	
	/// Modified by PROSENJIT on 28.08.2012.
	private String authorized_by;
	@Temporal(TemporalType.DATE)
	private Date authorized_on;
	@Transient String authorized_on_s;
	/// End of modification.
	
	private String gate_pass_assess_number;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_pass_assess_date;
	
	//private String gate_pass_fees;
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_from;
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_till;
	@Transient String valid_till_s;
	
	private String concession_flag;
	@Transient
	private String concessionDesc;
	
	private String concession_pct;
	private String permit_no;
	private String status_flag;
	private String zone_id;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
			
	@Transient
	private String statusFlagDesc;
	
	
	/// New fields have been added by PROSENJIT on 28.08.2012,as instructed by Subhabrata da.
	private String driver_name;
	private String cleaner_name;
	private String driver_license;
	private String issueing_checkpost;
	@Transient
	private String checkPost;
	@Transient private String activeFlagDescCheckpost;
	
	private String gatepass_validity;
	@Transient
	private String gatepassValidityDesc;
	@Transient private String activeFlagDesc;	
	
	private String man_name;
	private String designation;
	private String organization_name;
	private String vip_flag;
	@Transient
	private String vipDesc;
	
	private String amt_to_be_paid;
	private String approval_letter_no;
	private String document_type;
	@Transient
	private String documentDesc;
	
	private String document_id;
	private String remarks;
	/// End of New field addition.
	
	
	//////////// Date-String type cast -by prosenjit. /////////////
	public String getAuthorized_on_s() {
		return ModelUtil.dateYYYYToString(this.authorized_on);		
	}
	public void setAuthorized_on_s(String authorized_on_s) {
		this.authorized_on = ModelUtil.stringToDate(authorized_on_s);	
		this.authorized_on_s = authorized_on_s;
	}
	public String getValid_till_s() {
		return ModelUtil.dateYYYYToString(this.valid_till);		
	}
	public void setValid_till_s(String valid_till_s) {
		this.valid_till = ModelUtil.stringToDate(valid_till_s);	
		this.valid_till_s = valid_till_s;
	}
	
	
	/* *****************************************
	 * Drop Down List Start -by Prosenjit.
	 * *****************************************/
	public String getVipDesc() {
		if(this.vip_flag != null)
		{
			if(this.vip_flag.equals("Y"))
				return "Yes";	
			else 
				if(this.vip_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return vipDesc;
	}
	public void setVipDesc(String vipDesc) {
		this.vipDesc = vipDesc;
	}
	
	public String getGatePassAreaDesc() {
		if(this.gate_pass_area_id != null)
		{
			if(this.gate_pass_area_id.equals("I"))
				return "Inside Wall";	
			else 
				if(this.gate_pass_area_id.equals("O"))
					return "Outside Wall";
				else
					return "...";
		}
		return gatePassAreaDesc;
	}
	public void setGatePassAreaDesc(String gatePassAreaDesc) {
		this.gatePassAreaDesc = gatePassAreaDesc;
	}
	
	public String getDocumentDesc() {
		if(this.document_type != null)
		{
			if(this.document_type.equals("M"))
				return "Person";	
			else 
				if(this.document_type.equals("V"))
					return "Vehicle";
				else
					return "...";
		}
		return documentDesc;
	}
	public void setDocumentDesc(String documentDesc) {
		this.documentDesc = documentDesc;
	}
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
	}
	
	/* *****************************************
	 * Drop Down List End -by Prosenjit.
	 * *****************************************/
	
	/******* One-to-one mapping for LOV added by Prosenjit on 28.08.2012. ********/
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "issueing_checkpost", insertable = false, updatable = false)
		private CheckpostViewEBean checkpostEBean;
		
		public CheckpostViewEBean getCheckpostEBean() {
			return checkpostEBean;
		}
		public void setCheckpostEBean(CheckpostViewEBean checkpostEBean) {
			this.checkpostEBean = checkpostEBean;
		}
		public String getCheckPost() {
			if (this.checkpostEBean != null)
			{
				return this.checkpostEBean.getGate_pass_category();
			}
			return checkPost;
		}
		public void setCheckPost(String checkPost) {
			this.checkPost = checkPost;
		}
		public String getActiveFlagDescCheckpost() {
			if (this.checkpostEBean != null)
			{
				return this.checkpostEBean.getActiveFlagDesc();
			}
			return activeFlagDescCheckpost;
		}
		public void setActiveFlagDescCheckpost(String activeFlagDescCheckpost) {
			this.activeFlagDescCheckpost = activeFlagDescCheckpost;
		}
		//--------
		public String getGatePassCategoryDesc() {
			if(this.gatePassCatViewEBean != null)
			{
				return this.gatePassCatViewEBean.getGate_pass_category();
			}
			return gatePassCategoryDesc;
		}
		public void setGatePassCategoryDesc(String gatePassCategoryDesc) {
			this.gatePassCategoryDesc = gatePassCategoryDesc;
		}
		public String getActiveFlagDescGatepass() {
			if (this.gatePassCatViewEBean != null)
			{
				return this.gatePassCatViewEBean.getActiveFlagDesc();
			}
			return activeFlagDescGatepass;
		}
		public void setActiveFlagDescGatepass(String activeFlagDescGatepass) {
			this.activeFlagDescGatepass = activeFlagDescGatepass;
		}
		//-------
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "gatepass_validity", insertable = false, updatable = false)
		private ValidityPassViewEBean validityPassEBean;
		
		public ValidityPassViewEBean getValidityPassEBean() {
			return validityPassEBean;
		}
		public void setValidityPassEBean(ValidityPassViewEBean validityPassEBean) {
			this.validityPassEBean = validityPassEBean;
		}
		public String getGatepassValidityDesc() {
			if (this.validityPassEBean != null)
			{
				return this.validityPassEBean.getGate_pass_category();
			}
			return gatepassValidityDesc;
		}
		public void setGatepassValidityDesc(String gatepassValidityDesc) {
			this.gatepassValidityDesc = gatepassValidityDesc;
		}
		public String getActiveFlagDesc() {
			if (this.validityPassEBean != null)
			{
				return this.validityPassEBean.getActiveFlagDesc();
			}
			return activeFlagDesc;
		}
		public void setActiveFlagDesc(String activeFlagDesc) {
			this.activeFlagDesc = activeFlagDesc;
		}
		//-----
		public String getVehicleTypeDesc() {
			if(this.vehicleViewEBean != null)
			{
				return this.vehicleViewEBean.getVeh_type();
			}
			return vehicleTypeDesc;
		}
		public void setVehicleTypeDesc(String vehicleTypeDesc) {
			this.vehicleTypeDesc = vehicleTypeDesc;
		}
	/** End of mapping by Prosenjit. **/
	
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "operation_code", insertable = false, updatable = false)
//	private ModeOfOperationEBean modeOfOperationEBean;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vehicle_type", insertable = false, updatable = false)
	private VehicleViewEBean vehicleViewEBean;
	public VehicleViewEBean getVehicleViewEBean() {
		return vehicleViewEBean;
	}
	public void setVehicleViewEBean(VehicleViewEBean vehicleViewEBean) {
		this.vehicleViewEBean = vehicleViewEBean;
	}
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "party_code", insertable = false, updatable = false)
//	private PartyCodeEBean partyCodeEBean;
	
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "gate_pass_area_id", insertable = false, updatable = false)
//	private PermitAreaVEBean permitAreaVEBean;
	
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "gate_pass_category", insertable = false, updatable = false)
	private GatePassCatViewEBean gatePassCatViewEBean;
	public GatePassCatViewEBean getGatePassCatViewEBean() {
		return gatePassCatViewEBean;
	}
	public void setGatePassCatViewEBean(GatePassCatViewEBean gatePassCatViewEBean) {
		this.gatePassCatViewEBean = gatePassCatViewEBean;
	}
	
	/* Following code has been commented by Prosenjit on 29.08.2012. */
	
//	public ModeOfOperationEBean getModeOfOperationEBean() {
//		return modeOfOperationEBean;
//	}
//	public void setModeOfOperationEBean(ModeOfOperationEBean modeOfOperationEBean) {
//		this.modeOfOperationEBean = modeOfOperationEBean;
//	}
//	
//	public PartyCodeEBean getPartyCodeEBean() {
//		return partyCodeEBean;
//	}
//	public void setPartyCodeEBean(PartyCodeEBean partyCodeEBean) {
//		this.partyCodeEBean = partyCodeEBean;
//	}
//	public PermitAreaVEBean getPermitAreaVEBean() {
//		return permitAreaVEBean;
//	}
//	public void setPermitAreaVEBean(PermitAreaVEBean permitAreaVEBean) {
//		this.permitAreaVEBean = permitAreaVEBean;
//	}
//	
//	
//	
//	
//	public String getOperationCodeDesc() {
//		if(this.modeOfOperationEBean != null)
//		{
//			return this.modeOfOperationEBean.getMode_of_operation_id();
//		}
//		return operationCodeDesc;
//	}
//	public void setOperationCodeDesc(String operationCodeDesc) {
//		this.operationCodeDesc = operationCodeDesc;
//	}
//	
//	public String getGatePassAreaDesc() {
//		if(this.permitAreaVEBean != null)
//		{
//			return this.permitAreaVEBean.getPermit_area_id();
//		}
//		return gatePassAreaDesc;
//	}
//	public void setGatePassAreaDesc(String gatePassAreaDesc) {
//		this.gatePassAreaDesc = gatePassAreaDesc;
//	}
//	public String getPartyCodeDesc() {
//		if(this.partyCodeEBean != null)
//		{
//			return this.partyCodeEBean.getParty_cd();
//		}
//		return partyCodeDesc;
//	}
//	public void setPartyCodeDesc(String partyCodeDesc) {
//		this.partyCodeDesc = partyCodeDesc;
//	}
//	public String getMovementTypeIdDesc() {
//		if(this.movement_type_id != null)
//		{
//			if(this.movement_type_id.equals("M"))
//				return "Man";
//			else
//				if(this.movement_type_id.equals("V"))
//					return "Vehicle";
//				else
//					return "...";
//		}
//		return movementTypeIdDesc;
//	}
//	public void setMovementTypeIdDesc(String movementTypeIdDesc) {
//		this.movementTypeIdDesc = movementTypeIdDesc;
//	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	public String getStatusFlagDesc() {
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
		return statusFlagDesc;
	}
	public String getGate_pass_document_number() {
		return gate_pass_document_number;
	}
	public void setGate_pass_document_number(String gate_pass_document_number) {
		this.gate_pass_document_number = gate_pass_document_number;
	}
	public String getGate_pass_holder() {
		return gate_pass_holder;
	}
	public void setGate_pass_holder(String gate_pass_holder) {
		this.gate_pass_holder = gate_pass_holder;
	}
	public String getContact_no() {
		return contact_no;
	}
	public void setContact_no(String contact_no) {
		this.contact_no = contact_no;
	}
	public String getGate_pass_category() {
		return gate_pass_category;
	}
	public void setGate_pass_category(String gate_pass_category) {
		this.gate_pass_category = gate_pass_category;
	}
	public String getGate_pass_type_id() {
		return gate_pass_type_id;
	}
	public void setGate_pass_type_id(String gate_pass_type_id) {
		this.gate_pass_type_id = gate_pass_type_id;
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
	public String getGate_pass_area_id() {
		return gate_pass_area_id;
	}
	public void setGate_pass_area_id(String gate_pass_area_id) {
		this.gate_pass_area_id = gate_pass_area_id;
	}
	public String getMovement_type_id() {
		return movement_type_id;
	}
	public void setMovement_type_id(String movement_type_id) {
		this.movement_type_id = movement_type_id;
	}
	public String getGate_no() {
		return gate_no;
	}
	public void setGate_no(String gate_no) {
		this.gate_no = gate_no;
	}
	public String getMovement_details() {
		return movement_details;
	}
	public void setMovement_details(String movement_details) {
		this.movement_details = movement_details;
	}
	public String getGate_pass_policy_term() {
		return gate_pass_policy_term;
	}
	public void setGate_pass_policy_term(String gate_pass_policy_term) {
		this.gate_pass_policy_term = gate_pass_policy_term;
	}
	public Date getGate_pass_issue_date() {
		return gate_pass_issue_date;
	}
	public void setGate_pass_issue_date(Date gate_pass_issue_date) {
		this.gate_pass_issue_date = gate_pass_issue_date;
	}
	public String getAuthorized_by() {
		return authorized_by;
	}
	public void setAuthorized_by(String authorized_by) {
		this.authorized_by = authorized_by;
	}
	public Date getAuthorized_on() {
		return authorized_on;
	}
	public void setAuthorized_on(Date authorized_on) {
		this.authorized_on = authorized_on;
	}
	public String getGate_pass_assess_number() {
		return gate_pass_assess_number;
	}
	public void setGate_pass_assess_number(String gate_pass_assess_number) {
		this.gate_pass_assess_number = gate_pass_assess_number;
	}
	public Date getGate_pass_assess_date() {
		return gate_pass_assess_date;
	}
	public void setGate_pass_assess_date(Date gate_pass_assess_date) {
		this.gate_pass_assess_date = gate_pass_assess_date;
	}
	/*public String getGate_pass_fees() {
		return gate_pass_fees;
	}
	public void setGate_pass_fees(String gate_pass_fees) {
		this.gate_pass_fees = gate_pass_fees;
	}*/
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
	public String getConcession_pct() {
		return concession_pct;
	}
	public void setConcession_pct(String concession_pct) {
		this.concession_pct = concession_pct;
	}
	public String getPermit_no() {
		return permit_no;
	}
	public void setPermit_no(String permit_no) {
		this.permit_no = permit_no;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getGate_pass_issue_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.gate_pass_issue_date);
		
	}
	public void setGate_pass_issue_date_s(String gate_pass_issue_date_s) {
		
		this.gate_pass_issue_date=ModelUtil.stringToDateTimeYYYY(gate_pass_issue_date_s);
	}
	/*public String getAuthorized_on_s() {
		return ModelUtil.dateTimeYYYYToString(this.authorized_on);
		
	}
	public void setAuthorized_on_s(String authorized_on_s) {
		this.authorized_on=ModelUtil.stringToDateTimeYYYY(authorized_on_s);
		
	}*/
	public String getGate_pass_assess_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.gate_pass_assess_date);
		
	}
	public void setGate_pass_assess_date_s(String gate_pass_assess_date_s) {
		this.gate_pass_assess_date=ModelUtil.stringToDateTimeYYYY(gate_pass_assess_date_s);
		
	}
	public String getValid_from_s() {
		return ModelUtil.dateTimeYYYYToString(this.valid_from);
		
	}
	public void setValid_from_s(String valid_from_s) {
		this.valid_from=ModelUtil.stringToDateTimeYYYY(valid_from_s);

	}
	/*public String getValid_till_s() {
		return ModelUtil.dateTimeYYYYToString(this.valid_till);
		 
	}
	public void setValid_till_s(String valid_till_s) {
		this.valid_till=ModelUtil.stringToDateTimeYYYY(valid_till_s);
		
	}*/

	public String getCreated_on_s() {
		return ModelUtil.dateTimeYYYYToString(this.created_on);
		
	}
	public void setCreated_on_s(String created_on_s) {
		this.created_on=ModelUtil.stringToDateTimeYYYY(created_on_s);
		
	}
	public String getModified_on_s() {
		return ModelUtil.dateTimeYYYYToString(this.modified_on);
		
	}
	public void setModified_on_s(String modified_on_s) {
		this.modified_on=ModelUtil.stringToDateTimeYYYY(modified_on_s);
		
	}
	
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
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
	
	
	//----------- New Get-set methods have been added by Prosenjit on 28.08.2012. ---------//
	public String getDriver_name() {
		return driver_name;
	}
	public void setDriver_name(String driver_name) {
		this.driver_name = driver_name;
	}
	public String getCleaner_name() {
		return cleaner_name;
	}
	public void setCleaner_name(String cleaner_name) {
		this.cleaner_name = cleaner_name;
	}
	public String getDriver_license() {
		return driver_license;
	}
	public void setDriver_license(String driver_license) {
		this.driver_license = driver_license;
	}
	public String getIssueing_checkpost() {
		return issueing_checkpost;
	}
	public void setIssueing_checkpost(String issueing_checkpost) {
		this.issueing_checkpost = issueing_checkpost;
	}
	public String getGatepass_validity() {
		return gatepass_validity;
	}
	public void setGatepass_validity(String gatepass_validity) {
		this.gatepass_validity = gatepass_validity;
	}
	public String getMan_name() {
		return man_name;
	}
	public void setMan_name(String man_name) {
		this.man_name = man_name;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public String getOrganization_name() {
		return organization_name;
	}
	public void setOrganization_name(String organization_name) {
		this.organization_name = organization_name;
	}
	public String getVip_flag() {
		return vip_flag;
	}
	public void setVip_flag(String vip_flag) {
		this.vip_flag = vip_flag;
	}
	public String getAmt_to_be_paid() {
		return amt_to_be_paid;
	}
	public void setAmt_to_be_paid(String amt_to_be_paid) {
		this.amt_to_be_paid = amt_to_be_paid;
	}
	public String getApproval_letter_no() {
		return approval_letter_no;
	}
	public void setApproval_letter_no(String approval_letter_no) {
		this.approval_letter_no = approval_letter_no;
	}
	public String getDocument_type() {
		return document_type;
	}
	public void setDocument_type(String document_type) {
		this.document_type = document_type;
	}
	public String getDocument_id() {
		return document_id;
	}
	public void setDocument_id(String document_id) {
		this.document_id = document_id;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	/* Added By Soumita On 24.11.2012 */
	
	public Date getDriving_license_validity_date() {
		return driving_license_validity_date;
	}
	public void setDriving_license_validity_date(Date driving_license_validity_date) {
		this.driving_license_validity_date = driving_license_validity_date;
	}
	public String getDriving_license_validity_date_s() {
		driving_license_validity_date_s=ModelUtil.dateTimeYYYYToString(this.driving_license_validity_date);
		return driving_license_validity_date_s;
	}
	public void setDriving_license_validity_date_s(
			String driving_license_validity_date_s) {
		this.driving_license_validity_date_s = driving_license_validity_date_s;
		this.driving_license_validity_date=ModelUtil.stringToDateTimeYYYY(this.driving_license_validity_date_s);
	}
	public String getId_type() {
		return id_type;
	}
	public void setId_type(String id_type) {
		this.id_type = id_type;
	}

}
