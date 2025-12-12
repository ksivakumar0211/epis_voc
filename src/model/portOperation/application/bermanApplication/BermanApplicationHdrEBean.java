/*********************************************************************
 *
 * File Name:				BermanEBean.java
 * Date of Creation:		    08-MAY-2012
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

package model.portOperation.application.bermanApplication;

import java.io.File;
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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;

@Entity
@IdClass(BermanApplicationHdrPK.class)
@Table(name = "VS_TH_BERMAN_VOYAGE_PCS")
public class BermanApplicationHdrEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	private String berman_document_number;// PK
	@Id
	private String berman_ammendment_number;// PK
	
	private String berman_common_ref_number;
/////////////////// For Approval:Priyanka Starts ///////////////////
	private String approved_reject_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date approved_reject_on; 
	@Transient private String approved_reject_on_s; 
	
	private String rejection_reason; 
/////////////////// For Approval:Priyanka Starts ///////////////////	
	// private String vessel_name;
	private String rec_type;
	
	private String berman_vcn;
	/*@Transient
	private String imo_number;
	@Transient
	private String calinv_vcn;
	@Transient
	private String voyage_number;*/
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	//@JoinColumn(name = "berman_vcn", insertable = false, updatable = false,referencedColumnName="calinv_vcn")
	@JoinColumn(name = "berman_vcn", insertable = false, updatable = false)
	private BermanVCNViewEBean bermanVCNView;
	
	private String call_sign;
	private String imo_no;
	private String voyage_no;
	@Transient
	private String vesselName;
	
	private String ship_agent_cd;
	@Transient	private String agent_name;
	@Transient	private String pcs_agent_name;

//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "ship_agent_cd", insertable = false, updatable = false)
//	private CALINFHeaderEBean calinfHdrEBean;
	//private AgentRegistrationEBean agent;

	private String line_mlo_cd;
	@Transient	private String mlo_name;
	@Transient	private String pcs_mlo_name;

//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "line_mlo_cd", insertable = false, updatable = false)
//	private CALINFHeaderEBean calinfHdrEBean1;
	//private AgentRegistrationEBean agent1;

	private String owner_protecting_agent;
	@Transient
	private String pcs_party_cd2;
	@Transient
	private String party_name2;

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "owner_protecting_agent", insertable = false, updatable = false)
	private AgentRegistrationEBean agent2;

	private String vessel_type;
	@Transient
	private String vslTypeName;
	@Transient
	private String pcsVsl_type_cd;

//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "vessel_type", insertable = false, updatable = false)
//	private VesselTypeEBean vesseType;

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
	private String anchorage_berth;
	
	// Date fields needed for LOV,as instructed by Suvashis da.
	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_date_of_arrival;
	@Transient String expected_date_of_arrival_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_date_of_departure;
	@Transient String expected_date_of_departure_s;
	// End of change.
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_date_of_berthing;	
	@Transient
	private String expected_date_of_berthing_s;
	

	private String name_of_master;

	private String purpose_of_visit_docking;
	@Transient
	private String descriptPurpose;

