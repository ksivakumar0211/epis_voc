package model.vessel.transaction.pilotageCertificateForShifting;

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

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.common.VesselOutwardCertificateViewEBean;
import model.vessel.master.convtmst.ConvtmstEBean;
import model.vessel.master.harbourmst.HarbourmstEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.pilot.PilotEBean;



@Entity
@Table(name="VS_T_SHIFT_PILOTAGE_CERTF")
public class PilotageCertificateForShiftingEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String shift_pilotage_certf_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date shift_pilotage_certf_dt;
	@Transient
	private String shift_pilotage_certf_dt_s;

	@Temporal(TemporalType.TIMESTAMP)
	private Date pilot_board_dt;
	@Transient
	private String pilot_board_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date pilot_work_compl_dt;
	@Transient
	private String pilot_work_compl_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date deten_from_dt;
	@Transient
	private String deten_from_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date deten_upto_dt;
	@Transient
	private String deten_upto_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date vessel_vacate_dt;
	@Transient
	private String vessel_vacate_dt_s;
	
	private Date vessel_secured_dt;
	@Transient
	private String vessel_secured_dt_s;
	
	private String shifting_sl_no;
	private String captain_name;
	private String vessel_no; 
	private String calinv_vcn; 
	private String party_cd;
	private String vessel_name; 
	private String from_location_cd;
	private String to_location_cd; 
	
	private String pilot_cd;
   	private String vt_ig_flag;
   	private String mt_thiru_flag;
//   	private String mt_tuti_flag;
   	private String mt_ananya_flag;
   	private String mb_meera_flag;
   	private String mb_veena_flag;
   	private String mi_cholan_flag;
   	private String mi_vanchi_flag;
   	private String mi_tuti_flag;
   	private String draught_fwd;
   	private String draught_aft;
   	private String zone_id;
   	private String remarks;//added by Jayanta
   	
