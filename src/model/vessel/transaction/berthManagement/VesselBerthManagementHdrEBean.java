package model.vessel.transaction.berthManagement;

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
import model.vessel.master.vesselNo.VesselNoEBean;
import model.vessel.master.vesselType.VesselTypeEBean;


@Entity
@Table(name="VS_TH_BERTH_PLAN")
public class VesselBerthManagementHdrEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String vessel_no;
	
	private String vsl_type_cd;
	private String calinv_vcn;
	//For Port Name Lookup (starts)
		@Transient private  String vessel_no1;//It could be any name but for clarity it has the same name as it is in Entity Bean
		@Transient private String calinv_vcn1;
		@Transient private String loa_meter1;
		@Transient private String expected_arrival_date_s;
		@Transient private String expected_departure_date_s;
		@Transient private String draft_fwd_meter1;
		@Transient private String vessel_type; // Indra
		@Transient private String location_cd; //Indra
		@Transient private String vsl_type_name; //Indra
		@Transient private String location_name; //Indra
		@Transient private String party_cd1;//Indra
		@Transient private String draft_aft_meter1;
		@Transient private String air_draft1;
		@Transient private String vessel_name1;
	
		
		
		
	
//		@OneToOne(fetch = FetchType.EAGER)
//		@JoinColumn(name = "calinv_vcn", insertable = false, updatable = false)
	private VSBerthVesselEBean vsBerthVslEBean;
	//For Port Name Lookup(Ends)
	private String party_cd;
	
	private Date expected_date_of_arrival;
	@Transient private String expected_date_of_arrival_s;
	
	private Date expected_date_of_berthing;
	@Transient private String expected_date_of_berthing_s;
	
	private Date expected_date_of_departure;
	@Transient private String expected_date_of_departure_s;
	
	private String draft_aft_meter;
	private String draft_fwd_meter;
	private String air_draft;
	private String grt;
	private String loa_meter;
	private String import_export_type;
	private String cargo_desc;
	
	
	private String del_flag;
	@Transient private String delFlagDesc;
	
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
	
	// Detail Mapping Starts //
	
	@OneToMany(mappedBy="berthManagmentHdr",cascade=CascadeType.ALL)
    private List<VesselBerthManagementDtlEBean> vesselBerthMngmtDtl;
	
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
	public Date getExpected_date_of_arrival() {
		return expected_date_of_arrival;
	}
	public void setExpected_date_of_arrival(Date expected_date_of_arrival) {
		this.expected_date_of_arrival = expected_date_of_arrival;
	}
	public String getExpected_date_of_arrival_s() {
		expected_date_of_arrival_s=ModelUtil.dateTimeYYYYToString(this.expected_date_of_arrival);
		return expected_date_of_arrival_s;
	}
	public void setExpected_date_of_arrival_s(String expected_date_of_arrival_s) {
		this.expected_date_of_arrival_s = expected_date_of_arrival_s;
		this.expected_date_of_arrival=ModelUtil.stringToDateTimeYYYY(expected_date_of_arrival_s);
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
	public Date getExpected_date_of_departure() {
		return expected_date_of_departure;
	}
	public void setExpected_date_of_departure(Date expected_date_of_departure) {
		this.expected_date_of_departure = expected_date_of_departure;
	}
	public String getExpected_date_of_departure_s() {
		expected_date_of_departure_s=ModelUtil.dateTimeYYYYToString(this.expected_date_of_departure);
		return expected_date_of_departure_s;
	}
	public void setExpected_date_of_departure_s(String expected_date_of_departure_s) {
		this.expected_date_of_departure_s = expected_date_of_departure_s;
		this.expected_date_of_departure=ModelUtil.stringToDateTimeYYYY(expected_date_of_departure_s);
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
	public List<VesselBerthManagementDtlEBean> getVesselBerthMngmtDtl() {
		return vesselBerthMngmtDtl;
	}
	public void setVesselBerthMngmtDtl(
			List<VesselBerthManagementDtlEBean> vesselBerthMngmtDtl) {
		this.vesselBerthMngmtDtl = vesselBerthMngmtDtl;
	}
	public VesselNoEBean getVslNoEBean() {
		return vslNoEBean;
	}
	public void setVslNoEBean(VesselNoEBean vslNoEBean) {
		this.vslNoEBean = vslNoEBean;
	}
	public String getVesselNm() {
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
	public String getImoNo() {
		return imoNo;
	}
	public void setImoNo(String imoNo) {
		this.imoNo = imoNo;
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
	
	//Getter Setters for Look Up Mapping Of VSBerthVesselEBean Starts

	public String getVessel_no1() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getVessel_no();
		}
		return vessel_no1;
	}
	public void setVessel_no1(String vessel_no1) {
		this.vessel_no1 = vessel_no1;
	}
	public String getCalinv_vcn1() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getCalinv_vcn();
		}
		return calinv_vcn1;
	}
	public void setCalinv_vcn1(String calinv_vcn1) {
		this.calinv_vcn1 = calinv_vcn1;
	}
	public String getLoa_meter1() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getLoa_meter();
		}
		return loa_meter1;
	}
	public void setLoa_meter1(String loa_meter1) {
		this.loa_meter1 = loa_meter1;
	}
	public String getExpected_arrival_date_s() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getExpected_arrival_date_s();
		}
		return expected_arrival_date_s;
	}
	public void setExpected_arrival_date_s(String expected_arrival_date_s) {
		this.expected_arrival_date_s = expected_arrival_date_s;
	}
	public String getExpected_departure_date_s() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getExpected_departure_date_s();
		}
		return expected_departure_date_s;
	}
	public void setExpected_departure_date_s(String expected_departure_date_s) {
		this.expected_departure_date_s = expected_departure_date_s;
	}
	public String getDraft_fwd_meter1() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getDraft_fwd_meter();
		}
		return draft_fwd_meter1;
	}
	public void setDraft_fwd_meter1(String draft_fwd_meter1) {
		this.draft_fwd_meter1 = draft_fwd_meter1;
	}
	
	public VSBerthVesselEBean getVsBerthVslEBean() {
		return vsBerthVslEBean;
	}
	public void setVsBerthVslEBean(VSBerthVesselEBean vsBerthVslEBean) {
		this.vsBerthVslEBean = vsBerthVslEBean;
	}
	//By Indra
	public String getParty_cd1() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getParty_cd();
		}
		return party_cd1;
	}
	public void setParty_cd1(String party_cd1) {
		this.party_cd1 = party_cd1;
	}
	public String getDraft_aft_meter1() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getDraft_aft_meter();
		}
		return draft_aft_meter1;
	}
	public void setDraft_aft_meter1(String draft_aft_meter1) {
		this.draft_aft_meter1 = draft_aft_meter1;
	}
	public String getAir_draft1() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getAir_draft();
		}
		return air_draft1;
	}
	public void setAir_draft1(String air_draft1) {
		this.air_draft1 = air_draft1;
	}
	////indra
	
	public String getVessel_name1() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getVessel_name();
		}
		return vessel_name1;
	}
	public void setVessel_name1(String vessel_name1) {
		this.vessel_name1 = vessel_name1;
	}
	//indra
	public String getVessel_type() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getVessel_type();
		}
		return vessel_type;
	}
	public void setVessel_type(String vessel_type) {
		this.vessel_type = vessel_type;
	}
	
	
	public String getLocation_cd() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getLocation_cd();
		}
		return location_cd;
	}
	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}
	
	
	public String getVsl_type_name() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getVsl_type_name();
		}
		return vsl_type_name;
	}
	public void setVsl_type_name(String vsl_type_name) {
		this.vsl_type_name = vsl_type_name;
	}
	public String getLocation_name() {
		if(this.vsBerthVslEBean != null) {
			return this.vsBerthVslEBean.getLocation_name();
		}
		return location_name;
	}
	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}
	
	
	//By Indra
	
	//Getter Setters for Look Up Mapping Of VSBerthVesselEBean Ends
	
}

