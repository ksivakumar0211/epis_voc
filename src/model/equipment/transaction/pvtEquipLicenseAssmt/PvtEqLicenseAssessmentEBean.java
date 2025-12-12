
package model.equipment.transaction.pvtEquipLicenseAssmt;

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
import model.equipment.application.privateEquipmentApplication.PvtEqOperationApplicationEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.equipment.master.licenseRate.LicenseRateEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name = "EQ_T_PRIV_EQUIP_LIC_ASS")
public class PvtEqLicenseAssessmentEBean implements Serializable, IAuditEBean {
private static final long serialVersionUID = 1L;
	
	@Id
	private String priv_eq_lice_assm_id;
	
	private String appl_id,cfs_no,fresh_renewal_flag,agent_cd,equip_vehicle_flag;
	private String equip_type_cd,equip_id_no,inside_secur_wall,licen_charg,period,rate_code,penalty_amt;	
	private String income_code,service_tax,amount,tot_amount,authorized_by,no_of_period,zone_id,dirct_assm,perm_loc_desc,agent_category;
	
	/* Rittwika Start : Extra Field "tds_amt" added as per Subhojit Saha */
	private String tds_amt;
	private String rate_value;
	/* Rittwika End */
	
	private String location;
	@Transient private String locationDesc;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	

	@Temporal(TemporalType.TIMESTAMP)
	private Date cfs_date;
	
	/* Rittwika Start:Extra Fields added as per Subhojit Saha */
	
	@Transient private String  year_of_manufacture;
	@Transient private String engine_no;
	@Transient private String chasis_no;
	@Transient private String equip_no;
	@Temporal(TemporalType.TIMESTAMP) @Transient private Date insurance_valid;
	@Transient private String insurance_valid_s;	
	@Transient private String license_no;	
	@Temporal(TemporalType.TIMESTAMP) @Transient private Date license_date;
	@Transient	private String license_date_s;
	@Temporal(TemporalType.TIMESTAMP) @Transient private Date form_2_validity;
	@Transient private String form_2_validity_s;
	@Transient private String safety_officer_flag;
	@Temporal(TemporalType.TIMESTAMP) @Transient private Date safety_officer_validity_date;
	@Temporal(TemporalType.TIMESTAMP) @Transient private Date form_3_validity;
	@Temporal(TemporalType.TIMESTAMP) @Transient private Date form_5_validity;
	@Temporal(TemporalType.TIMESTAMP) @Transient private Date form_6_validity;
	
	@Transient private String safety_officer_validity_date_s;
	@Transient private String form_3_validity_s;
	@Transient private String form_5_validity_s;
	@Transient private String form_6_validity_s;
	@Transient private String created_on_s;
	@Temporal(TemporalType.TIMESTAMP)@Transient private Date toDate;
	@Temporal(TemporalType.TIMESTAMP)@Transient private Date fromDate;
	@Transient String toDate_s;
	@Transient String fromDate_s;
	/* Rittwika End */	
	
	@Temporal(TemporalType.DATE)
	private Date prop_doc_sub_date;
	
	@Temporal(TemporalType.DATE)
	private Date act_doc_sub_date;	
	
	@Transient private String prop_doc_sub_date_s;
	@Transient private String act_doc_sub_date_s;
	
	/* Achintya Start - 04102012 
	 * Reason: For EDI, as instructed by Subhajit Saha */
	private String payment_mode;
	/* Achintya End - 04102012 */
	
	@Transient
	String license_valid_from_s;
	
	@Transient
	String license_valid_to_s;
	
	@Transient
	String license_id;
	
	
	//LOV for SA AGENT
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", referencedColumnName="party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	//LOV for Equipment Type
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean;
	
