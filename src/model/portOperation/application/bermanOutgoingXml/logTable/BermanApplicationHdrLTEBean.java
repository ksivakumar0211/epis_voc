package model.portOperation.application.bermanOutgoingXml.logTable;

import java.io.File;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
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

@Entity
@IdClass(BermanApplicationHdrPK.class)
@Table(name = "VS_TH_BERMAN_VOYAGE_PCS_LT")
public class BermanApplicationHdrLTEBean implements Serializable {

	public BermanApplicationHdrLTEBean() {
		// TODO Auto-generated constructor stub
	}

	@Transient
	private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	@Transient
	private static DateFormat pcsDateTimeFormat = new SimpleDateFormat("ddMMyyyy:hh:mm");
	private static final long serialVersionUID = 1L;
	@Id
	private String berman_document_number;
	@Id
	private String berman_ammendment_number;
	private String berman_document_name;
	private String berman_document_type;
	private String berman_common_ref_number;
	private String rec_type;
	private String berman_vcn;
	private String call_sign;
	private String imo_no;
	private String voyage_no;
	private String ship_agent_cd;
	private String line_mlo_cd;
	private String owner_protecting_agent;
	private String vessel_type;
	private String igm_no;

	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_dt;
	@Transient
	private String igm_dt_s;

	private String rot_no;

	@Temporal(TemporalType.TIMESTAMP)
	private Date rot_dt;
	@Transient
	private String rot_dt_s;

	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_date_of_arrival;
	@Transient
	private String expected_date_of_arrival_s;

	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_date_of_berthing;
	@Transient
	private String expected_date_of_berthing_s;

	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_date_of_departure;
	@Transient
	private String expected_date_of_departure_s;

	private String name_of_master;
	private String purpose_of_visit_docking;
	private String next_port_of_call;
	private String destination_port;
	private String anchorage_berth;
	private String bank_micr_code;
	private String bank_account_number;
	private String present_displacement;
	private String draft_fwd_meter;
	private String draft_aft_meter;
	private String free_board_fw;
	private String free_board_aft;
	private String free_board_at;
	private String indian_crew_on_board;
	private String non_indian_crew_on_board;
	private String hazardous_cargo_on_board;
	private String qty_ho;
	private String qty_of_do;
	private String sludge_disposal;
	private String coming_from_yellow_fever_area;
	private String stowaway_on_board;
	private String export_cargo_ready;
	private String double_banking_required;
	private String lighterage_operation_required;
	private String floating_crane_required;
	private String shore_crane_required;
	private String fresh_water_required;
	private String gas_free_cert_attached;
	private String mode_of_payment;
	private String port_charges_after_sailing;
	private String reason_of_re_enter;
	private String remark_special_requirement;
	private String isps_level;
	private String previous_port_isps_level;
	private String person_rescued_from_sea;
	private String cargo_rescued_from_sea;
	private String air_draft;
	private String sailing_draft_fwd;
	private String sailing_draft_aft;
	private String no_of_manifold;
	private String size_of_manifold;
	private String type_of_propeller;
	private String radar_operational;
	private String no_of_radars;
	private String ais_operational;
	private String gyro_operational;
	private String combination_laddar;
	private String no_of_shacklers_ports;
	private String no_of_shacklers_starboard;
	private String anchor_seaworthy;
	private String health_clearance;
	private String number_of_fenders;
	private String number_of_grabs;
	private String vessel_met_with_acc;

	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;
	@Transient
	private String pcs_client_time_s;

	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	@Transient
	private String msg_trailer_date_s;

	private String status_flag;
	@Transient
	private String status_flag_desc;

	private String berman_closure;
	private String berman_activity;
	private String approved_reject_by;

	@Temporal(TemporalType.TIMESTAMP)
	private Date approved_reject_on;
	@Transient
	private String approved_reject_on_s;

	private String rejection_reason;
	private String pcs_document_no;
	private String sender_id;
	private String qty_of_sludge_dirty_oil;
	private String created_by;

	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	@Transient
	private String created_on_s;

	private String modified_by;

	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	@Transient
	private String modified_on_s;

