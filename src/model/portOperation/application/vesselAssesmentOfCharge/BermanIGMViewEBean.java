package model.portOperation.application.vesselAssesmentOfCharge;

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

import model.util.ModelUtil;


@Entity
@Table(name="PO_REQVAC_BERMAN_IGM_VW")
public class BermanIGMViewEBean   implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id private String igm_no; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_dt;
	@Transient String igm_dt_s;
	
	private String rot_no; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date rot_dt;
	@Transient String rot_dt_s;
	
	private String ship_agent_cd; 
	private String agent_name; 
	private String pcs_agent_name;
	
	// Prosenjit start on 29.09.2012.
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "igm_no")
//	@Transient private VesselAssesmentOfChargeHdrEBean igmViewEBeanForGateId;
//	
//	public VesselAssesmentOfChargeHdrEBean getIgmViewEBeanForGateId() {
//		return igmViewEBeanForGateId;
//	}
//	public void setIgmViewEBeanForGateId(
//			VesselAssesmentOfChargeHdrEBean igmViewEBeanForGateId) {
//		this.igmViewEBeanForGateId = igmViewEBeanForGateId;
//	}
	
	// Prosenjit end on 29.09.2012.
	
	
	
	/**************** Date Field - String TypeCast start **************************/
	
	public String getIgm_dt_s() {
			return ModelUtil.dateTimeYYYYToString(this.igm_dt);		
		}				
	public void setIgm_dt_s(String igm_dt_s) {
			this.igm_dt_s = igm_dt_s;
			this.igm_dt = ModelUtil.stringToDateTimeYYYY(igm_dt_s);	
		}
	
	public String getRot_dt_s() {
		return ModelUtil.dateTimeYYYYToString(this.rot_dt);		
	}				
	public void setRot_dt_s(String rot_dt_s) {
		this.rot_dt_s = rot_dt_s;
		this.rot_dt = ModelUtil.stringToDateTimeYYYY(rot_dt_s);	
	}
	/**************** Date Field - String TypeCast end **************************/
	
	// Get-set methods.
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}
	public Date getIgm_dt() {
		return igm_dt;
	}
	public void setIgm_dt(Date igm_dt) {
		this.igm_dt = igm_dt;
	}
	public String getRot_no() {
		return rot_no;
	}
	public void setRot_no(String rot_no) {
		this.rot_no = rot_no;
	}
	public Date getRot_dt() {
		return rot_dt;
	}
	public void setRot_dt(Date rot_dt) {
		this.rot_dt = rot_dt;
	}
	public String getShip_agent_cd() {
		return ship_agent_cd;
	}
	public void setShip_agent_cd(String ship_agent_cd) {
		this.ship_agent_cd = ship_agent_cd;
	}
	public String getAgent_name() {
		return agent_name;
	}
	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}
	public String getPcs_agent_name() {
		return pcs_agent_name;
	}
	public void setPcs_agent_name(String pcs_agent_name) {
		this.pcs_agent_name = pcs_agent_name;
	}
	
	
	

}
