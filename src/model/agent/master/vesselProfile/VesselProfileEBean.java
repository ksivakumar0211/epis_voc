package model.agent.master.vesselProfile;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeHdrEBean;
import model.portOperation.transaction.calinv.CALINVEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.port.PortEBean;
import model.vessel.master.vesselType.VesselTypeEBean;


@Entity
@IdClass(VesselProfilePK.class)
@Table(name="VS_TH_VESPRO_VESSEL_DETAILS")
public class VesselProfileEBean implements IAuditEBean, Serializable 
{
	private static final long serialVersionUID = 1L;
	@Id private String vespro_document_number;
	@Id private String vespro_amendment_number;
	private String vespro_document_name;
	private String vespro_document_type;
	private String vespro_common_ref_number;
	private String vessel_name;
	
	private String vessel_type_code;
	@Transient private  String vessel_type_name;
	@Transient private String pcs_vessel_type_code;
	
	private String imo_number;
	private String call_sign;
	
	private String port_of_registration;
	@Transient private String port_of_registration_name;
	@Transient private String pcs_port_of_registration;
	
	private String agency_function_code;
	@Transient private String agency_function_code_desc;
	
	private String agency_code;
	@Transient private String agency_name;
	@Transient private String pcs_agency_code;
	
	private String ex_vessel_name;
	private String ex_call_sign;
	
	private String nationality_of_the_vessel;
	@Transient private String nationality_of_the_vessel_name;
	@Transient private String pcs_nationality_of_the_vessel;
	
	private String satellite_id;
	private String satcom_id;
	private String free_board;
	
	@Temporal(TemporalType.TIMESTAMP)
	Date vessel_building_date;
	@Transient private String vessel_building_date_s;
	
	
	private String vessel_building_place;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_of_delivery;
	@Transient private String date_of_delivery_s;
	
	private String permanent_validity;
	@Transient private String permanent_validity_desc;
	
	private String ship_registry_cert_number;
	
	@Temporal(TemporalType.TIMESTAMP)
	Date ship_registry_validity_date;
	@Transient private String ship_registry_validity_date_s;
	
	private String safety_mgmt_certificate;
	
//	@Temporal(TemporalType.TIMESTAMP)
	@Temporal(TemporalType.DATE) // Priyanka Starts as per instruction f suvashis da @ 10.04.2013
	private Date safety_mgmt_cert_validity_date;
	@Transient private String safety_mgmt_cert_validity_date_s;
	
	private String vessel_height_meter;
	private String isps_compliance;
	@Transient private String isps_compliance_desc;
	
	private String cap_ii_certificate;
	@Transient private String cap_ii_certificate_desc;
	
	private String beam_meter;
	private String loa_meter;
	private String lbp_meter;
	private String maximum_draft_meter;
	private String parallel_body_length_meter;
	private String dist_bow_to_manifold_meter;
	private String grt_mt;
	private String nrt_mt;
	private String dwt_mt;
	private String summer_dead_weight_mt;
	private String teu_capacity;
	private String sbt;
	@Transient private String sbt_desc;
	
	private String reduced_grt_mt;
	private String name_of_owner;
	private String owner_vessel_email_address;
	private String classification_society;
	private String name_of_hull_insurance_company;
	
	@Temporal(TemporalType.TIMESTAMP)
	Date hull_ins_company_validity;
	@Transient private String hull_ins_company_validity_s;
	
	private String engine_type;
	private String number_of_engines;
	private String engine_power_bhp;
	private String propulsion_type;
	private String number_of_propellers;
	private String number_of_bays;
	private String number_of_rows_on_deck;
	private String hatch_cover_type;
	@Transient private String hatch_cover_type_desc;
	
	private String no_of_hatches;
	private String max_maneuvering_speed_knots;
	private String bow_thruster;
	@Transient private String bow_thruster_desc;
	
	private String bow_thruster_number;
	private String bow_thruster_power_kw;
	private String stern_thruster_number;
	private String stern_thruster_power_kw;
	private String bulbous_bow;
	@Transient private String bulbous_bow_desc;
	
	private String mmsi_number;
	private String record_type;
	@Transient private String record_type_desc;
	
	private String port_code;
	@Transient private String port_code_name;
	@Transient private String port_name_reg;
	@Transient private String pcs_port_code;
	
	@Transient private String country_name;
	private String max_route_srl_no;
	private String status_flag;
	@Transient private String status_flag_desc;
	
	private String approved_reject_by;
	Date approved_reject_on;
	private String rejection_reason;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	Date created_on;
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	Date modified_on;
	
	private String agent_cd;
	@Transient private String agent_name;
	
	private String vsl_cd;
	@Transient private String vsl_name;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	
	private String zone_id;
	private String vespro_closure;
	private String vespro_activity;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_of_keel_laying;
	@Transient private String date_of_keel_laying_s;
	
	private String mt_mv;
	private String approved_by;
	
	private Date approval_date;
	@Transient private String approval_date_s;
	
	private String messgae_type;
	private String sender_id;
	@Transient private String mode_of_creation;
	
	@Transient private String registry_tonnage_msg;
	@Transient private File registry_tonnage;//The actual file:auto populated
	@Transient private String registry_tonnageContentType; //The content type of the file:auto populated
	@Transient private String registry_tonnageFileName; //The uploaded file name:auto populated
	String cert_of_registry_tonnage;// to be stored in the table
	
	@Transient private String docCompliance_msg;
	@Transient private File docCompliance;//The actual file:auto populated
	@Transient private String docComplianceContentType; //The content type of the file:auto populated
	@Transient private String docComplianceFileName; //The uploaded file name:auto populated	
	String document_of_compliance;// to be stored in the table
	
	@Transient private String ioppDoc_msg;
	@Transient private File ioppDoc;//The actual file:auto populated
	@Transient private String ioppDocContentType; //The content type of the file:auto populated
	@Transient private String ioppDocFileName; //The uploaded file name:auto populated	
	String iopp;// to be stored in the table
	
	@Transient private String loadLine_msg;
	@Transient private File loadLine;//The actual file:auto populated
	@Transient private String loadLineContentType; //The content type of the file:auto populated
	@Transient private String loadLineFileName; //The uploaded file name:auto populated	
	String load_line_certificate;// to be stored in the table
	
	@Transient private String piCert_msg;
	@Transient private File piCert;//The actual file:auto populated
	@Transient private String piCertContentType; //The content type of the file:auto populated
	@Transient private String piCertFileName; //The uploaded file name:auto populated	
	String pi_certificate_of_entry;
	
