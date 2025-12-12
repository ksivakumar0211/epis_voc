package model.vessel.transaction.outPilotageCrt;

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
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.convtmst.ConvtmstEBean;
import model.vessel.master.harbourmst.HarbourmstEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.pilot.PilotEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name = "VS_T_IW_PILOTAGE_CERTF")
public class IwPilotageCertifEBean implements IAuditEBean,Serializable {
	
    private static final long serialVersionUID = 1L;
    @Id
    private String iw_pilotage_certf_no;
  
	@Temporal(TemporalType.TIMESTAMP)
    private Date iw_pilotage_certf_dt;
	@Transient
	private String iw_pilotage_certf_dt_s;
   
    private String captain_name;
  
    private String vessel_no;
   
    private String vessel_name;

    private String calinv_vcn;

    private String party_cd;

    private String from_location_cd;
   
    private String to_location_cd;
    
    private String length_out_anch;
   
    private String beam;
   
    private String nrt;
    
    private String grt;
   
    private String valid_certf_flag;
    
    private String remarks;
   
    private String direct_berth_flag;
    @Transient private String directBerthFlagDesc; //Priyanka added as per instruction of suvashish da @ 03.04.2013//
    
    private String zone_id; //Priyanka added as per instruction of suvashish da @ 03.04.2013//
	@Temporal(TemporalType.TIMESTAMP)
    private Date pilot_board_dt;
	@Transient
	private String pilot_board_dt_s;
   
	@Temporal(TemporalType.TIMESTAMP)
    private Date vessel_along_berth_dt;
	@Transient
	private String vessel_along_berth_dt_s;
    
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
    
//    private String draught_on_dep_flag; //Priyanka Commented
	@Transient private String pilotNm; //Priyanka Added
	
	@Transient String dummy;//Priyanka Added
	private String shifting_sl_no;//Priyanka Added
    
	private String cold_move_flag; //Priyanka Added
	
	@Temporal(TemporalType.TIMESTAMP)
    private Date anch_weigh_dt;
	@Transient
	private String anch_weigh_dt_s;
	
    
    private String mv_mt_flag;
   
    private String del_flag;
    
    String created_by;
   	@Temporal(TemporalType.TIMESTAMP)
   	private Date created_on;
   	String modified_by;
   	@Temporal(TemporalType.TIMESTAMP)
   	private Date modified_on;
   	
   	private Date readiness_time;
   	@Transient
   	private String readiness_time_s;
   	// priyanka added:starts //
   	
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
   	
	private String addnl_pilot_cd;
	@Transient private String addnlPilotName;
	
	private String certf_type_flag;
	
	private String harbourmst_cd;
	@Transient private String harbourmstName;
	
	private String dept_convt_cd;
	@Transient private String deptConvtName;
	
 // priyanka added:ends //
   	
   	
 // Detail Mapping Starts //
 	@OneToMany(mappedBy="inwordPilotage",cascade=CascadeType.ALL,fetch=FetchType.EAGER)
     private List<IwPilotageCertifDetailEBean> inwordPilotageDtl;
 	
 // Detail Mapping Ends //
   	
