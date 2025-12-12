package model.vessel.common;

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
import model.chlp.transaction.berthWiseGangAllotment.BerthWiseGangAllotmentHeaderEBean;
import model.portOperation.application.bermanApplication.BermanApplicationHdrEBean;
import model.portOperation.application.vesselAssesmentOfCharge.CalinvVCNViewEBean;
import model.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeHdrEBean;
import model.railwayOperation.transaction.assesment.AssesmentHdrEBean;
import model.railwayOperation.transaction.rakeGeneration.VesselDetailEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;
import model.vessel.master.vesselType.VesselTypeEBean;
import model.vessel.transaction.actualBerthing.ActualBerthingHdrEBean;
import model.vessel.transaction.berthPlanning.BerthPlanningHdrEBean;
import model.vessel.transaction.detentionDetails.DetentionDetailsHdrEBean;
import model.vessel.transaction.noticeToVacateBerth.NoticeToVacateBerthEBean;
import model.vessel.transaction.outwardPilotageCertificate.OutwardPilotageCertificateEBean;
import model.vessel.transaction.pilotageCertificateForShifting.PilotageCertificateForShiftingEBean;
import model.vessel.transaction.preArrivalNotification.PreArrivalNotificationEBean;
import model.vessel.transaction.tugIndent.TugIndentEBean;
import model.vessel.transaction.tugUtilization.TugUtilizationEBean;
import model.vessel.transaction.vesselEntryCertificate.VesselEntryCertificateEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;



@Entity
@Table(name = "VS_VSINFO_VW")
public class VesselInfoViewEBean implements Serializable{
 
	private static final long serialVersionUID = 1L;

	@Id
    private String calinv_vcn;//PK
	
    private String vessel_no;
    private String vessel_name;
    private String party_cd;
    private String imo_number;
    private String status_foreign_coastal;
    private String max_calinv_amd_number;
    private String mt_mv; 
    private String vessel_type; 
    private String grt_mt; 
    private String nrt_mt; 
    private String dwt_mt; 
    private String loa_meter; 
    private String last_port; 
    private String beam_meter; 
    private String vessel_typenm;
    private String next_port_call;
    private String ballast_cargo_bc;
    private String reduced_grt_mt; 
    private String voyage_number;
    private String sv_agent; 
    private String draft_fwd;
    private String draft_aft;
    private String capt;
    private String assessed;
    private String realised;
    private String zone_id;
    private String assessment_dt;
    
    @Transient private String account_no;
    
    /* new fields added on 21.05.2013 by Prosenjit,as discussed with Arnab da, Priyanka. **/
    private String  sailed_dt, agent_name, 
    country_code, country_name, line_code, line_agent_nm ;
    /* end of addition **/
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date anchorage_dt,iw_plt_board_dt,reg_dt;
    
    
    public Date getIw_plt_board_dt() {
		return iw_plt_board_dt;
	}

	public void setIw_plt_board_dt(Date iw_plt_board_dt) {
		this.iw_plt_board_dt = iw_plt_board_dt;
	}

	@Temporal(TemporalType.TIMESTAMP)
    private Date berthing_date;
    @Transient private String berthing_date_s,iw_plt_board_dt_s,reg_dt_s; 
    
    @Transient private Date meetingDt; 
    @Transient private String meetingDt_s; 
    @Transient private String meetingAmendNo; 
    @Transient private String planSlNo; 
        
    public String getVessel_typenm() {
		return vessel_typenm;
	}

	public void setVessel_typenm(String vessel_typenm) {
		this.vessel_typenm = vessel_typenm;
	}

	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_arrival_date; 
    @Transient private String expected_arrival_date_s; 
    
    @Transient private Date expected_date_of_berthing; 
    @Transient private String expected_date_of_berthing_s;
    
    private Date expected_departure_date; 
    @Transient private String expected_departure_date_s; 
    
    private String cargo_desc; 
    private String cargo_tonnage;
    
