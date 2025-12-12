package model.vessel.transaction.actualBerthing;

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

import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.ParamDef;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.vesselNo.VesselNoEBean;
import model.vessel.master.vesselType.VesselTypeEBean;


@Entity
@FilterDef(name="movementTypeFilter", 
parameters=@ParamDef( name="movementTypeFilterParam", type="string" ) )
@Table(name="VS_TH_BERTH_ACTUAL")
public class ActualBerthingHdrEBean  implements IAuditEBean,Serializable {
	
private static final long serialVersionUID = 1L;


	@Id private String vessel_no;
	
	private String vsl_type_cd;
	private String calinv_vcn;
	private String party_cd;
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_date_of_berthing;
	@Transient private String expected_date_of_berthing_s;
	
	private String draft_aft_meter;
	private String draft_fwd_meter;
	private String air_draft;
	private String grt;
	private String loa_meter;
	private String import_export_type;
	private String cargo_desc;
	
	private String del_flag;
	@Transient private String delFlagDesc,svagent,imp_exp,cargodesc,ton;
	
	@Transient private Date meetingDt; 
    @Transient private String meetingDt_s; 
    @Transient private String meetingAmendNo; 
    @Transient private String planSlNo; 
    
    
	public String getSvagent() {
		return svagent;
	}

	public void setSvagent(String svagent) {
		this.svagent = svagent;
	}

	public String getImp_exp() {
		return imp_exp;
	}

	public void setImp_exp(String imp_exp) {
		this.imp_exp = imp_exp;
	}

	public String getCargodesc() {
		return cargodesc;
	}

	public void setCargodesc(String cargodesc) {
		this.cargodesc = cargodesc;
	}

	public String getTon() {
		return ton;
	}

	public void setTon(String ton) {
		this.ton = ton;
	}

	private String zone_id;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@Transient private String vesselNm;
	@Transient private String vesselTypeNm;
	@Transient private String agentNm;
	@Transient private String mvMtDesc;
	@Transient private String imoNo;
	@Transient private String voyageNo;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Transient private Date expectedDateOfArrival;
	@Transient private String expectedDateOfArrival_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Transient private Date expectedDateOfDeparture;
	@Transient private String expectedDateOfDeparture_s;
	
	// Detail Mapping Starts //
	
	@OneToMany(mappedBy="actualBerthingHdr",cascade=CascadeType.ALL)
	@Filter(
			name = "movementTypeFilter",
			condition="movement_type = :movementTypeFilterParam"
		   )
    private List<ActualBerthingDtlEBean> actualBerthingDTL;
	
	// Detail Mapping Ends //
	
	// Mapping For Vessel No LOV //
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vessel_no", insertable = false, updatable = false)
	private VesselNoEBean vslNoEBean;
	
	// Mapping For Vessel No LOV //
	
	// Mapping For Agent Name //
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agRegEBean;

	// Mapping For Agent Name //
	
	// Mapping For Vessel Type Name //
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vsl_type_cd", insertable = false, updatable = false)
	private VesselTypeEBean vslTypeEBean;
	
	// Mapping For Vessel Type Name //
	
