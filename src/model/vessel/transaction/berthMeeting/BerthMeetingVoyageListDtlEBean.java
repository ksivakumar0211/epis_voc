package model.vessel.transaction.berthMeeting;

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

import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.location.LocationEBean;



@Entity
@IdClass(BerthMeetingVoyageListDtlPK.class)
@Table(name="VS_TD_BERTH_MEETING")
public class BerthMeetingVoyageListDtlEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	//Composite PK
	@Id private String berth_meeting_no;//PK
	@Id private String berth_meeting_amd_no;//PK
	@Id	private String vessel_no;//PK
	@Id	private String plan_sl_no;//PK
	
	private String loc_cd_from;
	private String loc_cd_to;
	private String ref_vessel_no;
	private String remarks;
	
	@Temporal(TemporalType.TIMESTAMP) private Date plan_time_out;//Date
	@Transient private String plan_time_out_s;
	@Temporal(TemporalType.TIMESTAMP) private Date plan_time_in;//Date
	@Transient private String plan_time_in_s;
	
	private String bollard_from;
	private String bollard_to;
	
	private String movement_purpose_flag;
	@Transient private String movementPurposeFlagDesc;
	private String berth_type_flag;
	@Transient private String berthTypeFlagDesc;
	private String movement_type;
	@Transient private String movementTypeDesc;
	
	private String movement_type_flag;
	@Transient private String movementTypeFlagDesc;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP) private Date created_on;//Date
	private String modified_by; 
	@Temporal(TemporalType.TIMESTAMP) private Date modified_on;//Date
	
	private String del_flag;
	@Transient private String delFlagDesc;

	@Temporal(TemporalType.TIMESTAMP) private Date expected_date_of_arrival;//Date
	@Transient private String expected_date_of_arrival_s;
	@Temporal(TemporalType.TIMESTAMP) private Date expected_date_of_departure;//Date
	@Transient private String expected_date_of_departure_s;
	
	private String plan_sl_amd_no;

	//Transient Fields For Detail Grid Start
	
	@Transient private String mtMv;
	@Transient private String mtMvDesc;
	
	@Transient private String vesselName;
	@Transient private String calinvVcn;
	@Transient private String vesselTypeName;
	@Transient private String agentNm;
	@Transient private String grt;
	@Transient private String loaMeter;
	@Transient private String dwtAft;
	@Transient private String dwtFwd;
	@Transient private String dwtAir;

	@Temporal(TemporalType.TIMESTAMP)
	@Transient private Date eta;
	@Transient private String eta_s;
	

	//Transient Fields For Detail Grid End
	
	@Transient private VesselInfoViewEBean vslInfoViewEBean;
	@Transient private String vesselNm;

	@Temporal(TemporalType.TIMESTAMP) private Date pilot_req_time;
	@Transient private String pilot_req_time_s;

	@Temporal(TemporalType.TIMESTAMP) private Date pilot_allot_time;
	@Transient private String pilot_allot_time_s;
	
	private String status;
	@Transient private String agentEmail;
	private String status_foreign_coastal;
	// Mapping with Hdr
	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="berth_meeting_no", referencedColumnName="berth_meeting_no", insertable=false, updatable=false),
			@JoinColumn(name="berth_meeting_amd_no", referencedColumnName="berth_meeting_amd_no", insertable=false, updatable=false)
				})
    private BerthMeetingHdrEBean berthMeetHdrEBean;

	
	public BerthMeetingHdrEBean getBerthMeetHdrEBean() {
		return berthMeetHdrEBean;
	}

	public void setBerthMeetHdrEBean(BerthMeetingHdrEBean berthMeetHdrEBean) {
		this.berthMeetHdrEBean = berthMeetHdrEBean;
	}

	// Mapping for From Location and To Location Starts - (LocationEBean LOV) //
	
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "loc_cd_from", insertable = false, updatable = false)
		private LocationEBean locEBeanForFromLocName;
		
		@Transient
		private String fromLocationName;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "loc_cd_to", insertable = false, updatable = false)
		private LocationEBean locEBeanForToLocName;
		
		@Transient
		private String toLocationName;
		
	// Mapping for From Location and To Location Ends - (LocationEBean LOV) //
	
	/*Getter Setters Start Here*/

	public String getBerth_meeting_no() {
		return berth_meeting_no;
	}

	public void setBerth_meeting_no(String berth_meeting_no) {
		this.berth_meeting_no = berth_meeting_no;
	}

	public String getBerth_meeting_amd_no() {
		return berth_meeting_amd_no;
	}

	public void setBerth_meeting_amd_no(String berth_meeting_amd_no) {
		this.berth_meeting_amd_no = berth_meeting_amd_no;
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

	public String getMovement_purpose_flag() {
		return movement_purpose_flag;
	}

	public void setMovement_purpose_flag(String movement_purpose_flag) {
		this.movement_purpose_flag = movement_purpose_flag;
	}

	public String getBerth_type_flag() {
		return berth_type_flag;
	}

	public void setBerth_type_flag(String berth_type_flag) {
		this.berth_type_flag = berth_type_flag;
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

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public Date getExpected_date_of_arrival() {
		return expected_date_of_arrival;
	}

	public void setExpected_date_of_arrival(Date expected_date_of_arrival) {
		this.expected_date_of_arrival = expected_date_of_arrival;
	}

	public String getExpected_date_of_arrival_s() {
		expected_date_of_arrival_s=ModelUtil.dateTimeYYYYToString(this.expected_date_of_arrival);
		return expected_date_of_arrival_s;
	}

	public void setExpected_date_of_arrival_s(String expected_date_of_arrival_s) {
		this.expected_date_of_arrival_s = expected_date_of_arrival_s;
		this.expected_date_of_arrival=ModelUtil.stringToDateTimeYYYY(expected_date_of_arrival_s);
	}

	public Date getExpected_date_of_departure() {
		return expected_date_of_departure;
	}

	public void setExpected_date_of_departure(Date expected_date_of_departure) {
		this.expected_date_of_departure = expected_date_of_departure;
	}

	public String getExpected_date_of_departure_s() {
		return expected_date_of_departure_s;
	}

	public void setExpected_date_of_departure_s(String expected_date_of_departure_s) {
		this.expected_date_of_departure_s = expected_date_of_departure_s;
	}

	public String getPlan_sl_amd_no() {
		return plan_sl_amd_no;
	}

	public void setPlan_sl_amd_no(String plan_sl_amd_no) {
		this.plan_sl_amd_no = plan_sl_amd_no;
	}

	public String getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	public String getMovementPurposeFlagDesc() {
		if(this.movement_purpose_flag != null)
		{
			if(this.movement_purpose_flag.equals("A"))
				return "Agent";
			else 
				if(this.movement_purpose_flag.equals("P"))
					return "Port";
				else 
					if(this.movement_purpose_flag.equals("O"))
						return "Ousting";
				else
					return "...";
		}
		return movementPurposeFlagDesc;
	}
	public void setMovementPurposeFlagDesc(String movementPurposeFlagDesc) {
		this.movementPurposeFlagDesc = movementPurposeFlagDesc;
	}	
	
	public String getBerthTypeFlagDesc() {
		if(this.berth_type_flag != null)
		{
			if(this.berth_type_flag.equals("N"))
				return "Normal";
			else 
				if(this.berth_type_flag.equals("P"))
					return "Priority";
				else 
					if(this.berth_type_flag.equals("O"))
						return "Ousting";
					else 
						if(this.berth_type_flag.equals("C"))
							return "Cold Move";
				else
					return "...";
		}
		return berthTypeFlagDesc;
	}
	public void setBerthTypeFlagDesc(String berthTypeFlagDesc) {
		this.berthTypeFlagDesc = berthTypeFlagDesc;
	}
	
	/*Getter Setters End Here*/
	
	//LocationEBean LOV Related Getter Setters Starts
	
	public LocationEBean getLocEBeanForFromLocName() {
		return locEBeanForFromLocName;
	}

	public void setLocEBeanForFromLocName(LocationEBean locEBeanForFromLocName) {
		this.locEBeanForFromLocName = locEBeanForFromLocName;
	}

	public String getFromLocationName() {
		if(this.locEBeanForFromLocName != null)
			return this.locEBeanForFromLocName.getLocation_name();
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
	//LocatonEBean LOV Related Getter Setters Ends
	
	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getCalinvVcn() {
		return calinvVcn;
	}

	public void setCalinvVcn(String calinvVcn) {
		this.calinvVcn = calinvVcn;
	}

	public String getVesselTypeName() {
		return vesselTypeName;
	}

	public void setVesselTypeName(String vesselTypeName) {
		this.vesselTypeName = vesselTypeName;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getGrt() {
		return grt;
	}

	public void setGrt(String grt) {
		this.grt = grt;
	}

	public String getLoaMeter() {
		return loaMeter;
	}

	public void setLoaMeter(String loaMeter) {
		this.loaMeter = loaMeter;
	}

	public String getDwtAft() {
		return dwtAft;
	}

	public void setDwtAft(String dwtAft) {
		this.dwtAft = dwtAft;
	}

	public String getDwtFwd() {
		return dwtFwd;
	}

	public void setDwtFwd(String dwtFwd) {
		this.dwtFwd = dwtFwd;
	}

	public String getDwtAir() {
		return dwtAir;
	}

	public void setDwtAir(String dwtAir) {
		this.dwtAir = dwtAir;
	}

	public String getMtMv() {
		return mtMv;
	}

	public void setMtMv(String mtMv) {
		this.mtMv = mtMv;
	}

	public String getMtMvDesc() {
		if(this.mtMv != null)
		{
			if(this.mtMv.equals("T"))
				return "MT";
			else 
				if(this.mtMv.equals("V"))
					return "MV";
				else
					return "...";
		}
		return mtMvDesc;
	}

	public void setMtMvDesc(String mtMvDesc) {
		this.mtMvDesc = mtMvDesc;
	}

	public String getMovementTypeDesc() {
		if(this.movement_type != null)
		{
			if(this.movement_type.equals("S"))
				return "Shifting";
			else 
				if(this.movement_type.equals("O"))
					return "Outward";
				else
					if(this.movement_type.equals("I"))
						return "Inward";
		}
		else
		{
				return "Inward";
		}
			return movementTypeDesc;
		}

		public void setMovementTypeDesc(String movementTypeDesc) {
			this.movementTypeDesc = movementTypeDesc;
		}

		public VesselInfoViewEBean getVslInfoViewEBean() {
			return vslInfoViewEBean;
		}

		public void setVslInfoViewEBean(VesselInfoViewEBean vslInfoViewEBean) {
			this.vslInfoViewEBean = vslInfoViewEBean;
		}

		public String getVesselNm()
			{
				if (this.vslInfoViewEBean != null)
				{
					return this.vslInfoViewEBean.getVessel_name();
				}
				return vesselNm;
			}

		public void setVesselNm(String vesselNm) {
			this.vesselNm = vesselNm;
		}

		public Date getEta() {
			return eta;
		}

		public void setEta(Date eta) {
			this.eta = eta;
		}

		public String getEta_s() {
			eta_s=ModelUtil.dateTimeYYYYToString(this.eta);
			return eta_s;
		}

		public void setEta_s(String eta_s) {
			this.eta_s = eta_s;
			this.eta=ModelUtil.stringToDateTimeYYYY(eta_s);
		}

		public String getMovement_type_flag() {
			return movement_type_flag;
		}

		public void setMovement_type_flag(String movement_type_flag) {
			this.movement_type_flag = movement_type_flag;
		}

		public String getMovementTypeFlagDesc() {
			if(this.movement_type_flag != null)
			{
				if(this.movement_type_flag.equals("H"))
					return "Hot Move";
				else 
					if(this.movement_type_flag.equals("C"))
						return "Cold Move";
			}	
			return movementTypeFlagDesc;
		}

		public void setMovementTypeFlagDesc(String movementTypeFlagDesc) {
			this.movementTypeFlagDesc = movementTypeFlagDesc;
		}

		public String getRef_vessel_no() {
			return ref_vessel_no;
		}

		public void setRef_vessel_no(String ref_vessel_no) {
			this.ref_vessel_no = ref_vessel_no;
		}

		public String getRemarks() {
			return remarks;
		}

		public void setRemarks(String remarks) {
			this.remarks = remarks;
		}
		
		public Date getPilot_req_time() {
		    return pilot_req_time;
		}

		public void setPilot_req_time(Date pilot_req_time) {
		    this.pilot_req_time = pilot_req_time;
		}

		public String getPilot_req_time_s() {
		    pilot_req_time_s = ModelUtil.dateTimeYYYYToString(this.pilot_req_time);
		    return pilot_req_time_s;
		}

		public void setPilot_req_time_s(String pilot_req_time_s) {
		    this.pilot_req_time_s = pilot_req_time_s;
		    this.pilot_req_time = ModelUtil.stringToDateTimeYYYY(pilot_req_time_s);
		}

		public Date getPilot_allot_time() {
		    return pilot_allot_time;
		}

		public void setPilot_allot_time(Date pilot_allot_time) {
		    this.pilot_allot_time = pilot_allot_time;
		}

		public String getPilot_allot_time_s() {
		    pilot_allot_time_s = ModelUtil.dateTimeYYYYToString(this.pilot_allot_time);
		    return pilot_allot_time_s;
		}

		public void setPilot_allot_time_s(String pilot_allot_time_s) {
		    this.pilot_allot_time_s = pilot_allot_time_s;
		    this.pilot_allot_time = ModelUtil.stringToDateTimeYYYY(pilot_allot_time_s);
		}
		
		public String getStatus() {
		    return status;
		}

		public void setStatus(String status) {
		    this.status = status;
		}
		
		public String getAgentEmail() {
		    return agentEmail;
		}

		public void setAgentEmail(String agentEmail) {
		    this.agentEmail = agentEmail;
		}
		
		public String getStatus_foreign_coastal() {
			return status_foreign_coastal;
		}

		public void setStatus_foreign_coastal(String status_foreign_coastal) {
			this.status_foreign_coastal = status_foreign_coastal;
		}

	
}