//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "purpose_of_visit_docking", insertable = false, updatable = false, referencedColumnName="field_code")
//	private PoTabDet8025ViewEbean PoTabDet8025View_purpose;

	private String next_port_of_call;
	@Transient
	private String pcs_port_cd_next;
	@Transient
	private String port_nm_next;

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "next_port_of_call", insertable = false, updatable = false)
	private PortEBean portBean_next;

	private String destination_port;
	@Transient
	private String pcs_port_cd_dest;
	@Transient
	private String port_nm_dest;

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "destination_port", insertable = false, updatable = false)
	private PortEBean portBean_dest;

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
	private String qty_of_sludge_dirty_oil;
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
	@Transient
	private String descript_reason;

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "reason_of_re_enter", insertable = false, updatable = false)
	private PoTabDet8025ViewEbean PoTabDet8025View_reason;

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
	private String bank_micr_code;
	private String bank_account_number;
	private String vessel_met_with_acc;
	private String status_flag;
	private String zone_id;
	@Transient
	private String statusFlagDesc;
	
	@Transient
	private String anchorageBerthDesc;
	@Transient
	private String ispsLevelDesc;
	@Transient
	private String previousPortIspsLevelDesc;
	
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

	//////////////getter-setter of One to One Mapping start for LOV show-edit //////////////
	
	
	public BermanVCNViewEBean getBermanVCNView() {
		return bermanVCNView;
	}
	public void setBermanVCNView(BermanVCNViewEBean bermanVCNView) {
		this.bermanVCNView = bermanVCNView;
	}
		
	public String getPcs_agent_name() {
			if (this.bermanVCNView != null)
			{
				return this.bermanVCNView.getPcs_agent_name();
			}
			return pcs_agent_name;
		}
		public void setPcs_agent_name(String pcs_agent_name) {
			this.pcs_agent_name = pcs_agent_name;
		}
			
		public String getAgent_name() {
			if (this.bermanVCNView != null)
			{
				return this.bermanVCNView.getAgent_name();
			}
			return agent_name;
		}
		public void setAgent_name(String agent_name) {
			this.agent_name = agent_name;
		}
		
		// Vessel Name added on 16.10.2012 by Prosenjit,as instructed by Suvashis da.
		public String getVesselName() {
			if (this.bermanVCNView != null)
			{
				return this.bermanVCNView.getVessel_name();
			}
			return vesselName;
		}
		public void setVesselName(String vesselName) {
			this.vesselName = vesselName;
		}
		
		//-------------
		public String getPcs_mlo_name() {
			if (this.bermanVCNView != null)
			{
				return this.bermanVCNView.getPcs_mlo_name();
			}
			return pcs_mlo_name;
		}
		public void setPcs_mlo_name(String pcs_mlo_name) {
			this.pcs_mlo_name = pcs_mlo_name;
		}
		
		
		public String getMlo_name() {
			if (this.bermanVCNView != null)
			{
				return this.bermanVCNView.getMlo_name();
			}
			return mlo_name;
		}
		public void setMlo_name(String mlo_name) {
			this.mlo_name = mlo_name;
		}
		//----------------
		
		public String getVslTypeName() {
			if (this.bermanVCNView != null)
			{
				return this.bermanVCNView.getVsl_type_name();
			}
			return vslTypeName;
		}
		public void setVslTypeName(String vslTypeName) {
			this.vslTypeName = vslTypeName;
		}
		
		
		public String getPcsVsl_type_cd() {
			if (this.bermanVCNView != null)
			{
				return this.bermanVCNView.getPcs_vsl_type_cd();
			}
			return pcsVsl_type_cd;
		}
		public void setPcsVsl_type_cd(String pcsVsl_type_cd) {
			this.pcsVsl_type_cd = pcsVsl_type_cd;
		}
		//-----------
		public String getDescriptPurpose() {
			if (this.bermanVCNView != null)
			{
				return this.bermanVCNView.getPurpose_of_visit_desc();
			}
			return descriptPurpose;
		}
		public void setDescriptPurpose(String descriptPurpose) {
			this.descriptPurpose = descriptPurpose;
		}
		
	////////////// End of getter-setter of One to One Mapping start for LOV show-edit //////////////
	
	/*** Drop Down List Start added on 18.10.2012 ***/
		@Transient	private String modeOfPaymentDesc;
		
		public String getModeOfPaymentDesc() {
			if(this.mode_of_payment != null)
			{
				if(this.mode_of_payment.equals("P"))
					return "PCS";
				else 
					if(this.mode_of_payment.equals("E"))
						return "EDI";
					else
						if(this.mode_of_payment.equals("S"))
							return "Counter";
						else					
							return "...";
			}
			return modeOfPaymentDesc;
		}
		
		public void setModeOfPaymentDesc(String modeOfPaymentDesc) {
			this.modeOfPaymentDesc = modeOfPaymentDesc;
		}
	/***  Drop Down List End ***/
		
		
	// Berth Detail
	@OneToMany(mappedBy = "bermanApplicationHdr", cascade = CascadeType.ALL)
	private List<BerthDetailsDtlEBean> berthDetails;
	// Grab Detail
	@OneToMany(mappedBy = "bermanApplicationHdr", cascade = CascadeType.ALL)
	private List<GrabDetailsDtlEBean> grabDetails;

	// Consignee Detail
	@OneToMany(mappedBy = "bermanApplicationHdr", cascade = CascadeType.ALL)
	private List<ConsigneeDetailsDtlEBean> consigneeDetails;

	// Accident Detail
	@OneToMany(mappedBy = "bermanApplicationHdr", cascade = CascadeType.ALL)
	private List<AccidentDetailsDtlEBean> accidentDetails;

	// Vessel Route Details
	@OneToMany(mappedBy = "bermanApplicationHdr", cascade = CascadeType.ALL)
	private List<VesselRouteDetailsDtlEBean> vesselRouteDetails;

	// CargoSummeryDetails
	@OneToMany(mappedBy = "bermanApplicationHdr", cascade = CascadeType.ALL)
	private List<CargoSummeryDetailsDtlEBean> cargoSummeryDetails;

	// ContainerSummeryDetails
	@OneToMany(mappedBy = "bermanApplicationHdr", cascade = CascadeType.ALL)
	private List<ContainerSummeryDetailsDtlEBean> containerSummeryDetails;

	/* Getter Setters for the header tabs start */

	public List<ContainerSummeryDetailsDtlEBean> getContainerSummeryDetails() {
		return containerSummeryDetails;
	}

	public void setContainerSummeryDetails(
			List<ContainerSummeryDetailsDtlEBean> containerSummeryDetails) {
		this.containerSummeryDetails = containerSummeryDetails;
	}

	public List<CargoSummeryDetailsDtlEBean> getCargoSummeryDetails() {
		return cargoSummeryDetails;
	}

	public void setCargoSummeryDetails(
			List<CargoSummeryDetailsDtlEBean> cargoSummeryDetails) {
		this.cargoSummeryDetails = cargoSummeryDetails;
	}

	public List<VesselRouteDetailsDtlEBean> getVesselRouteDetails() {
		return vesselRouteDetails;
	}

	public void setVesselRouteDetails(
			List<VesselRouteDetailsDtlEBean> vesselRouteDetails) {
		this.vesselRouteDetails = vesselRouteDetails;
	}

	public List<AccidentDetailsDtlEBean> getAccidentDetails() {
		return accidentDetails;
	}

	public void setAccidentDetails(List<AccidentDetailsDtlEBean> accidentDetails) {
		this.accidentDetails = accidentDetails;
	}

	public List<ConsigneeDetailsDtlEBean> getConsigneeDetails() {
		return consigneeDetails;
	}

	public void setConsigneeDetails(
			List<ConsigneeDetailsDtlEBean> consigneeDetails) {
		this.consigneeDetails = consigneeDetails;
	}

	public List<GrabDetailsDtlEBean> getGrabDetails() {
		return grabDetails;
	}

	public void setGrabDetails(List<GrabDetailsDtlEBean> grabDetails) {
		this.grabDetails = grabDetails;
	}

	public List<BerthDetailsDtlEBean> getBerthDetails() {
		return berthDetails;
	}

	public void setBerthDetails(List<BerthDetailsDtlEBean> berthDetails) {
		this.berthDetails = berthDetails;
	}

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