   	@NotFound(action=NotFoundAction.IGNORE)
   	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "to_location_cd", insertable = false, updatable = false)
	private LocationEBean locEBeanTo;
   	
   	@NotFound(action=NotFoundAction.IGNORE)
   	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "from_location_cd", insertable = false, updatable = false)
	private LocationEBean locEBeanFrom;
   	
   	
   	

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "calinv_vcn", insertable = false, updatable = false)
	private VesselInfoViewEBean vslInfoViewEBean;
	
	
	// Ayan Start
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "addnl_pilot_cd", insertable = false, updatable = false)
	private PilotEBean addiPilot;
	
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
	@JoinColumn(name = "party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agent;
	//Ayan End
	
	
	@Transient
	private String  lastPortOfCall;
	
	@Transient
	private String anchorageDateTime;
	
   	
   	
	@Transient
   	private String agentName;
   	
	// Priyanka Starts:Mapping//
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="pilot_cd",insertable=false,updatable=false)
	private PilotEBean pilot;
	
	// Priyanka Ends:Mapping//
	
   	 @Transient
   		private String delFlagDesc;
   		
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
       
       @Transient
       private String mtMvList;
   	
   	public String getMtMvList() {
   		if(this.mv_mt_flag!=null)
   		{
   			if(this.mv_mt_flag.equals("T"))
   				return "MT";
   			else if(this.mv_mt_flag.equals("V"))
   				return "MV";
   			else
   				return "...";
   		}
   		
   		
   		
   		return mtMvList;
   	}

   	@Transient
   	private String to_location_name;
	@Transient
   	private String from_location_name;
	
	
	public String getTo_location_name() {
		if (this.locEBeanTo != null)
		{
			return this.locEBeanTo.getLocation_name();
		}
	
		return to_location_name;
	}

	
	public void setTo_location_name(String to_location_name) {
		this.to_location_name = to_location_name;
	}
	
	public String getFrom_location_name() {
		if (this.locEBeanFrom != null)
		{
			return this.locEBeanFrom.getLocation_name();
		}
		
		return from_location_name;
	}
	
	

	public void setFrom_location_name(String from_location_name) {
		this.from_location_name = from_location_name;
	}

	public String getIw_pilotage_certf_no() {
		return iw_pilotage_certf_no;
	}

	public void setIw_pilotage_certf_no(String iw_pilotage_certf_no) {
		this.iw_pilotage_certf_no = iw_pilotage_certf_no;
	}

	public Date getIw_pilotage_certf_dt() {
		return iw_pilotage_certf_dt;
	}

	public void setIw_pilotage_certf_dt(Date iw_pilotage_certf_dt) {
		this.iw_pilotage_certf_dt = iw_pilotage_certf_dt;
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

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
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

	public String getLength_out_anch() {
		return length_out_anch;
	}

	public void setLength_out_anch(String length_out_anch) {
		this.length_out_anch = length_out_anch;
	}

	public String getBeam() {
		return beam;
	}

	public void setBeam(String beam) {
		this.beam = beam;
	}

	public String getNrt() {
		return nrt;
	}

	public void setNrt(String nrt) {
		this.nrt = nrt;
	}

	public String getGrt() {
		return grt;
	}

	public void setGrt(String grt) {
		this.grt = grt;
	}

	public String getValid_certf_flag() {
		return valid_certf_flag;
	}

	public void setValid_certf_flag(String valid_certf_flag) {
		this.valid_certf_flag = valid_certf_flag;
	}

	public Date getPilot_board_dt() {
		return pilot_board_dt;
	}

	public void setPilot_board_dt(Date pilot_board_dt) {
		this.pilot_board_dt = pilot_board_dt;
	}

	public Date getVessel_along_berth_dt() {
		return vessel_along_berth_dt;
	}

	public void setVessel_along_berth_dt(Date vessel_along_berth_dt) {
		this.vessel_along_berth_dt = vessel_along_berth_dt;
	}

	public Date getPilot_work_compl_dt() {
		return pilot_work_compl_dt;
	}

	public void setPilot_work_compl_dt(Date pilot_work_compl_dt) {
		this.pilot_work_compl_dt = pilot_work_compl_dt;
	}

	public Date getDeten_from_dt() {
		return deten_from_dt;
	}

	public void setDeten_from_dt(Date deten_from_dt) {
		this.deten_from_dt = deten_from_dt;
	}

	public Date getDeten_upto_dt() {
		return deten_upto_dt;
	}

	public void setDeten_upto_dt(Date deten_upto_dt) {
		this.deten_upto_dt = deten_upto_dt;
	}

	
	public String getMv_mt_flag() {
		return mv_mt_flag;
	}

	public void setMv_mt_flag(String mv_mt_flag) {
		this.mv_mt_flag = mv_mt_flag;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public void setMtMvList(String mtMvList) {
		this.mtMvList = mtMvList;
	}

	public String getIw_pilotage_certf_dt_s() {
		iw_pilotage_certf_dt_s=ModelUtil.dateTimeYYYYToString(this.iw_pilotage_certf_dt);
		return iw_pilotage_certf_dt_s;
	}

	public void setIw_pilotage_certf_dt_s(String iw_pilotage_certf_dt_s) {
		this.iw_pilotage_certf_dt=ModelUtil.stringToDateTimeYYYY(iw_pilotage_certf_dt_s);
		this.iw_pilotage_certf_dt_s = iw_pilotage_certf_dt_s;
	}

	public String getPilot_board_dt_s() {
		pilot_board_dt_s=ModelUtil.dateTimeYYYYToString(this.pilot_board_dt);
		return pilot_board_dt_s;
	}

	public void setPilot_board_dt_s(String pilot_board_dt_s) {
		this.pilot_board_dt=ModelUtil.stringToDateTimeYYYY(pilot_board_dt_s);
		this.pilot_board_dt_s = pilot_board_dt_s;
	}

	public String getVessel_along_berth_dt_s() {
		vessel_along_berth_dt_s=ModelUtil.dateTimeYYYYToString(this.vessel_along_berth_dt);
		return vessel_along_berth_dt_s;
	}

	public void setVessel_along_berth_dt_s(String vessel_along_berth_dt_s) {
		this.vessel_along_berth_dt=ModelUtil.stringToDateTimeYYYY(vessel_along_berth_dt_s);
		this.vessel_along_berth_dt_s = vessel_along_berth_dt_s;
	}

	public String getPilot_work_compl_dt_s() {
		pilot_work_compl_dt_s=ModelUtil.dateTimeYYYYToString(this.pilot_work_compl_dt);
		return pilot_work_compl_dt_s;
		
	}

	public void setPilot_work_compl_dt_s(String pilot_work_compl_dt_s) {

		this.pilot_work_compl_dt=ModelUtil.stringToDateTimeYYYY(pilot_work_compl_dt_s);
		this.pilot_work_compl_dt_s = pilot_work_compl_dt_s;
	}

	public String getDeten_from_dt_s() {
		deten_from_dt_s=ModelUtil.dateTimeYYYYToString(this.deten_from_dt);
		return deten_from_dt_s;
	}

	public void setDeten_from_dt_s(String deten_from_dt_s) {
		
		this.deten_from_dt=ModelUtil.stringToDateTimeYYYY(deten_from_dt_s);
		this.deten_from_dt_s = deten_from_dt_s;
	}

	public String getDeten_upto_dt_s() {
		deten_upto_dt_s=ModelUtil.dateTimeYYYYToString(this.deten_upto_dt);
		return deten_upto_dt_s;
	}

	public void setDeten_upto_dt_s(String deten_upto_dt_s) {
		this.deten_upto_dt=ModelUtil.stringToDateTimeYYYY(deten_upto_dt_s);
		this.deten_upto_dt_s = deten_upto_dt_s;
	}

	public Date getAnch_weigh_dt() {
		return anch_weigh_dt;
	}

	public void setAnch_weigh_dt(Date anch_weigh_dt) {
		this.anch_weigh_dt = anch_weigh_dt;
	}

	public String getAnch_weigh_dt_s() {
		anch_weigh_dt_s=ModelUtil.dateTimeYYYYToString(this.anch_weigh_dt);
		
		return anch_weigh_dt_s;
	}

	public void setAnch_weigh_dt_s(String anch_weigh_dt_s) {
		this.anch_weigh_dt=ModelUtil.stringToDateTimeYYYY(anch_weigh_dt_s);
		this.anch_weigh_dt_s = anch_weigh_dt_s;
	}
	
	public LocationEBean getLocEBeanTo() {
		return locEBeanTo;
	}

	public void setLocEBeanTo(LocationEBean locEBeanTo) {
		this.locEBeanTo = locEBeanTo;
	}

	public LocationEBean getLocEBeanFrom() {
		return locEBeanFrom;
	}

	public void setLocEBeanFrom(LocationEBean locEBeanFrom) {
		this.locEBeanFrom = locEBeanFrom;
	}


	public String getAgentName() {
		if(this.agent != null)
			return this.agent.getAgent_nm();
		return agentName;
	}


	public void setAgentName(String agentName) {
		this.agentName = agentName;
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


	public String getPilotNm() {
		if(pilot!=null)
			this.pilotNm=pilot.getPilot_nm();
		else
			this.pilotNm="";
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


	public String getLastPortOfCall() {
		return lastPortOfCall;
	}


	public void setLastPortOfCall(String lastPortOfCall) {
		this.lastPortOfCall = lastPortOfCall;
	}


	public String getAnchorageDateTime() {
		return anchorageDateTime;
	}


	public void setAnchorageDateTime(String anchorageDateTime) {
		this.anchorageDateTime = anchorageDateTime;
	}


	public List<IwPilotageCertifDetailEBean> getInwordPilotageDtl() {
		return inwordPilotageDtl;
	}


	public void setInwordPilotageDtl(
			List<IwPilotageCertifDetailEBean> inwordPilotageDtl) {
		this.inwordPilotageDtl = inwordPilotageDtl;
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
		this.readiness_time=ModelUtil.stringToDateTimeYYYY(readiness_time_s);
		this.readiness_time_s = readiness_time_s;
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


	public String getDept_convt_cd() {
		return dept_convt_cd;
	}


	public void setDept_convt_cd(String dept_convt_cd) {
		this.dept_convt_cd = dept_convt_cd;
	}


	public String getAddnlPilotName() {
		if(this.addiPilot != null)
			return this.addiPilot.getPilot_nm();
		return addnlPilotName;
	}


	public void setAddnlPilotName(String addnlPilotName) {
		this.addnlPilotName = addnlPilotName;
	}


	public String getHarbourmstName() {
		if(this.harbour != null)
			return this.harbour.getHarbourmst_nm();
		return harbourmstName;
	}


	public void setHarbourmstName(String harbourmstName) {
		this.harbourmstName = harbourmstName;
	}


	public String getDeptConvtName() {
		if(this.conv != null)
			return this.conv.getDept_convt_nm();
		return deptConvtName;
	}


	public void setDeptConvtName(String deptConvtName) {
		this.deptConvtName = deptConvtName;
	}


	public PilotEBean getAddiPilot() {
		return addiPilot;
	}


	public void setAddiPilot(PilotEBean addiPilot) {
		this.addiPilot = addiPilot;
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


	public AgentRegistrationEBean getAgent() {
		return agent;
	}


	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}


	public String getDirect_berth_flag() {
		return direct_berth_flag;
	}


	public void setDirect_berth_flag(String direct_berth_flag) {
		this.direct_berth_flag = direct_berth_flag;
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


	public String getDirectBerthFlagDesc() {
		if(this.direct_berth_flag != null)
			{
				if(this.direct_berth_flag.equals("Y"))
					return "Yes";
				else 
					if(this.direct_berth_flag.equals("N"))
						return "No";
					else
						return "...";
			}
			return directBerthFlagDesc;
	}


	public void setDirectBerthFlagDesc(String directBerthFlagDesc) {
		this.directBerthFlagDesc = directBerthFlagDesc;
	}


}
