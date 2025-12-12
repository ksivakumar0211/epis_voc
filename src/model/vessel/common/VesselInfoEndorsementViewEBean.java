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
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.transaction.wharfageChargesCargo.WharfageChargesCargoEBean;
import model.portOperation.application.bermanApplication.BermanApplicationHdrEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;
import model.vessel.master.vesselType.VesselTypeEBean;
import model.vessel.transaction.actualBerthing.ActualBerthingHdrEBean;
import model.vessel.transaction.berthPlanning.BerthPlanningHdrEBean;
import model.vessel.transaction.noticeToVacateBerth.NoticeToVacateBerthEBean;
import model.vessel.transaction.outwardPilotageCertificate.OutwardPilotageCertificateEBean;
import model.vessel.transaction.pilotageCertificateForShifting.PilotageCertificateForShiftingEBean;
import model.vessel.transaction.vesselEntryCertificate.VesselEntryCertificateEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;



@Entity
@Table(name = "VS_VSINFO_ENDR_VW")
public class VesselInfoEndorsementViewEBean implements Serializable{
 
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
    private String reduced_grt_mt; 

    private String ballast_cargo_bc;
    private String zone_id; 
    public String getReduced_grt_mt() {
		return reduced_grt_mt;
	}

	public void setReduced_grt_mt(String reduced_grt_mt) {
		this.reduced_grt_mt = reduced_grt_mt;
	}

	private Date expected_arrival_date; 
    @Transient private String expected_arrival_date_s; 
    
    @Transient private Date expected_date_of_berthing; 
    @Transient private String expected_date_of_berthing_s;
    
    private Date expected_departure_date; 
    @Transient private String expected_departure_date_s; 
    
    private String cargo_desc; 
    private String cargo_tonnage;
    private String vessel_typenm;
    
    /* Achintya Start - Mapped with NoticeToVacateBerthEBean */
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "calinv_vcn")
	@Transient private NoticeToVacateBerthEBean noticeToVacateBerthEBean;
	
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
  		
  		
  		@OneToOne(cascade = CascadeType.ALL)
  		@JoinColumn(name = "calinv_vcn")
  		@Transient private ActualBerthingHdrEBean actualBerthingHdrEBean;
  		
  		//Priyanka Ends:Mapping//
    
    // priyanka starts:for query purpose //
    
	    @Transient private String draft_fwd_meter;
	    @Transient private String draft_aft_meter;
	    @Transient private String air_draft;
	    @Transient private String lastPortNm;
	    
	    @Transient private BermanApplicationHdrEBean bermanHdrEBean;
	    
    // priyanka ends:for query purpose //
	    
	    // Ayan Start
	    
	    @OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "calinv_vcn")
		@Transient private WharfageChargesCargoEBean wharfage;
	    
	    // Ayan End
	    
    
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

		public String getVessel_typenm() {
			return vessel_typenm;
		}

		public void setVessel_typenm(String vessel_typenm) {
			this.vessel_typenm = vessel_typenm;
		}
		
	
		public String getBallast_cargo_bc() {
			return ballast_cargo_bc;
		}

		public void setBallast_cargo_bc(String ballast_cargo_bc) {
			this.ballast_cargo_bc = ballast_cargo_bc;
		}

		public WharfageChargesCargoEBean getWharfage() {
			return wharfage;
		}

		public void setWharfage(WharfageChargesCargoEBean wharfage) {
			this.wharfage = wharfage;
		}

		public String getZone_id() {
			return zone_id;
		}

		public void setZone_id(String zone_id) {
			this.zone_id = zone_id;
		}
    
    
}

