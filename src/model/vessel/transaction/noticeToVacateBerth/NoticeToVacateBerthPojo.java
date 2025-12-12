package model.vessel.transaction.noticeToVacateBerth;

import java.io.Serializable;

public class NoticeToVacateBerthPojo implements Serializable {
	
	private static final long serialVersionUID = 1L;
 
	private String vessel_no,vessel_name,vesselName,calinv_vcn,party_cd,agent,current_location_cd,currentLocation,notice_issued_dt_s,add_charg_st_dt_s,remarks,zone_id,
	currentLocationCode,currentLocationName;

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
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

	public String getAgent() {
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	public String getCurrent_location_cd() {
		return current_location_cd;
	}

	public void setCurrent_location_cd(String current_location_cd) {
		this.current_location_cd = current_location_cd;
	}

	public String getCurrentLocation() {
		return currentLocation;
	}

	public void setCurrentLocation(String currentLocation) {
		this.currentLocation = currentLocation;
	}

	public String getNotice_issued_dt_s() {
		return notice_issued_dt_s;
	}

	public void setNotice_issued_dt_s(String notice_issued_dt_s) {
		this.notice_issued_dt_s = notice_issued_dt_s;
	}

	public String getAdd_charg_st_dt_s() {
		return add_charg_st_dt_s;
	}

	public void setAdd_charg_st_dt_s(String add_charg_st_dt_s) {
		this.add_charg_st_dt_s = add_charg_st_dt_s;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getCurrentLocationCode() {
		return currentLocationCode;
	}

	public void setCurrentLocationCode(String currentLocationCode) {
		this.currentLocationCode = currentLocationCode;
	}

	public String getCurrentLocationName() {
		return currentLocationName;
	}

	public void setCurrentLocationName(String currentLocationName) {
		this.currentLocationName = currentLocationName;
	}
	
	
}
