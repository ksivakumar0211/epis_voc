package model.vessel.transaction.vesselEntryCertificate;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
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
import model.vessel.master.port.PortEBean;




@Entity
@Table(name="VS_T_ENTRY_CERTF")

public class VesselEntryCertificateEBean implements IAuditEBean,Serializable {

private static final long serialVersionUID = 1L;

	@Id
	private String entry_certf_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date entry_certf_dt;
	@Transient
	private String entry_certf_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date entry_dt;
	@Transient
	private String entry_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date arrival_dt;
	@Transient
	private String arrival_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date berthing_dt;
	@Transient
	private String berthing_dt_s;
	
	private String captain_name;
	private String vessel_no; 
	private String calinv_vcn; 
	private String party_cd;
	private String no_of_crew; 
	private String nrt; 
	private String grt; 
	private String rev_no;
	private String mv_mt_flag;
	@Transient
	private String mvMtFlagDesc;
	
	private String del_flag; 
	@Transient
	private String delFlagDesc;
	
	private String from_port_cd;
	
	private String assessment_dues_flag;
	@Transient private String assessmentDuesFlagDesc;
	
	private String pre_arrival_notf_flag;
	@Transient private String preArrivalNotiFlagDesc;
	
	private String insurance_certf_flag;
	@Transient private String insuranceCertFlagDesc;
	
	@Transient private String assDt;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient String dummy;
	@Transient private String voyageNo;
	@Transient private String realised;
	
	/* Achintya Start - 10072013 
	 * Type of Change: Block the following code & re-write it as per newer B'logic.
	 * Newer B'logic: cargoList & cargoBallastFlagDesc are mapped to cargo_desc_list & cargo_ballast_flag in DB respectively
	 * as per Mail from Suvasis Da on 10072013
	 * Reason for Change: cargoList & cargoBallastFlagDesc values are required to save in the DB respectively */
		
//	@Transient private String cargoList;
//	@Transient private String cargoBallastFlagDesc;
	
	@Column(name="cargo_desc_list") private String cargoList;
	@Column(name="cargo_ballast_flag") private String cargoBallastFlagDesc;	
	/* Achintya End - 10072013 */
	
	private String zone_id;
	// Mapping Starts //

	@Transient
	private String vesselName;
	