	@Transient private String pscFsi_msg;
	@Transient private File pscFsi;//The actual file:auto populated
	@Transient private String pscFsiContentType; //The content type of the file:auto populated
	@Transient private String pscFsiFileName; //The uploaded file name:auto populated	
	String psc_fsi;
	
	@Transient private String shipSanit_msg;
	@Transient private File shipSanit;//The actual file:auto populated
	@Transient private String shipSanitContentType; //The content type of the file:auto populated
	@Transient private String shipSanitFileName; //The uploaded file name:auto populated	
	String ship_sanit_ctrl_exemptn_cert;
	
	@Transient private String safetyConstruction_msg;
	@Transient private File safetyConstruction;//The actual file:auto populated
	@Transient private String safetyConstructionContentType; //The content type of the file:auto populated
	@Transient private String safetyConstructionFileName; //The uploaded file name:auto populated	
	String safety_construction_cert;
	
	@Transient private String safetyEquipment_msg;
	@Transient private File safetyEquipment;//The actual file:auto populated
	@Transient private String safetyEquipmentContentType; //The content type of the file:auto populated
	@Transient private String safetyEquipmentFileName; //The uploaded file name:auto populated	
	String safety_equipment_certificate;
	
	@Transient private String safetyManagement_msg;
	@Transient private File safetyManagement;//The actual file:auto populated
	@Transient private String safetyManagementContentType; //The content type of the file:auto populated
	@Transient private String safetyManagementFileName; //The uploaded file name:auto populated	
	String safety_management_certificate;
	
	@Transient private String safetyRadio_msg;
	@Transient private File safetyRadio;//The actual file:auto populated
	@Transient private String safetyRadioContentType; //The content type of the file:auto populated
	@Transient private String safetyRadioFileName; //The uploaded file name:auto populated	
	String safety_radio_certificate;
	
	@Transient private String tonnageCert_msg;
	@Transient private File tonnageCert;//The actual file:auto populated
	@Transient private String tonnageCertContentType; //The content type of the file:auto populated
	@Transient private String tonnageCertFileName; //The uploaded file name:auto populated	
	String tonnage_certificate;
	
	@Transient private String vslImage_msg;
	@Transient private File vslImage;//The actual file:auto populated
	@Transient private String vslImageContentType; //The content type of the file:auto populated
	@Transient private String vslImageFileName; //The uploaded file name:auto populated	
	String vessel_image;
	
	// XML FILE UPLOAD
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	// XML FILE UPLOAD
	
	// Insurance Detail
	@OneToMany(mappedBy="vesselProfileHeader",cascade=CascadeType.ALL)
    private List<InsurenceEBean> insurance;
	
	// Gear Detail
	@OneToMany(mappedBy="vesselProfileHeader",cascade=CascadeType.ALL)
    private List<GearEBean> gear;
	
