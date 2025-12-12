package model.agent.application.etaAmmend;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="VS_TH_ETA_AMD")

public class ETAAmmendEBean implements IAuditEBean,Serializable{
	
	
	private static final long serialVersionUID = 1L;
	
	@Id	private String vessel_no ;   // pk
	
	private Date expected_arrival_date ;
	private Date expected_departure_date  ;
	
	private String created_by ;  
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on  ; 
	
	private String modified_by ;  
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on ;  
	
	private String del_flag  ;  
	private String zone_id   ;
	
	@Transient private String calinv_vcn ;
	@Transient private String vessel_name ;
	@Transient private String vessel_typenm ;
	@Transient private String agent_name ;
	@Transient private String grt_mt ;
	@Transient private String loa_meter ;
	@Transient private String draft_aft ;
	@Transient private String draft_fwd ;
	@Transient private String berthing_berth_code;
	
	@Transient private Date amended_eta ;
	@Transient private Date amended_etd ;
	
	@Transient private String amended_eta_s ;
	@Transient private String amended_etd_s ;
	
	@Transient private String ammend_no_hdr ;
	
	@Transient
	private String expected_arrival_date_s, expected_departure_date_s, del_flag_s ;
	
	@OneToMany(mappedBy="hdrBean",cascade=CascadeType.ALL)
    private List<ETAAmmendDetailEBean > etaAmmendDetailEBean ;

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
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

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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

	public String getVessel_typenm() {
		return vessel_typenm;
	}

	public void setVessel_typenm(String vessel_typenm) {
		this.vessel_typenm = vessel_typenm;
	}

	public String getAgent_name() {
		return agent_name;
	}

	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}

	public String getGrt_mt() {
		return grt_mt;
	}

	public void setGrt_mt(String grt_mt) {
		this.grt_mt = grt_mt;
	}

	public String getLoa_meter() {
		return loa_meter;
	}

	public void setLoa_meter(String loa_meter) {
		this.loa_meter = loa_meter;
	}

	public String getDraft_aft() {
		return draft_aft;
	}

	public void setDraft_aft(String draft_aft) {
		this.draft_aft = draft_aft;
	}

	public String getDraft_fwd() {
		return draft_fwd;
	}

	public void setDraft_fwd(String draft_fwd) {
		this.draft_fwd = draft_fwd;
	}

	public String getBerthing_berth_code() {
		return berthing_berth_code;
	}

	public void setBerthing_berth_code(String berthing_berth_code) {
		this.berthing_berth_code = berthing_berth_code;
	}

	public Date getAmended_eta() {
		return amended_eta;
	}

	public void setAmended_eta(Date amended_eta) {
		this.amended_eta = amended_eta;
	}

	public Date getAmended_etd() {
		return amended_etd;
	}

	public void setAmended_etd(Date amended_etd) {
		this.amended_etd = amended_etd;
	}

	public String getAmended_eta_s() {
		return amended_eta_s;
	}

	public void setAmended_eta_s(String amended_eta_s) {
		this.amended_eta_s = amended_eta_s;
	}

	public String getAmended_etd_s() {
		return amended_etd_s;
	}

	public void setAmended_etd_s(String amended_etd_s) {
		this.amended_etd_s = amended_etd_s;
	}

	public String getAmmend_no_hdr() {
		return ammend_no_hdr;
	}

	public void setAmmend_no_hdr(String ammend_no_hdr) {
		this.ammend_no_hdr = ammend_no_hdr;
	}

	

	public List<ETAAmmendDetailEBean> getEtaAmmendDetailEBean() {
		return etaAmmendDetailEBean;
	}

	public void setEtaAmmendDetailEBean(
			List<ETAAmmendDetailEBean> etaAmmendDetailEBean) {
		this.etaAmmendDetailEBean = etaAmmendDetailEBean;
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

	public String getDel_flag_s() {
		return del_flag_s;
	}

	public void setDel_flag_s(String del_flag_s) {
		this.del_flag_s = del_flag_s;
	}
	
	
	
}