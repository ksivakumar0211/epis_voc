package model.vessel.transaction.vesselArrival;

import java.io.Serializable;
import java.util.Date;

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

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;

@Entity
@Table(name="VS_T_VESSEL_ARRIVAL")
public class VesselArrivalEBean implements IAuditEBean, Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String vessel_no; 
	private String calinv_vcn; 
	private String calinv_amendment_number; 
	
	private String agent_cd; 
	@Transient private String agent_name; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date anchorage_dt; 
	@Transient private String anchorage_dt_s; 
	
	private String lattitude; 
	private String longitude; 
	private String dist_from_lthouse; 
	private String bearing_from_lthouse; 
	private String vessel_speed; 
	private String remark; 
	
	private String dist_from_lthouse_nb;
	private String bearing_from_lthouse_nb;
	private String fairway_buoy;
	private String depth_water;
	private String wind_speed;
	
	private String draught_fwd;
	private String draught_aft;
	
	private String zone_id; // Priyanka added as per instruction of suvashish da @ 03.04.2013//
	
	@Transient private String mvMt;//Priyanka Added as per instruction of suvashis da
	@Transient private String mvMtFlagDesc;//Priyanka Added as per instruction of suvashis da
	
	@Transient private String vessel_name; 
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="calinv_vcn",insertable=false,updatable=false)
	private VesselInfoViewEBean vesselView;
	
	//Priyanka added
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="agent_cd",insertable=false,updatable=false)
	private AgentRegistrationEBean agent;
	
	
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
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public Date getAnchorage_dt() {
		return anchorage_dt;
	}
	public void setAnchorage_dt(Date anchorage_dt) {
		this.anchorage_dt = anchorage_dt;
	}
	public String getLattitude() {
		return lattitude;
	}
	public void setLattitude(String lattitude) {
		this.lattitude = lattitude;
	}
	public String getLongitude() {
		return longitude;
	}
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}
	public String getDist_from_lthouse() {
		return dist_from_lthouse;
	}
	public void setDist_from_lthouse(String dist_from_lthouse) {
		this.dist_from_lthouse = dist_from_lthouse;
	}
	public String getBearing_from_lthouse() {
		return bearing_from_lthouse;
	}
	public void setBearing_from_lthouse(String bearing_from_lthouse) {
		this.bearing_from_lthouse = bearing_from_lthouse;
	}
	public String getVessel_speed() {
		return vessel_speed;
	}
	public void setVessel_speed(String vessel_speed) {
		this.vessel_speed = vessel_speed;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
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
	public VesselInfoViewEBean getVesselView() {
		return vesselView;
	}
	public void setVesselView(VesselInfoViewEBean vesselView) {
		this.vesselView = vesselView;
	}
	public String getAgent_name() {
//		if(this.vesselView != null)
//			return this.vesselView.getAgent();
//		return agent_name;
//	} //Priyanka Commented
		if(this.agent != null)
			return this.agent.getAgent_nm();
		return agent_name;
	}//Priyanka added
	
	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}
	public String getVessel_name() {
		if(this.vesselView != null)
			return this.vesselView.getVessel_name();
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getAnchorage_dt_s() {
		anchorage_dt_s=ModelUtil.dateTimeYYYYToString(this.anchorage_dt);
		return anchorage_dt_s;
	}
	public void setAnchorage_dt_s(String anchorage_dt_s) {
		this.anchorage_dt_s = anchorage_dt_s;
		this.anchorage_dt=ModelUtil.stringToDateTimeYYYY(anchorage_dt_s);
	}
	public String getCalinv_amendment_number() {
		return calinv_amendment_number;
	}
	public void setCalinv_amendment_number(String calinv_amendment_number) {
		this.calinv_amendment_number = calinv_amendment_number;
	}
	public String getDist_from_lthouse_nb() {
		return dist_from_lthouse_nb;
	}
	public void setDist_from_lthouse_nb(String dist_from_lthouse_nb) {
		this.dist_from_lthouse_nb = dist_from_lthouse_nb;
	}
	public String getBearing_from_lthouse_nb() {
		return bearing_from_lthouse_nb;
	}
	public void setBearing_from_lthouse_nb(String bearing_from_lthouse_nb) {
		this.bearing_from_lthouse_nb = bearing_from_lthouse_nb;
	}
	public String getFairway_buoy() {
		return fairway_buoy;
	}
	public void setFairway_buoy(String fairway_buoy) {
		this.fairway_buoy = fairway_buoy;
	}
	public String getDepth_water() {
		return depth_water;
	}
	public void setDepth_water(String depth_water) {
		this.depth_water = depth_water;
	}
	public String getWind_speed() {
		return wind_speed;
	}
	public void setWind_speed(String wind_speed) {
		this.wind_speed = wind_speed;
	}
	public String getMvMt() {
		if(this.vesselView != null)
			return this.vesselView.getMt_mv();
		return mvMt;
	}
	public void setMvMt(String mvMt) {
		this.mvMt = mvMt;
	}
	public String getMvMtFlagDesc() {
		if(this.mvMt != null)
		{
			if(this.mvMt.equals("MV"))
				return "MV";
			else 
				if(this.mvMt.equals("MT"))
					return "MT";
		}
		return mvMtFlagDesc;
	}
	public void setMvMtFlagDesc(String mvMtFlagDesc) {
		this.mvMtFlagDesc = mvMtFlagDesc;
	}
	public AgentRegistrationEBean getAgent() {
		return agent;
	}
	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}
	public String getDraught_fwd() {
		return draught_fwd;
	}
	public void setDraught_fwd(String draught_fwd) {
		this.draught_fwd = draught_fwd;
	}
	public String getDraught_aft() {
		return draught_aft;
	}
	public void setDraught_aft(String draught_aft) {
		this.draught_aft = draught_aft;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	
	

}
