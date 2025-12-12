package model.equipment.application.privateEquipmentApplication;

import java.io.Serializable;
import java.util.Date;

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
import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@Table(name = "EQ_T_PRIV_EQUIP_OPR_APPLI")
public class PvtEqOperationApplicationEBean implements Serializable, IAuditEBean {
	private static final long serialVersionUID = 1L;
	
	@Id
	private String appl_id;
	
	private String applicant_name,agent_cd,equip_id_no,equip_details,zone_id,status,prev_license_id,equip_no,agent_category;	
	private String equip_type_cd,approver_id,rejection_reason,fresh_renewal_flag,period,no_of_period,inside_secur_wall;
	
	/* Rittwika Start:Extra Fields added as per Subhojit Saha */
	
	private String  year_of_manufacture;
	private String engine_no;
	private String chasis_no;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date insurance_valid;
	
	// Added on 02-SEP-2013
	
	@Temporal(TemporalType.DATE)
	private Date fitness_certificate_validity;
	
	@Temporal(TemporalType.DATE)
	private Date road_tax_validity;
	
	//	FOR NON - DB Field
	@Transient
	private String insurance_valid_s;	
	private String license_no;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date license_date;
	//	FOR NON - DB Field
	@Transient
	private String license_date_s;
	@Temporal(TemporalType.TIMESTAMP)
	private Date form_2_validity;
	//	FOR NON - DB Field
	@Transient
	private String form_2_validity_s;
	/* Rittwika End */	
	
	/* Rittwika Starts : Extra Field Added As Per Nirmalenduda (11-10-2012)*/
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
	
	// Addded on 02-SEP_2013
	@Transient private String fitness_certificate_validity_s;
	@Transient private String road_tax_validity_s;

	@Temporal(TemporalType.TIMESTAMP)
	private Date application_date;	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date appli_apprv_date;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	String application_date_s;
	
	@Transient
	String appli_apprv_date_s;
	
	@Transient
	String agentName;
	
	@Transient
	String equipTypeDesc;
	
	@Transient
	String freshRenewalFlagDesc;
	
	@Transient
	private String statusDesc;
	
	@Transient
	String insideSecurWallDesc;
	
	@Transient
	String periodDesc;
	
	//LOV for SA AGENT
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", referencedColumnName="party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	//LOV for Equipment Type
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean;
	
