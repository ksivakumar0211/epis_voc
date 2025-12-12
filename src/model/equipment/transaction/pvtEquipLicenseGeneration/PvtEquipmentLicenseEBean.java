package model.equipment.transaction.pvtEquipLicenseGeneration;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import model.agent.master.registration.AgentRegistrationEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetEquipmentDetailEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name = "EQ_T_PRIV_EQUIP_LICENSE")
public class PvtEquipmentLicenseEBean implements Serializable, IAuditEBean {
	private static final long serialVersionUID = 1L;
	
	@Id
	private String license_id;
	private String priv_eq_lice_assm_id,fresh_renewal_flag,cfs_no,equip_vehicle_flag,agent_cd;
	private String equip_type_cd,equip_no,equip_id_no,ownership_doc_varified,doc_form_2_validity;
	private String inside_secur_wall,chargeble,license_no,equip_details,year_of_manufacture;
	private String engine_no,chasis_no,period,zone_id,income_code,amount,authorized_by;
	
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	

	@Temporal(TemporalType.TIMESTAMP)
	private Date cfs_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date insurance_valid;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date license_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date port_insp_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date license_valid_from;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date license_valid_to;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date appli_recv_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date license_issue_date;
	
	/* Rittwika Starts : Extra Field Added As Per Nirmalenduda (12-10-2012)*/
	private String safety_officer_flag;
	@Temporal(TemporalType.TIMESTAMP) private Date safety_officer_validity_date;
	@Temporal(TemporalType.TIMESTAMP) private Date form_3_validity;
	@Temporal(TemporalType.TIMESTAMP) private Date form_5_validity;
	@Temporal(TemporalType.TIMESTAMP) private Date form_6_validity;
	
	@Transient private String safety_officer_validity_date_s;
	@Transient private String form_3_validity_s;
	@Transient private String form_5_validity_s;
	@Transient private String form_6_validity_s;
	/* Rittwika Ends */

	
	//LOV for SA AGENT
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", referencedColumnName="party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	//LOV for Equipment Type
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean;
	
	// Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "license_id")
	@Transient private CargoLogSheetEquipmentDetailEBean logSheetEquipmentDetail;
	
	// Ayan End
	
	@Transient
	String cfs_date_s;
	
	@Transient
	String insurance_valid_s;
	
	@Transient
	String license_date_s;
	
	@Transient
	String port_insp_date_s;
	
	@Transient
	String license_valid_from_s;
	
	@Transient
	String license_valid_to_s;
	
	@Transient
	String appli_recv_date_s;
	
	@Transient
	String license_issue_date_s;
	
	@Transient
	String agentName;
	
	@Transient
	String equipTypeDesc;
	
	@Transient
	String freshRenewalFlagDesc;
	
	@Transient
	String ownershipDocVarifiedDesc;
	
	@Transient
	String equipVehicleFlagDesc;
	
	@Transient
	String insideSecurWallDesc;
	
	@Transient
	String chargebleDesc;
	
	@Transient
	String periodDesc;
	
	@Transient
	String dummy;
	
	@Transient
	String safetyOfficerFlagDesc;
	
	public String getDummy() {
		return "yes";
	}

	public void setDummy(String dummy) {
		this.dummy = "yes";
	}


	public String getLicense_id() {
		return license_id;
	}

	
	public void setLicense_id(String license_id) {
		this.license_id = license_id;
	}

	public String getPriv_eq_lice_assm_id() {
		return priv_eq_lice_assm_id;
	}

	public void setPriv_eq_lice_assm_id(String priv_eq_lice_assm_id) {
		this.priv_eq_lice_assm_id = priv_eq_lice_assm_id;
	}

	public String getFresh_renewal_flag() {
		return fresh_renewal_flag;
	}

	public void setFresh_renewal_flag(String fresh_renewal_flag) {
		this.fresh_renewal_flag = fresh_renewal_flag;
	}

