package model.vessel.transaction.outwardPilotageCertificate;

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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.common.VesselOutwardCertificateViewEBean;
import model.vessel.master.convtmst.ConvtmstEBean;
import model.vessel.master.harbourmst.HarbourmstEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.pilot.PilotEBean;


@Entity
@Table(name="VS_T_OW_PILOTAGE_CERTF")

public class OutwardPilotageCertificateEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id
	private String ow_pilotage_certf_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ow_pilotage_certf_dt;
	@Transient
	private String ow_pilotage_certf_dt_s;

	@Temporal(TemporalType.TIMESTAMP)
	private Date pilot_board_dt;
	@Transient
	private String pilot_board_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date berth_vacate_dt;
	@Transient
	private String berth_vacate_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date pilot_disem_dt;
	@Transient
	private String pilot_disem_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date deten_from_dt;
	@Transient
	private String deten_from_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date deten_upto_dt;
	@Transient
	private String deten_upto_dt_s;
	
	@Temporal(TemporalType.DATE)
	private Date custom_clr_dt;
	@Transient
	private String custom_clr_dt_s;
	
	private String shifting_sl_no;
	private String captain_name;
	private String vessel_no; 
	private String calinv_vcn; 
	private String party_cd;
	private String vessel_name; 
	private String from_location_cd;
	private String to_location_cd; 
	private String custom_clr_no; 
	private String pilot_cd;
   	private String vt_ig_flag;
   	private String mt_thiru_flag;
   	private String mt_tuti_flag;
   	private String mt_ananya_flag;
   	private String mb_meera_flag;
   	private String mb_veena_flag;
   	private String mi_cholan_flag;
   	private String mi_vanchi_flag;
   	private String mi_tuti_flag;
   	private String draught_fwd;
   	private String draught_aft;
    private String remarks;//added by jayanta
	private String ship_paper_valid_flag;
	private String zone_id;
	@Transient
	private String shipPaperValidFlagDesc;
	
	private String port_clr_done_flag;
	@Transient
	private String portClrDoneFlagDesc;
	