    /* Achintya Start - Mapped with NoticeToVacateBerthEBean */
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "calinv_vcn")
	@Transient private NoticeToVacateBerthEBean noticeToVacateBerthEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "calinv_vcn")
	@Transient private CalinvVCNViewEBean calinvVCNViewEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "calinv_vcn")
	@Transient private VesselAssesmentOfChargeHdrEBean vesselAssesmentOfChargeHdrEBean;

	
		
	public VesselAssesmentOfChargeHdrEBean getVesselAssesmentOfChargeHdrEBean() {
		return vesselAssesmentOfChargeHdrEBean;
	}

	public void setVesselAssesmentOfChargeHdrEBean(
			VesselAssesmentOfChargeHdrEBean vesselAssesmentOfChargeHdrEBean) {
		this.vesselAssesmentOfChargeHdrEBean = vesselAssesmentOfChargeHdrEBean;
	}

	public CalinvVCNViewEBean getCalinvVCNViewEBean() {
		return calinvVCNViewEBean;
	}

	public void setCalinvVCNViewEBean(CalinvVCNViewEBean calinvVCNViewEBean) {
		this.calinvVCNViewEBean = calinvVCNViewEBean;
	}

	/* Achintya End */
	/* Achintya Start - For NoticeToVacateBerth Page LOV */
	// NON - DB Field.
	@Transient private String currentLocationCode,currentLocationName;
	
	/* Achintya End - For NoticeToVacateBerth Page LOV */
	
	
    //Priyanka Starts:Mapping//
	
  		@OneToOne(fetch=FetchType.EAGER)
  		@JoinColumn(name="party_cd",insertable=false,updatable=false)
  		private AgentRegistrationEBean agentRegEBean;
  		
  		@Transient private String agent;
  		
  		@OneToOne(cascade = CascadeType.ALL)
  		@JoinColumn(name = "calinv_vcn")
  		@Transient private VesselEntryCertificateEBean vslEntryEBean;
  		
  		@OneToOne(cascade = CascadeType.ALL)
  		@JoinColumn(name = "calinv_vcn")
  		@Transient private OutwardPilotageCertificateEBean outPilotEBean;
  		
  		@OneToOne(cascade = CascadeType.ALL)
  		@JoinColumn(name = "calinv_vcn")
  		@Transient private PilotageCertificateForShiftingEBean pilotShiftingEBean;
  		
  		@OneToOne(cascade = CascadeType.ALL)
  		@JoinColumn(name = "vessel_type")
  		@Transient private VesselTypeEBean vslTypeEBean;
  		
  		@Transient private String vesselTypeNm;
  		
  		@OneToOne(cascade = CascadeType.ALL)
  		@JoinColumn(name = "calinv_vcn")
  		@Transient private BerthPlanningHdrEBean berthPlanningHdrEBean;
  		

  		@NotFound(action=NotFoundAction.IGNORE)
  		@OneToOne(fetch = FetchType.EAGER)
  		@JoinColumn(name = "last_port", insertable = false, updatable = false)
  		private PortEBean portEBean;
  		
  		@NotFound(action=NotFoundAction.IGNORE)
  		@OneToOne(fetch = FetchType.EAGER)
  		@JoinColumn(name = "next_port_call", insertable = false, updatable = false)
  		private PortEBean portEBean1;
  		
  		
  		@OneToOne(cascade = CascadeType.ALL)
  		@JoinColumn(name = "calinv_vcn")
  		@Transient private ActualBerthingHdrEBean actualBerthingHdrEBean;
  		
  		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "party_cd")
		@Transient private VesselDetailEBean vslDetailEBean;
  		
  		@OneToOne(cascade = CascadeType.ALL)
  		@JoinColumn(name = "calinv_vcn")
  		@Transient private PreArrivalNotificationEBean preArrivalNotiEBean;
  		
  		@OneToOne(cascade = CascadeType.ALL)
  		@JoinColumn(name = "vessel_no")
   		@Transient private TugIndentEBean tugIndent;

  		
  		@OneToOne(cascade = CascadeType.ALL)
  		@JoinColumn(name = "vessel_no")
  		@Transient private TugUtilizationEBean tugUtilization;
  		
   		//Priyanka Ends:Mapping//
    
    // priyanka starts:for query purpose //
    
	    @Transient private String draft_fwd_meter;
	    @Transient private String draft_aft_meter;
	    @Transient private String air_draft;
	    @Transient private String lastPortNm,nextPortNm;
	    
	    @Transient private BermanApplicationHdrEBean bermanHdrEBean;
	    
    // priyanka ends:for query purpose //
    
	    @NotFound(action=NotFoundAction.IGNORE)
  		@OneToOne(fetch = FetchType.EAGER)
  		@JoinColumn(name = "vessel_no", insertable = false, updatable = false)
  		private AssesmentHdrEBean assesmentHdrEBean;
	    
	    // Ayan Start
	    @OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "calinv_vcn")
		@Transient private BerthWiseGangAllotmentHeaderEBean berthWiseGang;
	    
	    // Ayan End
	    
	/** Prosenjit start  **/
	    @Transient private String anchorage_dt_s; 
	    