	//LOV for Rate Details
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "rate_code", referencedColumnName="rate_cd", insertable = false, updatable = false)
	private LicenseRateEBean licenseRateEBean;
	
	
	//LOV for Corrosponding field of Licence Assessment Charge in Licence Generation Details
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "appl_id", referencedColumnName="appl_id", insertable = false, updatable = false)
	private PvtEqOperationApplicationEBean pvtEqOperationApplicationEBean;
	
	@Transient
	String agentName;
	
	@Transient
	String equipTypeDesc;
	
	@Transient
	String freshRenewalFlagDesc;
	
	@Transient
	String equipVehicleFlagDesc;
	
	@Transient
	String insideSecurWallDesc;
	
	@Transient
	String periodDesc;
	
	@Transient
	String rateDesc;
	
	@Transient
	String rateValue;

	@Transient
	String licenChargDesc;
	
	@Transient
	String cfs_date_s;	
	
	@Transient
	String equip_details;
	
	@Transient
	String appli_recv_date_s;

	@Transient private String demo;					//new field added on 07.02.2013
	
//	@Transient
//	private String penalty_amt;                     //Added for Penalty calculation
	
	@Transient private String application_date_s;  //Added for Penalty calculation
	
	@Transient
	private String prev_license_id;                //Added for Penalty calculation

	public String getPriv_eq_lice_assm_id() {
		return priv_eq_lice_assm_id;
	}

	public void setPriv_eq_lice_assm_id(String priv_eq_lice_assm_id) {
		this.priv_eq_lice_assm_id = priv_eq_lice_assm_id;
	}

	public String getAppl_id() {
		return appl_id;
	}

	public void setAppl_id(String appl_id) {
		this.appl_id = appl_id;
	}

	public String getCfs_no() {
		return cfs_no;
	}

	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}	

	public String getFresh_renewal_flag() {
		return fresh_renewal_flag;
	}

	public void setFresh_renewal_flag(String fresh_renewal_flag) {
		this.fresh_renewal_flag = fresh_renewal_flag;
	}

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getEquip_vehicle_flag() {
		return equip_vehicle_flag;
	}

	public void setEquip_vehicle_flag(String equip_vehicle_flag) {
		this.equip_vehicle_flag = equip_vehicle_flag;
	}

	public String getEquip_type_cd() {
		return equip_type_cd;
	}

	public void setEquip_type_cd(String equip_type_cd) {
		this.equip_type_cd = equip_type_cd;
	}

	public String getEquip_id_no() {
		return equip_id_no;
	}

	public void setEquip_id_no(String equip_id_no) {
		this.equip_id_no = equip_id_no;
	}

	public String getInside_secur_wall() {
		return inside_secur_wall;
	}

	public void setInside_secur_wall(String inside_secur_wall) {
		this.inside_secur_wall = inside_secur_wall;
	}

	public String getLicen_charg() {
		return licen_charg;
	}

	public void setLicen_charg(String licen_charg) {
		this.licen_charg = licen_charg;
	}

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public String getRate_code() {
		return rate_code;
	}

	public void setRate_code(String rate_code) {
		this.rate_code = rate_code;
	}

	public String getIncome_code() {
		return income_code;
	}

	public void setIncome_code(String income_code) {
		this.income_code = income_code;
	}

	public String getService_tax() {
		return service_tax;
	}

	public void setService_tax(String service_tax) {
		this.service_tax = service_tax;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getTot_amount() {
		return tot_amount;
	}

	public void setTot_amount(String tot_amount) {
		this.tot_amount = tot_amount;
	}

	public String getAuthorized_by() {
		return authorized_by;
	}

	public void setAuthorized_by(String authorized_by) {
		this.authorized_by = authorized_by;
	}

	public String getNo_of_period() {
		return no_of_period;
	}

	public void setNo_of_period(String no_of_period) {
		this.no_of_period = no_of_period;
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

	public LicenseRateEBean getLicenseRateEBean() {
		return licenseRateEBean;
	}

	public void setLicenseRateEBean(LicenseRateEBean licenseRateEBean) {
		this.licenseRateEBean = licenseRateEBean;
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
				return "EQUIPMENT";
			else 
				if(this.equip_vehicle_flag.equals("V"))
					return "VEHICLE";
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
	
	
	public Date getCfs_date() {
		return cfs_date;
	}

	public void setCfs_date(Date cfs_date) {
		this.cfs_date = cfs_date;
	}

	public String getCfs_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.cfs_date);
	}

	public void setCfs_date_s(String cfs_date_s) {
		this.cfs_date = ModelUtil.stringToDateTimeYYYY(cfs_date_s);		
	}
	
	public String getLicenChargDesc() {
		if(this.licen_charg != null)
		{
			if(this.licen_charg.equals("Y"))
				return "Yes";
			else 
				if(this.licen_charg.equals("N"))
					return "No";
				else
					return "...";
		}
		return licenChargDesc;
	}

	public void setLicenChargDesc(String licenChargDesc) {
		this.licenChargDesc = licenChargDesc;
	}

	public String getRateDesc() {
		if(this.licenseRateEBean != null)
		{
			return this.licenseRateEBean.getRate_details();
		}
		return rateDesc;
	}

	public void setRateDesc(String rateDesc) {
		this.rateDesc = rateDesc;
	}
	
	public String getRateValue() {
		if(this.licenseRateEBean != null)
		{
			return this.licenseRateEBean.getRate_value();
		}
		return rateValue;
	}

	public void setRateValue(String rateValue) {
		this.rateValue = rateValue;
	}

	public PvtEqOperationApplicationEBean getPvtEqOperationApplicationEBean() {
		return pvtEqOperationApplicationEBean;
	}

	public void setPvtEqOperationApplicationEBean(
			PvtEqOperationApplicationEBean pvtEqOperationApplicationEBean) {
		this.pvtEqOperationApplicationEBean = pvtEqOperationApplicationEBean;
	}

	public String getEquip_details() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getEquip_details();
		}
		return equip_details;
	}

	public void setEquip_details(String equip_details) {
		this.equip_details = equip_details;
	}

	public String getAppli_recv_date_s() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getApplication_date_s();
		}		
		return appli_recv_date_s;
	}

	public void setAppli_recv_date_s(String appli_recv_date_s) {
		this.appli_recv_date_s = appli_recv_date_s;
	}
	/*Rittwika Start*/
	public String getYear_of_manufacture() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getYear_of_manufacture();
		}
		return year_of_manufacture;
	}

	public void setYear_of_manufacture(String year_of_manufacture) {
		this.year_of_manufacture = year_of_manufacture;
	}

	public String getEngine_no() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getEngine_no();
		}
		return engine_no;
	}

	public void setEngine_no(String engine_no) {
		this.engine_no = engine_no;
	}

	public String getChasis_no() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getChasis_no();
		}
		return chasis_no;
	}

	public void setChasis_no(String chasis_no) {
		this.chasis_no = chasis_no;
	}
	
	

	public String getEquip_no() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getEquip_no();
		}
		return equip_no;
	}

	public void setEquip_no(String equip_no) {
		this.equip_no = equip_no;
	}

	public Date getInsurance_valid() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getInsurance_valid();
		}
		return insurance_valid;
	}

	public void setInsurance_valid(Date insurance_valid) {
		this.insurance_valid = insurance_valid;
	}

	public String getInsurance_valid_s() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getInsurance_valid_s();
		}
		return insurance_valid_s;
	}

	public void setInsurance_valid_s(String insurance_valid_s) {
		this.insurance_valid_s = insurance_valid_s;
		this.insurance_valid = ModelUtil.stringToDateTimeYYYY(insurance_valid_s);
	}

	public String getLicense_no() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getLicense_no();
		}
		return license_no;
	}

	public void setLicense_no(String license_no) {
		this.license_no = license_no;
	}

	public Date getLicense_date() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getLicense_date();
		}
		return license_date;
	}

	public void setLicense_date(Date license_date) {
		this.license_date = license_date;
	}

	public String getLicense_date_s() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getLicense_date_s();
		}
		return license_date_s;
	}

	public void setLicense_date_s(String license_date_s) {
		this.license_date_s = license_date_s;
		this.license_date = ModelUtil.stringToDateTimeYYYY(license_date_s);
	}

	public Date getForm_2_validity() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getForm_2_validity();
		}
		return form_2_validity;
	}

	public void setForm_2_validity(Date form_2_validity) {
		this.form_2_validity = form_2_validity;
	}

	public String getForm_2_validity_s() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getForm_2_validity_s();
		}
		return form_2_validity_s;
	}

	public void setForm_2_validity_s(String form_2_validity_s) {
		this.form_2_validity_s = form_2_validity_s;
		this.form_2_validity = ModelUtil.stringToDateTimeYYYY(form_2_validity_s);
	}

	public String getTds_amt() {
		return tds_amt;
	}

	public void setTds_amt(String tds_amt) {
		this.tds_amt = tds_amt;
	}
	
	public String getSafety_officer_flag() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getSafety_officer_flag();
		}
		return safety_officer_flag;
	}

	public void setSafety_officer_flag(String safety_officer_flag) {
		this.safety_officer_flag = safety_officer_flag;
	}

	public Date getSafety_officer_validity_date() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getSafety_officer_validity_date();
		}
		return safety_officer_validity_date;
	}

	public void setSafety_officer_validity_date(Date safety_officer_validity_date) {
		this.safety_officer_validity_date = safety_officer_validity_date;
	}

	public Date getForm_3_validity() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getForm_3_validity();
		}
		return form_3_validity;
	}

	public void setForm_3_validity(Date form_3_validity) {
		this.form_3_validity = form_3_validity;
	}

	public Date getForm_5_validity() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getForm_5_validity();
		}
		return form_5_validity;
	}

	public void setForm_5_validity(Date form_5_validity) {
		this.form_5_validity = form_5_validity;
	}

	public Date getForm_6_validity() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getForm_6_validity();
		}
		return form_6_validity;
	}

	public void setForm_6_validity(Date form_6_validity) {
		this.form_6_validity = form_6_validity;
	}
	
	public String getSafety_officer_validity_date_s() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getSafety_officer_validity_date_s();
		}
		return safety_officer_validity_date_s;
	}

	public void setSafety_officer_validity_date_s(
			String safety_officer_validity_date_s) {
		this.safety_officer_validity_date_s = safety_officer_validity_date_s;
		this.safety_officer_validity_date = ModelUtil.stringToDateTime(safety_officer_validity_date_s);
	}

	public String getForm_3_validity_s() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getForm_3_validity_s();
		}
		return form_3_validity_s;
	}

	public void setForm_3_validity_s(String form_3_validity_s) {
		this.form_3_validity_s = form_3_validity_s;
		this.form_3_validity = ModelUtil.stringToDateTimeYYYY(form_3_validity_s);
	}

	public String getForm_5_validity_s() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getForm_5_validity_s();
		}
		return form_5_validity_s;
	}

	public void setForm_5_validity_s(String form_5_validity_s) {
		this.form_5_validity_s = form_5_validity_s;
		this.form_5_validity = ModelUtil.stringToDateTimeYYYY(form_5_validity_s);
	}

	public String getForm_6_validity_s() {
		if(this.pvtEqOperationApplicationEBean != null)
		{
			return this.pvtEqOperationApplicationEBean.getForm_6_validity_s();
		}
		return form_6_validity_s;
	}

	public void setForm_6_validity_s(String form_6_validity_s) {
		this.form_6_validity_s = form_6_validity_s;
		this.form_6_validity = ModelUtil.stringToDateTimeYYYY(form_6_validity_s);
	}
	
	public String getCreated_on_s() {
		this.created_on_s = ModelUtil.dateTimeToString(created_on);
		return created_on_s;
	}

	public void setCreated_on_s(String created_on_s) {
		this.created_on_s = created_on_s;
		this.created_on = ModelUtil.stringToDateTime(created_on_s);
	}
	

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public String getToDate_s() {
		this.toDate_s = ModelUtil.dateTimeYYYYToString(toDate);
		return toDate_s;
	}

	public void setToDate_s(String toDate_s) {
		this.toDate_s = toDate_s;
		this.toDate = ModelUtil.stringToDateTimeYYYY(toDate_s);
	}
	
	public String getRate_value() {
		return rate_value;
	}

	public void setRate_value(String rate_value) {
		this.rate_value = rate_value;
	}
	
	/*Rittwika End*/

	public String getPayment_mode() {
		return payment_mode;
	}

	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}

	public String getDirct_assm() {
		return dirct_assm;
	}

	public void setDirct_assm(String dirct_assm) {
		this.dirct_assm = dirct_assm;
	}

	public String getDemo() {
		return demo;
	}

	public void setDemo(String demo) {
		this.demo = demo;
	}

	public Date getFromDate() {
		return fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public String getFromDate_s() {
		this.fromDate_s = ModelUtil.dateTimeYYYYToString(fromDate);
		return fromDate_s;
	}

	public void setFromDate_s(String fromDate_s) {
		this.fromDate_s = fromDate_s;
		this.fromDate = ModelUtil.stringToDateTimeYYYY(fromDate_s);
	}

	public String getPerm_loc_desc() {
		return perm_loc_desc;
	}

	public void setPerm_loc_desc(String perm_loc_desc) {
		this.perm_loc_desc = perm_loc_desc;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getLocationDesc() {
		if(this.location != null)
		{
			if(this.location.equals("GG"))
				return "Green Gatepass Section";
			else 
				if(this.location.equals("CP"))
					return "Checkpost Pass Section";
				else 
					if(this.location.equals("CT"))
						return "Container Pass Section";
					else 
						if(this.location.equals("VP"))
							return "Visitor Pass Section";
				else
					return "...";
		}
		return locationDesc;
	}

	public void setLocationDesc(String locationDesc) {
		this.locationDesc = locationDesc;
	}

	public String getAgent_category() {
		return agent_category;
	}

	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}

	public String getLicense_valid_from_s() {
		return license_valid_from_s;
	}

	public void setLicense_valid_from_s(String license_valid_from_s) {
		this.license_valid_from_s = license_valid_from_s;
	}

	public String getLicense_valid_to_s() {
		return license_valid_to_s;
	}

	public void setLicense_valid_to_s(String license_valid_to_s) {
		this.license_valid_to_s = license_valid_to_s;
	}

	public String getLicense_id() {
		return license_id;
	}

	public void setLicense_id(String license_id) {
		this.license_id = license_id;
	}

	public String getPenalty_amt() {
		return penalty_amt;
	}

	public void setPenalty_amt(String penalty_amt) {
		this.penalty_amt = penalty_amt;
	}

	public String getApplication_date_s() {
		return application_date_s;
	}

	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
	}

	public String getPrev_license_id() {
		return prev_license_id;
	}

	public void setPrev_license_id(String prev_license_id) {
		this.prev_license_id = prev_license_id;
	}

	public Date getProp_doc_sub_date() {
		return prop_doc_sub_date;
	}

	public void setProp_doc_sub_date(Date prop_doc_sub_date) {
		this.prop_doc_sub_date = prop_doc_sub_date;
	}

	public Date getAct_doc_sub_date() {
		return act_doc_sub_date;
	}

	public void setAct_doc_sub_date(Date act_doc_sub_date) {
		this.act_doc_sub_date = act_doc_sub_date;
	}

	public String getProp_doc_sub_date_s() {
		this.prop_doc_sub_date_s = ModelUtil.dateToString(prop_doc_sub_date);
		return prop_doc_sub_date_s;
	}

	public void setProp_doc_sub_date_s(String prop_doc_sub_date_s) {
		this.prop_doc_sub_date_s = prop_doc_sub_date_s;
		this.prop_doc_sub_date = ModelUtil.stringToDate(prop_doc_sub_date_s);
	}

	public String getAct_doc_sub_date_s() {
		this.act_doc_sub_date_s = ModelUtil.dateToString(act_doc_sub_date);
		return act_doc_sub_date_s;
	}

	public void setAct_doc_sub_date_s(String act_doc_sub_date_s) {
		this.act_doc_sub_date_s = act_doc_sub_date_s;
		this.act_doc_sub_date = ModelUtil.stringToDate(act_doc_sub_date_s);
	}

	
	
}