//	private String draught_on_dep_flag;
//	@Transient
//	private String draughtOnDepFlagDesc;
	
	private String mv_mt_flag;
	@Transient
	private String mvMtFlagDesc;
	
	private String del_flag; 
	@Transient
	private String delFlagDesc;
	
	@Transient
	private String pilotNm;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date readiness_time;
	@Transient private String readiness_time_s;
	
	@Transient private String nextPortOfCall;
	@Transient private String nextPortOfCallName;
	
	@Transient private String portClrCertNo;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Transient private Date portClrCertDt;
	@Transient private String portClrCertDt_s;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient String dummy;
	
	private String cold_move_flag;
	@Transient private String voyageNo;
	
	private String addnl_pilot_cd;
	@Transient private String addnlPilotName;
	
	private String certf_type_flag;
	@Transient private String certfTypeFlag;
	
	private String harbourmst_cd;
	@Transient private String harbourmstName;
	
	private String dept_convt_cd;
	@Transient private String deptConvtName;
	
	// Detail Mapping Starts //

	@OneToMany(mappedBy="outwardPilotage",cascade=CascadeType.ALL)
    private List<OutwardPilotageCertificateDtlEBean> outwardPilotageDtl;
	
	// Detail Mapping Ends //

	// Priyanka Starts:Mapping//
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vessel_no", insertable = false, updatable = false)
	private VesselOutwardCertificateViewEBean vslOutViewEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "from_location_cd", insertable = false, updatable = false)
	private LocationEBean locEBean;
	
	@Transient
	private String fromLocationName;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "to_location_cd", insertable = false, updatable = false)
	private LocationEBean locEBeanForToLocName;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentBean;
	
	
	@Transient
	private String toLocationName;
	
	@Transient
	private String agent;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="pilot_cd",referencedColumnName="pilot_cd",insertable=false,updatable=false)
	private PilotEBean pilot;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="addnl_pilot_cd",referencedColumnName="pilot_cd",insertable=false,updatable=false)
	private PilotEBean addlPilot;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "harbourmst_cd", insertable = false, updatable = false)
	private HarbourmstEBean harbour;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "dept_convt_cd", insertable = false, updatable = false)
	private ConvtmstEBean conv;
		
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "calinv_vcn", insertable = false, updatable = false)
	private VesselInfoViewEBean vslInfoViewEBean;
	
	// Priyanka Ends:Mapping//
	
	public String getOw_pilotage_certf_no() {
		return ow_pilotage_certf_no;
	}

	public void setOw_pilotage_certf_no(String ow_pilotage_certf_no) {
		this.ow_pilotage_certf_no = ow_pilotage_certf_no;
	}

	public Date getOw_pilotage_certf_dt() {
		return ow_pilotage_certf_dt;
	}

	public void setOw_pilotage_certf_dt(Date ow_pilotage_certf_dt) {
		this.ow_pilotage_certf_dt = ow_pilotage_certf_dt;
	}

	public String getOw_pilotage_certf_dt_s() {
		ow_pilotage_certf_dt_s=ModelUtil.dateTimeYYYYToString(this.ow_pilotage_certf_dt);
		return ow_pilotage_certf_dt_s;
	}

	public void setOw_pilotage_certf_dt_s(String ow_pilotage_certf_dt_s) {
		this.ow_pilotage_certf_dt_s = ow_pilotage_certf_dt_s;
		this.ow_pilotage_certf_dt=ModelUtil.stringToDateTimeYYYY(ow_pilotage_certf_dt_s);
	}

	public Date getPilot_board_dt() {
		return pilot_board_dt;
	}

	public void setPilot_board_dt(Date pilot_board_dt) {
		this.pilot_board_dt = pilot_board_dt;
	}

	public String getPilot_board_dt_s() {
		pilot_board_dt_s=ModelUtil.dateTimeYYYYToString(pilot_board_dt);
		return pilot_board_dt_s;
	}

	public void setPilot_board_dt_s(String pilot_board_dt_s) {
		this.pilot_board_dt_s = pilot_board_dt_s;
		this.pilot_board_dt=ModelUtil.stringToDateTimeYYYY(pilot_board_dt_s);
	}

	public Date getBerth_vacate_dt() {
		return berth_vacate_dt;
	}

	public void setBerth_vacate_dt(Date berth_vacate_dt) {
		this.berth_vacate_dt = berth_vacate_dt;
	}

	public String getBerth_vacate_dt_s() {
		berth_vacate_dt_s=ModelUtil.dateTimeYYYYToString(berth_vacate_dt);
		return berth_vacate_dt_s;
	}

	public void setBerth_vacate_dt_s(String berth_vacate_dt_s) {
		this.berth_vacate_dt_s = berth_vacate_dt_s;
		this.berth_vacate_dt=ModelUtil.stringToDateTimeYYYY(berth_vacate_dt_s);
	}

	public Date getPilot_disem_dt() {
		return pilot_disem_dt;
	}

	public void setPilot_disem_dt(Date pilot_disem_dt) {
		this.pilot_disem_dt = pilot_disem_dt;
	}

	public String getPilot_disem_dt_s() {
		pilot_disem_dt_s=ModelUtil.dateTimeYYYYToString(pilot_disem_dt);
		return pilot_disem_dt_s;
	}

	public void setPilot_disem_dt_s(String pilot_disem_dt_s) {
		this.pilot_disem_dt_s = pilot_disem_dt_s;
		this.pilot_disem_dt=ModelUtil.stringToDateTimeYYYY(pilot_disem_dt_s);
	}

	public Date getDeten_from_dt() {
		return deten_from_dt;
	}

	public void setDeten_from_dt(Date deten_from_dt) {
		this.deten_from_dt = deten_from_dt;
	}

	public String getDeten_from_dt_s() {
		deten_from_dt_s=ModelUtil.dateTimeYYYYToString(deten_from_dt);
		return deten_from_dt_s;
	}

	public void setDeten_from_dt_s(String deten_from_dt_s) {
		this.deten_from_dt_s = deten_from_dt_s;
		this.deten_from_dt=ModelUtil.stringToDateTimeYYYY(deten_from_dt_s);
	}

	public Date getDeten_upto_dt() {
		return deten_upto_dt;
	}

	public void setDeten_upto_dt(Date deten_upto_dt) {
		this.deten_upto_dt = deten_upto_dt;
	}

	public String getDeten_upto_dt_s() {
		deten_upto_dt_s=ModelUtil.dateTimeYYYYToString(deten_upto_dt);
		return deten_upto_dt_s;
	}

	public void setDeten_upto_dt_s(String deten_upto_dt_s) {
		this.deten_upto_dt_s = deten_upto_dt_s;
		this.deten_upto_dt=ModelUtil.stringToDateTimeYYYY(deten_upto_dt_s);
	}

	public Date getCustom_clr_dt() {
		return custom_clr_dt;
	}

	public void setCustom_clr_dt(Date custom_clr_dt) {
		this.custom_clr_dt = custom_clr_dt;
	}

	public String getCustom_clr_dt_s() {
		custom_clr_dt_s=ModelUtil.dateYYYYToString(custom_clr_dt);
		return custom_clr_dt_s;
	}

	public void setCustom_clr_dt_s(String custom_clr_dt_s) {
		this.custom_clr_dt_s = custom_clr_dt_s;
		this.custom_clr_dt=ModelUtil.stringToDateYYYY(custom_clr_dt_s);
	}

	public String getCaptain_name() {
		return captain_name;
	}

	public void setCaptain_name(String captain_name) {
		this.captain_name = captain_name;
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

	public String getParty_cd() {
		return party_cd;
	}

	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getFrom_location_cd() {
		return from_location_cd;
	}

	public void setFrom_location_cd(String from_location_cd) {
		this.from_location_cd = from_location_cd;
	}

	public String getTo_location_cd() {
		return to_location_cd;
	}

	public void setTo_location_cd(String to_location_cd) {
		this.to_location_cd = to_location_cd;
	}

	public String getCustom_clr_no() {
		return custom_clr_no;
	}

	public void setCustom_clr_no(String custom_clr_no) {
		this.custom_clr_no = custom_clr_no;
	}

	public String getShip_paper_valid_flag() {
		return ship_paper_valid_flag;
	}

	public void setShip_paper_valid_flag(String ship_paper_valid_flag) {
		this.ship_paper_valid_flag = ship_paper_valid_flag;
	}

	public String getShipPaperValidFlagDesc() {
		if(this.ship_paper_valid_flag != null)
		{
			if(this.ship_paper_valid_flag.equals("Y"))
				return "Yes";
			else 
				if(this.ship_paper_valid_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return shipPaperValidFlagDesc;
	}

	public void setShipPaperValidFlagDesc(String shipPaperValidFlagDesc) {
		this.shipPaperValidFlagDesc = shipPaperValidFlagDesc;
	}

	public String getPort_clr_done_flag() {
		return port_clr_done_flag;
	}

	public void setPort_clr_done_flag(String port_clr_done_flag) {
		this.port_clr_done_flag = port_clr_done_flag;
	}

	public String getPortClrDoneFlagDesc() {
		if(this.port_clr_done_flag != null)
		{
			if(this.port_clr_done_flag.equals("Y"))
				return "Yes";
			else 
				if(this.port_clr_done_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return portClrDoneFlagDesc;
	}

	public void setPortClrDoneFlagDesc(String portClrDoneFlagDesc) {
		this.portClrDoneFlagDesc = portClrDoneFlagDesc;
	}

//	public String getDraught_on_dep_flag() {
//		return draught_on_dep_flag;
//	}
//
//	public void setDraught_on_dep_flag(String draught_on_dep_flag) {
//		this.draught_on_dep_flag = draught_on_dep_flag;
//	}
//
//	public String getDraughtOnDepFlagDesc() {
//		if(this.draught_on_dep_flag != null)
//		{
//			if(this.draught_on_dep_flag.equals("F"))
//				return "Forward";
//			else 
//				if(this.draught_on_dep_flag.equals("A"))
//					return "After";
//				else
//					return "...";
//		}
//		return draughtOnDepFlagDesc;
//	}
//
//	public void setDraughtOnDepFlagDesc(String draughtOnDepFlagDesc) {
//		this.draughtOnDepFlagDesc = draughtOnDepFlagDesc;
//	}

	public String getMv_mt_flag() {
		return mv_mt_flag;
	}

	public void setMv_mt_flag(String mv_mt_flag) {
		this.mv_mt_flag = mv_mt_flag;
	}

	public String getMvMtFlagDesc() {
		if(this.mv_mt_flag != null)
		{
			if(this.mv_mt_flag.equals("V"))
				return "MV";
			else 
				if(this.mv_mt_flag.equals("T"))
					return "MT";
				else
					return "...";
		}
		return mvMtFlagDesc;
	}

	public void setMvMtFlagDesc(String mvMtFlagDesc) {
		this.mvMtFlagDesc = mvMtFlagDesc;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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
	
	public LocationEBean getLocEBean() {
		return locEBean;
	}

	public void setLocEBean(LocationEBean locEBean) {
		this.locEBean = locEBean;
	}

	public String getFromLocationName() {
		if(this.locEBean != null)
			return this.locEBean.getLocation_name();
		return fromLocationName;
	}

	public void setFromLocationName(String fromLocationName) {
		this.fromLocationName = fromLocationName;
	}

	public LocationEBean getLocEBeanForToLocName() {
		return locEBeanForToLocName;
	}

	public void setLocEBeanForToLocName(LocationEBean locEBeanForToLocName) {
		this.locEBeanForToLocName = locEBeanForToLocName;
	}

	public String getToLocationName() {
		if(this.locEBeanForToLocName != null)
			return this.locEBeanForToLocName.getLocation_name();
		return toLocationName;
	}
	
	public void setToLocationName(String toLocationName) {
		this.toLocationName = toLocationName;
	}
	
	public String getAgent() {
		if(this.agentBean != null)
			return this.agentBean.getAgent_nm();
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	public VesselInfoViewEBean getVslInfoViewEBean() {
		return vslInfoViewEBean;
	}

	public void setVslInfoViewEBean(VesselInfoViewEBean vslInfoViewEBean) {
		this.vslInfoViewEBean = vslInfoViewEBean;
	}

	public String getPilot_cd() {
		return pilot_cd;
	}

	public void setPilot_cd(String pilot_cd) {
		this.pilot_cd = pilot_cd;
	}

	public String getVt_ig_flag() {
		return vt_ig_flag;
	}

	public void setVt_ig_flag(String vt_ig_flag) {
		this.vt_ig_flag = vt_ig_flag;
	}

	public String getMt_thiru_flag() {
		return mt_thiru_flag;
	}

	public void setMt_thiru_flag(String mt_thiru_flag) {
		this.mt_thiru_flag = mt_thiru_flag;
	}

	public String getMt_tuti_flag() {
		return mt_tuti_flag;
	}

	public void setMt_tuti_flag(String mt_tuti_flag) {
		this.mt_tuti_flag = mt_tuti_flag;
	}

	public String getMt_ananya_flag() {
		return mt_ananya_flag;
	}

	public void setMt_ananya_flag(String mt_ananya_flag) {
		this.mt_ananya_flag = mt_ananya_flag;
	}

	public String getMb_meera_flag() {
		return mb_meera_flag;
	}

	public void setMb_meera_flag(String mb_meera_flag) {
		this.mb_meera_flag = mb_meera_flag;
	}

	public String getMb_veena_flag() {
		return mb_veena_flag;
	}

	public void setMb_veena_flag(String mb_veena_flag) {
		this.mb_veena_flag = mb_veena_flag;
	}

	public String getMi_cholan_flag() {
		return mi_cholan_flag;
	}

	public void setMi_cholan_flag(String mi_cholan_flag) {
		this.mi_cholan_flag = mi_cholan_flag;
	}

	public String getMi_vanchi_flag() {
		return mi_vanchi_flag;
	}

	public void setMi_vanchi_flag(String mi_vanchi_flag) {
		this.mi_vanchi_flag = mi_vanchi_flag;
	}

	public String getMi_tuti_flag() {
		return mi_tuti_flag;
	}

	public void setMi_tuti_flag(String mi_tuti_flag) {
		this.mi_tuti_flag = mi_tuti_flag;
	}

	public String getDraught_fwd() {
		return draught_fwd;
	}

	public void setDraught_fwd(String draught_fwd) {
		this.draught_fwd = draught_fwd;
	}

	public String getDraught_aft() {
		return draught_aft;
	}

	public void setDraught_aft(String draught_aft) {
		this.draught_aft = draught_aft;
	}

	public AgentRegistrationEBean getAgentBean() {
		return agentBean;
	}

	public void setAgentBean(AgentRegistrationEBean agentBean) {
		this.agentBean = agentBean;
	}

	public String getPilotNm() {
		if(this.pilot != null)
			return this.pilot.getPilot_nm();
		return pilotNm;
	}

	public void setPilotNm(String pilotNm) {
		this.pilotNm = pilotNm;
	}

	public PilotEBean getPilot() {
		return pilot;
	}

	public void setPilot(PilotEBean pilot) {
		this.pilot = pilot;
	}

	public VesselOutwardCertificateViewEBean getVslOutViewEBean() {
		return vslOutViewEBean;
	}

	public void setVslOutViewEBean(VesselOutwardCertificateViewEBean vslOutViewEBean) {
		this.vslOutViewEBean = vslOutViewEBean;
	}

	public List<OutwardPilotageCertificateDtlEBean> getOutwardPilotageDtl() {
		return outwardPilotageDtl;
	}

	public void setOutwardPilotageDtl(
			List<OutwardPilotageCertificateDtlEBean> outwardPilotageDtl) {
		this.outwardPilotageDtl = outwardPilotageDtl;
	}

	public Date getReadiness_time() {
		return readiness_time;
	}

	public void setReadiness_time(Date readiness_time) {
		this.readiness_time = readiness_time;
	}

	public String getReadiness_time_s() {
		readiness_time_s=ModelUtil.dateTimeYYYYToString(this.readiness_time);
		return readiness_time_s;
	}

	public void setReadiness_time_s(String readiness_time_s) {
		this.readiness_time_s = readiness_time_s;
		this.readiness_time=ModelUtil.stringToDateTimeYYYY(readiness_time_s);
	}

	public String getNextPortOfCall() {
		return nextPortOfCall;
	}

	public void setNextPortOfCall(String nextPortOfCall) {
		this.nextPortOfCall = nextPortOfCall;
	}

	public String getNextPortOfCallName() {
		return nextPortOfCallName;
	}

	public void setNextPortOfCallName(String nextPortOfCallName) {
		this.nextPortOfCallName = nextPortOfCallName;
	}

	public String getPortClrCertNo() {
		if(this.vslOutViewEBean != null)
			return this.vslOutViewEBean.getClr_certfno();
		return portClrCertNo;
	}

	public void setPortClrCertNo(String portClrCertNo) {
		this.portClrCertNo = portClrCertNo;
	}

	public Date getPortClrCertDt() {
//		if(this.vslOutViewEBean != null)
//			return this.vslOutViewEBean.getClr_certfdt();
		return portClrCertDt;
	}

	public void setPortClrCertDt(Date portClrCertDt) {
		this.portClrCertDt = portClrCertDt;
	}

	public String getPortClrCertDt_s() {
//		portClrCertDt_s=ModelUtil.dateTimeYYYYToString(this.portClrCertDt);
		if(this.vslOutViewEBean != null)
			return this.vslOutViewEBean.getClr_certfdt_s();
		return portClrCertDt_s;
	}

	public void setPortClrCertDt_s(String portClrCertDt_s) {
		this.portClrCertDt_s = portClrCertDt_s;
		this.portClrCertDt=ModelUtil.stringToDateTimeYYYY(portClrCertDt_s);
	}

	public String getDummy() {
		return dummy;
	}

	public void setDummy(String dummy) {
		this.dummy = dummy;
	}

	public String getCold_move_flag() {
		return cold_move_flag;
	}

	public void setCold_move_flag(String cold_move_flag) {
		this.cold_move_flag = cold_move_flag;
	}

	public String getVoyageNo() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getVoyage_number();
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getAddnl_pilot_cd() {
		return addnl_pilot_cd;
	}

	public void setAddnl_pilot_cd(String addnl_pilot_cd) {
		this.addnl_pilot_cd = addnl_pilot_cd;
	}

	public String getAddnlPilotName() {
		if(this.addlPilot != null)
			return this.addlPilot.getPilot_nm();
		return addnlPilotName;
	}

	public void setAddnlPilotName(String addnlPilotName) {
		this.addnlPilotName = addnlPilotName;
	}

	public String getCertf_type_flag() {
		return certf_type_flag;
	}

	public void setCertf_type_flag(String certf_type_flag) {
		this.certf_type_flag = certf_type_flag;
	}

	public String getHarbourmst_cd() {
		return harbourmst_cd;
	}

	public void setHarbourmst_cd(String harbourmst_cd) {
		this.harbourmst_cd = harbourmst_cd;
	}

	public String getHarbourmstName() {
		if(this.harbour != null)
			return this.harbour.getHarbourmst_nm();
		return harbourmstName;
	}


	public void setHarbourmstName(String harbourmstName) {
		this.harbourmstName = harbourmstName;
	}

	public String getDept_convt_cd() {
		return dept_convt_cd;
	}

	public void setDept_convt_cd(String dept_convt_cd) {
		this.dept_convt_cd = dept_convt_cd;
	}

	public String getDeptConvtName() {
		if(this.conv != null)
			return this.conv.getDept_convt_nm();
		return deptConvtName;
	}


	public void setDeptConvtName(String deptConvtName) {
		this.deptConvtName = deptConvtName;
	}

	public String getCertfTypeFlag() {
		return certfTypeFlag;
	}

	public void setCertfTypeFlag(String certfTypeFlag) {
		this.certfTypeFlag = certfTypeFlag;
	}

	public PilotEBean getAddlPilot() {
		return addlPilot;
	}

	public void setAddlPilot(PilotEBean addlPilot) {
		this.addlPilot = addlPilot;
	}

	public HarbourmstEBean getHarbour() {
		return harbour;
	}

	public void setHarbour(HarbourmstEBean harbour) {
		this.harbour = harbour;
	}

	public ConvtmstEBean getConv() {
		return conv;
	}

	public void setConv(ConvtmstEBean conv) {
		this.conv = conv;
	}

	public String getShifting_sl_no() {
		return shifting_sl_no;
	}

	public void setShifting_sl_no(String shifting_sl_no) {
		this.shifting_sl_no = shifting_sl_no;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}


}