	// Mapping with View //
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "calinv_vcn", insertable = false, updatable = false)
	private VesselInfoViewEBean vslInfoViewEBean;

	// Mapping with View //
	
	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getVsl_type_cd() {
		return vsl_type_cd;
	}

	public void setVsl_type_cd(String vsl_type_cd) {
		this.vsl_type_cd = vsl_type_cd;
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

	public Date getExpected_date_of_berthing() {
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

	public String getDraft_aft_meter() {
		return draft_aft_meter;
	}

	public void setDraft_aft_meter(String draft_aft_meter) {
		this.draft_aft_meter = draft_aft_meter;
	}

	public String getDraft_fwd_meter() {
		return draft_fwd_meter;
	}

	public void setDraft_fwd_meter(String draft_fwd_meter) {
		this.draft_fwd_meter = draft_fwd_meter;
	}

	public String getAir_draft() {
		return air_draft;
	}

	public void setAir_draft(String air_draft) {
		this.air_draft = air_draft;
	}

	public String getGrt() {
		return grt;
	}

	public void setGrt(String grt) {
		this.grt = grt;
	}

	public String getLoa_meter() {
		return loa_meter;
	}

	public void setLoa_meter(String loa_meter) {
		this.loa_meter = loa_meter;
	}

	public String getImport_export_type() {
		return import_export_type;
	}

	public void setImport_export_type(String import_export_type) {
		this.import_export_type = import_export_type;
	}

	public String getCargo_desc() {
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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

	public String getVesselNm() {
		if (this.vslInfoViewEBean != null)
		{
			return this.vslInfoViewEBean.getVessel_name();
		}
		return vesselNm;
	}

	public void setVesselNm(String vesselNm) {
		this.vesselNm = vesselNm;
	}

	public String getVesselTypeNm() {
		return vesselTypeNm;
	}

	public void setVesselTypeNm(String vesselTypeNm) {
		this.vesselTypeNm = vesselTypeNm;
	}

	public String getAgentNm() {
		if (this.vslInfoViewEBean != null)
		{
			return this.vslInfoViewEBean.getAgent();
		}
		return agentNm;
	}
	
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getMvMtDesc() {
		if (this.vslInfoViewEBean != null)
		{
			return this.vslInfoViewEBean.getMt_mv();
		}
		return mvMtDesc;
	}

	public void setMvMtDesc(String mvMtDesc) {
		this.mvMtDesc = mvMtDesc;
	}

	public String getImoNo() {
		return imoNo;
	}

	public void setImoNo(String imoNo) {
		this.imoNo = imoNo;
	}

	public Date getExpectedDateOfArrival() {
		return expectedDateOfArrival;
	}

	public void setExpectedDateOfArrival(Date expectedDateOfArrival) {
		this.expectedDateOfArrival = expectedDateOfArrival;
	}

	public String getExpectedDateOfArrival_s() {
		expectedDateOfArrival_s=ModelUtil.dateTimeYYYYToString(this.expectedDateOfArrival);
		return expectedDateOfArrival_s;
	}

	public void setExpectedDateOfArrival_s(String expectedDateOfArrival_s) {
		this.expectedDateOfArrival_s = expectedDateOfArrival_s;
		this.expectedDateOfArrival=ModelUtil.stringToDateTimeYYYY(expectedDateOfArrival_s);
	}

	public Date getExpectedDateOfDeparture() {
		return expectedDateOfDeparture;
	}

	public void setExpectedDateOfDeparture(Date expectedDateOfDeparture) {
		this.expectedDateOfDeparture = expectedDateOfDeparture;
	}

	public String getExpectedDateOfDeparture_s() {
		expectedDateOfDeparture_s=ModelUtil.dateTimeYYYYToString(this.expectedDateOfDeparture);
		return expectedDateOfDeparture_s;
	}

	public void setExpectedDateOfDeparture_s(String expectedDateOfDeparture_s) {
		this.expectedDateOfDeparture_s = expectedDateOfDeparture_s;
		this.expectedDateOfDeparture=ModelUtil.stringToDateTimeYYYY(expectedDateOfDeparture_s);
	}

	public List<ActualBerthingDtlEBean> getActualBerthingDTL() {
		return actualBerthingDTL;
	}

	public void setActualBerthingDTL(List<ActualBerthingDtlEBean> actualBerthingDTL) {
		this.actualBerthingDTL = actualBerthingDTL;
	}

	public VesselNoEBean getVslNoEBean() {
		return vslNoEBean;
	}

	public void setVslNoEBean(VesselNoEBean vslNoEBean) {
		this.vslNoEBean = vslNoEBean;
	}

	public AgentRegistrationEBean getAgRegEBean() {
		return agRegEBean;
	}

	public void setAgRegEBean(AgentRegistrationEBean agRegEBean) {
		this.agRegEBean = agRegEBean;
	}

	public VesselTypeEBean getVslTypeEBean() {
		return vslTypeEBean;
	}

	public void setVslTypeEBean(VesselTypeEBean vslTypeEBean) {
		this.vslTypeEBean = vslTypeEBean;
	}

	public VesselInfoViewEBean getVslInfoViewEBean() {
		return vslInfoViewEBean;
	}

	public void setVslInfoViewEBean(VesselInfoViewEBean vslInfoViewEBean) {
		this.vslInfoViewEBean = vslInfoViewEBean;
	}

	public String getVoyageNo() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getVoyage_number();
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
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

	public String getMeetingAmendNo() {
		return meetingAmendNo;
	}

	public void setMeetingAmendNo(String meetingAmendNo) {
		this.meetingAmendNo = meetingAmendNo;
	}

	public String getPlanSlNo() {
		return planSlNo;
	}

	public void setPlanSlNo(String planSlNo) {
		this.planSlNo = planSlNo;
	}

}