	/* Rittwika Start 12-10-2012 */
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "appl_id", referencedColumnName="appl_id", insertable = false, updatable = false)
	private PvtEqLicenseAssessmentEBean pvtEqLicenseEBean;
	
	/* Rittwika End */
	public String getAppl_id() {
		return appl_id;
	}

	public void setAppl_id(String appl_id) {
		this.appl_id = appl_id;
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

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getEquip_id_no() {
		return equip_id_no;
	}

	public void setEquip_id_no(String equip_id_no) {
		this.equip_id_no = equip_id_no;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getApprover_id() {
		return approver_id;
	}

	public void setApprover_id(String approver_id) {
		this.approver_id = approver_id;
	}

	public String getRejection_reason() {
		return rejection_reason;
	}

	public void setRejection_reason(String rejection_reason) {
		this.rejection_reason = rejection_reason;
	}

	public String getFresh_renewal_flag() {
		return fresh_renewal_flag;
	}

	public void setFresh_renewal_flag(String fresh_renewal_flag) {
		this.fresh_renewal_flag = fresh_renewal_flag;
	}

	public Date getAppli_apprv_date() {
		return appli_apprv_date;
	}

	public void setAppli_apprv_date(Date appli_apprv_date) {
		this.appli_apprv_date = appli_apprv_date;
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

	public String getAppli_apprv_date_s() {
		return ModelUtil.dateTimeToString(this.appli_apprv_date);
	}

	public void setAppli_apprv_date_s(String appli_apprv_date_s) {
		this.appli_apprv_date = ModelUtil.stringToDateTime(appli_apprv_date_s);			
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
				return "FRESH";
			else 
				if(this.fresh_renewal_flag.equals("R"))
					return "RENEWAL";
				else
					return "...";
		}
		
		return freshRenewalFlagDesc;
	}

	public void setFreshRenewalFlagDesc(String freshRenewalFlagDesc) {
		this.freshRenewalFlagDesc = freshRenewalFlagDesc;
	}

	public String getEquip_type_cd() {
		return equip_type_cd;
	}

	public void setEquip_type_cd(String equip_type_cd) {
		this.equip_type_cd = equip_type_cd;
	}

	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}

	public void setAgentRegistrationEBean(AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}

	public EquipmentDetailsHeaderEBean getEquipmentDetailsHeaderEBean() {
		return equipmentDetailsHeaderEBean;
	}

	public void setEquipmentDetailsHeaderEBean(
			EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean) {
		this.equipmentDetailsHeaderEBean = equipmentDetailsHeaderEBean;
	}

	public String getApplication_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.application_date);		
	}

	public void setApplication_date_s(String application_date_s) {
		this.application_date = ModelUtil.stringToDateTimeYYYY(application_date_s);
	}
	
	public String getStatusDesc() {		
		if(this.status != null)
		{
			if(this.status.equals("S"))
				return "SUBMIT";
			else if(this.status.equals("D"))
				return "DRAFT";
			else if(this.status.equals("A"))
				return "APPROVE";
			else if(this.status.equals("R"))
				return "REJECT";			
			else if(this.status.equals("C"))
				return "CANCELLED";			
			else
				return "...";
		}
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public String getNo_of_period() {
		return no_of_period;
	}

	public void setNo_of_period(String no_of_period) {
		this.no_of_period = no_of_period;
	}

	public String getInside_secur_wall() {
		return inside_secur_wall;
	}

	public void setInside_secur_wall(String inside_secur_wall) {
		this.inside_secur_wall = inside_secur_wall;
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

	public String getPrev_license_id() {
		return prev_license_id;
	}

	public void setPrev_license_id(String prev_license_id) {
		this.prev_license_id = prev_license_id;
	}
	/*Rittwika Start*/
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

	public Date getInsurance_valid() {
		return insurance_valid;
	}

	public void setInsurance_valid(Date insurance_valid) {
		this.insurance_valid = insurance_valid;
	}

	public String getInsurance_valid_s() {
		this.insurance_valid_s = ModelUtil.dateTimeYYYYToString(insurance_valid);
		return insurance_valid_s;
	}

	public void setInsurance_valid_s(String insurance_valid_s) {
		this.insurance_valid_s = insurance_valid_s;
		this.insurance_valid = ModelUtil.stringToDateTimeYYYY(insurance_valid_s);
	}

	public String getLicense_no() {
		return license_no;
	}

	public void setLicense_no(String license_no) {
		this.license_no = license_no;
	}

	public Date getLicense_date() {
		return license_date;
	}

	public void setLicense_date(Date license_date) {
		this.license_date = license_date;
	}

	public String getLicense_date_s() {
		this.license_date_s = ModelUtil.dateTimeToString(license_date);
		return license_date_s;
	}

	public void setLicense_date_s(String license_date_s) {
		this.license_date_s = license_date_s;
		this.license_date = ModelUtil.stringToDateTime(license_date_s);
	}

	public Date getForm_2_validity() {
		return form_2_validity;
	}

	public void setForm_2_validity(Date form_2_validity) {
		this.form_2_validity = form_2_validity;
	}

	public String getForm_2_validity_s() {
		this.form_2_validity_s = ModelUtil.dateTimeYYYYToString(form_2_validity);
		return form_2_validity_s;
	}

	public void setForm_2_validity_s(String form_2_validity_s) {
		this.form_2_validity_s = form_2_validity_s;
		this.form_2_validity = ModelUtil.stringToDateTimeYYYY(form_2_validity_s);
	}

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

	public PvtEqLicenseAssessmentEBean getPvtEqLicenseEBean() {
		return pvtEqLicenseEBean;
	}

	public void setPvtEqLicenseEBean(PvtEqLicenseAssessmentEBean pvtEqLicenseEBean) {
		this.pvtEqLicenseEBean = pvtEqLicenseEBean;
	}
	/*Rittwika End*/

	public String getEquip_no() {
		return equip_no;
	}

	public void setEquip_no(String equip_no) {
		this.equip_no = equip_no;
	}

	public String getAgent_category() {
		return agent_category;
	}

	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}

	public Date getFitness_certificate_validity() {
		return fitness_certificate_validity;
	}

	public void setFitness_certificate_validity(Date fitness_certificate_validity) {
		this.fitness_certificate_validity = fitness_certificate_validity;
	}

	public Date getRoad_tax_validity() {
		return road_tax_validity;
	}

	public void setRoad_tax_validity(Date road_tax_validity) {
		this.road_tax_validity = road_tax_validity;
	}

	public String getFitness_certificate_validity_s() {
		this.fitness_certificate_validity_s = ModelUtil.dateToString(fitness_certificate_validity);
		return fitness_certificate_validity_s;
	}

	public void setFitness_certificate_validity_s(
			String fitness_certificate_validity_s) {
		this.fitness_certificate_validity_s = fitness_certificate_validity_s;
		this.fitness_certificate_validity = ModelUtil.stringToDate(fitness_certificate_validity_s);
	}

	public String getRoad_tax_validity_s() {
		this.road_tax_validity_s = ModelUtil.dateToString(road_tax_validity);
		return road_tax_validity_s;
	}

	public void setRoad_tax_validity_s(String road_tax_validity_s) {
		this.road_tax_validity_s = road_tax_validity_s;
		this.road_tax_validity = ModelUtil.stringToDate(road_tax_validity_s);
	}	
	
	
	
}
