package model.vessel.transaction.actualBerthing;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;


@Entity
@IdClass(BerthProgDtlPK.class)
@Table(name="VS_TD_BERTH_PROGRAM")
public class BerthProgrammeDtlEBean  implements IAuditEBean,Serializable {


	private static final long serialVersionUID = 1L;
	
	@Temporal(TemporalType.DATE)
	@Id private Date meeting_date;
	@Transient private String meeting_date_s;

	@Id private String meeting_amd_no;
	@Id private String vessel_no;
	@Id private String plan_sl_no;
	
	private String loa_meter;
	private String movement_type;
	private String loc_cd_from;
	private String loc_cd_to;
		
	private String bollard_from;
	private String bollard_to;
	private String remarks;
	private String ref_vessel_no;
	private String star_board_portside_flag; 
	
	private String air_fwd_draft_flag;
	@Transient private String airFwdDraftFlagDesc;
	
	private String del_flag;
	@Transient private String delFlagDesc;
	
	private String movement_purpose_flag;
	@Transient private String movementPurposeFlagDesc;
	
	private String berth_type_flag;
	@Transient private String berthTypeFlagDesc;
	
	private String  movement_type_flag;
	@Transient private String movementTypeFlagDesc;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date plan_time_out;
	@Transient private String plan_time_out_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date plan_time_in;
	@Transient private String plan_time_in_s;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="meeting_date",referencedColumnName="meeting_date",insertable=false, updatable=false),
				 	@JoinColumn(name="meeting_amd_no",referencedColumnName="meeting_amd_no",insertable=false, updatable=false)
				  }
				)
	private BerthProgrammeHdrEBean berthProgHdr;

	@Transient private String vesselNm;
	
	// Mapping for From Location and To Location Starts //
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "loc_cd_from", insertable = false, updatable = false)
	private LocationEBean locEBeanForLocName;
	
	@Transient
	private String fromLocationName;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "loc_cd_to", insertable = false, updatable = false)
	private LocationEBean locEBeanForToLocName;
	
	@Transient
	private String toLocationName;
	
	// Mapping for From Location and To Location Ends //
	
	public Date getMeeting_date() {
		return meeting_date;
	}

	public void setMeeting_date(Date meeting_date) {
		this.meeting_date = meeting_date;
	}

	public String getMeeting_date_s() {
		meeting_date_s=ModelUtil.dateYYYYToString(this.meeting_date);
		return meeting_date_s;
	}

	public void setMeeting_date_s(String meeting_date_s) {
		this.meeting_date_s = meeting_date_s;
		this.meeting_date=ModelUtil.stringToDateYYYY(meeting_date_s);
	}

	public String getMeeting_amd_no() {
		return meeting_amd_no;
	}

	public void setMeeting_amd_no(String meeting_amd_no) {
		this.meeting_amd_no = meeting_amd_no;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getPlan_sl_no() {
		return plan_sl_no;
	}

	public void setPlan_sl_no(String plan_sl_no) {
		this.plan_sl_no = plan_sl_no;
	}

	public String getLoa_meter() {
		return loa_meter;
	}

	public void setLoa_meter(String loa_meter) {
		this.loa_meter = loa_meter;
	}

	public String getMovement_type() {
		return movement_type;
	}

	public void setMovement_type(String movement_type) {
		this.movement_type = movement_type;
	}

	public String getLoc_cd_from() {
		return loc_cd_from;
	}

	public void setLoc_cd_from(String loc_cd_from) {
		this.loc_cd_from = loc_cd_from;
	}

	public String getLoc_cd_to() {
		return loc_cd_to;
	}

	public void setLoc_cd_to(String loc_cd_to) {
		this.loc_cd_to = loc_cd_to;
	}

	public String getAir_fwd_draft_flag() {
		return air_fwd_draft_flag;
	}

	public void setAir_fwd_draft_flag(String air_fwd_draft_flag) {
		this.air_fwd_draft_flag = air_fwd_draft_flag;
	}

	public String getBollard_from() {
		return bollard_from;
	}

	public void setBollard_from(String bollard_from) {
		this.bollard_from = bollard_from;
	}

	public String getBollard_to() {
		return bollard_to;
	}

	public void setBollard_to(String bollard_to) {
		this.bollard_to = bollard_to;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getRef_vessel_no() {
		return ref_vessel_no;
	}

	public void setRef_vessel_no(String ref_vessel_no) {
		this.ref_vessel_no = ref_vessel_no;
	}

	public String getStar_board_portside_flag() {
		return star_board_portside_flag;
	}

	public void setStar_board_portside_flag(String star_board_portside_flag) {
		this.star_board_portside_flag = star_board_portside_flag;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public String getMovement_purpose_flag() {
		return movement_purpose_flag;
	}

	public void setMovement_purpose_flag(String movement_purpose_flag) {
		this.movement_purpose_flag = movement_purpose_flag;
	}

	public String getMovementPurposeFlagDesc() {
		return movementPurposeFlagDesc;
	}

	public void setMovementPurposeFlagDesc(String movementPurposeFlagDesc) {
		this.movementPurposeFlagDesc = movementPurposeFlagDesc;
	}

	public String getBerth_type_flag() {
		return berth_type_flag;
	}

	public void setBerth_type_flag(String berth_type_flag) {
		this.berth_type_flag = berth_type_flag;
	}

	public String getBerthTypeFlagDesc() {
		return berthTypeFlagDesc;
	}

	public void setBerthTypeFlagDesc(String berthTypeFlagDesc) {
		this.berthTypeFlagDesc = berthTypeFlagDesc;
	}

	public String getMovement_type_flag() {
		return movement_type_flag;
	}

	public void setMovement_type_flag(String movement_type_flag) {
		this.movement_type_flag = movement_type_flag;
	}

	public String getMovementTypeFlagDesc() {
		return movementTypeFlagDesc;
	}

	public void setMovementTypeFlagDesc(String movementTypeFlagDesc) {
		this.movementTypeFlagDesc = movementTypeFlagDesc;
	}

	public Date getPlan_time_out() {
		return plan_time_out;
	}

	public void setPlan_time_out(Date plan_time_out) {
		this.plan_time_out = plan_time_out;
	}

	public String getPlan_time_out_s() {
		plan_time_out_s=ModelUtil.dateTimeYYYYToString(this.plan_time_out);
		return plan_time_out_s;
	}

	public void setPlan_time_out_s(String plan_time_out_s) {
		this.plan_time_out_s = plan_time_out_s;
		this.plan_time_out=ModelUtil.stringToDateTimeYYYY(plan_time_out_s);
	}

	public Date getPlan_time_in() {
		return plan_time_in;
	}

	public void setPlan_time_in(Date plan_time_in) {
		this.plan_time_in = plan_time_in;
	}

	public String getPlan_time_in_s() {
		plan_time_in_s=ModelUtil.dateTimeYYYYToString(this.plan_time_in);
		return plan_time_in_s;
	}

	public void setPlan_time_in_s(String plan_time_in_s) {
		this.plan_time_in_s = plan_time_in_s;
		this.plan_time_in=ModelUtil.stringToDateTimeYYYY(plan_time_in_s);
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

	public BerthProgrammeHdrEBean getBerthProgHdr() {
		return berthProgHdr;
	}

	public void setBerthProgHdr(BerthProgrammeHdrEBean berthProgHdr) {
		this.berthProgHdr = berthProgHdr;
	}

	public String getAirFwdDraftFlagDesc() {
		return airFwdDraftFlagDesc;
	}

	public void setAirFwdDraftFlagDesc(String airFwdDraftFlagDesc) {
		this.airFwdDraftFlagDesc = airFwdDraftFlagDesc;
	}

	public LocationEBean getLocEBeanForLocName() {
		return locEBeanForLocName;
	}

	public void setLocEBeanForLocName(LocationEBean locEBeanForLocName) {
		this.locEBeanForLocName = locEBeanForLocName;
	}

	public String getFromLocationName() {
		if(this.locEBeanForLocName != null)
			return this.locEBeanForLocName.getLocation_name();
		return fromLocationName;
	}

	public void setFromLocationName(String fromLocationName) {
		this.fromLocationName = fromLocationName;
	}

	public LocationEBean getLocEBeanForToLocName() {
		return locEBeanForToLocName;
	}

	public void setLocEBeanForToLocName(LocationEBean locEBeanForToLocName) {
		this.locEBeanForToLocName = locEBeanForToLocName;
	}

	public String getToLocationName() {
		if(this.locEBeanForToLocName != null)
			return this.locEBeanForToLocName.getLocation_name();
		return toLocationName;
	}

	public void setToLocationName(String toLocationName) {
		this.toLocationName = toLocationName;
	}

	public String getVesselNm() {
		return vesselNm;
	}

	public void setVesselNm(String vesselNm) {
		this.vesselNm = vesselNm;
	}


}