	//Ayan Start
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="port_of_registration",insertable=false,updatable=false)
	private PortEBean portOfRegistration;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="port_code",insertable=false,updatable=false)
	private PortEBean portOfApproval;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="vessel_type_code",insertable=false,updatable=false)
    private VesselTypeEBean vslType;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="nationality_of_the_vessel",insertable=false,updatable=false)
    private CountryEBean nationality;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="agency_code",insertable=false,updatable=false)
	private AgentRegistrationEBean agent;
	// Ayan End
	
	/***********Prosenjit Start Mapping for VesselAssesmentOfChargeHdrEBean ****************/

		@Transient private VesselAssesmentOfChargeHdrEBean vslHdrEBeanForVcn;
				
		public VesselAssesmentOfChargeHdrEBean getVslHdrEBeanForVcn() {
			return vslHdrEBeanForVcn;
		}
		public void setVslHdrEBeanForVcn(
				VesselAssesmentOfChargeHdrEBean vslHdrEBeanForVcn) {
			this.vslHdrEBeanForVcn = vslHdrEBeanForVcn;
		}
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "imo_number",referencedColumnName = "imo_number")
		@Transient private CALINVEBean calinvEBeanForVcn;
	
		public CALINVEBean getCalinvEBeanForVcn() {
			return calinvEBeanForVcn;
		}
		public void setCalinvEBeanForVcn(CALINVEBean calinvEBeanForVcn) {
			this.calinvEBeanForVcn = calinvEBeanForVcn;
		}
	/***********Prosenjit End Mapping for VesselAssesmentOfChargeHdrEBean ****************/
	
	public String getVespro_document_number() {
		return vespro_document_number;
	}

	public void setVespro_document_number(String vespro_document_number) {
		this.vespro_document_number = vespro_document_number;
	}

	public String getVespro_amendment_number() {
		return vespro_amendment_number;
	}

	public void setVespro_amendment_number(String vespro_amendment_number) {
		this.vespro_amendment_number = vespro_amendment_number;
	}

	public String getVespro_document_name() {
		return vespro_document_name;
	}

	public void setVespro_document_name(String vespro_document_name) {
		this.vespro_document_name = vespro_document_name;
	}

	public String getVespro_document_type() {
		return vespro_document_type;
	}

	public void setVespro_document_type(String vespro_document_type) {
		this.vespro_document_type = vespro_document_type;
	}

	public String getVespro_common_ref_number() {
		return vespro_common_ref_number;
	}

	public void setVespro_common_ref_number(String vespro_common_ref_number) {
		this.vespro_common_ref_number = vespro_common_ref_number;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getVessel_type_code() {
		return vessel_type_code;
	}

	public void setVessel_type_code(String vessel_type_code) {
		this.vessel_type_code = vessel_type_code;
	}

	public String getVessel_type_name() {
		if(this.vslType != null)
			return this.vslType.getVsl_type_name();
		return vessel_type_name;
	}

	public void setVessel_type_name(String vessel_type_name) {
		this.vessel_type_name = vessel_type_name;
	}

	public String getImo_number() {
		return imo_number;
	}

	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}

	public String getCall_sign() {
		return call_sign;
	}

	public void setCall_sign(String call_sign) {
		this.call_sign = call_sign;
	}

	public String getPort_of_registration() {
		return port_of_registration;
	}

	public void setPort_of_registration(String port_of_registration) {
		this.port_of_registration = port_of_registration;
	}

	public String getAgency_function_code() {
		return agency_function_code;
	}

	public void setAgency_function_code(String agency_function_code) {
		this.agency_function_code = agency_function_code;
	}

	public String getAgency_function_code_desc() {
		return agency_function_code_desc;
	}

	public void setAgency_function_code_desc(String agency_function_code_desc) {
		this.agency_function_code_desc = agency_function_code_desc;
	}

	public String getAgency_code() {
		return agency_code;
	}

	public void setAgency_code(String agency_code) {
		this.agency_code = agency_code;
	}

	public String getEx_vessel_name() {
		return ex_vessel_name;
	}

	public void setEx_vessel_name(String ex_vessel_name) {
		this.ex_vessel_name = ex_vessel_name;
	}

	public String getEx_call_sign() {
		return ex_call_sign;
	}

	public void setEx_call_sign(String ex_call_sign) {
		this.ex_call_sign = ex_call_sign;
	}

	public String getNationality_of_the_vessel() {
		return nationality_of_the_vessel;
	}

	public void setNationality_of_the_vessel(String nationality_of_the_vessel) {
		this.nationality_of_the_vessel = nationality_of_the_vessel;
	}

	public String getSatellite_id() {
		return satellite_id;
	}

	public void setSatellite_id(String satellite_id) {
		this.satellite_id = satellite_id;
	}

	public String getSatcom_id() {
		return satcom_id;
	}

	public void setSatcom_id(String satcom_id) {
		this.satcom_id = satcom_id;
	}

	public String getFree_board() {
		return free_board;
	}

	public void setFree_board(String free_board) {
		this.free_board = free_board;
	}

	public Date getVessel_building_date() {
		return vessel_building_date;
	}

	public void setVessel_building_date(Date vessel_building_date) {
		this.vessel_building_date = vessel_building_date;
	}

	public String getVessel_building_date_s() {
		vessel_building_date_s=ModelUtil.dateTimeYYYYToString(this.vessel_building_date);
		return vessel_building_date_s;
	}

	public void setVessel_building_date_s(String vessel_building_date_s) {
		this.vessel_building_date_s = vessel_building_date_s;
		this.vessel_building_date=ModelUtil.stringToDateTimeYYYY(vessel_building_date_s);
	}

	public String getVessel_building_place() {
		return vessel_building_place;
	}

	public void setVessel_building_place(String vessel_building_place) {
		this.vessel_building_place = vessel_building_place;
	}

	public Date getDate_of_delivery() {
		return date_of_delivery;
	}

	public void setDate_of_delivery(Date date_of_delivery) {
		this.date_of_delivery = date_of_delivery;
	}

	public String getDate_of_delivery_s() {  //fixed by Subhajit Basak
		date_of_delivery_s=ModelUtil.dateYYYYToString(this.date_of_delivery);
		return date_of_delivery_s;
	}

	public void setDate_of_delivery_s(String date_of_delivery_s) {  //fixed by Subhajit Basak
		this.date_of_delivery_s = date_of_delivery_s;
		this.date_of_delivery=ModelUtil.stringToDateYYYY(date_of_delivery_s);
	}

	public String getPermanent_validity() {
		return permanent_validity;
	}

	public void setPermanent_validity(String permanent_validity) {
		this.permanent_validity = permanent_validity;
	}

	public String getPermanent_validity_desc() {
		return permanent_validity_desc;
	}

	public void setPermanent_validity_desc(String permanent_validity_desc) {
		this.permanent_validity_desc = permanent_validity_desc;
	}

	public String getShip_registry_cert_number() {
		return ship_registry_cert_number;
	}

	public void setShip_registry_cert_number(String ship_registry_cert_number) {
		this.ship_registry_cert_number = ship_registry_cert_number;
	}

	public Date getShip_registry_validity_date() {
		return ship_registry_validity_date;
	}

	public void setShip_registry_validity_date(Date ship_registry_validity_date) {
		this.ship_registry_validity_date = ship_registry_validity_date;
	}

	public String getShip_registry_validity_date_s() {
		ship_registry_validity_date_s=ModelUtil.dateTimeYYYYToString(this.ship_registry_validity_date);
		return ship_registry_validity_date_s;
	}

	public void setShip_registry_validity_date_s(
			String ship_registry_validity_date_s) {
		this.ship_registry_validity_date_s = ship_registry_validity_date_s;
		this.ship_registry_validity_date=ModelUtil.stringToDateTimeYYYY(ship_registry_validity_date_s);
	}

	public String getSafety_mgmt_certificate() {
		return safety_mgmt_certificate;
	}

	public void setSafety_mgmt_certificate(String safety_mgmt_certificate) {
		this.safety_mgmt_certificate = safety_mgmt_certificate;
	}

	public Date getSafety_mgmt_cert_validity_date() {
		return safety_mgmt_cert_validity_date;
	}

	public void setSafety_mgmt_cert_validity_date(
			Date safety_mgmt_cert_validity_date) {
		this.safety_mgmt_cert_validity_date = safety_mgmt_cert_validity_date;
	}
	
	public String getSafety_mgmt_cert_validity_date_s() {
//		safety_mgmt_cert_validity_date_s=ModelUtil.dateTimeYYYYToString(this.safety_mgmt_cert_validity_date);// Priyanka Commented as per instruction f suvashis da @ 10.04.2013
		safety_mgmt_cert_validity_date_s=ModelUtil.dateYYYYToString(this.safety_mgmt_cert_validity_date);// Priyanka modified as per instruction f suvashis da @ 10.04.2013
		return safety_mgmt_cert_validity_date_s;
	}

	public void setSafety_mgmt_cert_validity_date_s(
			String safety_mgmt_cert_validity_date_s) {
		this.safety_mgmt_cert_validity_date_s = safety_mgmt_cert_validity_date_s;
//		this.safety_mgmt_cert_validity_date=ModelUtil.stringToDateTimeYYYY(safety_mgmt_cert_validity_date_s);// Priyanka Commented as per instruction f suvashis da @ 10.04.2013
		this.safety_mgmt_cert_validity_date=ModelUtil.stringToDateYYYY(safety_mgmt_cert_validity_date_s);// Priyanka Modified as per instruction f suvashis da @ 10.04.2013
	}

	public String getVessel_height_meter() {
		return vessel_height_meter;
	}

	public void setVessel_height_meter(String vessel_height_meter) {
		this.vessel_height_meter = vessel_height_meter;
	}

	public String getIsps_compliance() {
		return isps_compliance;
	}

	public void setIsps_compliance(String isps_compliance) {
		this.isps_compliance = isps_compliance;
	}

	public String getIsps_compliance_desc() {
		return isps_compliance_desc;
	}

	public void setIsps_compliance_desc(String isps_compliance_desc) {
		this.isps_compliance_desc = isps_compliance_desc;
	}

	public String getCap_ii_certificate() {
		return cap_ii_certificate;
	}

	public void setCap_ii_certificate(String cap_ii_certificate) {
		this.cap_ii_certificate = cap_ii_certificate;
	}

	public String getCap_ii_certificate_desc() {
		return cap_ii_certificate_desc;
	}

	public void setCap_ii_certificate_desc(String cap_ii_certificate_desc) {
		this.cap_ii_certificate_desc = cap_ii_certificate_desc;
	}

	public String getBeam_meter() {
		return beam_meter;
	}

	public void setBeam_meter(String beam_meter) {
		this.beam_meter = beam_meter;
	}

	public String getLoa_meter() {
		return loa_meter;
	}

	public void setLoa_meter(String loa_meter) {
		this.loa_meter = loa_meter;
	}

	public String getLbp_meter() {
		return lbp_meter;
	}

	public void setLbp_meter(String lbp_meter) {
		this.lbp_meter = lbp_meter;
	}

	public String getMaximum_draft_meter() {
		return maximum_draft_meter;
	}

	public void setMaximum_draft_meter(String maximum_draft_meter) {
		this.maximum_draft_meter = maximum_draft_meter;
	}

	public String getParallel_body_length_meter() {
		return parallel_body_length_meter;
	}

	public void setParallel_body_length_meter(String parallel_body_length_meter) {
		this.parallel_body_length_meter = parallel_body_length_meter;
	}

	public String getDist_bow_to_manifold_meter() {
		return dist_bow_to_manifold_meter;
	}

	public void setDist_bow_to_manifold_meter(String dist_bow_to_manifold_meter) {
		this.dist_bow_to_manifold_meter = dist_bow_to_manifold_meter;
	}

	public String getGrt_mt() {
		return grt_mt;
	}

	public void setGrt_mt(String grt_mt) {
		this.grt_mt = grt_mt;
	}

	public String getNrt_mt() {
		return nrt_mt;
	}

	public void setNrt_mt(String nrt_mt) {
		this.nrt_mt = nrt_mt;
	}

	public String getDwt_mt() {
		return dwt_mt;
	}

	public void setDwt_mt(String dwt_mt) {
		this.dwt_mt = dwt_mt;
	}

	public String getSummer_dead_weight_mt() {
		return summer_dead_weight_mt;
	}

	public void setSummer_dead_weight_mt(String summer_dead_weight_mt) {
		this.summer_dead_weight_mt = summer_dead_weight_mt;
	}

	public String getTeu_capacity() {
		return teu_capacity;
	}

	public void setTeu_capacity(String teu_capacity) {
		this.teu_capacity = teu_capacity;
	}

	public String getSbt() {
		return sbt;
	}

	public void setSbt(String sbt) {
		this.sbt = sbt;
	}

	public String getSbt_desc() {
		return sbt_desc;
	}

	public void setSbt_desc(String sbt_desc) {
		this.sbt_desc = sbt_desc;
	}

	public String getReduced_grt_mt() {
		return reduced_grt_mt;
	}

	public void setReduced_grt_mt(String reduced_grt_mt) {
		this.reduced_grt_mt = reduced_grt_mt;
	}

	public String getName_of_owner() {
		return name_of_owner;
	}

	public void setName_of_owner(String name_of_owner) {
		this.name_of_owner = name_of_owner;
	}

	public String getOwner_vessel_email_address() {
		return owner_vessel_email_address;
	}

	public void setOwner_vessel_email_address(String owner_vessel_email_address) {
		this.owner_vessel_email_address = owner_vessel_email_address;
	}

	public String getClassification_society() {
		return classification_society;
	}

	public void setClassification_society(String classification_society) {
		this.classification_society = classification_society;
	}

	public String getName_of_hull_insurance_company() {
		return name_of_hull_insurance_company;
	}

	public void setName_of_hull_insurance_company(
			String name_of_hull_insurance_company) {
		this.name_of_hull_insurance_company = name_of_hull_insurance_company;
	}

	public Date getHull_ins_company_validity() {
		return hull_ins_company_validity;
	}

	public void setHull_ins_company_validity(Date hull_ins_company_validity) {
		this.hull_ins_company_validity = hull_ins_company_validity;
	}

	public String getHull_ins_company_validity_s() {
		hull_ins_company_validity_s=ModelUtil.dateTimeYYYYToString(this.hull_ins_company_validity);
		return hull_ins_company_validity_s;
	}

	public void setHull_ins_company_validity_s(String hull_ins_company_validity_s) {
		this.hull_ins_company_validity_s = hull_ins_company_validity_s;
		this.hull_ins_company_validity=ModelUtil.stringToDateTimeYYYY(hull_ins_company_validity_s);
	}

	public String getEngine_type() {
		return engine_type;
	}

	public void setEngine_type(String engine_type) {
		this.engine_type = engine_type;
	}

	public String getNumber_of_engines() {
		return number_of_engines;
	}

	public void setNumber_of_engines(String number_of_engines) {
		this.number_of_engines = number_of_engines;
	}

	public String getEngine_power_bhp() {
		return engine_power_bhp;
	}

	public void setEngine_power_bhp(String engine_power_bhp) {
		this.engine_power_bhp = engine_power_bhp;
	}

	public String getPropulsion_type() {
		return propulsion_type;
	}

	public void setPropulsion_type(String propulsion_type) {
		this.propulsion_type = propulsion_type;
	}

	public String getNumber_of_propellers() {
		return number_of_propellers;
	}

	public void setNumber_of_propellers(String number_of_propellers) {
		this.number_of_propellers = number_of_propellers;
	}

	public String getNumber_of_bays() {
		return number_of_bays;
	}

	public void setNumber_of_bays(String number_of_bays) {
		this.number_of_bays = number_of_bays;
	}

	public String getNumber_of_rows_on_deck() {
		return number_of_rows_on_deck;
	}

	public void setNumber_of_rows_on_deck(String number_of_rows_on_deck) {
		this.number_of_rows_on_deck = number_of_rows_on_deck;
	}

	public String getHatch_cover_type() {
		return hatch_cover_type;
	}

	public void setHatch_cover_type(String hatch_cover_type) {
		this.hatch_cover_type = hatch_cover_type;
	}

	public String getHatch_cover_type_desc() {
		return hatch_cover_type_desc;
	}

	public void setHatch_cover_type_desc(String hatch_cover_type_desc) {
		this.hatch_cover_type_desc = hatch_cover_type_desc;
	}

	public String getNo_of_hatches() {
		return no_of_hatches;
	}

	public void setNo_of_hatches(String no_of_hatches) {
		this.no_of_hatches = no_of_hatches;
	}

	public String getMax_maneuvering_speed_knots() {
		return max_maneuvering_speed_knots;
	}

	public void setMax_maneuvering_speed_knots(String max_maneuvering_speed_knots) {
		this.max_maneuvering_speed_knots = max_maneuvering_speed_knots;
	}

	public String getBow_thruster() {
		return bow_thruster;
	}

	public void setBow_thruster(String bow_thruster) {
		this.bow_thruster = bow_thruster;
	}

	public String getBow_thruster_desc() {
		return bow_thruster_desc;
	}

	public void setBow_thruster_desc(String bow_thruster_desc) {
		this.bow_thruster_desc = bow_thruster_desc;
	}

	public String getBow_thruster_number() {
		return bow_thruster_number;
	}

	public void setBow_thruster_number(String bow_thruster_number) {
		this.bow_thruster_number = bow_thruster_number;
	}

	public String getBow_thruster_power_kw() {
		return bow_thruster_power_kw;
	}

	public void setBow_thruster_power_kw(String bow_thruster_power_kw) {
		this.bow_thruster_power_kw = bow_thruster_power_kw;
	}

	public String getStern_thruster_number() {
		return stern_thruster_number;
	}

	public void setStern_thruster_number(String stern_thruster_number) {
		this.stern_thruster_number = stern_thruster_number;
	}

	public String getStern_thruster_power_kw() {
		return stern_thruster_power_kw;
	}

	public void setStern_thruster_power_kw(String stern_thruster_power_kw) {
		this.stern_thruster_power_kw = stern_thruster_power_kw;
	}

	public String getBulbous_bow() {
		return bulbous_bow;
	}

	public void setBulbous_bow(String bulbous_bow) {
		this.bulbous_bow = bulbous_bow;
	}

	public String getBulbous_bow_desc() {
		return bulbous_bow_desc;
	}

	public void setBulbous_bow_desc(String bulbous_bow_desc) {
		this.bulbous_bow_desc = bulbous_bow_desc;
	}

	public String getMmsi_number() {
		return mmsi_number;
	}

	public void setMmsi_number(String mmsi_number) {
		this.mmsi_number = mmsi_number;
	}

	public String getRecord_type() {
		return record_type;
	}

	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}

	public String getRecord_type_desc() {
		return record_type_desc;
	}

	public void setRecord_type_desc(String record_type_desc) {
		this.record_type_desc = record_type_desc;
	}

	public String getPort_code() {
		return port_code;
	}

	public void setPort_code(String port_code) {
		this.port_code = port_code;
	}

	public String getPort_code_name() {
		if(this.portOfApproval != null)
			return this.portOfApproval.getPort_nm();
		return port_code_name;
	}

	public void setPort_code_name(String port_code_name) {
		this.port_code_name = port_code_name;
	}

	public String getPort_name_reg() {
		return port_name_reg;
	}

	public void setPort_name_reg(String port_name_reg) {
		this.port_name_reg = port_name_reg;
	}

	public String getCountry_name() {
		return country_name;
	}

	public void setCountry_name(String country_name) {
		this.country_name = country_name;
	}

	public String getMax_route_srl_no() {
		return max_route_srl_no;
	}

	public void setMax_route_srl_no(String max_route_srl_no) {
		this.max_route_srl_no = max_route_srl_no;
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}

	public String getStatus_flag_desc() {
		if(this.status_flag.equals("D"))
			return "Draft";
		if(this.status_flag.equals("S"))
			return "Submit";
		if(this.status_flag.equals("A"))
			return "Approved";
		if(this.status_flag.equals("N"))
			return "Rejected";
		if(this.status_flag.equals("T"))
			return "Return";
		return status_flag_desc;
	}

	public void setStatus_flag_desc(String status_flag_desc) {
		this.status_flag_desc = status_flag_desc;
	}

	public String getApproved_reject_by() {
		return approved_reject_by;
	}

	public void setApproved_reject_by(String approved_reject_by) {
		this.approved_reject_by = approved_reject_by;
	}

	public Date getApproved_reject_on() {
		return approved_reject_on;
	}

	public void setApproved_reject_on(Date approved_reject_on) {
		this.approved_reject_on = approved_reject_on;
	}

	public String getRejection_reason() {
		return rejection_reason;
	}

	public void setRejection_reason(String rejection_reason) {
		this.rejection_reason = rejection_reason;
	}

	public String getRegistry_tonnage_msg() {
		return registry_tonnage_msg;
	}

	public void setRegistry_tonnage_msg(String registry_tonnage_msg) {
		this.registry_tonnage_msg = registry_tonnage_msg;
	}

	public File getRegistry_tonnage() {
		return registry_tonnage;
	}

	public void setRegistry_tonnage(File registry_tonnage) {
		this.registry_tonnage = registry_tonnage;
	}

	public String getRegistry_tonnageContentType() {
		return registry_tonnageContentType;
	}

	public void setRegistry_tonnageContentType(String registry_tonnageContentType) {
		this.registry_tonnageContentType = registry_tonnageContentType;
	}

	public String getRegistry_tonnageFileName() {
		return registry_tonnageFileName;
	}

	public void setRegistry_tonnageFileName(String registry_tonnageFileName) {
		this.registry_tonnageFileName = registry_tonnageFileName;
	}

	public String getCert_of_registry_tonnage() {
		return cert_of_registry_tonnage;
	}

	public void setCert_of_registry_tonnage(String cert_of_registry_tonnage) {
		this.cert_of_registry_tonnage = cert_of_registry_tonnage;
	}

	public String getDocCompliance_msg() {
		return docCompliance_msg;
	}

	public void setDocCompliance_msg(String docCompliance_msg) {
		this.docCompliance_msg = docCompliance_msg;
	}

	public File getDocCompliance() {
		return docCompliance;
	}

	public void setDocCompliance(File docCompliance) {
		this.docCompliance = docCompliance;
	}

	public String getDocComplianceContentType() {
		return docComplianceContentType;
	}

	public void setDocComplianceContentType(String docComplianceContentType) {
		this.docComplianceContentType = docComplianceContentType;
	}

	public String getDocComplianceFileName() {
		return docComplianceFileName;
	}

	public void setDocComplianceFileName(String docComplianceFileName) {
		this.docComplianceFileName = docComplianceFileName;
	}

	public String getDocument_of_compliance() {
		return document_of_compliance;
	}

	public void setDocument_of_compliance(String document_of_compliance) {
		this.document_of_compliance = document_of_compliance;
	}

	public String getIoppDoc_msg() {
		return ioppDoc_msg;
	}

	public void setIoppDoc_msg(String ioppDoc_msg) {
		this.ioppDoc_msg = ioppDoc_msg;
	}

	public File getIoppDoc() {
		return ioppDoc;
	}

	public void setIoppDoc(File ioppDoc) {
		this.ioppDoc = ioppDoc;
	}

	public String getIoppDocContentType() {
		return ioppDocContentType;
	}

	public void setIoppDocContentType(String ioppDocContentType) {
		this.ioppDocContentType = ioppDocContentType;
	}

	public String getIoppDocFileName() {
		return ioppDocFileName;
	}

	public void setIoppDocFileName(String ioppDocFileName) {
		this.ioppDocFileName = ioppDocFileName;
	}

	public String getIopp() {
		return iopp;
	}

	public void setIopp(String iopp) {
		this.iopp = iopp;
	}

	public String getLoadLine_msg() {
		return loadLine_msg;
	}

	public void setLoadLine_msg(String loadLine_msg) {
		this.loadLine_msg = loadLine_msg;
	}

	public File getLoadLine() {
		return loadLine;
	}

	public void setLoadLine(File loadLine) {
		this.loadLine = loadLine;
	}

	public String getLoadLineContentType() {
		return loadLineContentType;
	}

	public void setLoadLineContentType(String loadLineContentType) {
		this.loadLineContentType = loadLineContentType;
	}

	public String getLoadLineFileName() {
		return loadLineFileName;
	}

	public void setLoadLineFileName(String loadLineFileName) {
		this.loadLineFileName = loadLineFileName;
	}

	public String getLoad_line_certificate() {
		return load_line_certificate;
	}

	public void setLoad_line_certificate(String load_line_certificate) {
		this.load_line_certificate = load_line_certificate;
	}

	public String getPiCert_msg() {
		return piCert_msg;
	}

	public void setPiCert_msg(String piCert_msg) {
		this.piCert_msg = piCert_msg;
	}

	public File getPiCert() {
		return piCert;
	}

	public void setPiCert(File piCert) {
		this.piCert = piCert;
	}

	public String getPiCertContentType() {
		return piCertContentType;
	}

	public void setPiCertContentType(String piCertContentType) {
		this.piCertContentType = piCertContentType;
	}

	public String getPiCertFileName() {
		return piCertFileName;
	}

	public void setPiCertFileName(String piCertFileName) {
		this.piCertFileName = piCertFileName;
	}

	public String getPi_certificate_of_entry() {
		return pi_certificate_of_entry;
	}

	public void setPi_certificate_of_entry(String pi_certificate_of_entry) {
		this.pi_certificate_of_entry = pi_certificate_of_entry;
	}

	public String getPscFsi_msg() {
		return pscFsi_msg;
	}

	public void setPscFsi_msg(String pscFsi_msg) {
		this.pscFsi_msg = pscFsi_msg;
	}

	public File getPscFsi() {
		return pscFsi;
	}

	public void setPscFsi(File pscFsi) {
		this.pscFsi = pscFsi;
	}

	public String getPscFsiContentType() {
		return pscFsiContentType;
	}

	public void setPscFsiContentType(String pscFsiContentType) {
		this.pscFsiContentType = pscFsiContentType;
	}

	public String getPscFsiFileName() {
		return pscFsiFileName;
	}

	public void setPscFsiFileName(String pscFsiFileName) {
		this.pscFsiFileName = pscFsiFileName;
	}

	public String getPsc_fsi() {
		return psc_fsi;
	}

	public void setPsc_fsi(String psc_fsi) {
		this.psc_fsi = psc_fsi;
	}

	public String getShipSanit_msg() {
		return shipSanit_msg;
	}

	public void setShipSanit_msg(String shipSanit_msg) {
		this.shipSanit_msg = shipSanit_msg;
	}

	public File getShipSanit() {
		return shipSanit;
	}

	public void setShipSanit(File shipSanit) {
		this.shipSanit = shipSanit;
	}

	public String getShipSanitContentType() {
		return shipSanitContentType;
	}

	public void setShipSanitContentType(String shipSanitContentType) {
		this.shipSanitContentType = shipSanitContentType;
	}

	public String getShipSanitFileName() {
		return shipSanitFileName;
	}

	public void setShipSanitFileName(String shipSanitFileName) {
		this.shipSanitFileName = shipSanitFileName;
	}

	public String getShip_sanit_ctrl_exemptn_cert() {
		return ship_sanit_ctrl_exemptn_cert;
	}

	public void setShip_sanit_ctrl_exemptn_cert(String ship_sanit_ctrl_exemptn_cert) {
		this.ship_sanit_ctrl_exemptn_cert = ship_sanit_ctrl_exemptn_cert;
	}

	public String getSafetyConstruction_msg() {
		return safetyConstruction_msg;
	}

	public void setSafetyConstruction_msg(String safetyConstruction_msg) {
		this.safetyConstruction_msg = safetyConstruction_msg;
	}

	public File getSafetyConstruction() {
		return safetyConstruction;
	}

	public void setSafetyConstruction(File safetyConstruction) {
		this.safetyConstruction = safetyConstruction;
	}

	public String getSafetyConstructionContentType() {
		return safetyConstructionContentType;
	}

	public void setSafetyConstructionContentType(
			String safetyConstructionContentType) {
		this.safetyConstructionContentType = safetyConstructionContentType;
	}

	public String getSafetyConstructionFileName() {
		return safetyConstructionFileName;
	}

	public void setSafetyConstructionFileName(String safetyConstructionFileName) {
		this.safetyConstructionFileName = safetyConstructionFileName;
	}

	public String getSafety_construction_cert() {
		return safety_construction_cert;
	}

	public void setSafety_construction_cert(String safety_construction_cert) {
		this.safety_construction_cert = safety_construction_cert;
	}

	public String getSafetyEquipment_msg() {
		return safetyEquipment_msg;
	}

	public void setSafetyEquipment_msg(String safetyEquipment_msg) {
		this.safetyEquipment_msg = safetyEquipment_msg;
	}

	public File getSafetyEquipment() {
		return safetyEquipment;
	}

	public void setSafetyEquipment(File safetyEquipment) {
		this.safetyEquipment = safetyEquipment;
	}

	public String getSafetyEquipmentContentType() {
		return safetyEquipmentContentType;
	}

	public void setSafetyEquipmentContentType(String safetyEquipmentContentType) {
		this.safetyEquipmentContentType = safetyEquipmentContentType;
	}

	public String getSafetyEquipmentFileName() {
		return safetyEquipmentFileName;
	}

	public void setSafetyEquipmentFileName(String safetyEquipmentFileName) {
		this.safetyEquipmentFileName = safetyEquipmentFileName;
	}

	public String getSafety_equipment_certificate() {
		return safety_equipment_certificate;
	}

	public void setSafety_equipment_certificate(String safety_equipment_certificate) {
		this.safety_equipment_certificate = safety_equipment_certificate;
	}

	public String getSafetyManagement_msg() {
		return safetyManagement_msg;
	}

	public void setSafetyManagement_msg(String safetyManagement_msg) {
		this.safetyManagement_msg = safetyManagement_msg;
	}

	public File getSafetyManagement() {
		return safetyManagement;
	}

	public void setSafetyManagement(File safetyManagement) {
		this.safetyManagement = safetyManagement;
	}

	public String getSafetyManagementContentType() {
		return safetyManagementContentType;
	}

	public void setSafetyManagementContentType(String safetyManagementContentType) {
		this.safetyManagementContentType = safetyManagementContentType;
	}

	public String getSafetyManagementFileName() {
		return safetyManagementFileName;
	}

	public void setSafetyManagementFileName(String safetyManagementFileName) {
		this.safetyManagementFileName = safetyManagementFileName;
	}

	public String getSafety_management_certificate() {
		return safety_management_certificate;
	}

	public void setSafety_management_certificate(
			String safety_management_certificate) {
		this.safety_management_certificate = safety_management_certificate;
	}

	public String getSafetyRadio_msg() {
		return safetyRadio_msg;
	}

	public void setSafetyRadio_msg(String safetyRadio_msg) {
		this.safetyRadio_msg = safetyRadio_msg;
	}

	public File getSafetyRadio() {
		return safetyRadio;
	}

	public void setSafetyRadio(File safetyRadio) {
		this.safetyRadio = safetyRadio;
	}

	public String getSafetyRadioContentType() {
		return safetyRadioContentType;
	}

	public void setSafetyRadioContentType(String safetyRadioContentType) {
		this.safetyRadioContentType = safetyRadioContentType;
	}

	public String getSafetyRadioFileName() {
		return safetyRadioFileName;
	}

	public void setSafetyRadioFileName(String safetyRadioFileName) {
		this.safetyRadioFileName = safetyRadioFileName;
	}

	public String getSafety_radio_certificate() {
		return safety_radio_certificate;
	}

	public void setSafety_radio_certificate(String safety_radio_certificate) {
		this.safety_radio_certificate = safety_radio_certificate;
	}

	public String getTonnageCert_msg() {
		return tonnageCert_msg;
	}

	public void setTonnageCert_msg(String tonnageCert_msg) {
		this.tonnageCert_msg = tonnageCert_msg;
	}

	public File getTonnageCert() {
		return tonnageCert;
	}

	public void setTonnageCert(File tonnageCert) {
		this.tonnageCert = tonnageCert;
	}

	public String getTonnageCertContentType() {
		return tonnageCertContentType;
	}

	public void setTonnageCertContentType(String tonnageCertContentType) {
		this.tonnageCertContentType = tonnageCertContentType;
	}

	public String getTonnageCertFileName() {
		return tonnageCertFileName;
	}

	public void setTonnageCertFileName(String tonnageCertFileName) {
		this.tonnageCertFileName = tonnageCertFileName;
	}

	public String getTonnage_certificate() {
		return tonnage_certificate;
	}

	public void setTonnage_certificate(String tonnage_certificate) {
		this.tonnage_certificate = tonnage_certificate;
	}

	public String getVslImage_msg() {
		return vslImage_msg;
	}

	public void setVslImage_msg(String vslImage_msg) {
		this.vslImage_msg = vslImage_msg;
	}

	public File getVslImage() {
		return vslImage;
	}

	public void setVslImage(File vslImage) {
		this.vslImage = vslImage;
	}

	public String getVslImageContentType() {
		return vslImageContentType;
	}

	public void setVslImageContentType(String vslImageContentType) {
		this.vslImageContentType = vslImageContentType;
	}

	public String getVslImageFileName() {
		return vslImageFileName;
	}

	public void setVslImageFileName(String vslImageFileName) {
		this.vslImageFileName = vslImageFileName;
	}

	public String getVessel_image() {
		return vessel_image;
	}

	public void setVessel_image(String vessel_image) {
		this.vessel_image = vessel_image;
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

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getAgent_name() {
		return agent_name;
	}

	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}

	public String getVsl_cd() {
		return vsl_cd;
	}

	public void setVsl_cd(String vsl_cd) {
		this.vsl_cd = vsl_cd;
	}

	public String getVsl_name() {
		return vsl_name;
	}

	public void setVsl_name(String vsl_name) {
		this.vsl_name = vsl_name;
	}

	public Date getPcs_client_time() {
		return pcs_client_time;
	}

	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}

	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}

	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getVespro_closure() {
		return vespro_closure;
	}

	public void setVespro_closure(String vespro_closure) {
		this.vespro_closure = vespro_closure;
	}

	public String getVespro_activity() {
		return vespro_activity;
	}

	public void setVespro_activity(String vespro_activity) {
		this.vespro_activity = vespro_activity;
	}

	public Date getDate_of_keel_laying() {
		return date_of_keel_laying;
	}

	public void setDate_of_keel_laying(Date date_of_keel_laying) {
		this.date_of_keel_laying = date_of_keel_laying;
	}

	public String getMt_mv() {
		return mt_mv;
	}

	public void setMt_mv(String mt_mv) {
		this.mt_mv = mt_mv;
	}

	public List<InsurenceEBean> getInsurance() {
		return insurance;
	}

	public void setInsurance(List<InsurenceEBean> insurance) {
		this.insurance = insurance;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void setInsuranceDetails(InsurenceEBean ins) {
		insurance=new ArrayList();
		this.insurance.add(ins);
	}
	
	public List<GearEBean> getGear() {
		return gear;
	}

	public void setGear(List<GearEBean> gear) {
		this.gear = gear;
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void setGearDetails(GearEBean gr) {
		gear=new ArrayList();
		this.gear.add(gr);
	}

	public String getPort_of_registration_name() {
		if(this.portOfRegistration != null)
			return this.portOfRegistration.getPort_nm();
		return port_of_registration_name;
	}

	public void setPort_of_registration_name(String port_of_registration_name) {
		this.port_of_registration_name = port_of_registration_name;
	}

	public String getAgency_name() {
		if(this.agent != null)
			return this.agent.getAgent_nm();
		return agency_name;
	}

	public void setAgency_name(String agency_name) {
		this.agency_name = agency_name;
	}

	public String getNationality_of_the_vessel_name() {
		if(this.nationality != null)
			return this.nationality.getCountry_name();
		return nationality_of_the_vessel_name;
	}

	public void setNationality_of_the_vessel_name(
			String nationality_of_the_vessel_name) {
		this.nationality_of_the_vessel_name = nationality_of_the_vessel_name;
	}

	public String getDate_of_keel_laying_s() {
		date_of_keel_laying_s=ModelUtil.dateTimeYYYYToString(this.date_of_keel_laying);
		return date_of_keel_laying_s;
	}

	public void setDate_of_keel_laying_s(String date_of_keel_laying_s) {
		this.date_of_keel_laying_s = date_of_keel_laying_s;
		this.date_of_keel_laying=ModelUtil.stringToDateTimeYYYY(date_of_keel_laying_s);
	}
	
	public String getApproved_by() {
		return approved_by;
	}

	public void setApproved_by(String approved_by) {
		this.approved_by = approved_by;
	}

	public Date getApproval_date() {
		return approval_date;
	}

	public void setApproval_date(Date approval_date) {
		this.approval_date = approval_date;
	}

	public String getApproval_date_s() {
		approval_date_s=ModelUtil.dateTimeYYYYToString(this.approval_date);
		return approval_date_s;
	}

	public void setApproval_date_s(String approval_date_s) {
		this.approval_date=ModelUtil.stringToDateTimeYYYY(approval_date_s);
		this.approval_date_s = approval_date_s;
	}

	public String getMessgae_type() {
		return messgae_type;
	}

	public void setMessgae_type(String messgae_type) {
		this.messgae_type = messgae_type;
	}

	public String getSender_id() {
		return sender_id;
	}

	public void setSender_id(String sender_id) {
		this.sender_id = sender_id;
	}

	public PortEBean getPortOfRegistration() {
		return portOfRegistration;
	}

	public void setPortOfRegistration(PortEBean portOfRegistration) {
		this.portOfRegistration = portOfRegistration;
	}

	public PortEBean getPortOfApproval() {
		return portOfApproval;
	}

	public void setPortOfApproval(PortEBean portOfApproval) {
		this.portOfApproval = portOfApproval;
	}

	public VesselTypeEBean getVslType() {
		return vslType;
	}

	public void setVslType(VesselTypeEBean vslType) {
		this.vslType = vslType;
	}

	public CountryEBean getNationality() {
		return nationality;
	}

	public void setNationality(CountryEBean nationality) {
		this.nationality = nationality;
	}

	public AgentRegistrationEBean getAgent() {
		return agent;
	}

	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}

	public String getPcs_vessel_type_code() {
		if(this.vslType != null)
			return this.vslType.getPcs_vsl_type_cd();
		return pcs_vessel_type_code;
	}

	public void setPcs_vessel_type_code(String pcs_vessel_type_code) {
		this.pcs_vessel_type_code = pcs_vessel_type_code;
	}

	public String getPcs_port_of_registration() {
		if(this.portOfRegistration != null)
			return this.portOfRegistration.getPcs_port_cd();
		return pcs_port_of_registration;
	}

	public void setPcs_port_of_registration(String pcs_port_of_registration) {
		this.pcs_port_of_registration = pcs_port_of_registration;
	}

	public String getPcs_agency_code() {
		if(this.agent != null)
			return this.agent.getPcs_party_cd();
		return pcs_agency_code;
	}

	public void setPcs_agency_code(String pcs_agency_code) {
		this.pcs_agency_code = pcs_agency_code;
	}

	public String getPcs_nationality_of_the_vessel() {
		if(this.nationality != null)
			return this.nationality.getPcs_country_cd();
		return pcs_nationality_of_the_vessel;
	}

	public void setPcs_nationality_of_the_vessel(
			String pcs_nationality_of_the_vessel) {
		this.pcs_nationality_of_the_vessel = pcs_nationality_of_the_vessel;
	}

	public String getPcs_port_code() {
		if(this.portOfApproval != null)
			return this.portOfApproval.getPcs_port_cd();
		return pcs_port_code;
	}

	public void setPcs_port_code(String pcs_port_code) {
		this.pcs_port_code = pcs_port_code;
	}

	public String getMode_of_creation() {
		if(this.vespro_common_ref_number == null)
			this.mode_of_creation= "Form&nbsp;Entry";
		else 
			this.mode_of_creation = "PCS&nbsp;Upload";
		return mode_of_creation;
	}

	public void setMode_of_creation(String mode_of_creation) {
		this.mode_of_creation = mode_of_creation;
	}
	public String getXmlPath_msg() {
		return xmlPath_msg;
	}
	public void setXmlPath_msg(String xmlPath_msg) {
		this.xmlPath_msg = xmlPath_msg;
	}
	public File getXmlPath() {
		return xmlPath;
	}
	public void setXmlPath(File xmlPath) {
		this.xmlPath = xmlPath;
	}
	public String getXmlPathContentType() {
		return xmlPathContentType;
	}
	public void setXmlPathContentType(String xmlPathContentType) {
		this.xmlPathContentType = xmlPathContentType;
	}
	public String getXmlPathFileName() {
		return xmlPathFileName;
	}
	public void setXmlPathFileName(String xmlPathFileName) {
		this.xmlPathFileName = xmlPathFileName;
	}
	public String getXmlPath_file() {
		return xmlPath_file;
	}
	public void setXmlPath_file(String xmlPath_file) {
		this.xmlPath_file = xmlPath_file;
	}

	
	
}
