package model.equipment.transaction.pvtEquipmentGateIn;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.equipment.transaction.pvtEquipUsageDetails.EquipmentInOutActivityEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;

@Entity
@Table(name = "EQ_TH_EQUIP_IN_OUT")
public class PvtEquipmentInOutEBean implements Serializable, IAuditEBean{
	private static final long serialVersionUID = 1L;
	
	@Id
	private String priv_equip_in_out_id;
	
	private String license_id,ref_doc_no,period,agent_cd,inside_flag,location_cd,equip_vehicle_flag,equip_type_cd;
	private String equip_id_no,remarks,zone_id;
	
	// Priyanka Added @ 11.09.2013 : starts //
	@Temporal(TemporalType.TIMESTAMP)
	private Date license_valid_to;
//	@Transient String license_valid_to_s_forEdit;
	// Priyanka Added @ 11.09.2013 : ends //
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ref_doc_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date in_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date out_date;
	
	@OneToMany(mappedBy="pvtEquipmentInOut",cascade=CascadeType.ALL)
    private List<EquipmentInOutActivityEBean> equipmentInOutActivityDetails;
	
	
	//LOV for Licence Id ( AGENT NAME)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", referencedColumnName="party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	
	//LOV for Location
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "location_cd", referencedColumnName="location_cd", insertable = false, updatable = false)
	private LocationEBean locationEBean;
	
	
	//LOV for Licence Id (Equipment Type)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean;
	
	
	//for Licence Id (Equipment Type)  Off on 05/06/2013 for integration with Cargo Gate Pass
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "license_id", insertable = false, updatable = false)
//	private PvtEquipmentLicenseEBean pvtEquipmentLicenseEBean;
	
	/* Rittwika Start:18-10-2012 For Getting License Valid To */
	@Temporal(TemporalType.TIMESTAMP)
	@Transient private Date licenseValidToDate;	
	@Transient private String excessChargeFlag;
		
	public Date getLicenseValidToDate() {
//		if(this.pvtEquipmentLicenseEBean != null)
//		{
//			return this.pvtEquipmentLicenseEBean.getLicense_valid_to();
//		}
		return licenseValidToDate;
	}

	public void setLicenseValidToDate(Date licenseValidToDate) {
		this.licenseValidToDate = licenseValidToDate;
	}
	
	public String getExcessChargeFlag() {
		return excessChargeFlag;
	}

	public void setExcessChargeFlag(String excessChargeFlag) {
		this.excessChargeFlag = excessChargeFlag;
	}
	
	/* Rittwika End:18-10-2012 For Getting License Valid To */
	
	@Transient
	String ref_doc_date_s;
	
	@Transient
	String in_date_s;
	
	@Transient
	String out_date_s;
	
	@Transient
	String license_valid_from_s;

	@Transient
	String license_valid_to_s;
	
	@Transient
	String periodDesc;
	
	@Transient
	String agentName;
	
	@Transient
	String insideSecurWallDesc;
	
	@Transient
	String equipVehicleFlagDesc;
	
	@Transient
	String locationName;
	
	@Transient
	String equipTypeDesc;
	
	@Transient
	String doc_form_2_validity;
	
	@Transient private String form_3_validity_s;
	@Transient private String form_5_validity_s;
	@Transient private String form_6_validity_s;
	
	@Transient
	String insurance_valid_s;
	
	

	public String getPriv_equip_in_out_id() {
		return priv_equip_in_out_id;
	}

	public void setPriv_equip_in_out_id(String priv_equip_in_out_id) {
		this.priv_equip_in_out_id = priv_equip_in_out_id;
	}

	public String getLicense_id() {
		return license_id;
	}

	public void setLicense_id(String license_id) {
		this.license_id = license_id;
	}

	public String getRef_doc_no() {
		return ref_doc_no;
	}

	public void setRef_doc_no(String ref_doc_no) {
		this.ref_doc_no = ref_doc_no;
	}

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getInside_flag() {
		return inside_flag;
	}

	public void setInside_flag(String inside_flag) {
		this.inside_flag = inside_flag;
	}

	public String getLocation_cd() {
		return location_cd;
	}

	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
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

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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

	public Date getRef_doc_date() {
		return ref_doc_date;
	}

	public void setRef_doc_date(Date ref_doc_date) {
		this.ref_doc_date = ref_doc_date;
	}

	public Date getIn_date() {
		return in_date;
	}

	public void setIn_date(Date in_date) {
		this.in_date = in_date;
	}

	public Date getOut_date() {
		return out_date;
	}

	public void setOut_date(Date out_date) {
		this.out_date = out_date;
	}

	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}

	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}

	public LocationEBean getLocationEBean() {
		return locationEBean;
	}

	public void setLocationEBean(LocationEBean locationEBean) {
		this.locationEBean = locationEBean;
	}

	public EquipmentDetailsHeaderEBean getEquipmentDetailsHeaderEBean() {
		return equipmentDetailsHeaderEBean;
	}

	public void setEquipmentDetailsHeaderEBean(
			EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean) {
		this.equipmentDetailsHeaderEBean = equipmentDetailsHeaderEBean;
	}

	public String getRef_doc_date_s() {
		return ModelUtil.dateTimeToString(this.ref_doc_date);			
	}

	public void setRef_doc_date_s(String ref_doc_date_s) {
		this.ref_doc_date = ModelUtil.stringToDateTime(ref_doc_date_s);		
	}

	public String getIn_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.in_date);		
	}

	public void setIn_date_s(String in_date_s) {
		this.in_date = ModelUtil.stringToDateTime(in_date_s);		
	}

	public String getOut_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.out_date);
	}

	public void setOut_date_s(String out_date_s) {
		this.out_date = ModelUtil.stringToDateTime(out_date_s);		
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

	public String getInsideSecurWallDesc() {
		if(this.inside_flag != null)
		{
			if(this.inside_flag.equals("Y"))
				return "Yes";
			else 
				if(this.inside_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return insideSecurWallDesc;
	}

	public void setInsideSecurWallDesc(String insideSecurWallDesc) {
		this.insideSecurWallDesc = insideSecurWallDesc;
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

	public String getLocationName() {
		if(this.locationEBean != null)
		{
			return this.locationEBean.getLocation_name();
		}
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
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

	public List<EquipmentInOutActivityEBean> getEquipmentInOutActivityDetails() {
		return equipmentInOutActivityDetails;
	}

	public void setEquipmentInOutActivityDetails(
			List<EquipmentInOutActivityEBean> equipmentInOutActivityDetails) {
		this.equipmentInOutActivityDetails = equipmentInOutActivityDetails;
	}

//	public PvtEquipmentLicenseEBean getPvtEquipmentLicenseEBean() {
//		return pvtEquipmentLicenseEBean;
//	}
//
//	public void setPvtEquipmentLicenseEBean(
//			PvtEquipmentLicenseEBean pvtEquipmentLicenseEBean) {
//		this.pvtEquipmentLicenseEBean = pvtEquipmentLicenseEBean;
//	}

	public String getLicense_valid_from_s() {
//		if(this.pvtEquipmentLicenseEBean != null)
//		{
//			return this.pvtEquipmentLicenseEBean.getLicense_valid_from_s();
//		}
		return license_valid_from_s;
	}

	public void setLicense_valid_from_s(String license_valid_from_s) {
		this.license_valid_from_s = license_valid_from_s;
	}

	public String getLicense_valid_to_s() {
//		if(this.pvtEquipmentLicenseEBean != null)
//		{
//			return this.pvtEquipmentLicenseEBean.getLicense_valid_to_s();
//		}
		return ModelUtil.dateTimeYYYYToString(this.license_valid_to);
//		return license_valid_to_s;
		
	}

	public void setLicense_valid_to_s(String license_valid_to_s) {
//		this.license_valid_to_s = license_valid_to_s; 
		this.license_valid_to = ModelUtil.stringToDateTime(license_valid_to_s);	
	}

	public String getDoc_form_2_validity() {
//		if(this.pvtEquipmentLicenseEBean != null)
//		{
//			return this.pvtEquipmentLicenseEBean.getDoc_form_2_validity();
//		}
		return doc_form_2_validity;
	}

	public void setDoc_form_2_validity(String doc_form_2_validity) {
		this.doc_form_2_validity = doc_form_2_validity;
	}

	public String getForm_3_validity_s() {
//		if(this.pvtEquipmentLicenseEBean != null)
//		{
//			return this.pvtEquipmentLicenseEBean.getForm_3_validity_s();
//		}
		return form_3_validity_s;
	}

	public void setForm_3_validity_s(String form_3_validity_s) {
		this.form_3_validity_s = form_3_validity_s;
	}

	public String getForm_5_validity_s() {
//		if(this.pvtEquipmentLicenseEBean != null)
//		{
//			return this.pvtEquipmentLicenseEBean.getForm_5_validity_s();
//		}
		return form_5_validity_s;
	}

	public void setForm_5_validity_s(String form_5_validity_s) {
		this.form_5_validity_s = form_5_validity_s;
	}

	public String getForm_6_validity_s() {
//		if(this.pvtEquipmentLicenseEBean != null)
//		{
//			return this.pvtEquipmentLicenseEBean.getForm_6_validity_s();
//		}
		return form_6_validity_s;
	}

	public void setForm_6_validity_s(String form_6_validity_s) {		
		this.form_6_validity_s = form_6_validity_s;
	}

	public String getInsurance_valid_s() {
//		if(this.pvtEquipmentLicenseEBean != null)
//		{
//			return this.pvtEquipmentLicenseEBean.getInsurance_valid_s();
//		}
		return insurance_valid_s;
	}

	public void setInsurance_valid_s(String insurance_valid_s) {
		this.insurance_valid_s = insurance_valid_s;
	}

	public Date getLicense_valid_to() {
		return license_valid_to;
	}

	public void setLicense_valid_to(Date license_valid_to) {
		this.license_valid_to = license_valid_to;
	}

//	public String getLicense_valid_to_s_forEdit() {
//		
//		return ModelUtil.dateTimeYYYYToString(this.license_valid_to);
//	}
//
//	public void setLicense_valid_to_s_forEdit(String license_valid_to_s_forEdit) {
//		
//		this.license_valid_to = ModelUtil.stringToDateTimeYYYY(license_valid_to_s_forEdit);
//	}

	
}
