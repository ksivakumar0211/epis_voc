package model.vessel.transaction.berthManagement;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;


@Entity
//@IdClass(BerthPlanningDtlPK.class)
@Table(name="VS_TD_BERTH_PLAN")
public class VesselBerthManagementDtlEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	
	@Id private String vessel_no;
	@Id private String plan_sl_no;
	
	private String movement_type;
	private String loc_cd_from;
	private String loc_cd_to;
	
	private Date plan_time_in;
	@Transient private String plan_time_in_s;
	
	private Date plan_time_out;
	@Transient private String plan_time_out_s;

	private String bollard_from;
	private String bollard_to;
	
	private String movement_purpose_flag;
	@Transient private String movementPurposeFlagDesc;
	
	private String berth_type_flag;
	@Transient private String berthTypeFlagDesc;
	
	private String del_flag;
	@Transient private String delFlagDesc;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	// Header Mapping Starts //
	
	@ManyToOne
	@JoinColumns({@JoinColumn(name="vessel_no",referencedColumnName="vessel_no",insertable=false, updatable=false)
		        })
	private VesselBerthManagementHdrEBean berthManagmentHdr;
	
	// Header Mapping Ends //
	
	// Mapping for From Location and To Location Starts //
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "loc_cd_from", insertable = false, updatable = false)
	private LocationEBean locEBean;
	
	@Transient
	private String fromLocationName;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "loc_cd_to", insertable = false, updatable = false)
	private LocationEBean locEBeanForToLocName;
	
	@Transient
	private String toLocationName;
	
	// Mapping for From Location and To Location Ends //
	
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
	public VesselBerthManagementHdrEBean getBerthManagmentHdr() {
		return berthManagmentHdr;
	}
	public void setBerthManagmentHdr(VesselBerthManagementHdrEBean berthManagmentHdr) {
		this.berthManagmentHdr = berthManagmentHdr;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getFromLocationName() {
		if(this.locEBean != null)
			return this.locEBean.getLocation_name();
		return fromLocationName;
	}
	public void setFromLocationName(String fromLocationName) {
		this.fromLocationName = fromLocationName;
	}
	public String getToLocationName() {
		if(this.locEBeanForToLocName != null)
			return this.locEBeanForToLocName.getLocation_name();
		return toLocationName;
	}
	public void setToLocationName(String toLocationName) {
		this.toLocationName = toLocationName;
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
	public LocationEBean getLocEBean() {
		return locEBean;
	}
	public void setLocEBean(LocationEBean locEBean) {
		this.locEBean = locEBean;
	}
	public LocationEBean getLocEBeanForToLocName() {
		return locEBeanForToLocName;
	}
	public void setLocEBeanForToLocName(LocationEBean locEBeanForToLocName) {
		this.locEBeanForToLocName = locEBeanForToLocName;
	}
	
	
}