//	private String draught_on_shift_flag;
//	@Transient
//	private String draughtOnShiftFlagDesc;
	
	private String mv_mt_flag;
	@Transient
	private String mvMtFlagDesc;
	
	private String del_flag; 
	@Transient
	private String delFlagDesc;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date readiness_time;
	@Transient private String readiness_time_s;
	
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

		@OneToMany(mappedBy="pilotageCert",cascade=CascadeType.ALL)
	    private List<PilotageCertificateForShiftingDtlEBean> pilotageCertDtl;
		
	// Detail Mapping Ends //
		
	// Priyanka Starts:Mapping//
	
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "calinv_vcn", insertable = false, updatable = false)
		private VesselInfoViewEBean vslInfoViewEBean;
	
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
		
		@Transient
		private String toLocationName;
		
		@Transient
		private String agent;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch=FetchType.EAGER)
		@JoinColumn(name="pilot_cd",insertable=false,updatable=false)
		private PilotEBean pilot;
		
		@Transient
		private String pilotNm;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "vessel_no", insertable = false, updatable = false)
		private VesselOutwardCertificateViewEBean vslOutViewEBean;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch=FetchType.EAGER)
		@JoinColumn(name="pilot_cd",insertable=false,updatable=false)
		private PilotEBean addlPilot;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "harbourmst_cd", insertable = false, updatable = false)
		private HarbourmstEBean harbour;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "dept_convt_cd", insertable = false, updatable = false)
		private ConvtmstEBean conv;
			
	// Priyanka Ends:Mapping//
		
	public String getShift_pilotage_certf_no() {
		return shift_pilotage_certf_no;
	}
	public void setShift_pilotage_certf_no(String shift_pilotage_certf_no) {
		this.shift_pilotage_certf_no = shift_pilotage_certf_no;
	}
	public Date getShift_pilotage_certf_dt() {
		return shift_pilotage_certf_dt;
	}
	public void setShift_pilotage_certf_dt(Date shift_pilotage_certf_dt) {
		this.shift_pilotage_certf_dt = shift_pilotage_certf_dt;
	}
	public String getShift_pilotage_certf_dt_s() {
		shift_pilotage_certf_dt_s=ModelUtil.dateTimeYYYYToString(this.shift_pilotage_certf_dt);
		return shift_pilotage_certf_dt_s;
	}
	public void setShift_pilotage_certf_dt_s(String shift_pilotage_certf_dt_s) {
		this.shift_pilotage_certf_dt_s = shift_pilotage_certf_dt_s;
		this.shift_pilotage_certf_dt=ModelUtil.stringToDateTimeYYYY(shift_pilotage_certf_dt_s);
	}
	public Date getPilot_board_dt() {
		return pilot_board_dt;
	}
	public void setPilot_board_dt(Date pilot_board_dt) {
		this.pilot_board_dt = pilot_board_dt;
	}
	public String getPilot_board_dt_s() {
		pilot_board_dt_s=ModelUtil.dateTimeYYYYToString(this.pilot_board_dt);
		return pilot_board_dt_s;
	}
	public void setPilot_board_dt_s(String pilot_board_dt_s) {
		this.pilot_board_dt_s = pilot_board_dt_s;
		this.pilot_board_dt=ModelUtil.stringToDateTimeYYYY(pilot_board_dt_s);
	}
	public Date getPilot_work_compl_dt() {
		return pilot_work_compl_dt;
	}
	public void setPilot_work_compl_dt(Date pilot_work_compl_dt) {
		this.pilot_work_compl_dt = pilot_work_compl_dt;
	}
	public String getPilot_work_compl_dt_s() {
		pilot_work_compl_dt_s=ModelUtil.dateTimeYYYYToString(this.pilot_work_compl_dt);
		return pilot_work_compl_dt_s;
	}
	public void setPilot_work_compl_dt_s(String pilot_work_compl_dt_s) {
		this.pilot_work_compl_dt_s = pilot_work_compl_dt_s;
		this.pilot_work_compl_dt=ModelUtil.stringToDateTimeYYYY(pilot_work_compl_dt_s);
	}
	public Date getDeten_from_dt() {
		return deten_from_dt;
	}
	public void setDeten_from_dt(Date deten_from_dt) {
		this.deten_from_dt = deten_from_dt;
	}
	public String getDeten_from_dt_s() {
		deten_from_dt_s=ModelUtil.dateTimeYYYYToString(this.deten_from_dt);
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
		deten_upto_dt_s=ModelUtil.dateTimeYYYYToString(this.deten_upto_dt);
		return deten_upto_dt_s;
	}
	public void setDeten_upto_dt_s(String deten_upto_dt_s) {
		this.deten_upto_dt_s = deten_upto_dt_s;
		this.deten_upto_dt=ModelUtil.stringToDateTimeYYYY(deten_upto_dt_s);
	}
	public Date getVessel_vacate_dt() {
		return vessel_vacate_dt;
	}
	public void setVessel_vacate_dt(Date vessel_vacate_dt) {
		this.vessel_vacate_dt = vessel_vacate_dt;
	}
	public String getVessel_vacate_dt_s() {
		vessel_vacate_dt_s=ModelUtil.dateTimeYYYYToString(this.vessel_vacate_dt);
		return vessel_vacate_dt_s;
	}
	public void setVessel_vacate_dt_s(String vessel_vacate_dt_s) {
		this.vessel_vacate_dt_s = vessel_vacate_dt_s;
		this.vessel_vacate_dt=ModelUtil.stringToDateTimeYYYY(vessel_vacate_dt_s);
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
//	public String getDraught_on_shift_flag() {
//		return draught_on_shift_flag;
//	}
//	public void setDraught_on_shift_flag(String draught_on_shift_flag) {
//		this.draught_on_shift_flag = draught_on_shift_flag;
//	}
//	public String getDraughtOnShiftFlagDesc() {
//		if(this.draught_on_shift_flag != null)
//		{
//			if(this.draught_on_shift_flag.equals("F"))
//			return "Forward";
//			else 
//				if(this.draught_on_shift_flag.equals("A"))
//					return "After";
//				else
//					return "...";
//		}
//		return draughtOnShiftFlagDesc;
//	}
//	public void setDraughtOnShiftFlagDesc(String draughtOnShiftFlagDesc) {
//		this.draughtOnShiftFlagDesc = draughtOnShiftFlagDesc;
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
				if(this.mv_mt_flag.equals("S"))
					return "SS";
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
	public String getAgent() {
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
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
	public VesselInfoViewEBean getVslInfoViewEBean() {
		return vslInfoViewEBean;
	}
	public void setVslInfoViewEBean(VesselInfoViewEBean vslInfoViewEBean) {
		this.vslInfoViewEBean = vslInfoViewEBean;
	}
	public PilotEBean getPilot() {
		return pilot;
	}
	public void setPilot(PilotEBean pilot) {
		this.pilot = pilot;
	}
	public String getPilotNm() {
		if(this.pilot != null)
			return this.pilot.getPilot_nm();
		return pilotNm;
	}
	public void setPilotNm(String pilotNm) {
		this.pilotNm = pilotNm;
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
//	public String getMt_tuti_flag() {
//		return mt_tuti_flag;
//	}
//	public void setMt_tuti_flag(String mt_tuti_flag) {
//		this.mt_tuti_flag = mt_tuti_flag;
//	}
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
	public Date getVessel_secured_dt() {
		return vessel_secured_dt;
	}
	public void setVessel_secured_dt(Date vessel_secured_dt) {
		this.vessel_secured_dt = vessel_secured_dt;
	}
	public String getVessel_secured_dt_s() {
		vessel_secured_dt_s=ModelUtil.dateTimeYYYYToString(this.vessel_secured_dt);
		return vessel_secured_dt_s;
	}
	public void setVessel_secured_dt_s(String vessel_secured_dt_s) {
		this.vessel_secured_dt_s = vessel_secured_dt_s;
		this.vessel_secured_dt=ModelUtil.stringToDateTimeYYYY(vessel_secured_dt_s);
	}
	public VesselOutwardCertificateViewEBean getVslOutViewEBean() {
		return vslOutViewEBean;
	}
	public void setVslOutViewEBean(VesselOutwardCertificateViewEBean vslOutViewEBean) {
		this.vslOutViewEBean = vslOutViewEBean;
	}
	public List<PilotageCertificateForShiftingDtlEBean> getPilotageCertDtl() {
		return pilotageCertDtl;
	}
	public void setPilotageCert(
			List<PilotageCertificateForShiftingDtlEBean> pilotageCertDtl) {
		this.pilotageCertDtl = pilotageCertDtl;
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
	public void setPilotageCertDtl(
			List<PilotageCertificateForShiftingDtlEBean> pilotageCertDtl) {
		this.pilotageCertDtl = pilotageCertDtl;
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
	public String getCertfTypeFlag() {
		return certfTypeFlag;
	}
	public void setCertfTypeFlag(String certfTypeFlag) {
		this.certfTypeFlag = certfTypeFlag;
	}
	public String getHarbourmst_cd() {
		return harbourmst_cd;
	}
	public void setHarbourmst_cd(String harbourmst_cd) {
		this.harbourmst_cd = harbourmst_cd;
	}
	public String getHarbourmstName() {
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
		return deptConvtName;
	}
	public void setDeptConvtName(String deptConvtName) {
		this.deptConvtName = deptConvtName;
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
