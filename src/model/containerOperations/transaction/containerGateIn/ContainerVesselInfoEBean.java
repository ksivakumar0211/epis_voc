package model.containerOperations.transaction.containerGateIn;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;



@Entity
@Table(name = "VS_VSINFO_RPTVW")
public class ContainerVesselInfoEBean implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String vessel_no; 
	private String calinv_vcn;
	private String mt_mv; 
	private String vessel_name;
	private String vessel_type; 
	 private String party_cd; 
	private String agent_nm;
	private String imo_number;
	private String status_foreign_coastal; 
	private String last_port; 
	private String grt_mt; 
	private String nrt_mt; 
	private String dwt_mt; 
	private String loa_meter; 
	private String beam_meter; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_arrival_date;
	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_departure_date; 
	private String cargo_desc; 
	private String cargo_tonnage; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date anchorage_dt; 
	private String expected_draft;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "vessel_no")
	@Transient private ContainerGateInEBean containerGateIn;
	
	
	public ContainerGateInEBean getContainerGateIn() {
		return containerGateIn;
	}
	public void setContainerGateIn(ContainerGateInEBean containerGateIn) {
		this.containerGateIn = containerGateIn;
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
	public String getAgent_nm() {
		return agent_nm;
	}
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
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
	public String getBeam_meter() {
		return beam_meter;
	}
	public void setBeam_meter(String beam_meter) {
		this.beam_meter = beam_meter;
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
	public Date getAnchorage_dt() {
		return anchorage_dt;
	}
	public void setAnchorage_dt(Date anchorage_dt) {
		this.anchorage_dt = anchorage_dt;
	}
	public String getExpected_draft() {
		return expected_draft;
	}
	public void setExpected_draft(String expected_draft) {
		this.expected_draft = expected_draft;
	}
	
	


}
