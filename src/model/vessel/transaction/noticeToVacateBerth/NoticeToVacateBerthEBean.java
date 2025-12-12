/*********************************************************************
*
* File Name:				NoticeToVacateBerthEBean.java
* Date of Creation:		    29-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.vessel.transaction.noticeToVacateBerth;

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

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.location.LocationEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name = "VS_T_NOTICE_VBERTH")
public class NoticeToVacateBerthEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String notice_vb_id;
	
	private String vessel_no;
	private String calinv_vcn;
	private String party_cd;
	private String current_location_cd;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date notice_issued_dt;
//	FOR NON - DB Field
	@Transient
	String notice_issued_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date add_charg_st_dt;
//	FOR NON - DB Field
	@Transient
	String add_charg_st_dt_s;
	
	private String del_flag;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;
	private String remarks;// Added by subhajit basak

//	FOR NON - DB Field
	@Transient
	private String vesselName,agentName,currentLocation;
		
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="calinv_vcn",insertable=false,updatable=false)
	private VesselInfoViewEBean vesselInfoViewEBean;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="current_location_cd",insertable=false,updatable=false)
	private LocationEBean locationEBean;
	
	public String getNotice_vb_id() {
		return notice_vb_id;
	}

	public void setNotice_vb_id(String notice_vb_id) {
		this.notice_vb_id = notice_vb_id;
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

	public String getParty_cd() {
		return party_cd;
	}

	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}

	public String getCurrent_location_cd() {
		return current_location_cd;
	}

	public void setCurrent_location_cd(String current_location_cd) {
		this.current_location_cd = current_location_cd;
	}

	public Date getNotice_issued_dt() {
		return notice_issued_dt;
	}

	public void setNotice_issued_dt(Date notice_issued_dt) {
		this.notice_issued_dt = notice_issued_dt;
	}

	public String getNotice_issued_dt_s() {
		return ModelUtil.dateTimeYYYYToString(this.notice_issued_dt);
//		return notice_issued_dt_s;
	}

	public void setNotice_issued_dt_s(String notice_issued_dt_s) {
		this.notice_issued_dt = ModelUtil.stringToDateTimeYYYY(notice_issued_dt_s);
		this.notice_issued_dt_s = notice_issued_dt_s;
	}

	public Date getAdd_charg_st_dt() {
		return add_charg_st_dt;
	}

	public void setAdd_charg_st_dt(Date add_charg_st_dt) {
		this.add_charg_st_dt = add_charg_st_dt;
	}

	public String getAdd_charg_st_dt_s() {
		return ModelUtil.dateTimeYYYYToString(this.add_charg_st_dt);
//		return add_charg_st_dt_s;
	}

	public void setAdd_charg_st_dt_s(String add_charg_st_dt_s) {
		this.add_charg_st_dt = ModelUtil.stringToDateTimeYYYY(add_charg_st_dt_s);
		this.add_charg_st_dt_s = add_charg_st_dt_s;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getVesselName() {
		if(this.vesselInfoViewEBean != null)
		{
			return this.vesselInfoViewEBean.getVessel_name();
		}
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getAgentName() {
		if(this.vesselInfoViewEBean != null)
		{
			return this.vesselInfoViewEBean.getAgent();
		}
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getCurrentLocation() {
		if(this.locationEBean != null)
		{
			return this.locationEBean.getLocation_name();
		}
		return currentLocation;
	}

	public void setCurrentLocation(String currentLocation) {
		this.currentLocation = currentLocation;
	}

	public VesselInfoViewEBean getVesselInfoViewEBean() {
		return vesselInfoViewEBean;
	}

	public void setVesselInfoViewEBean(VesselInfoViewEBean vesselInfoViewEBean) {
		this.vesselInfoViewEBean = vesselInfoViewEBean;
	}

	public LocationEBean getLocationEBean() {
		return locationEBean;
	}

	public void setLocationEBean(LocationEBean locationEBean) {
		this.locationEBean = locationEBean;
	}

	// Added by subhajit basak :starts
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	// Added by subhajit basak :starts
}
