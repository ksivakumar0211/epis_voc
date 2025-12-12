package model.vessel.transaction.berthManagement;

/*********************************************************************
*
* File Name:				VSBerthVesselEBean.java
* Date of Creation:		    12-JUN-2012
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

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@IdClass(VSBerthVesselPK.class)
@Table(name="VS_BERTH_PLAN_VW") 
public class VSBerthVesselEBean implements  Serializable  {
		
 private static final long serialVersionUID = 1L;

	
 @Id private String vessel_no,location_cd;
 @Temporal(TemporalType.TIMESTAMP) 
 @Id private Date expected_arrival_date;
 
 private String calinv_vcn;
 private String mt_mv;
 private String vessel_name;
 private String vessel_type;
// private String location_cd; //Indra
 private String party_cd;
 private String imo_number;
 private String loa_meter;
 
 
 
 @Transient private String expected_arrival_date_s;
 @Temporal(TemporalType.TIMESTAMP) private Date expected_departure_date;
 @Transient private String expected_departure_date_s;
 
 private String cargo_desc;
 private String draft_fwd_meter;
 private String draft_aft_meter;
 private String air_draft;
 private String vsl_type_name; //Indra
 private String location_name; //Indra

 	

//		//Amritava Start
//		@OneToOne(cascade = CascadeType.ALL)
//		@JoinColumn(name = "calinv_vcn")
//		@Transient private VesselBerthManagementHdrEBean vesselBerthMngmntHdrEBean;

	//Amritava End
 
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

	 public String getLocation_cd() {
			return location_cd;
		}

		public void setLocation_cd(String location_cd) {
			this.location_cd = location_cd;
		}
	
	public String getImo_number() {
		return imo_number;
	}

	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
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

	public String getExpected_arrival_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.expected_arrival_date);
	}

	public void setExpected_arrival_date_s(String expected_arrival_date_s) {
		this.expected_arrival_date =ModelUtil.stringToDateTimeYYYY(expected_arrival_date_s);
	}

	public Date getExpected_departure_date() {
		return expected_departure_date;
	}

	public void setExpected_departure_date(Date expected_departure_date) {
		this.expected_departure_date = expected_departure_date;
	}

	public String getExpected_departure_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.expected_departure_date);
	}

	public void setExpected_departure_date_s(String expected_departure_date_s) {
		this.expected_departure_date =ModelUtil.stringToDateTimeYYYY(expected_departure_date_s);
	}

	public String getCargo_desc() {
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}

	public String getDraft_fwd_meter() {
		return draft_fwd_meter;
	}

	public void setDraft_fwd_meter(String draft_fwd_meter) {
		this.draft_fwd_meter = draft_fwd_meter;
	}

	public String getDraft_aft_meter() {
		return draft_aft_meter;
	}

	public void setDraft_aft_meter(String draft_aft_meter) {
		this.draft_aft_meter = draft_aft_meter;
	}

	public String getAir_draft() {
		return air_draft;
	}

	public void setAir_draft(String air_draft) {
		this.air_draft = air_draft;
	}
	public String getVsl_type_name() {
		return vsl_type_name;
	}

	public void setVsl_type_name(String vsl_type_name) {
		this.vsl_type_name = vsl_type_name;
	}

	public String getLocation_name() {
		return location_name;
	}

	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}
	//Getters Setters For Lookup Start
	
//	public VesselBerthManagementHdrEBean getVesselBerthMngmntHdrEBean() {
//		return vesselBerthMngmntHdrEBean;
//	}
//
//	public void setVesselBerthMngmntHdrEBean(
//			VesselBerthManagementHdrEBean vesselBerthMngmntHdrEBean) {
//		this.vesselBerthMngmntHdrEBean = vesselBerthMngmntHdrEBean;
//	}
	 
   //Getters Setters For Lookup End
	
	
}
