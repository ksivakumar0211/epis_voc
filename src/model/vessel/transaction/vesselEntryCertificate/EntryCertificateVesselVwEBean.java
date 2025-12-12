package model.vessel.transaction.vesselEntryCertificate;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.vessel.master.port.PortEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="VS_ENTRYCERTF_VESSEL_VIEW")
public class EntryCertificateVesselVwEBean implements  Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String vessel_no;
	private String voyage_number,vessel_name,agent_nm,mt_mv,grt_mt,nrt_mt,party_cd,calinv_vcn,realised,zone_id;
	private String name_of_master,ballast_cargo_bc,cargo_desc,last_port,next_port,anchorage_dt,berthing_dt,assessment_dt;
	
	@Transient private String lastPortNm,nextPortNm;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "last_port", insertable = false, updatable = false)
	private PortEBean portEBean;
	
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVoyage_number() {
		return voyage_number;
	}
	public void setVoyage_number(String voyage_number) {
		this.voyage_number = voyage_number;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getAgent_nm() {
		return agent_nm;
	}
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}
	public String getMt_mv() {
		return mt_mv;
	}
	public void setMt_mv(String mt_mv) {
		this.mt_mv = mt_mv;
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
	public String getName_of_master() {
		return name_of_master;
	}
	public void setName_of_master(String name_of_master) {
		this.name_of_master = name_of_master;
	}
	public String getBallast_cargo_bc() {
		return ballast_cargo_bc;
	}
	public void setBallast_cargo_bc(String ballast_cargo_bc) {
		this.ballast_cargo_bc = ballast_cargo_bc;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getLast_port() {
		return last_port;
	}
	public void setLast_port(String last_port) {
		this.last_port = last_port;
	}
	public String getNext_port() {
		return next_port;
	}
	public void setNext_port(String next_port) {
		this.next_port = next_port;
	}
	public String getAnchorage_dt() {
		return anchorage_dt;
	}
	public void setAnchorage_dt(String anchorage_dt) {
		this.anchorage_dt = anchorage_dt;
	}
	public String getBerthing_dt() {
		return berthing_dt;
	}
	public void setBerthing_dt(String berthing_dt) {
		this.berthing_dt = berthing_dt;
	}
	public String getAssessment_dt() {
		return assessment_dt;
	}
	public void setAssessment_dt(String assessment_dt) {
		this.assessment_dt = assessment_dt;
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
	public String getNextPortNm() {
		return nextPortNm;
	}
	public void setNextPortNm(String nextPortNm) {
		this.nextPortNm = nextPortNm;
	}
	public PortEBean getPortEBean() {
		return portEBean;
	}
	public void setPortEBean(PortEBean portEBean) {
		this.portEBean = portEBean;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getRealised() {
		return realised;
	}
	public void setRealised(String realised) {
		this.realised = realised;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	
	
}