	private String zone_id;
	private String message;
	@Transient
	private String xmlPath_msg;
	@Transient
	private File xmlPath;
	@Transient
	private String xmlPathContentType;
	@Transient
	private String xmlPathFileName;
	@Transient
	private String xmlPath_file;

	// Berth
	@OneToMany(mappedBy = "bermanApplicationSTEHdr", cascade = CascadeType.ALL)
	private List<BerthDetailsLTEBean> berthDetail;

	// Grab
	@OneToMany(mappedBy = "bermanApplicationSTEHdr", cascade = CascadeType.ALL)
	private List<GrabDetailsLTEBean> grabDetail;

	// Consignee
	@OneToMany(mappedBy = "bermanApplicationSTEHdr", cascade = CascadeType.ALL)
	private List<ConsigneeDetailsLTEBean> consigneeDetail;

	// Accident
	@OneToMany(mappedBy = "bermanApplicationSTEHdr", cascade = CascadeType.ALL)
	private List<AccidentDetailsLTEBean> accidentDetail;

	// VesselRoute
	@OneToMany(mappedBy = "bermanApplicationSTEHdr", cascade = CascadeType.ALL)
	private List<VesselRouteDetailsLTEBean> vesselDetail;

	// CargoSummery
	@OneToMany(mappedBy = "bermanApplicationSTEHdr", cascade = CascadeType.ALL)
	private List<CargoSummeryDetailsLTEBean> cargoDetail;

	// ContainerSummery
	@OneToMany(mappedBy = "bermanApplicationSTEHdr", cascade = CascadeType.ALL)
	private List<ContainerSummeryDetailsLTEBean> containerDetail;

	public String getBerman_document_number() {
		return berman_document_number;
	}

	public void setBerman_document_number(String berman_document_number) {
		this.berman_document_number = berman_document_number;
	}

	public String getBerman_ammendment_number() {
		return berman_ammendment_number;
	}

	public void setBerman_ammendment_number(String berman_ammendment_number) {
		this.berman_ammendment_number = berman_ammendment_number;
	}

	public String getBerman_document_name() {
		return berman_document_name;
	}

	public void setBerman_document_name(String berman_document_name) {
		this.berman_document_name = berman_document_name;
	}

	public String getBerman_document_type() {
		return berman_document_type;
	}

	public void setBerman_document_type(String berman_document_type) {
		this.berman_document_type = berman_document_type;
	}

	public String getBerman_common_ref_number() {
		return berman_common_ref_number;
	}

	public void setBerman_common_ref_number(String berman_common_ref_number) {
		this.berman_common_ref_number = berman_common_ref_number;
	}

	public String getRec_type() {
		return rec_type;
	}

	public void setRec_type(String rec_type) {
		this.rec_type = rec_type;
	}

	public String getBerman_vcn() {
		return berman_vcn;
	}

	public void setBerman_vcn(String berman_vcn) {
		this.berman_vcn = berman_vcn;
	}

	public String getCall_sign() {
		return call_sign;
	}

	public void setCall_sign(String call_sign) {
		this.call_sign = call_sign;
	}

	public String getImo_no() {
		return imo_no;
	}

	public void setImo_no(String imo_no) {
		this.imo_no = imo_no;
	}

	public String getVoyage_no() {
		return voyage_no;
	}

	public void setVoyage_no(String voyage_no) {
		this.voyage_no = voyage_no;
	}

	public String getShip_agent_cd() {
		return ship_agent_cd;
	}

	public void setShip_agent_cd(String ship_agent_cd) {
		this.ship_agent_cd = ship_agent_cd;
	}

	public String getLine_mlo_cd() {
		return line_mlo_cd;
	}

	public void setLine_mlo_cd(String line_mlo_cd) {
		this.line_mlo_cd = line_mlo_cd;
	}

	public String getOwner_protecting_agent() {
		return owner_protecting_agent;
	}

	public void setOwner_protecting_agent(String owner_protecting_agent) {
		this.owner_protecting_agent = owner_protecting_agent;
	}

	public String getVessel_type() {
		return vessel_type;
	}

