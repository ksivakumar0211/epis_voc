package model.cargoOperation.transaction.vesselCargoCompletion;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name = "PO_VSCOMP_VW")
public class VesselNoCompletionViewEBean implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	private String calinv_vcn; //pk
	
	private String max_calinv_amd_number, vessel_no, mt_mv, vessel_name, 
	 vessel_type, party_cd, imo_number, status_foreign_coastal, last_port, 
	 grt_mt, nrt_mt, dwt_mt, loa_meter,  
	  cargo_desc, cargo_tonnage, beam_meter, call_sign, 
	 vessel_typenm, reduced_grt_mt, next_port_call, ballast_cargo_bc, 
	 voyage_number, sv_agent, draft_fwd, draft_aft, 
	 capt, assessed, realised, 
	 zone_id, assessment_dt, agent_name, 
	 country_code, country_name, line_code, line_agent_nm, ship_operation_type ;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_arrival_date,expected_departure_date,anchorage_dt,iw_plt_board_dt, 
	 iw_plt_berth_dt,berthing_date,sailed_dt,reg_dt;
	
	@Transient 
	private String anchorage_dt_s;
	
	public String getAnchorage_dt_s() {
		anchorage_dt_s=ModelUtil.dateTimeYYYYToString(this.anchorage_dt);
		return anchorage_dt_s;
		
	}
	public void setAnchorage_dt_s(String anchorage_dt_s) {
		this.anchorage_dt_s = anchorage_dt_s;
		this.anchorage_dt=ModelUtil.stringToDateTimeYYYY(anchorage_dt_s);	
	}
	
	
	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getMax_calinv_amd_number() {
		return max_calinv_amd_number;
	}

	public void setMax_calinv_amd_number(String max_calinv_amd_number) {
		this.max_calinv_amd_number = max_calinv_amd_number;
	}

	public String getCalinv_vcn() {
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}

	public String getMt_mv() {
		return mt_mv;
	}

	public void setMt_mv(String mt_mv) {
		this.mt_mv = mt_mv;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getVessel_type() {
		return vessel_type;
	}

	public void setVessel_type(String vessel_type) {
		this.vessel_type = vessel_type;
	}

	public String getParty_cd() {
		return party_cd;
	}

	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}

	public String getImo_number() {
		return imo_number;
	}

	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}

	public String getStatus_foreign_coastal() {
		return status_foreign_coastal;
	}

	public void setStatus_foreign_coastal(String status_foreign_coastal) {
		this.status_foreign_coastal = status_foreign_coastal;
	}

	public String getLast_port() {
		return last_port;
	}

	public void setLast_port(String last_port) {
		this.last_port = last_port;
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

	public String getBeam_meter() {
		return beam_meter;
	}

	public void setBeam_meter(String beam_meter) {
		this.beam_meter = beam_meter;
	}

	public String getCall_sign() {
		return call_sign;
	}

	public void setCall_sign(String call_sign) {
		this.call_sign = call_sign;
	}

	public String getVessel_typenm() {
		return vessel_typenm;
	}

	public void setVessel_typenm(String vessel_typenm) {
		this.vessel_typenm = vessel_typenm;
	}

	public String getReduced_grt_mt() {
		return reduced_grt_mt;
	}

	public void setReduced_grt_mt(String reduced_grt_mt) {
		this.reduced_grt_mt = reduced_grt_mt;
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

	public Date getAnchorage_dt() {
		return anchorage_dt;
	}

	public void setAnchorage_dt(Date anchorage_dt) {
		this.anchorage_dt = anchorage_dt;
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

	public String getCapt() {
		return capt;
	}

	public void setCapt(String capt) {
		this.capt = capt;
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

	public Date getIw_plt_board_dt() {
		return iw_plt_board_dt;
	}

	public void setIw_plt_board_dt(Date iw_plt_board_dt) {
		this.iw_plt_board_dt = iw_plt_board_dt;
	}

	public Date getIw_plt_berth_dt() {
		return iw_plt_berth_dt;
	}

	public void setIw_plt_berth_dt(Date iw_plt_berth_dt) {
		this.iw_plt_berth_dt = iw_plt_berth_dt;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getAssessment_dt() {
		return assessment_dt;
	}

	public void setAssessment_dt(String assessment_dt) {
		this.assessment_dt = assessment_dt;
	}

	public Date getSailed_dt() {
		return sailed_dt;
	}

	public void setSailed_dt(Date sailed_dt) {
		this.sailed_dt = sailed_dt;
	}

	public String getAgent_name() {
		return agent_name;
	}

	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}

	public Date getReg_dt() {
		return reg_dt;
	}

	public void setReg_dt(Date reg_dt) {
		this.reg_dt = reg_dt;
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

	public String getShip_operation_type() {
		return ship_operation_type;
	}

	public void setShip_operation_type(String ship_operation_type) {
		this.ship_operation_type = ship_operation_type;
	}
	
	
	
}
