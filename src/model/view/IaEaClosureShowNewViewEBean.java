package model.view;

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

import model.cargoOperation.transaction.iaEaClosure.IaEaClosureEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_IA_EA_CLOSURE_SHOW_VIEW") 
public class IaEaClosureShowNewViewEBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id private String vcn;
	
	private String vessel_no;
	private String vessel_name;
	private String st_agent;
	@Temporal(TemporalType.TIMESTAMP)
	private Date arrival_date;
	@Transient private String arrival_date_s; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date sailed_dt;
	@Transient private String sailed_dt_s; 
	private String zone_id;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "vessel_no")
	@Transient private IaEaClosureEBean iaEaEBean;
	
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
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
	public String getSt_agent() {
		return st_agent;
	}
	public void setSt_agent(String st_agent) {
		this.st_agent = st_agent;
	}
	public Date getArrival_date() {
		return arrival_date;
	}
	public void setArrival_date(Date arrival_date) {
		this.arrival_date = arrival_date;
	}
	public Date getSailed_dt() {
		return sailed_dt;
	}
	public void setSailed_dt(Date sailed_dt) {
		this.sailed_dt = sailed_dt;
	}
	public IaEaClosureEBean getIaEaEBean() {
		return iaEaEBean;
	}
	public void setIaEaEBean(IaEaClosureEBean iaEaEBean) {
		this.iaEaEBean = iaEaEBean;
	}
	public String getArrival_date_s() {
		arrival_date_s = ModelUtil.dateYYYYToString(this.arrival_date);
		return arrival_date_s;
	}
	public void setArrival_date_s(String arrival_date_s) {
		this.arrival_date_s = arrival_date_s;
		this.arrival_date = ModelUtil.stringToDateYYYY(arrival_date_s);
	}
	public String getSailed_dt_s() {
		sailed_dt_s = ModelUtil.dateYYYYToString(this.sailed_dt);
		return sailed_dt_s;
	}
	public void setSailed_dt_s(String sailed_dt_s) {
		this.sailed_dt_s = sailed_dt_s;
		this.sailed_dt = ModelUtil.stringToDateYYYY(sailed_dt_s);
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}        
	  

}
