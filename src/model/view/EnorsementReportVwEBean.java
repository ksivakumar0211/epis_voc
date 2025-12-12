package model.view;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name="VS_RPT_ENDR_H1_VW") 
public class EnorsementReportVwEBean implements Serializable{
	private static final long serialVersionUID = 1L;
	@Id private String bill_endr_no; 
	private Date bill_endr_dt;
	//Added by Soumita
	@Transient
	private String bill_endr_dt_s;
	
	private String vessel_no;   
	private String vessel_name;    
	private String actual_party_cd;
	private String party_nm;       
	private String agent_addr;     
	private String grt_mt;         
	private String exc_rate;       
	private String fc_status;      
	private String cargo_desc;
	//private String zone_id; Commented By Soumita on 26.04.2013 as field is not present in the view currently
	
	
	
	/*public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}*/
	public String getBill_endr_no() {
		return bill_endr_no;
	}
	public void setBill_endr_no(String bill_endr_no) {
		this.bill_endr_no = bill_endr_no;
	}
	public Date getBill_endr_dt() {
		return bill_endr_dt;
	}
	public void setBill_endr_dt(Date bill_endr_dt) {
		this.bill_endr_dt = bill_endr_dt;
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
	public String getActual_party_cd() {
		return actual_party_cd;
	}
	public void setActual_party_cd(String actual_party_cd) {
		this.actual_party_cd = actual_party_cd;
	}
	public String getParty_nm() {
		return party_nm;
	}
	public void setParty_nm(String party_nm) {
		this.party_nm = party_nm;
	}
	public String getAgent_addr() {
		return agent_addr;
	}
	public void setAgent_addr(String agent_addr) {
		this.agent_addr = agent_addr;
	}
	public String getGrt_mt() {
		return grt_mt;
	}
	public void setGrt_mt(String grt_mt) {
		this.grt_mt = grt_mt;
	}
	public String getExc_rate() {
		return exc_rate;
	}
	public void setExc_rate(String exc_rate) {
		this.exc_rate = exc_rate;
	}
	public String getFc_status() {
		return fc_status;
	}
	public void setFc_status(String fc_status) {
		this.fc_status = fc_status;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getBill_endr_dt_s() {
		bill_endr_dt_s=ModelUtil.dateYYYYToString(this.bill_endr_dt);
		return bill_endr_dt_s;
	}
	public void setBill_endr_dt_s(String bill_endr_dt_s) {
		this.bill_endr_dt_s = bill_endr_dt_s;
		this.bill_endr_dt=ModelUtil.stringToDateYYYY(this.bill_endr_dt_s);
	}
	
	
}