	@Transient
	private String agent;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "calinv_vcn", insertable = false, updatable = false)
	private VesselInfoViewEBean vslInfoViewEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="from_port_cd",insertable=false,updatable=false)
	private PortEBean lastPort;
	
	@Transient
	private String fromPortName;
	
	// Mapping Ends //
	
	public String getEntry_certf_no() {
		return entry_certf_no;
	}

	public void setEntry_certf_no(String entry_certf_no) {
		this.entry_certf_no = entry_certf_no;
	}

	public Date getEntry_certf_dt() {
		return entry_certf_dt;
	}

	public void setEntry_certf_dt(Date entry_certf_dt) {
		this.entry_certf_dt = entry_certf_dt;
	}

	public String getEntry_certf_dt_s() {
		entry_certf_dt_s=ModelUtil.dateTimeYYYYToString(this.entry_certf_dt);
		return entry_certf_dt_s;
	}

	public void setEntry_certf_dt_s(String entry_certf_dt_s) {
		this.entry_certf_dt_s = entry_certf_dt_s;
		this.entry_certf_dt=ModelUtil.stringToDateTimeYYYY(entry_certf_dt_s);
	}

	public Date getEntry_dt() {
		return entry_dt;
	}

	public void setEntry_dt(Date entry_dt) {
		this.entry_dt = entry_dt;
	}

	public String getEntry_dt_s() {
		entry_dt_s=ModelUtil.dateTimeYYYYToString(this.entry_dt);
		return entry_dt_s;
	}

	public void setEntry_dt_s(String entry_dt_s) {
		this.entry_dt_s = entry_dt_s;
		this.entry_dt=ModelUtil.stringToDateTimeYYYY(entry_dt_s);
	}

	public Date getArrival_dt() {
		return arrival_dt;
	}

	public void setArrival_dt(Date arrival_dt) {
		this.arrival_dt = arrival_dt;
	}

	public String getArrival_dt_s() {
//		arrival_dt_s=ModelUtil.dateTimeYYYYToString(this.arrival_dt);
		return arrival_dt_s;
	}

	public void setArrival_dt_s(String arrival_dt_s) {
//		this.arrival_dt_s = arrival_dt_s;
//		this.arrival_dt=ModelUtil.stringToDateTimeYYYY(arrival_dt_s);
		this.arrival_dt_s=arrival_dt_s;
	}

	public Date getBerthing_dt() {
		return berthing_dt;
	}

	public void setBerthing_dt(Date berthing_dt) {
		this.berthing_dt = berthing_dt;
	}

	public String getBerthing_dt_s() {
//		berthing_dt_s=ModelUtil.dateTimeYYYYToString(this.berthing_dt);
		return berthing_dt_s;
	}

	public void setBerthing_dt_s(String berthing_dt_s) {
//		this.berthing_dt_s = berthing_dt_s;
//		this.berthing_dt=ModelUtil.stringToDateTimeYYYY(berthing_dt_s);
		this.berthing_dt_s=berthing_dt_s;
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

	public String getNo_of_crew() {
		return no_of_crew;
	}

	public void setNo_of_crew(String no_of_crew) {
		this.no_of_crew = no_of_crew;
	}

	public String getNrt() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getNrt_mt();
		return nrt;
	}

	public void setNrt(String nrt) {
		this.nrt = nrt;
	}

	public String getGrt() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getGrt_mt();
		return grt;
	}

	public void setGrt(String grt) {
		this.grt = grt;
	}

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

	public String getFrom_port_cd() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getLast_port();
		return from_port_cd;
	}

	public void setFrom_port_cd(String from_port_cd) {
		this.from_port_cd = from_port_cd;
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

	public String getVesselName() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getVessel_name();
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getAgent() {
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	public String getFromPortName() {
		if(this.lastPort != null)
			return this.lastPort.getPort_nm();
		return fromPortName;
	}

	public void setFromPortName(String fromPortName) {
		this.fromPortName = fromPortName;
	}

	public VesselInfoViewEBean getVslInfoViewEBean() {
		return vslInfoViewEBean;
	}

	public void setVslInfoViewEBean(VesselInfoViewEBean vslInfoViewEBean) {
		this.vslInfoViewEBean = vslInfoViewEBean;
	}

	public String getDummy() {
		return dummy;
	}

	public void setDummy(String dummy) {
		this.dummy = dummy;
	}

	public String getVoyageNo() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getVoyage_number();
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getRev_no() {
		return rev_no;
	}

	public void setRev_no(String rev_no) {
		this.rev_no = rev_no;
	}

	public String getRealised() {
		return realised;
	}

	public void setRealised(String realised) {
		this.realised = realised;
	}

	public String getAssessment_dues_flag() {
		return assessment_dues_flag;
	}

	public void setAssessment_dues_flag(String assessment_dues_flag) {
		this.assessment_dues_flag = assessment_dues_flag;
	}

	public String getAssessmentDuesFlagDesc() {
		return assessmentDuesFlagDesc;
	}

	public void setAssessmentDuesFlagDesc(String assessmentDuesFlagDesc) {
		this.assessmentDuesFlagDesc = assessmentDuesFlagDesc;
	}

	public String getPre_arrival_notf_flag() {
		return pre_arrival_notf_flag;
	}

	public void setPre_arrival_notf_flag(String pre_arrival_notf_flag) {
		this.pre_arrival_notf_flag = pre_arrival_notf_flag;
	}

	public String getPreArrivalNotiFlagDesc() {
		return preArrivalNotiFlagDesc;
	}

	public void setPreArrivalNotiFlagDesc(String preArrivalNotiFlagDesc) {
		this.preArrivalNotiFlagDesc = preArrivalNotiFlagDesc;
	}

	public String getInsurance_certf_flag() {
		return insurance_certf_flag;
	}

	public void setInsurance_certf_flag(String insurance_certf_flag) {
		this.insurance_certf_flag = insurance_certf_flag;
	}

	public String getInsuranceCertFlagDesc() {
		return insuranceCertFlagDesc;
	}

	public void setInsuranceCertFlagDesc(String insuranceCertFlagDesc) {
		this.insuranceCertFlagDesc = insuranceCertFlagDesc;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getCargoList() {
		return cargoList;
	}

	public void setCargoList(String cargoList) {
		this.cargoList = cargoList;
	}

	public String getCargoBallastFlagDesc() {
		return cargoBallastFlagDesc;
	}

	public void setCargoBallastFlagDesc(String cargoBallastFlagDesc) {
		this.cargoBallastFlagDesc = cargoBallastFlagDesc;
	}

	public String getAssDt() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getAssessment_dt();
		return assDt;
	}

	public void setAssDt(String assDt) {
		this.assDt = assDt;
	}

	public PortEBean getLastPort() {
		return lastPort;
	}

	public void setLastPort(PortEBean lastPort) {
		this.lastPort = lastPort;
	}
	
}
