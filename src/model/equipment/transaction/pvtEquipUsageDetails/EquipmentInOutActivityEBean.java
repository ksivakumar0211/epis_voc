package model.equipment.transaction.pvtEquipUsageDetails;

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

import model.equipment.transaction.pvtEquipmentGateIn.PvtEquipmentInOutEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;

@Entity
@IdClass(EquipmentInOutActivityPK.class)
@Table(name = "EQ_TD_EQUIP_IN_OUT_ACTIVITY")
public class EquipmentInOutActivityEBean implements Serializable, IAuditEBean{	
	
    private static final long serialVersionUID = 1L;
	
	
    @Id private String priv_equip_in_out_id;
    @Id private String usage_srl_no;
    
    private String location_cd,working_flag,zone_id;
    
    
    @Temporal(TemporalType.TIMESTAMP)
	private Date from_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date to_date;
	
	 String created_by;
		
	@Temporal(TemporalType.TIMESTAMP)	
	private Date created_on;
	
	String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@Transient
	String from_date_s;
	
	@Transient
	String to_date_s;
	
	@Transient
	String workingFlagDesc;  
	
	@Transient
	String locationName;
	
	@ManyToOne
	@JoinColumns({@JoinColumn(name="priv_equip_in_out_id",referencedColumnName="priv_equip_in_out_id",insertable=false, updatable=false) })
	private PvtEquipmentInOutEBean pvtEquipmentInOut;
	
	
	//LOV for Location
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "location_cd", referencedColumnName="location_cd", insertable = false, updatable = false)
	private LocationEBean locationEBean;
   
	
	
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

	public String getPriv_equip_in_out_id() {
		return priv_equip_in_out_id;
	}

	public void setPriv_equip_in_out_id(String priv_equip_in_out_id) {
		this.priv_equip_in_out_id = priv_equip_in_out_id;
	}

	public String getUsage_srl_no() {
		return usage_srl_no;
	}

	public void setUsage_srl_no(String usage_srl_no) {
		this.usage_srl_no = usage_srl_no;
	}

	public String getLocation_cd() {
		return location_cd;
	}

	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}

	public String getWorking_flag() {
		return working_flag;
	}

	public void setWorking_flag(String working_flag) {
		this.working_flag = working_flag;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public Date getFrom_date() {
		return from_date;
	}

	public void setFrom_date(Date from_date) {
		this.from_date = from_date;
	}

	public Date getTo_date() {
		return to_date;
	}

	public void setTo_date(Date to_date) {
		this.to_date = to_date;
	}

	public String getFrom_date_s() {
		return ModelUtil.dateTimeToString(this.from_date);		
	}

	public void setFrom_date_s(String from_date_s) {
		this.from_date = ModelUtil.stringToDateTime(from_date_s);	
	}

	public String getTo_date_s() {
		return ModelUtil.dateTimeToString(this.to_date);		
	}

	public void setTo_date_s(String to_date_s) {
		this.to_date = ModelUtil.stringToDateTime(to_date_s);			
	}

	public String getWorkingFlagDesc() {
		if(this.working_flag != null)
		{
			if(this.working_flag.equals("Y"))
				return "Yes";
			else 
				if(this.working_flag.equals("N"))
					return "No";
				else
					return "";
		}		
		return workingFlagDesc;
	}

	public void setWorkingFlagDesc(String workingFlagDesc) {
		this.workingFlagDesc = workingFlagDesc;
	}

	public PvtEquipmentInOutEBean getPvtEquipmentInOut() {
		return pvtEquipmentInOut;
	}

	public void setPvtEquipmentInOut(PvtEquipmentInOutEBean pvtEquipmentInOut) {
		this.pvtEquipmentInOut = pvtEquipmentInOut;
	}

	public String getLocationName() {
		if(this.locationEBean != null)
		{
			return this.locationEBean.getLocation_name();
		}
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public LocationEBean getLocationEBean() {
		return locationEBean;
	}

	public void setLocationEBean(LocationEBean locationEBean) {
		this.locationEBean = locationEBean;
	}
	
	

}