//	    @OneToOne(cascade = CascadeType.ALL)
//		@JoinColumn(name = "calinv_vcn")
		@Transient private DetentionDetailsHdrEBean dtnDtailHdrEBean;    
	    public DetentionDetailsHdrEBean getDtnDtailHdrEBean() {
			return dtnDtailHdrEBean;
		}
		public void setDtnDtailHdrEBean(DetentionDetailsHdrEBean dtnDtailHdrEBean) {
			this.dtnDtailHdrEBean = dtnDtailHdrEBean;
		}
		
		public String getAnchorage_dt_s() {
			anchorage_dt_s=ModelUtil.dateTimeYYYYToString(this.anchorage_dt);
			return anchorage_dt_s;
			
		}
		public void setAnchorage_dt_s(String anchorage_dt_s) {
			this.anchorage_dt_s = anchorage_dt_s;
			this.anchorage_dt=ModelUtil.stringToDateTimeYYYY(anchorage_dt_s);	
		}
		
		public String getIw_plt_board_dt_s() {
			iw_plt_board_dt_s=ModelUtil.dateTimeYYYYToString(this.iw_plt_board_dt);
			return iw_plt_board_dt_s;
		}

		public void setIw_plt_board_dt_s(String iw_plt_board_dt_s) {
			this.iw_plt_board_dt_s = iw_plt_board_dt_s;
			this.iw_plt_board_dt=ModelUtil.stringToDateTimeYYYY(iw_plt_board_dt_s);
		}
	    
	/** Prosenjit end **/
	    
	public String getImo_number() {
		return imo_number;
	}

	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getCalinv_vcn() {
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getParty_cd() {
		return party_cd;
	}

	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}

	public String getMax_calinv_amd_number() {
		return max_calinv_amd_number;
	}

	public void setMax_calinv_amd_number(String max_calinv_amd_number) {
		this.max_calinv_amd_number = max_calinv_amd_number;
	}

	public String getMt_mv() {
		return mt_mv;
	}

	public void setMt_mv(String mt_mv) {
		this.mt_mv = mt_mv;
	}

	public String getVessel_type() {
		return vessel_type;
	}

	public void setVessel_type(String vessel_type) {
		this.vessel_type = vessel_type;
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

	public String getLoa_meter() {
		return loa_meter;
	}

	public void setLoa_meter(String loa_meter) {
		this.loa_meter = loa_meter;
	}

	public Date getExpected_arrival_date() {
		return expected_arrival_date;
	}

	public void setExpected_arrival_date(Date expected_arrival_date) {
		this.expected_arrival_date = expected_arrival_date;
	}

	public Date getExpected_departure_date() {
		return expected_departure_date;
	}

	public void setExpected_departure_date(Date expected_departure_date) {
		this.expected_departure_date = expected_departure_date;
	}

	public String getCargo_desc() {
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}

	public String getCargo_tonnage() {
		return cargo_tonnage;
	}

	public void setCargo_tonnage(String cargo_tonnage) {
		this.cargo_tonnage = cargo_tonnage;
	}
	
	public String getAgent() {
			if (this.agentRegEBean != null)
			{
				return this.agentRegEBean.getAgent_nm();
			}
			return agent;
		}

		public void setAgent(String agent) {
			this.agent = agent;
		}

		public AgentRegistrationEBean getAgentRegEBean() {
			return agentRegEBean;
		}

		public void setAgentRegEBean(AgentRegistrationEBean agentRegEBean) {
			this.agentRegEBean = agentRegEBean;
		}

		public VesselEntryCertificateEBean getVslEntryEBean() {
			return vslEntryEBean;
		}

		public void setVslEntryEBean(VesselEntryCertificateEBean vslEntryEBean) {
			this.vslEntryEBean = vslEntryEBean;
		}

		public String getDraft_fwd_meter() {
			if (this.bermanHdrEBean != null)
			{
				return this.bermanHdrEBean.getDraft_fwd_meter();
			}
			return draft_fwd_meter;
		}

		public void setDraft_fwd_meter(String draft_fwd_meter) {
			this.draft_fwd_meter = draft_fwd_meter;
		}

		public String getDraft_aft_meter() {
			if (this.bermanHdrEBean != null)
			{
				return this.bermanHdrEBean.getDraft_aft_meter();
			}
			return draft_aft_meter;
		}

		public void setDraft_aft_meter(String draft_aft_meter) {
			this.draft_aft_meter = draft_aft_meter;
		}

		public String getAir_draft() {
			if (this.bermanHdrEBean != null)
			{
				return this.bermanHdrEBean.getAir_draft();
			}
			return air_draft;
		}

		public void setAir_draft(String air_draft) {
			this.air_draft = air_draft;
		}

		public String getVesselTypeNm() {
			if (this.vslTypeEBean != null)
			{
				return this.vslTypeEBean.getVsl_type_name();
			}
			return vesselTypeNm;
		}

		public void setVesselTypeNm(String vesselTypeNm) {
			this.vesselTypeNm = vesselTypeNm;
		}

		public BermanApplicationHdrEBean getBermanHdrEBean() {
			return bermanHdrEBean;
		}

		public void setBermanHdrEBean(BermanApplicationHdrEBean bermanHdrEBean) {
			this.bermanHdrEBean = bermanHdrEBean;
		}

		public VesselTypeEBean getVslTypeEBean() {
			return vslTypeEBean;
		}

		public void setVslTypeEBean(VesselTypeEBean vslTypeEBean) {
			this.vslTypeEBean = vslTypeEBean;
		}

		public String getExpected_arrival_date_s() {
			expected_arrival_date_s=ModelUtil.dateTimeYYYYToString(this.expected_arrival_date);
			return expected_arrival_date_s;
		}

		public void setExpected_arrival_date_s(String expected_arrival_date_s) {
			this.expected_arrival_date_s = expected_arrival_date_s;
			this.expected_arrival_date=ModelUtil.stringToDateTimeYYYY(expected_arrival_date_s);
		}

		public String getExpected_departure_date_s() {
			expected_departure_date_s=ModelUtil.dateTimeYYYYToString(this.expected_departure_date);
			return expected_departure_date_s;
		}

		public void setExpected_departure_date_s(String expected_departure_date_s) {
			this.expected_departure_date_s = expected_departure_date_s;
			this.expected_departure_date=ModelUtil.stringToDateTimeYYYY(expected_departure_date_s);
		}

		public Date getExpected_date_of_berthing() {
			if (this.bermanHdrEBean != null)
			{
				return this.bermanHdrEBean.getExpected_date_of_berthing();
			}
			return expected_date_of_berthing;
		}

		public void setExpected_date_of_berthing(Date expected_date_of_berthing) {
			this.expected_date_of_berthing = expected_date_of_berthing;
		}

		public String getExpected_date_of_berthing_s() {
			expected_date_of_berthing_s=ModelUtil.dateTimeYYYYToString(this.expected_date_of_berthing);
			return expected_date_of_berthing_s;
		}

		public void setExpected_date_of_berthing_s(String expected_date_of_berthing_s) {
			this.expected_date_of_berthing_s = expected_date_of_berthing_s;
			this.expected_date_of_berthing=ModelUtil.stringToDateTimeYYYY(expected_date_of_berthing_s);
		}

		public BerthPlanningHdrEBean getBerthPlanningHdrEBean() {
			return berthPlanningHdrEBean;
		}

		public void setBerthPlanningHdrEBean(BerthPlanningHdrEBean berthPlanningHdrEBean) {
			this.berthPlanningHdrEBean = berthPlanningHdrEBean;
		}

		public String getLast_port() {
			return last_port;
		}

		public void setLast_port(String last_port) {
			this.last_port = last_port;
		}

		public String getLastPortNm() {
			if (this.portEBean != null)
			{
				return this.portEBean.getPort_nm();
			}
			return lastPortNm;
		}

		public void setLastPortNm(String lastPortNm) {
			this.lastPortNm = lastPortNm;
		}
		
		//--------------ADDED BY: Subhajit :STARTS----------------------------------------
		
		public String getNextPortNm() {
			if (this.portEBean1 != null)
			{
				return this.portEBean1.getPort_nm();
			}
			return nextPortNm;
		}

		public void setNextPortNm(String nextPortNm) {
			this.nextPortNm = nextPortNm;
		}
		
		
		public PortEBean getPortEBean1() {
			return portEBean1;
		}

		public void setPortEBean1(PortEBean portEBean1) {
			this.portEBean1 = portEBean1;
		}
		
		
		//--------------ADDED BY: Subhajit :ENDS----------------------------------------

		public PortEBean getPortEBean() {
			return portEBean;
		}

		public void setPortEBean(PortEBean portEBean) {
			this.portEBean = portEBean;
		}

		public ActualBerthingHdrEBean getActualBerthingHdrEBean() {
			return actualBerthingHdrEBean;
		}

		public void setActualShiftingHdrEBean(
				ActualBerthingHdrEBean actualBerthingHdrEBean) {
			this.actualBerthingHdrEBean = actualBerthingHdrEBean;
		}

		public NoticeToVacateBerthEBean getNoticeToVacateBerthEBean() {
			return noticeToVacateBerthEBean;
		}

		public void setNoticeToVacateBerthEBean(
				NoticeToVacateBerthEBean noticeToVacateBerthEBean) {
			this.noticeToVacateBerthEBean = noticeToVacateBerthEBean;
		}

		public String getStatus_foreign_coastal() {
			return status_foreign_coastal;
		}

		public void setStatus_foreign_coastal(String status_foreign_coastal) {
			this.status_foreign_coastal = status_foreign_coastal;
		}

		public String getCurrentLocationCode() {
			return currentLocationCode;
		}

		public void setCurrentLocationCode(String currentLocationCode) {
			this.currentLocationCode = currentLocationCode;
		}

		public String getCurrentLocationName() {
			return currentLocationName;
		}

		public void setCurrentLocationName(String currentLocationName) {
			this.currentLocationName = currentLocationName;
		}

		public OutwardPilotageCertificateEBean getOutPilotEBean() {
			return outPilotEBean;
		}

		public void setOutPilotEBean(OutwardPilotageCertificateEBean outPilotEBean) {
			this.outPilotEBean = outPilotEBean;
		}

		public PilotageCertificateForShiftingEBean getPilotShiftingEBean() {
			return pilotShiftingEBean;
		}

		public void setPilotShiftingEBean(
				PilotageCertificateForShiftingEBean pilotShiftingEBean) {
			this.pilotShiftingEBean = pilotShiftingEBean;
		}

		public void setActualBerthingHdrEBean(
				ActualBerthingHdrEBean actualBerthingHdrEBean) {
			this.actualBerthingHdrEBean = actualBerthingHdrEBean;
		}

		public VesselDetailEBean getVslDetailEBean() {
			return vslDetailEBean;
		}

		public void setVslDetailEBean(VesselDetailEBean vslDetailEBean) {
			this.vslDetailEBean = vslDetailEBean;
		}

		public AssesmentHdrEBean getAssesmentHdrEBean() {
			return assesmentHdrEBean;
		}

		public void setAssesmentHdrEBean(AssesmentHdrEBean assesmentHdrEBean) {
			this.assesmentHdrEBean = assesmentHdrEBean;
		}

		public String getBeam_meter() {
			return beam_meter;
		}

		public void setBeam_meter(String beam_meter) {
			this.beam_meter = beam_meter;
		}

		public String getNext_port_call() {
			return next_port_call;
		}

		public void setNext_port_call(String next_port_call) {
			this.next_port_call = next_port_call;
		}

		public String getBallast_cargo_bc() {
			return ballast_cargo_bc;
		}

		public void setBallast_cargo_bc(String ballast_cargo_bc) {
			this.ballast_cargo_bc = ballast_cargo_bc;
		}

		public String getReduced_grt_mt() {
			return reduced_grt_mt;
		}

		public void setReduced_grt_mt(String reduced_grt_mt) {
			this.reduced_grt_mt = reduced_grt_mt;
		}

		public Date getAnchorage_dt() {
			return anchorage_dt;
		}

		public void setAnchorage_dt(Date anchorage_dt) {
			this.anchorage_dt = anchorage_dt;
		}

		public BerthWiseGangAllotmentHeaderEBean getBerthWiseGang() {
			return berthWiseGang;
		}

		public void setBerthWiseGang(BerthWiseGangAllotmentHeaderEBean berthWiseGang) {
			this.berthWiseGang = berthWiseGang;
		}

		public String getVoyage_number() {
			return voyage_number;
		}

		public void setVoyage_number(String voyage_number) {
			this.voyage_number = voyage_number;
		}

		public String getSv_agent() {
			return sv_agent;
		}

		public void setSv_agent(String sv_agent) {
			this.sv_agent = sv_agent;
		}

		public String getDraft_fwd() {
			return draft_fwd;
		}

		public void setDraft_fwd(String draft_fwd) {
			this.draft_fwd = draft_fwd;
		}

		public String getDraft_aft() {
			return draft_aft;
		}

		public void setDraft_aft(String draft_aft) {
			this.draft_aft = draft_aft;
		}

		public Date getBerthing_date() {
			return berthing_date;
		}

		public void setBerthing_date(Date berthing_date) {
			this.berthing_date = berthing_date;
		}

		public String getBerthing_date_s() {
			berthing_date_s=ModelUtil.dateTimeYYYYToString(this.berthing_date);
			return berthing_date_s;
		}

		public void setBerthing_date_s(String berthing_date_s) {
			this.berthing_date_s = berthing_date_s;
			this.berthing_date=ModelUtil.stringToDateTimeYYYY(berthing_date_s);
		}

		public String getCapt() {
			return capt;
		}

		public void setCapt(String capt) {
			this.capt = capt;
		}

		public PreArrivalNotificationEBean getPreArrivalNotiEBean() {
			return preArrivalNotiEBean;
		}

		public void setPreArrivalNotiEBean(
				PreArrivalNotificationEBean preArrivalNotiEBean) {
			this.preArrivalNotiEBean = preArrivalNotiEBean;
		}

		public String getAssessed() {
			return assessed;
		}

		public void setAssessed(String assessed) {
			this.assessed = assessed;
		}

		public String getRealised() {
			return realised;
		}

		public void setRealised(String realised) {
			this.realised = realised;
		}

		public Date getMeetingDt() {
			return meetingDt;
		}

		public void setMeetingDt(Date meetingDt) {
			this.meetingDt = meetingDt;
		}

		public String getMeetingDt_s() {
			meetingDt_s=ModelUtil.dateYYYYToString(this.meetingDt);
			return meetingDt_s;
		}

		public void setMeetingDt_s(String meetingDt_s) {
			this.meetingDt_s = meetingDt_s;
			this.meetingDt=ModelUtil.stringToDateYYYY(meetingDt_s);
		}

		public String getPlanSlNo() {
			return planSlNo;
		}

		public void setPlanSlNo(String planSlNo) {
			this.planSlNo = planSlNo;
		}

		public String getMeetingAmendNo() {
			return meetingAmendNo;
		}

		public void setMeetingAmendNo(String meetingAmendNo) {
			this.meetingAmendNo = meetingAmendNo;
		}

		public String getZone_id() {
			return zone_id;
		}

		public void setZone_id(String zone_id) {
			this.zone_id = zone_id;
		}

		public TugIndentEBean getTugIndent() {
			return tugIndent;
		}

		public void setTugIndent(TugIndentEBean tugIndent) {
			this.tugIndent = tugIndent;
		}

		public TugUtilizationEBean getTugUtilization() {
			return tugUtilization;
		}

		public void setTugUtilization(TugUtilizationEBean tugUtilization) {
			this.tugUtilization = tugUtilization;
		}

		public String getAssessment_dt() {
			return assessment_dt;
		}

		public void setAssessment_dt(String assessment_dt) {
			this.assessment_dt = assessment_dt;
		}

		public String getSailed_dt() {
			return sailed_dt;
		}

		public void setSailed_dt(String sailed_dt) {
			this.sailed_dt = sailed_dt;
		}

		public String getAgent_name() {
			return agent_name;
		}

		public void setAgent_name(String agent_name) {
			this.agent_name = agent_name;
		}

		public String getCountry_code() {
			return country_code;
		}

		public void setCountry_code(String country_code) {
			this.country_code = country_code;
		}

		public String getCountry_name() {
			return country_name;
		}

		public void setCountry_name(String country_name) {
			this.country_name = country_name;
		}

		public String getLine_code() {
			return line_code;
		}

		public void setLine_code(String line_code) {
			this.line_code = line_code;
		}

		public String getLine_agent_nm() {
			return line_agent_nm;
		}

		public void setLine_agent_nm(String line_agent_nm) {
			this.line_agent_nm = line_agent_nm;
		}

		public String getAccount_no() {
			return account_no;
		}

		public void setAccount_no(String account_no) {
			this.account_no = account_no;
		}

		public Date getReg_dt() {
			return reg_dt;
		}

		public void setReg_dt(Date reg_dt) {
			this.reg_dt = reg_dt;
		}

		public String getReg_dt_s() {
			reg_dt_s=ModelUtil.dateTimeYYYYToString(this.reg_dt);
			return reg_dt_s;
		}

		public void setReg_dt_s(String reg_dt_s) {
			this.reg_dt_s = reg_dt_s;
			this.reg_dt=ModelUtil.stringToDateTimeYYYY(reg_dt_s);
		}

	
}