	public String getCfs_no() {
		return cfs_no;
	}

	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}

	public String getEquip_vehicle_flag() {
		return equip_vehicle_flag;
	}

	public void setEquip_vehicle_flag(String equip_vehicle_flag) {
		this.equip_vehicle_flag = equip_vehicle_flag;
	}

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getEquip_type_cd() {
		return equip_type_cd;
	}

	public void setEquip_type_cd(String equip_type_cd) {
		this.equip_type_cd = equip_type_cd;
	}

	public String getEquip_no() {
		return equip_no;
	}

	public void setEquip_no(String equip_no) {
		this.equip_no = equip_no;
	}

	public String getEquip_id_no() {
		return equip_id_no;
	}

	public void setEquip_id_no(String equip_id_no) {
		this.equip_id_no = equip_id_no;
	}	

	public String getOwnership_doc_varified() {
		return ownership_doc_varified;
	}

	public void setOwnership_doc_varified(String ownership_doc_varified) {
		this.ownership_doc_varified = ownership_doc_varified;
	}

	public String getDoc_form_2_validity() {
		return doc_form_2_validity;
	}

	public void setDoc_form_2_validity(String doc_form_2_validity) {
		this.doc_form_2_validity = doc_form_2_validity;
	}

	public String getInside_secur_wall() {
		return inside_secur_wall;
	}

	public void setInside_secur_wall(String inside_secur_wall) {
		this.inside_secur_wall = inside_secur_wall;
	}

	public String getChargeble() {
		return chargeble;
	}

	public void setChargeble(String chargeble) {
		this.chargeble = chargeble;
	}

	public String getLicense_no() {
		return license_no;
	}

	public void setLicense_no(String license_no) {
		this.license_no = license_no;
	}

	public String getEquip_details() {
		return equip_details;
	}

	public void setEquip_details(String equip_details) {
		this.equip_details = equip_details;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getYear_of_manufacture() {
		return year_of_manufacture;
	}

	public void setYear_of_manufacture(String year_of_manufacture) {
		this.year_of_manufacture = year_of_manufacture;
	}

	public String getEngine_no() {
		return engine_no;
	}

	public void setEngine_no(String engine_no) {
		this.engine_no = engine_no;
	}

	public String getChasis_no() {
		return chasis_no;
	}

	public void setChasis_no(String chasis_no) {
		this.chasis_no = chasis_no;
	}

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public String getIncome_code() {
		return income_code;
	}

	public void setIncome_code(String income_code) {
		this.income_code = income_code;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getAuthorized_by() {
		return authorized_by;
	}

	public void setAuthorized_by(String authorized_by) {
		this.authorized_by = authorized_by;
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

	public Date getCfs_date() {
		return cfs_date;
	}

	public void setCfs_date(Date cfs_date) {
		this.cfs_date = cfs_date;
	}

	public Date getLicense_date() {
		return license_date;
	}

	public void setLicense_date(Date license_date) {
		this.license_date = license_date;
	}

	public Date getPort_insp_date() {
		return port_insp_date;
	}

	public void setPort_insp_date(Date port_insp_date) {
		this.port_insp_date = port_insp_date;
	}

	public Date getLicense_valid_from() {
		return license_valid_from;
	}

	public void setLicense_valid_from(Date license_valid_from) {
		this.license_valid_from = license_valid_from;
	}

	public Date getLicense_valid_to() {
		return license_valid_to;
	}

	public void setLicense_valid_to(Date license_valid_to) {
		this.license_valid_to = license_valid_to;
	}

	public Date getAppli_recv_date() {
		return appli_recv_date;
	}

	public void setAppli_recv_date(Date appli_recv_date) {
		this.appli_recv_date = appli_recv_date;
	}

	public Date getLicense_issue_date() {
		return license_issue_date;
	}

	public void setLicense_issue_date(Date license_issue_date) {
		this.license_issue_date = license_issue_date;
	}

	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}

	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}

	public EquipmentDetailsHeaderEBean getEquipmentDetailsHeaderEBean() {
		return equipmentDetailsHeaderEBean;
	}

	public void setEquipmentDetailsHeaderEBean(
			EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean) {
		this.equipmentDetailsHeaderEBean = equipmentDetailsHeaderEBean;
	}

	public String getAgentName() {
		if(this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getEquipTypeDesc() {
		if(this.equipmentDetailsHeaderEBean != null)
		{
			return this.equipmentDetailsHeaderEBean.getEquip_type_desc();
		}
		return equipTypeDesc;
	}

	public void setEquipTypeDesc(String equipTypeDesc) {
		this.equipTypeDesc = equipTypeDesc;
	}

	public String getFreshRenewalFlagDesc() {
		if(this.fresh_renewal_flag != null)
		{
			if(this.fresh_renewal_flag.equals("F"))
				return "Fresh";
			else 
				if(this.fresh_renewal_flag.equals("R"))
					return "Renewal";
				else
					return "";
		}
		return freshRenewalFlagDesc;
	}

	public void setFreshRenewalFlagDesc(String freshRenewalFlagDesc) {
		this.freshRenewalFlagDesc = freshRenewalFlagDesc;
	}

	public String getEquipVehicleFlagDesc() {
		if(this.equip_vehicle_flag != null)
		{
			if(this.equip_vehicle_flag.equals("E"))
				return "Equipment";
			else 
				if(this.equip_vehicle_flag.equals("V"))
					return "Vehicle";
				else
					return "...";
		}
		return equipVehicleFlagDesc;
	}

	public void setEquipVehicleFlagDesc(String equipVehicleFlagDesc) {
		this.equipVehicleFlagDesc = equipVehicleFlagDesc;
	}

	public String getInsideSecurWallDesc() {
		if(this.inside_secur_wall != null)
		{
			if(this.inside_secur_wall.equals("Y"))
				return "Yes";
			else 
				if(this.inside_secur_wall.equals("N"))
					return "No";
				else
					return "...";
		}
		return insideSecurWallDesc;
	}

	public void setInsideSecurWallDesc(String insideSecurWallDesc) {
		this.insideSecurWallDesc = insideSecurWallDesc;
	}

	public Date getInsurance_valid() {
		return insurance_valid;
	}

	public void setInsurance_valid(Date insurance_valid) {
		this.insurance_valid = insurance_valid;
	}

	public String getOwnershipDocVarifiedDesc() {
		if(this.ownership_doc_varified != null)
		{
			if(this.ownership_doc_varified.equals("Y"))
				return "Yes";
			else 
				if(this.ownership_doc_varified.equals("N"))
					return "No";
				else
					return "...";
		}
		return ownershipDocVarifiedDesc;
	}

	public void setOwnershipDocVarifiedDesc(String ownershipDocVarifiedDesc) {
		this.ownershipDocVarifiedDesc = ownershipDocVarifiedDesc;
	}

	public String getChargebleDesc() {
		if(this.chargeble != null)
		{
			if(this.chargeble.equals("Y"))
				return "Yes";
			else 
				if(this.chargeble.equals("N"))
					return "No";
				else
					return "...";
		}
		return chargebleDesc;
	}

	public void setChargebleDesc(String chargebleDesc) {
		this.chargebleDesc = chargebleDesc;
	}

	public String getPeriodDesc() {
		if(this.period != null)
		{
			if(this.period.equals("D"))
				return "Daily";
			else 
				if(this.period.equals("M"))
					return "Monthly";
				else 
					if(this.period.equals("H"))
						return "Half Yearly";
					else 
						if(this.period.equals("Y"))
							return "Yearly";
				    else
					  return "...";
		}
		return periodDesc;
	}

	public void setPeriodDesc(String periodDesc) {
		this.periodDesc = periodDesc;
	}

	public String getCfs_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.cfs_date);
	}

	public void setCfs_date_s(String cfs_date_s) {
		this.cfs_date = ModelUtil.stringToDateTimeYYYY(cfs_date_s);		
	}

	public String getInsurance_valid_s() {
		return ModelUtil.dateTimeYYYYToString(this.insurance_valid);		
	}

	public void setInsurance_valid_s(String insurance_valid_s) {
		this.insurance_valid = ModelUtil.stringToDateTimeYYYY(insurance_valid_s);
	}

	public String getLicense_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.license_date);		
	}

	public void setLicense_date_s(String license_date_s) {
		this.license_date = ModelUtil.stringToDateTimeYYYY(license_date_s);	
	}

	public String getPort_insp_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.port_insp_date);		
	}

	public void setPort_insp_date_s(String port_insp_date_s) {
		this.port_insp_date = ModelUtil.stringToDateTimeYYYY(port_insp_date_s);	
	}

	public String getLicense_valid_from_s() {
		return ModelUtil.dateTimeYYYYToString(this.license_valid_from);		
	}

	public void setLicense_valid_from_s(String license_valid_from_s) {
		this.license_valid_from = ModelUtil.stringToDateTimeYYYY(license_valid_from_s);	
	}

	public String getLicense_valid_to_s() {
		return ModelUtil.dateTimeYYYYToString(this.license_valid_to);		
	}

	public void setLicense_valid_to_s(String license_valid_to_s) {
		this.license_valid_to = ModelUtil.stringToDateTimeYYYY(license_valid_to_s);	
	}

	public String getAppli_recv_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.appli_recv_date);
	}

	public void setAppli_recv_date_s(String appli_recv_date_s) {
		this.appli_recv_date = ModelUtil.stringToDateTimeYYYY(appli_recv_date_s);
	}

	public String getLicense_issue_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.license_issue_date);		
	}

	public void setLicense_issue_date_s(String license_issue_date_s) {
		this.license_issue_date = ModelUtil.stringToDateTimeYYYY(license_issue_date_s);
	}

	public CargoLogSheetEquipmentDetailEBean getLogSheetEquipmentDetail() {
		return logSheetEquipmentDetail;
	}

	public void setLogSheetEquipmentDetail(
			CargoLogSheetEquipmentDetailEBean logSheetEquipmentDetail) {
		this.logSheetEquipmentDetail = logSheetEquipmentDetail;
	}
	
	/* Rittwika Start 12-10-2012 */
	public String getSafety_officer_flag() {
		return safety_officer_flag;
	}

	public void setSafety_officer_flag(String safety_officer_flag) {
		this.safety_officer_flag = safety_officer_flag;
	}

	public Date getSafety_officer_validity_date() {
		return safety_officer_validity_date;
	}

	public void setSafety_officer_validity_date(Date safety_officer_validity_date) {
		this.safety_officer_validity_date = safety_officer_validity_date;
	}

	public Date getForm_3_validity() {
		return form_3_validity;
	}

	public void setForm_3_validity(Date form_3_validity) {
		this.form_3_validity = form_3_validity;
	}

	public Date getForm_5_validity() {
		return form_5_validity;
	}

	public void setForm_5_validity(Date form_5_validity) {
		this.form_5_validity = form_5_validity;
	}

	public Date getForm_6_validity() {
		return form_6_validity;
	}

	public void setForm_6_validity(Date form_6_validity) {
		this.form_6_validity = form_6_validity;		
	}

	public String getSafety_officer_validity_date_s() {
		this.safety_officer_validity_date_s = ModelUtil.dateTimeYYYYToString(safety_officer_validity_date);
		return safety_officer_validity_date_s;
	}

	public void setSafety_officer_validity_date_s(
			String safety_officer_validity_date_s) {
		this.safety_officer_validity_date_s = safety_officer_validity_date_s;
		this.safety_officer_validity_date = ModelUtil.stringToDateTimeYYYY(safety_officer_validity_date_s);
	}

	public String getForm_3_validity_s() {
		this.form_3_validity_s = ModelUtil.dateTimeYYYYToString(form_3_validity);
		return form_3_validity_s;
	}

	public void setForm_3_validity_s(String form_3_validity_s) {
		this.form_3_validity_s = form_3_validity_s;
		this.form_3_validity = ModelUtil.stringToDateTimeYYYY(form_3_validity_s);
	}

	public String getForm_5_validity_s() {
		this.form_5_validity_s = ModelUtil.dateTimeYYYYToString(form_5_validity);
		return form_5_validity_s;
	}

	public void setForm_5_validity_s(String form_5_validity_s) {
		this.form_5_validity_s = form_5_validity_s;
		this.form_5_validity = ModelUtil.stringToDateTimeYYYY(form_5_validity_s);
	}

	public String getForm_6_validity_s() {
		this.form_6_validity_s = ModelUtil.dateTimeYYYYToString(form_6_validity);
		return form_6_validity_s;
	}

	public void setForm_6_validity_s(String form_6_validity_s) {
		this.form_6_validity_s = form_6_validity_s;
		this.form_6_validity = ModelUtil.stringToDateTimeYYYY(form_6_validity_s);
	}
	/* Rittwika End */

	public String getSafetyOfficerFlagDesc() {
		if(this.safety_officer_flag != null)
		{
			if(this.safety_officer_flag.equals("Y"))
				return "Yes";
			else 
				if(this.safety_officer_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return safetyOfficerFlagDesc;
	}

	public void setSafetyOfficerFlagDesc(String safetyOfficerFlagDesc) {
		this.safetyOfficerFlagDesc = safetyOfficerFlagDesc;
	}
	
	
}