//	public String getBerman_vcn() {
//		if(this.VesProCalINV != null)
//			return this.VesProCalINV.getCalinv_vcn();
//		return berman_vcn;
//	}
//
//	public void setBerman_vcn(String berman_vcn) {
//		this.berman_vcn = berman_vcn;
//	}
//
//	public String getCall_sign() {
//		if(this.VesProCalINV != null)
//			return this.VesProCalINV.getCall_sign();
//		return call_sign;
//	}
//
//	public void setCall_sign(String call_sign) {
//		this.call_sign = call_sign;
//	}
//
//	public String getImo_no() {
//		if(this.VesProCalINV != null)
//			return this.VesProCalINV.getImo_number();
//		return imo_no;
//	}
//
//	public void setImo_no(String imo_no) {
//		this.imo_no = imo_no;
//	}
//
//	public String getVoyage_no() {
//		if(this.VesProCalINV != null)
//			return this.VesProCalINV.getVoyage_number();
//		return voyage_no;
//	}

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

	public String getRot_no() {
		return rot_no;
	}

	public void setRot_no(String rot_no) {
		this.rot_no = rot_no;
	}

	public String getAnchorage_berth() {
		return anchorage_berth;
	}

	public void setAnchorage_berth(String anchorage_berth) {
		this.anchorage_berth = anchorage_berth;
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

	public String getQty_of_sludge_dirty_oil() {
		return qty_of_sludge_dirty_oil;
	}

	public void setQty_of_sludge_dirty_oil(String qty_of_sludge_dirty_oil) {
		this.qty_of_sludge_dirty_oil = qty_of_sludge_dirty_oil;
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

	public Date getIgm_dt() {
		return igm_dt;
	}

	public void setIgm_dt(Date igm_dt) {
		this.igm_dt = igm_dt;
	}

	public Date getRot_dt() {
		return rot_dt;
	}

	public void setRot_dt(Date rot_dt) {
		this.rot_dt = rot_dt;
	}

	public Date getExpected_date_of_arrival() {
		return expected_date_of_arrival;
	}

	public void setExpected_date_of_arrival(Date expected_date_of_arrival) {
		this.expected_date_of_arrival = expected_date_of_arrival;
	}

	public Date getExpected_date_of_berthing() {
		return expected_date_of_berthing;
	}

	public void setExpected_date_of_berthing(Date expected_date_of_berthing) {
		this.expected_date_of_berthing = expected_date_of_berthing;
	}

	public Date getExpected_date_of_departure() {
		return expected_date_of_departure;
	}

	public void setExpected_date_of_departure(Date expected_date_of_departure) {
		this.expected_date_of_departure = expected_date_of_departure;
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

	public String getVessel_met_with_acc() {
		return vessel_met_with_acc;
	}

	public void setVessel_met_with_acc(String vessel_met_with_acc) {
		this.vessel_met_with_acc = vessel_met_with_acc;
	}

	public String getRec_type() {
		return rec_type;
	}

	public void setRec_type(String rec_type) {
		this.rec_type = rec_type;
	}

	/* Getter Setters for the header tabs end */

	// For delete operation

	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	// Methods for IAuditBean

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public Date getModified_on() {
		return modified_on;
	}

	
	public String getIgm_dt_s() {
		igm_dt_s = ModelUtil.dateTimeYYYYToString(this.igm_dt);
		return igm_dt_s;
	}

	public void setIgm_dt_s(String igm_dt_s) {
		this.igm_dt_s = igm_dt_s;
		this.igm_dt = ModelUtil.stringToDateTimeYYYY(igm_dt_s);
	}

	public String getRot_dt_s() {
		rot_dt_s = ModelUtil.dateTimeYYYYToString(this.rot_dt);
		return rot_dt_s;
	}

	public void setRot_dt_s(String rot_dt_s) {
		this.rot_dt_s = rot_dt_s;
		this.rot_dt = ModelUtil.stringToDateTimeYYYY(rot_dt_s);
	}

	public String getExpected_date_of_arrival_s() {
		expected_date_of_arrival_s = ModelUtil.dateTimeYYYYToString(this.expected_date_of_arrival);
		return expected_date_of_arrival_s;
	}

	public void setExpected_date_of_arrival_s(String expected_date_of_arrival_s) {
		this.expected_date_of_arrival_s = expected_date_of_arrival_s;
		this.expected_date_of_arrival = ModelUtil.stringToDateTime(expected_date_of_arrival_s);
	}

	public String getExpected_date_of_berthing_s() {
		expected_date_of_berthing_s = ModelUtil.dateTimeYYYYToString(this.expected_date_of_berthing);
		return expected_date_of_berthing_s;
	}

	public void setExpected_date_of_berthing_s(String expected_date_of_berthing_s) {
		this.expected_date_of_berthing_s = expected_date_of_berthing_s;
		this.expected_date_of_berthing = ModelUtil.stringToDateTimeYYYY(expected_date_of_berthing_s);
	}

	public String getExpected_date_of_departure_s() {
		expected_date_of_departure_s = ModelUtil.dateTimeYYYYToString(this.expected_date_of_departure);
		return expected_date_of_departure_s;
	}

	public void setExpected_date_of_departure_s(String expected_date_of_departure_s) {
		this.expected_date_of_departure_s = expected_date_of_departure_s;
		this.expected_date_of_departure = ModelUtil.stringToDateTime(expected_date_of_departure_s);
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getStatusFlagDesc() {
		if (this.status_flag != null) {
			if (this.status_flag.equals("D"))
				return "Draft";
			else if (this.status_flag.equals("S"))
				return "Submit";
//////////////////////// For Approval:Priyanka Starts ////////////////////////
			else if(this.status_flag.equals("A"))
				return "Approved";
			else if(this.status_flag.equals("N"))
				return "Rejected";
////////////////////////For Approval:Priyanka Ends ////////////////////////
			else
				return "...";
		}
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

//	public String getParty_name() {
//		if (this.agent != null)
//			return this.agent.getAgent_nm();
//		return party_name;
//	}
//
//	public void setParty_name(String party_name) {
//		this.party_name = party_name;
//	}
//
//	public String getPcs_party_cd() {
//		if (this.agent != null)
//			return this.agent.getPcs_party_cd();
//		return pcs_party_cd;
//	}
//
//	public void setPcs_party_cd(String pcs_party_cd) {
//		this.pcs_party_cd = pcs_party_cd;
//	}

//	public String getParty_name1() {
//		if (this.agent1 != null)
//			return this.agent1.getAgent_nm();
//		return party_name1;
//	}

//	public void setParty_name1(String party_name1) {
//		this.party_name1 = party_name1;
//	}
//
//	public String getPcs_party_cd1() {
//		if (this.agent1 != null)
//			return this.agent1.getPcs_party_cd();
//		return pcs_party_cd1;
//	}

//	public void setPcs_party_cd1(String pcs_party_cd1) {
//		this.pcs_party_cd1 = pcs_party_cd1;
//	}

	public String getParty_name2() {
		if (this.agent2 != null)
			return this.agent2.getAgent_nm();
		return party_name2;
	}

	public void setParty_name2(String party_name2) {
		this.party_name2 = party_name2;
	}

	public String getPcs_party_cd2() {
		if (this.agent2 != null)
			return this.agent2.getPcs_party_cd();
		return pcs_party_cd2;
	}

	public void setPcs_party_cd2(String pcs_party_cd2) {
		this.pcs_party_cd2 = pcs_party_cd2;
	}

	/*public String getVsl_type_name() {
		if (this.vesseType != null)
			return this.vesseType.getVsl_type_name();			// commented due to rework 9.10.2012
		return vsl_type_name;
	}
	public void setVsl_type_name(String vsl_type_name) {
		this.vsl_type_name = vsl_type_name;
	}*/

	/*public String getPcs_vsl_type_cd() {
		if (this.vesseType != null)
			return this.vesseType.getPcs_vsl_type_cd();			// commented due to rework 9.10.2012
		return pcs_vsl_type_cd;
	}
	public void setPcs_vsl_type_cd(String pcs_vsl_type_cd) {
		this.pcs_vsl_type_cd = pcs_vsl_type_cd;
	}*/

//	public AgentRegistrationEBean getAgent() {
//		return agent;
//	}
//
//	public void setAgent(AgentRegistrationEBean agent) {
//		this.agent = agent;
//	}

//	public AgentRegistrationEBean getAgent1() {
//		return agent1;
//	}
//
//	public void setAgent1(AgentRegistrationEBean agent1) {
//		this.agent1 = agent1;
//	}

	public AgentRegistrationEBean getAgent2() {
		return agent2;
	}

	public void setAgent2(AgentRegistrationEBean agent2) {
		this.agent2 = agent2;
	}

	/*public VesselTypeEBean getVesseType() {					// commented due to rework 9.10.2012
		return vesseType;
	}
	public void setVesseType(VesselTypeEBean vesseType) {
		this.vesseType = vesseType;
	}*/

	public String getPcs_port_cd_next() {
		if (this.portBean_next != null)
			return this.portBean_next.getPcs_port_cd();
		return pcs_port_cd_next;
	}

	public void setPcs_port_cd_next(String pcs_port_cd_next) {
		this.pcs_port_cd_next = pcs_port_cd_next;
	}

	public String getPort_nm_next() {
		if (this.portBean_next != null)
			return this.portBean_next.getPort_nm();
		return port_nm_next;
	}

	public void setPort_nm_next(String port_nm_next) {
		this.port_nm_next = port_nm_next;
	}

	public PortEBean getPortBean_next() {
		return portBean_next;
	}

	public void setPortBean_next(PortEBean portBean_next) {
		this.portBean_next = portBean_next;
	}

	public String getPcs_port_cd_dest() {
		if (this.portBean_dest != null)
			return this.portBean_dest.getPcs_port_cd();
		return pcs_port_cd_dest;
	}

	public void setPcs_port_cd_dest(String pcs_port_cd_dest) {
		this.pcs_port_cd_dest = pcs_port_cd_dest;
	}

	public String getPort_nm_dest() {
		if (this.portBean_dest != null)
			return this.portBean_dest.getPort_nm();
		return port_nm_dest;
	}

	public void setPort_nm_dest(String port_nm_dest) {
		this.port_nm_dest = port_nm_dest;
	}

	public PortEBean getPortBean_dest() {
		return portBean_dest;
	}

	public void setPortBean_dest(PortEBean portBean_dest) {
		this.portBean_dest = portBean_dest;
	}

	/*public String getDescript_purpose() {
		if (this.PoTabDet8025View_purpose != null)				// commented due to rework 9.10.2012
			return this.PoTabDet8025View_purpose.getDescript();
		return descript_purpose;
	}
	public void setDescript_purpose(String descript_purpose) {
		this.descript_purpose = descript_purpose;
	}*/

	public String getDescript_reason() {
		if (this.PoTabDet8025View_reason != null)
			return this.PoTabDet8025View_reason.getDescript();
		return descript_reason;
	}

	public void setDescript_reason(String descript_reason) {
		this.descript_reason = descript_reason;
	}

	public PoTabDet8025ViewEbean getPoTabDet8025View_reason() {
		return PoTabDet8025View_reason;
	}

	public void setPoTabDet8025View_reason(
			PoTabDet8025ViewEbean poTabDet8025View_reason) {
		PoTabDet8025View_reason = poTabDet8025View_reason;
	}

	/*public PoTabDet8025ViewEbean getPoTabDet8025View_purpose() {		// commented due to rework 9.10.2012
		return PoTabDet8025View_purpose;
	}
	public void setPoTabDet8025View_purpose(
			PoTabDet8025ViewEbean poTabDet8025View_purpose) {
		PoTabDet8025View_purpose = poTabDet8025View_purpose;
	}*/

//	public String getImo_number() {
//		if (this.VesProCalINV != null)
//			return this.VesProCalINV.getImo_number();
//		return imo_number;
//	}
//
//	public void setImo_number(String imo_number) {
//		this.imo_number = imo_number;
//	}
//
	/*public String getCalinv_vcn() {
		if (this.VesProCalINV != null)
			return this.VesProCalINV.getCalinv_vcn();		/// this get-set method has been commented.
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}*/
	
	/*public VesProCalINVEBean getVesProCalINV() {			/// this get-set method has been commented.
		return VesProCalINV;
	}

	public void setVesProCalINV(VesProCalINVEBean vesProCalINV) {
		VesProCalINV = vesProCalINV;
	}*/
	
//
//	public String getVoyage_number() {
//		if (this.VesProCalINV != null)
//			return this.VesProCalINV.getVoyage_number();
//		return voyage_number;
//	}
//
//	public void setVoyage_number(String voyage_number) {
//		this.voyage_number = voyage_number;
//	}
//
//	public String getVessel_name() {
//		if (this.VesProCalINV != null)
//			return this.VesProCalINV.getVessel_name();
//		return vessel_name;
//	}
//
//	public void setVessel_name(String vessel_name) {
//		this.vessel_name = vessel_name;
//	}

	

	public String getAnchorageBerthDesc() {
		return anchorageBerthDesc;
	}

	public void setAnchorageBerthDesc(String anchorageBerthDesc) {
		this.anchorageBerthDesc = anchorageBerthDesc;
	}

	public String getIspsLevelDesc() {
		return ispsLevelDesc;
	}

	public void setIspsLevelDesc(String ispsLevelDesc) {
		this.ispsLevelDesc = ispsLevelDesc;
	}

	public String getPreviousPortIspsLevelDesc() {
		return previousPortIspsLevelDesc;
	}

	public void setPreviousPortIspsLevelDesc(String previousPortIspsLevelDesc) {
		this.previousPortIspsLevelDesc = previousPortIspsLevelDesc;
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
		approved_reject_on_s=ModelUtil.dateTimeYYYYToString(this.approved_reject_on);
		return approved_reject_on_s;
	}

	public void setApproved_reject_on_s(String approved_reject_on_s) {
		this.approved_reject_on_s = approved_reject_on_s;
		this.approved_reject_on=ModelUtil.stringToDateTimeYYYY(approved_reject_on_s);
	}

	public String getRejection_reason() {
		return rejection_reason;
	}

	public void setRejection_reason(String rejection_reason) {
		this.rejection_reason = rejection_reason;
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
	public String getBerman_vcn() {
		return berman_vcn;
	}
	public void setBerman_vcn(String berman_vcn) {
		this.berman_vcn = berman_vcn;
	}
	public String getBerman_common_ref_number() {
		return berman_common_ref_number;
	}
	public void setBerman_common_ref_number(String berman_common_ref_number) {
		this.berman_common_ref_number = berman_common_ref_number;
	}
	
}
