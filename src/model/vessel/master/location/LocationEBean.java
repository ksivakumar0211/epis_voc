package model.vessel.master.location;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.portOperation.application.bermanApplication.BerthDetailsDtlEBean;
import model.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeDtlEBean;
import model.portOperation.master.permitArea.PermitAreaEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetCargoDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetContainerDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;
import model.portOperation.transaction.trafficIncentiveGeneration.TrafficIncentiveGenerationStEBean;
import model.rsm.transaction.safetyEquipments.SafetyEquipmentsEBean;
import model.util.IAuditEBean;
import model.vessel.master.berthingPriority.BerthingPriorityEBean;
import model.vessel.master.port.PortEBean;
import model.vessel.transaction.actualBerthing.BerthProgrammeDtlEBean;
import model.vessel.transaction.berthMeeting.BerthMeetingVoyageListDtlEBean;
import model.vessel.transaction.berthPlanning.BerthPlanningDtlEBean;
import model.vessel.transaction.noticeToVacateBerth.NoticeToVacateBerthEBean;
import model.vessel.transaction.outwardPilotageCertificate.OutwardPilotageCertificateEBean;
import model.vessel.transaction.pilotageCertificateForShifting.PilotageCertificateForShiftingEBean;

@Entity
@Table(name="VS_MH_LOCMASTER") 
public class LocationEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
		
	@Id private String location_cd; // PK
	private String loc_cat_cd; 
	private String man_loc_cd;
	private String port_cd;
	private String location_name;
	private String flg_anchorage_op;
	private String wharf_crane_avl_flag;
	private String del_flag;
	private String max_loc_length;
	private String min_draft_req;
	private String distance_from_anchorage;
	// Field added by Prosenjit on 8.10.2012/18.10.2012,as instructed by Subhabrata da/Suvashis da.
	private String berth_flag;
	private String berth_order;
	
	@Transient
	private String flgAnchorageOpDesc;
	
	@Transient
	private String berthForRptVs247;
	
	@Transient
	private String berthForRptVs250;
	
	@Transient
	private String wharfCraneAvlFlagDesc;
	
	@Transient
	private String delFlagDesc;
	
	@Transient
	private String portNm;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	/** Drop -down transient field added on 18.10.2012 as instructed by Suvashis da. **/
	
	@Transient	private String berthFlagDesc;
		
	public String getBerthFlagDesc() {
		if(this.berth_flag != null)
		{
			if(this.berth_flag.equals("N"))
				return "No";
			else 
				if(this.berth_flag.equals("Y"))
					return "Yes";
				else
					return "...";
		}
		return berthFlagDesc;
	}

	public void setBerthFlagDesc(String berthFlagDesc) {
		this.berthFlagDesc = berthFlagDesc;
	}
	/** Drop -down transient field added on 18.10.2012 as instructed by Suvashis da. **/
	
	
	 /* Achintya Start - Mapped with NoticeToVacateBerthEBean */
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private NoticeToVacateBerthEBean noticeToVacateBerthEBean;
		
	/* Achintya End */
	
	/* Achintya Start - Mapped With Permit Area */
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private PermitAreaEBean permitAreaEBean;
	/* Achintya Start - Mapped With Permit Area */
	
	// Priyanka Starts:Mapping //
	
	//Mapping with Header Table //


	//Mapping with Header Table:Location Category //
	
	@ManyToOne
	@JoinColumn(name="loc_cat_cd",referencedColumnName="loc_cat_cd",insertable=false, updatable=false)
	private LocationCategoryEBean LocationCategoryHdr;
	
	//Mapping with Header Table:Location Category //
	
	// DOD:Location Position Mapping //
	
			@OneToMany(mappedBy="locationPositionDod",cascade=CascadeType.ALL)
		    private List<LocationPositionEBean> locDOD;
	
	// DOD:Location Position Mapping //
			
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private BerthingPriorityEBean berthingPriEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private OutwardPilotageCertificateEBean outwardPilotCertEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private OutwardPilotageCertificateEBean outwardPilotCertEBeanForToLocName;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private PilotageCertificateForShiftingEBean pilotageCertForShiftingEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private PilotageCertificateForShiftingEBean pilotageCertForShiftingEBeanForToLocName;
					
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_cd", insertable = false, updatable = false)
	private PortEBean portEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private BerthPlanningDtlEBean berthPlanningDtlEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private BerthPlanningDtlEBean berthPlanningDtlEBeanToLocName;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="location_cd")
	@Transient private BerthMeetingVoyageListDtlEBean berthMeetVoyageListDtlEBeanFromLocName;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="location_cd")
	@Transient private BerthMeetingVoyageListDtlEBean berthMeetVoyageListDtlEBeanToLocName;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private ContainerGateInEBean containerGateInFromLoc;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private ContainerGateInEBean containerGateInToLoc;
		
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private BerthProgrammeDtlEBean berthProgDtlEBeanForLocName;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private BerthProgrammeDtlEBean berthProgDtlEBeanToLocName;
	
	// Priyanka Ends:Mapping //
	//Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private CargoLogSheetHdrEBean cargoLogSheetForLocation;
		
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private SafetyEquipmentsEBean safty;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private CargoLogSheetContainerDetailEBean container;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private CargoLogSheetCargoDetailEBean cargo;
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "location_cd")
//	@Transient private TrafficIncentiveGenerationStEBean incentive;
	
	
	
	//Ayan End
	/******Prosenjit Start One-to-one Mapping for VesselAssesmentOfChargeDtlEBean LOV show-edit*******/
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private VesselAssesmentOfChargeDtlEBean vslDtlEBeanForFromLocation;
	
	public VesselAssesmentOfChargeDtlEBean getVslDtlEBeanForFromLocation() {
		return vslDtlEBeanForFromLocation;
	}
	public void setVslDtlEBeanForFromLocation(
			VesselAssesmentOfChargeDtlEBean vslDtlEBeanForFromLocation) {
		this.vslDtlEBeanForFromLocation = vslDtlEBeanForFromLocation;
	}
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "location_cd")
	@Transient private VesselAssesmentOfChargeDtlEBean vslDtlEBeanForToLocation;
	
	public VesselAssesmentOfChargeDtlEBean getVslDtlEBeanForToLocation() {
		return vslDtlEBeanForToLocation;
	}
	public void setVslDtlEBeanForToLocation(
			VesselAssesmentOfChargeDtlEBean vslDtlEBeanForToLocation) {
		this.vslDtlEBeanForToLocation = vslDtlEBeanForToLocation;
	}
	/******Prosenjit End One-to-one Mapping for VesselAssesmentOfChargeDtlEBean LOV show-edit**********/
	
	
	
	//Ranjan start
	
	
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "location_cd")
		@Transient private BerthDetailsDtlEBean berthDetailsDtl;
		
		public BerthDetailsDtlEBean getBerthDetailsDtl() {
			return berthDetailsDtl;
		}

		public void setBerthDetailsDtl(BerthDetailsDtlEBean berthDetailsDtl) {
			this.berthDetailsDtl = berthDetailsDtl;
		}
		
		
		
		//Ranjan End
	
		
		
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

	public String getLocation_cd() {
		return location_cd;
	}

	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}

	public String getMan_loc_cd() {
		return man_loc_cd;
	}

	public void setMan_loc_cd(String man_loc_cd) {
		this.man_loc_cd = man_loc_cd;
	}

	public String getPort_cd() {
		return port_cd;
	}

	public void setPort_cd(String port_cd) {
		this.port_cd = port_cd;
	}

	public String getLocation_name() {
		return location_name;
	}

	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}

	public String getFlg_anchorage_op() {
		return flg_anchorage_op;
	}

	public void setFlg_anchorage_op(String flg_anchorage_op) {
		this.flg_anchorage_op = flg_anchorage_op;
	}

	public String getWharf_crane_avl_flag() {
		return wharf_crane_avl_flag;
	}

	public void setWharf_crane_avl_flag(String wharf_crane_avl_flag) {
		this.wharf_crane_avl_flag = wharf_crane_avl_flag;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getLoc_cat_cd() {
		return loc_cat_cd;
	}

	public void setLoc_cat_cd(String loc_cat_cd) {
		this.loc_cat_cd = loc_cat_cd;
	}

	public String getMax_loc_length() {
		return max_loc_length;
	}

	public void setMax_loc_length(String ax_loc_length) {
		this.max_loc_length = ax_loc_length;
	}

	public String getMin_draft_req() {
		return min_draft_req;
	}

	public void setMin_draft_req(String min_draft_req) {
		this.min_draft_req = min_draft_req;
	}

	public String getDistance_from_anchorage() {
		return distance_from_anchorage;
	}

	public void setDistance_from_anchorage(String distance_from_anchorage) {
		this.distance_from_anchorage = distance_from_anchorage;
	}

	public String getFlgAnchorageOpDesc() {
		if(this.flg_anchorage_op != null)
		{
			if(this.flg_anchorage_op.equals("Y"))
				return "Yes";
			else 
				if(this.flg_anchorage_op.equals("N"))
					return "No";
				else
					return "...";
		}
		return flgAnchorageOpDesc;
	}

	public void setFlgAnchorageOpDesc(String flgAnchorageOpDesc) {
		this.flgAnchorageOpDesc = flgAnchorageOpDesc;
	}

	public String getWharfCraneAvlFlagDesc() {
		if(this.wharf_crane_avl_flag != null)
		{
			if(this.wharf_crane_avl_flag.equals("Y"))
				return "Yes";
			else 
				if(this.wharf_crane_avl_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return wharfCraneAvlFlagDesc;
	}

	public void setWharfCraneAvlFlagDesc(String wharfCraneAvlFlagDesc) {
		this.wharfCraneAvlFlagDesc = wharfCraneAvlFlagDesc;
	}

	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	public BerthingPriorityEBean getBerthingPriEBean() {
		return berthingPriEBean;
	}

	public void setBerthingPriEBean(BerthingPriorityEBean berthingPriEBean) {
		this.berthingPriEBean = berthingPriEBean;
	}

	public OutwardPilotageCertificateEBean getOutwardPilotCertEBean() {
		return outwardPilotCertEBean;
	}

	public void setOutwardPilotCertEBean(
			OutwardPilotageCertificateEBean outwardPilotCertEBean) {
		this.outwardPilotCertEBean = outwardPilotCertEBean;
	}

	public OutwardPilotageCertificateEBean getOutwardPilotCertEBeanForToLocName() {
		return outwardPilotCertEBeanForToLocName;
	}

	public void setOutwardPilotCertEBeanForToLocName(
			OutwardPilotageCertificateEBean outwardPilotCertEBeanForToLocName) {
		this.outwardPilotCertEBeanForToLocName = outwardPilotCertEBeanForToLocName;
	}

public PilotageCertificateForShiftingEBean getPilotageCertForShiftingEBean() {
		return pilotageCertForShiftingEBean;
	}

	public void setPilotageCertForShiftingEBean(
			PilotageCertificateForShiftingEBean pilotageCertForShiftingEBean) {
		this.pilotageCertForShiftingEBean = pilotageCertForShiftingEBean;
	}

	public PilotageCertificateForShiftingEBean getPilotageCertForShiftingEBeanForToLocName() {
		return pilotageCertForShiftingEBeanForToLocName;
	}

	public void setPilotageCertForShiftingEBeanForToLocName(
			PilotageCertificateForShiftingEBean pilotageCertForShiftingEBeanForToLocName) {
		this.pilotageCertForShiftingEBeanForToLocName = pilotageCertForShiftingEBeanForToLocName;
	}
	
	public List<LocationPositionEBean> getLocDOD() {
		return locDOD;
	}

	public void setLocDOD(List<LocationPositionEBean> locDOD) {
		this.locDOD = locDOD;
	}

	public String getPortNm() {
		if (this.portEBean != null)
		{
			return this.portEBean.getPort_nm();
		}
		return portNm;
	}

	public void setPortNm(String portNm) {
		this.portNm = portNm;
	}

	public LocationCategoryEBean getLocationCategoryHdr() {
		return LocationCategoryHdr;
	}

	public void setLocationCategoryHdr(LocationCategoryEBean locationCategoryHdr) {
		LocationCategoryHdr = locationCategoryHdr;
	}

	public PortEBean getPortEBean() {
		return portEBean;
	}

	public void setPortEBean(PortEBean portEBean) {
		this.portEBean = portEBean;
	}

	public BerthPlanningDtlEBean getBerthPlanningDtlEBean() {
		return berthPlanningDtlEBean;
	}

	public void setBerthPlanningDtlEBean(BerthPlanningDtlEBean berthPlanningDtlEBean) {
		this.berthPlanningDtlEBean = berthPlanningDtlEBean;
	}

	public BerthPlanningDtlEBean getBerthPlanningDtlEBeanToLocName() {
		return berthPlanningDtlEBeanToLocName;
	}

	public void setBerthPlanningDtlEBeanToLocName(
			BerthPlanningDtlEBean berthPlanningDtlEBeanToLocName) {
		this.berthPlanningDtlEBeanToLocName = berthPlanningDtlEBeanToLocName;
	}

	public CargoLogSheetHdrEBean getCargoLogSheetForLocation() {
		return cargoLogSheetForLocation;
	}

	public void setCargoLogSheetForLocation(
			CargoLogSheetHdrEBean cargoLogSheetForLocation) {
		this.cargoLogSheetForLocation = cargoLogSheetForLocation;
	}

	public PermitAreaEBean getPermitAreaEBean() {
		return permitAreaEBean;
	}

	public void setPermitAreaEBean(PermitAreaEBean permitAreaEBean) {
		this.permitAreaEBean = permitAreaEBean;
	}

	public NoticeToVacateBerthEBean getNoticeToVacateBerthEBean() {
		return noticeToVacateBerthEBean;
	}

	public void setNoticeToVacateBerthEBean(
			NoticeToVacateBerthEBean noticeToVacateBerthEBean) {
		this.noticeToVacateBerthEBean = noticeToVacateBerthEBean;
	}

	public BerthMeetingVoyageListDtlEBean getBerthMeetVoyageListDtlEBeanFromLocName() {
		return berthMeetVoyageListDtlEBeanFromLocName;
	}

	public void setBerthMeetVoyageListDtlEBeanFromLocName(
			BerthMeetingVoyageListDtlEBean berthMeetVoyageListDtlEBeanFromLocName) {
		this.berthMeetVoyageListDtlEBeanFromLocName = berthMeetVoyageListDtlEBeanFromLocName;
	}

	public BerthMeetingVoyageListDtlEBean getBerthMeetVoyageListDtlEBeanToLocName() {
		return berthMeetVoyageListDtlEBeanToLocName;
	}

	public void setBerthMeetVoyageListDtlEBeanToLocName(
			BerthMeetingVoyageListDtlEBean berthMeetVoyageListDtlEBeanToLocName) {
		this.berthMeetVoyageListDtlEBeanToLocName = berthMeetVoyageListDtlEBeanToLocName;
	}
	public String getBerth_flag() {
		return berth_flag;
	}
	public void setBerth_flag(String berth_flag) {
		this.berth_flag = berth_flag;
	}
	public String getBerth_order() {
		return berth_order;
	}
	public void setBerth_order(String berth_order) {
		this.berth_order = berth_order;
	}

	public SafetyEquipmentsEBean getSafty() {
		return safty;
	}

	public void setSafty(SafetyEquipmentsEBean safty) {
		this.safty = safty;
	}

	public CargoLogSheetContainerDetailEBean getContainer() {
		return container;
	}

	public void setContainer(CargoLogSheetContainerDetailEBean container) {
		this.container = container;
	}

	public CargoLogSheetCargoDetailEBean getCargo() {
		return cargo;
	}

	public void setCargo(CargoLogSheetCargoDetailEBean cargo) {
		this.cargo = cargo;
	}

	public ContainerGateInEBean getContainerGateInToLoc() {
		return containerGateInToLoc;
	}

	public void setContainerGateInToLoc(ContainerGateInEBean containerGateInToLoc) {
		this.containerGateInToLoc = containerGateInToLoc;
	}

	public ContainerGateInEBean getContainerGateInFromLoc() {
		return containerGateInFromLoc;
	}

	public void setContainerGateInFromLoc(
			ContainerGateInEBean containerGateInFromLoc) {
		this.containerGateInFromLoc = containerGateInFromLoc;
	}

//	public TrafficIncentiveGenerationStEBean getIncentive() {
//		return incentive;
//	}
//
//	public void setIncentive(TrafficIncentiveGenerationStEBean incentive) {
//		this.incentive = incentive;
//	}

	public BerthProgrammeDtlEBean getBerthProgDtlEBeanForLocName() {
		return berthProgDtlEBeanForLocName;
	}

	public void setBerthProgDtlEBeanForLocName(
			BerthProgrammeDtlEBean berthProgDtlEBeanForLocName) {
		this.berthProgDtlEBeanForLocName = berthProgDtlEBeanForLocName;
	}

	public BerthProgrammeDtlEBean getBerthProgDtlEBeanToLocName() {
		return berthProgDtlEBeanToLocName;
	}

	public void setBerthProgDtlEBeanToLocName(
			BerthProgrammeDtlEBean berthProgDtlEBeanToLocName) {
		this.berthProgDtlEBeanToLocName = berthProgDtlEBeanToLocName;
	}

	public String getBerthForRptVs247() {
		return berthForRptVs247;
	}

	public void setBerthForRptVs247(String berthForRptVs247) {
		this.berthForRptVs247 = berthForRptVs247;
	}

	public String getBerthForRptVs250() {
		return berthForRptVs250;
	}

	public void setBerthForRptVs250(String berthForRptVs250) {
		this.berthForRptVs250 = berthForRptVs250;
	}

}