	public void setVessel_type(String vessel_type) {
		this.vessel_type = vessel_type;
	}

	public String getIgm_no() {
		return igm_no;
	}

	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}

	public Date getIgm_dt() {
		return igm_dt;
	}

	public void setIgm_dt(Date igm_dt) {
		this.igm_dt = igm_dt;
	}

	public String getIgm_dt_s() {
		igm_dt_s = this.pcsDateTimeFormatString(this.igm_dt);
		return igm_dt_s;
	}

	public void setIgm_dt_s(String igm_dt_s) {
		this.igm_dt_s = igm_dt_s;
		this.igm_dt = this.stringPcsDateTimeFormat(igm_dt_s);
	}

	public String getRot_no() {
		return rot_no;
	}

	public void setRot_no(String rot_no) {
		this.rot_no = rot_no;
	}

	public Date getRot_dt() {
		return rot_dt;
	}

	public void setRot_dt(Date rot_dt) {
		this.rot_dt = rot_dt;
	}

	public String getRot_dt_s() {
		rot_dt_s = this.pcsDateTimeFormatString(this.rot_dt);
		return rot_dt_s;
	}

	public void setRot_dt_s(String rot_dt_s) {
		this.rot_dt_s = rot_dt_s;
		this.rot_dt = this.stringPcsDateTimeFormat(rot_dt_s);
	}

	public Date getExpected_date_of_arrival() {
		return expected_date_of_arrival;
	}

	public void setExpected_date_of_arrival(Date expected_date_of_arrival) {
		this.expected_date_of_arrival = expected_date_of_arrival;
	}

	public String getExpected_date_of_arrival_s() {
		expected_date_of_arrival_s = this
				.pcsDateTimeFormatString(this.expected_date_of_arrival);
		return expected_date_of_arrival_s;
	}

	public void setExpected_date_of_arrival_s(String expected_date_of_arrival_s) {
		this.expected_date_of_arrival_s = expected_date_of_arrival_s;
		this.expected_date_of_arrival = this
				.stringPcsDateTimeFormat(expected_date_of_arrival_s);
	}

	public Date getExpected_date_of_berthing() {
		return expected_date_of_berthing;
	}

	public void setExpected_date_of_berthing(Date expected_date_of_berthing) {
		this.expected_date_of_berthing = expected_date_of_berthing;
	}

	public String getExpected_date_of_berthing_s() {
		expected_date_of_berthing_s = this
				.pcsDateTimeFormatString(this.expected_date_of_berthing);
		return expected_date_of_berthing_s;
	}

	public void setExpected_date_of_berthing_s(
			String expected_date_of_berthing_s) {
		this.expected_date_of_berthing_s = expected_date_of_berthing_s;
		this.expected_date_of_berthing = this
				.stringPcsDateTimeFormat(expected_date_of_berthing_s);
	}

	public Date getExpected_date_of_departure() {
		return expected_date_of_departure;
	}

	public void setExpected_date_of_departure(Date expected_date_of_departure) {
		this.expected_date_of_departure = expected_date_of_departure;
	}

	public String getExpected_date_of_departure_s() {
		expected_date_of_departure_s = this
				.pcsDateTimeFormatString(this.expected_date_of_departure);
		return expected_date_of_departure_s;
	}

	public void setExpected_date_of_departure_s(
			String expected_date_of_departure_s) {
		this.expected_date_of_departure_s = expected_date_of_departure_s;
		this.expected_date_of_departure = this
				.stringPcsDateTimeFormat(expected_date_of_departure_s);
	}

	public String getName_of_master() {
		return name_of_master;
	}

	public void setName_of_master(String name_of_master) {
		this.name_of_master = name_of_master;
	}

	public String getPurpose_of_visit_docking() {
		return purpose_of_visit_docking;
	}

	public void setPurpose_of_visit_docking(String purpose_of_visit_docking) {
		this.purpose_of_visit_docking = purpose_of_visit_docking;
	}

	public String getNext_port_of_call() {
		return next_port_of_call;
	}

	public void setNext_port_of_call(String next_port_of_call) {
		this.next_port_of_call = next_port_of_call;
	}

	public String getDestination_port() {
		return destination_port;
	}

	public void setDestination_port(String destination_port) {
		this.destination_port = destination_port;
	}

	public String getAnchorage_berth() {
		return anchorage_berth;
	}

	public void setAnchorage_berth(String anchorage_berth) {
		this.anchorage_berth = anchorage_berth;
	}

	public String getBank_micr_code() {
		return bank_micr_code;
	}

	public void setBank_micr_code(String bank_micr_code) {
		this.bank_micr_code = bank_micr_code;
	}

	public String getBank_account_number() {
		return bank_account_number;
	}

	public void setBank_account_number(String bank_account_number) {
		this.bank_account_number = bank_account_number;
	}

	public String getPresent_displacement() {
		return present_displacement;
	}

	public void setPresent_displacement(String present_displacement) {
		this.present_displacement = present_displacement;
	}

	public String getDraft_fwd_meter() {
		return draft_fwd_meter;
	}

	public void setDraft_fwd_meter(String draft_fwd_meter) {
		this.draft_fwd_meter = draft_fwd_meter;
	}

	public String getDraft_aft_meter() {
		return draft_aft_meter;
	}

	public void setDraft_aft_meter(String draft_aft_meter) {
		this.draft_aft_meter = draft_aft_meter;
	}

	public String getFree_board_fw() {
		return free_board_fw;
	}

	public void setFree_board_fw(String free_board_fw) {
		this.free_board_fw = free_board_fw;
	}

	public String getFree_board_aft() {
		return free_board_aft;
	}

	public void setFree_board_aft(String free_board_aft) {
		this.free_board_aft = free_board_aft;
	}

	public String getFree_board_at() {
		return free_board_at;
	}

	public void setFree_board_at(String free_board_at) {
		this.free_board_at = free_board_at;
	}

	public String getIndian_crew_on_board() {
		return indian_crew_on_board;
	}

	public void setIndian_crew_on_board(String indian_crew_on_board) {
		this.indian_crew_on_board = indian_crew_on_board;
	}

	public String getNon_indian_crew_on_board() {
		return non_indian_crew_on_board;
	}

	public void setNon_indian_crew_on_board(String non_indian_crew_on_board) {
		this.non_indian_crew_on_board = non_indian_crew_on_board;
	}

	public String getHazardous_cargo_on_board() {
		return hazardous_cargo_on_board;
	}

	public void setHazardous_cargo_on_board(String hazardous_cargo_on_board) {
		this.hazardous_cargo_on_board = hazardous_cargo_on_board;
	}

	public String getQty_ho() {
		return qty_ho;
	}

	public void setQty_ho(String qty_ho) {
		this.qty_ho = qty_ho;
	}

	public String getQty_of_do() {
		return qty_of_do;
	}

	public void setQty_of_do(String qty_of_do) {
		this.qty_of_do = qty_of_do;
	}

	public String getSludge_disposal() {
		return sludge_disposal;
	}

	public void setSludge_disposal(String sludge_disposal) {
		this.sludge_disposal = sludge_disposal;
	}

	public String getComing_from_yellow_fever_area() {
		return coming_from_yellow_fever_area;
	}

	public void setComing_from_yellow_fever_area(
			String coming_from_yellow_fever_area) {
		this.coming_from_yellow_fever_area = coming_from_yellow_fever_area;
	}

	public String getStowaway_on_board() {
		return stowaway_on_board;
	}

	public void setStowaway_on_board(String stowaway_on_board) {
		this.stowaway_on_board = stowaway_on_board;
	}

	public String getExport_cargo_ready() {
		return export_cargo_ready;
	}

	public void setExport_cargo_ready(String export_cargo_ready) {
		this.export_cargo_ready = export_cargo_ready;
	}

	public String getDouble_banking_required() {
		return double_banking_required;
	}

	public void setDouble_banking_required(String double_banking_required) {
		this.double_banking_required = double_banking_required;
	}

	public String getLighterage_operation_required() {
		return lighterage_operation_required;
	}

	public void setLighterage_operation_required(
			String lighterage_operation_required) {
		this.lighterage_operation_required = lighterage_operation_required;
	}

	public String getFloating_crane_required() {
		return floating_crane_required;
	}

	public void setFloating_crane_required(String floating_crane_required) {
		this.floating_crane_required = floating_crane_required;
	}

	public String getShore_crane_required() {
		return shore_crane_required;
	}

	public void setShore_crane_required(String shore_crane_required) {
		this.shore_crane_required = shore_crane_required;
	}

	public String getFresh_water_required() {
		return fresh_water_required;
	}

	public void setFresh_water_required(String fresh_water_required) {
		this.fresh_water_required = fresh_water_required;
	}

	public String getGas_free_cert_attached() {
		return gas_free_cert_attached;
	}

	public void setGas_free_cert_attached(String gas_free_cert_attached) {
		this.gas_free_cert_attached = gas_free_cert_attached;
	}

	public String getMode_of_payment() {
		return mode_of_payment;
	}

	public void setMode_of_payment(String mode_of_payment) {
		this.mode_of_payment = mode_of_payment;
	}

	public String getPort_charges_after_sailing() {
		return port_charges_after_sailing;
	}

	public void setPort_charges_after_sailing(String port_charges_after_sailing) {
		this.port_charges_after_sailing = port_charges_after_sailing;
	}

	public String getReason_of_re_enter() {
		return reason_of_re_enter;
	}

	public void setReason_of_re_enter(String reason_of_re_enter) {
		this.reason_of_re_enter = reason_of_re_enter;
	}

	public String getRemark_special_requirement() {
		return remark_special_requirement;
	}

	public void setRemark_special_requirement(String remark_special_requirement) {
		this.remark_special_requirement = remark_special_requirement;
	}

	public String getIsps_level() {
		return isps_level;
	}

	public void setIsps_level(String isps_level) {
		this.isps_level = isps_level;
	}

	public String getPrevious_port_isps_level() {
		return previous_port_isps_level;
	}

	public void setPrevious_port_isps_level(String previous_port_isps_level) {
		this.previous_port_isps_level = previous_port_isps_level;
	}

	public String getPerson_rescued_from_sea() {
		return person_rescued_from_sea;
	}

	public void setPerson_rescued_from_sea(String person_rescued_from_sea) {
		this.person_rescued_from_sea = person_rescued_from_sea;
	}

	public String getCargo_rescued_from_sea() {
		return cargo_rescued_from_sea;
	}

	public void setCargo_rescued_from_sea(String cargo_rescued_from_sea) {
		this.cargo_rescued_from_sea = cargo_rescued_from_sea;
	}

	public String getAir_draft() {
		return air_draft;
	}

	public void setAir_draft(String air_draft) {
		this.air_draft = air_draft;
	}

	public String getSailing_draft_fwd() {
		return sailing_draft_fwd;
	}

	public void setSailing_draft_fwd(String sailing_draft_fwd) {
		this.sailing_draft_fwd = sailing_draft_fwd;
	}

	public String getSailing_draft_aft() {
		return sailing_draft_aft;
	}

	public void setSailing_draft_aft(String sailing_draft_aft) {
		this.sailing_draft_aft = sailing_draft_aft;
	}

	public String getNo_of_manifold() {
		return no_of_manifold;
	}

	public void setNo_of_manifold(String no_of_manifold) {
		this.no_of_manifold = no_of_manifold;
	}

	public String getSize_of_manifold() {
		return size_of_manifold;
	}

	public void setSize_of_manifold(String size_of_manifold) {
		this.size_of_manifold = size_of_manifold;
	}

	public String getType_of_propeller() {
		return type_of_propeller;
	}

	public void setType_of_propeller(String type_of_propeller) {
		this.type_of_propeller = type_of_propeller;
	}

	public String getRadar_operational() {
		return radar_operational;
	}

	public void setRadar_operational(String radar_operational) {
		this.radar_operational = radar_operational;
	}

	public String getNo_of_radars() {
		return no_of_radars;
	}

	public void setNo_of_radars(String no_of_radars) {
		this.no_of_radars = no_of_radars;
	}

	public String getAis_operational() {
		return ais_operational;
	}

	public void setAis_operational(String ais_operational) {
		this.ais_operational = ais_operational;
	}

	public String getGyro_operational() {
		return gyro_operational;
	}

	public void setGyro_operational(String gyro_operational) {
		this.gyro_operational = gyro_operational;
	}

	public String getCombination_laddar() {
		return combination_laddar;
	}

	public void setCombination_laddar(String combination_laddar) {
		this.combination_laddar = combination_laddar;
	}

	public String getNo_of_shacklers_ports() {
		return no_of_shacklers_ports;
	}

	public void setNo_of_shacklers_ports(String no_of_shacklers_ports) {
		this.no_of_shacklers_ports = no_of_shacklers_ports;
	}

	public String getNo_of_shacklers_starboard() {
		return no_of_shacklers_starboard;
	}

	public void setNo_of_shacklers_starboard(String no_of_shacklers_starboard) {
		this.no_of_shacklers_starboard = no_of_shacklers_starboard;
	}

	public String getAnchor_seaworthy() {
		return anchor_seaworthy;
	}

	public void setAnchor_seaworthy(String anchor_seaworthy) {
		this.anchor_seaworthy = anchor_seaworthy;
	}

	public String getHealth_clearance() {
		return health_clearance;
	}

	public void setHealth_clearance(String health_clearance) {
		this.health_clearance = health_clearance;
	}

	public String getNumber_of_fenders() {
		return number_of_fenders;
	}

	public void setNumber_of_fenders(String number_of_fenders) {
		this.number_of_fenders = number_of_fenders;
	}

	public String getNumber_of_grabs() {
		return number_of_grabs;
	}

	public void setNumber_of_grabs(String number_of_grabs) {
		this.number_of_grabs = number_of_grabs;
	}

	public String getVessel_met_with_acc() {
		return vessel_met_with_acc;
	}

	public void setVessel_met_with_acc(String vessel_met_with_acc) {
		this.vessel_met_with_acc = vessel_met_with_acc;
	}

	public Date getPcs_client_time() {
		return pcs_client_time;
	}

	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}

	public String getPcs_client_time_s() {
		pcs_client_time_s = this.pcsDateFormatString(this.pcs_client_time);
		return pcs_client_time_s;
	}

	public void setPcs_client_time_s(String pcs_client_time_s) {
		this.pcs_client_time_s = pcs_client_time_s;
		this.pcs_client_time = this.stringPcsDateFormat(pcs_client_time_s);
	}

	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}

	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}

	public String getMsg_trailer_date_s() {
		msg_trailer_date_s = this.pcsDateTimeFormatString(this.msg_trailer_date);
		return msg_trailer_date_s;
	}

	public void setMsg_trailer_date_s(String msg_trailer_date_s) {
		this.msg_trailer_date_s = msg_trailer_date_s;
		this.msg_trailer_date = this.stringPcsDateTimeFormat(msg_trailer_date_s);
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}

	public String getBerman_closure() {
		return berman_closure;
	}

	public void setBerman_closure(String berman_closure) {
		this.berman_closure = berman_closure;
	}

	public String getBerman_activity() {
		return berman_activity;
	}

	public void setBerman_activity(String berman_activity) {
		this.berman_activity = berman_activity;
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

	public String getApproved_reject_on_s() {
		approved_reject_on_s = this
				.pcsDateTimeFormatString(this.approved_reject_on);
		return approved_reject_on_s;
	}

	public void setApproved_reject_on_s(String approved_reject_on_s) {
		this.approved_reject_on_s = approved_reject_on_s;
		this.approved_reject_on = this
				.stringPcsDateTimeFormat(approved_reject_on_s);
	}

	public String getRejection_reason() {
		return rejection_reason;
	}

	public void setRejection_reason(String rejection_reason) {
		this.rejection_reason = rejection_reason;
	}

	public String getPcs_document_no() {
		return pcs_document_no;
	}

	public void setPcs_document_no(String pcs_document_no) {
		this.pcs_document_no = pcs_document_no;
	}

	public String getSender_id() {
		return sender_id;
	}

	public void setSender_id(String sender_id) {
		this.sender_id = sender_id;
	}

	public String getQty_of_sludge_dirty_oil() {
		return qty_of_sludge_dirty_oil;
	}

	public void setQty_of_sludge_dirty_oil(String qty_of_sludge_dirty_oil) {
		this.qty_of_sludge_dirty_oil = qty_of_sludge_dirty_oil;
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

	public String getCreated_on_s() {
		created_on_s = this.pcsDateFormatString(this.created_on);
		return created_on_s;
	}

	public void setCreated_on_s(String created_on_s) {
		this.created_on_s = created_on_s;
		this.created_on = this.stringPcsDateFormat(created_on_s);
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

	public String getModified_on_s() {
		modified_on_s = this.pcsDateTimeFormatString(this.modified_on);
		return modified_on_s;
	}

	public void setModified_on_s(String modified_on_s) {
		this.modified_on_s = modified_on_s;
		this.modified_on = this.stringPcsDateTimeFormat(modified_on_s);
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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

	public String getStatus_flag_desc() {
		if (this.status_flag.equals("D"))
			return "Draft";
		if (this.status_flag.equals("S"))
			return "Submit";
		return status_flag_desc;
	}

	public void setStatus_flag_desc(String status_flag_desc) {
		this.status_flag_desc = status_flag_desc;
	}

	private String pcsDateFormatString(Date date) {
		if (date == null)
			return "";
		String s = pcsDateFormat.format(date);
		return s;
	}

	private Date stringPcsDateFormat(String date_s) {
		Date date = null;
		try {
			date = pcsDateFormat.parse(date_s);
		} catch (Exception e) {				//'ParseException' has been commented on 26.11.2012.
		}
		return date;
	}
	
	private String pcsDateTimeFormatString(Date date) {
		if (date == null)
			return "";
		String s = pcsDateTimeFormat.format(date);
		return s;
	}

	private Date stringPcsDateTimeFormat(String date_s) {
		Date date = null;
		try {
			date = pcsDateTimeFormat.parse(date_s);
		} catch (Exception e) {				//'ParseException' has been commented on 26.11.2012.
		}
		return date;
	}

	public List<BerthDetailsLTEBean> getBerthDetail() {
		return berthDetail;
	}

	public void setBerthDetail(List<BerthDetailsLTEBean> berthDetail) {
		this.berthDetail = berthDetail;
	}

	public List<GrabDetailsLTEBean> getGrabDetail() {
		return grabDetail;
	}

	public void setGrabDetail(List<GrabDetailsLTEBean> grabDetail) {
		this.grabDetail = grabDetail;
	}

	public List<ConsigneeDetailsLTEBean> getConsigneeDetail() {
		return consigneeDetail;
	}

	public void setConsigneeDetail(List<ConsigneeDetailsLTEBean> consigneeDetail) {
		this.consigneeDetail = consigneeDetail;
	}

	public List<AccidentDetailsLTEBean> getAccidentDetail() {
		return accidentDetail;
	}

	public void setAccidentDetail(List<AccidentDetailsLTEBean> accidentDetail) {
		this.accidentDetail = accidentDetail;
	}

	public List<VesselRouteDetailsLTEBean> getVesselDetail() {
		return vesselDetail;
	}

	public void setVesselDetail(List<VesselRouteDetailsLTEBean> vesselDetail) {
		this.vesselDetail = vesselDetail;
	}

	public List<CargoSummeryDetailsLTEBean> getCargoDetail() {
		return cargoDetail;
	}

	public void setCargoDetail(List<CargoSummeryDetailsLTEBean> cargoDetail) {
		this.cargoDetail = cargoDetail;
	}

	public List<ContainerSummeryDetailsLTEBean> getContainerDetail() {
		return containerDetail;
	}

	public void setContainerDetail(
			List<ContainerSummeryDetailsLTEBean> containerDetail) {
		this.containerDetail = containerDetail;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	
}
