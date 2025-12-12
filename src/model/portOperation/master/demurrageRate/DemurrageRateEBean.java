package model.portOperation.master.demurrageRate;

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

import model.portOperation.master.configuration.TabDetPCSEBean;
import model.portOperation.transaction.surveyDamage.SurveyDamageViewEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;

@Entity
@Table(name="PO_M_DEMURRAGE_SOR")
public class DemurrageRateEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id	private String sor_slab_id; // PK		 
	
	private String low_limit;
	private String high_limit;
	private String uom_cd;
	@Transient private String uomDesc;		
	
	private String application_type;
	private String zone_id;
	@Transient private String zoneDesc;		
	
	private String location_code;
	@Transient private String locationDesc;		
	
	private String loc_include_exclude_flag;
	private String rate;	
	
	@Temporal(TemporalType.DATE)
	private Date effective_from;
	@Transient String effective_from_s;
	
	@Temporal(TemporalType.DATE)
	private Date effective_to;
	@Transient String effective_to_s;
	
	private String remarks;
	private String active_deactive_flag;
	
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	/************ One-to-One mapping start **************/
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "zone_id", insertable = false, updatable = false)
	private ZoneEBean zoneEBean;
	
	public ZoneEBean getZoneEBean() {
		return zoneEBean;
	}
	public void setZoneBean(ZoneEBean zoneEBean) {
		this.zoneEBean = zoneEBean;
	}
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom_cd", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	
	public UOMEBean getUomEBean() {
		return uomEBean;
	}
	public void setUomBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "location_code", insertable = false, updatable = false)
	private DemurrageRateViewEBean tabdetEBean;
	
	public DemurrageRateViewEBean getTabdetEBean() {
		return tabdetEBean;
	}
	public void setTabdetEBean(DemurrageRateViewEBean tabdetEBean) {
		this.tabdetEBean = tabdetEBean;
	}	
	/************ One-to-One mapping end **************/
	
	//////////////Getter-setter of LOV transient //////////////		
	public String getUomDesc() {
		if (this.uomEBean != null)
		{
			return this.uomEBean.getUom_desc();
		}
		return uomDesc;
	}
	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}
	
	public String getZoneDesc() {
		if (this.zoneEBean != null)
		{
			return this.zoneEBean.getZone();
		}
		return zoneDesc;
	}
	public void setZoneDesc(String zoneDesc) {
		this.zoneDesc = zoneDesc;
	}
	
	public String getLocationDesc() {
		if (this.tabdetEBean != null)
		{
			return this.tabdetEBean.getDescript();
		}
		return locationDesc;
	}
	public void setLocationDesc(String locationDesc) {
		this.locationDesc = locationDesc;
	}
	
	///////////// END //////////////////////
	
	// Drop-down start
	@Transient
	private String applicationTypeDesc;
	public String getApplicationTypeDesc() {
		if(this.application_type != null)
		{
			if(this.application_type.equals("I"))
				return "Import";
			 else 
				 if(this.application_type.equals("E"))
						return "Export";
				else
					if(this.application_type.equals("B"))
						return "Both";
					else
						return "...";
		}
		return applicationTypeDesc;
	}

	public void setApplicationTypeDesc(String applicationTypeDesc) {
		this.applicationTypeDesc = applicationTypeDesc;
	}
	
	@Transient
	private String locInExDesc;
	public String getLocInExDesc() {
		if(this.loc_include_exclude_flag != null)
		{
			if(this.loc_include_exclude_flag.equals("I"))
				return "Inclue";
			 else 
				 if(this.loc_include_exclude_flag.equals("E"))
						return "Exclude";
				else
					return "...";
		}
		return locInExDesc;
	}

	public void setLocInExDesc(String locInExDesc) {
		this.locInExDesc = locInExDesc;
	}
	
	@Transient
	private String actDeactDesc;
	public String getActDeactDesc() {
		if(this.active_deactive_flag != null)
		{
			if(this.active_deactive_flag.equals("Y"))
				return "Yes";
			 else 
				 if(this.active_deactive_flag.equals("N"))
						return "No";
				else
					return "...";
		}
		return actDeactDesc;
	}

	public void setActDeactDesc(String actDeactDesc) {
		this.actDeactDesc = actDeactDesc;
	}
	// Drop-down end
	
	//Date-string type cast start
	
	public String getEffective_from_s() {
		effective_from_s = ModelUtil.dateYYYYToString(this.effective_from);		
		return effective_from_s;
	}

	public void setEffective_from_s(String effective_from_s) {
		this.effective_from_s = effective_from_s;
		this.effective_from = ModelUtil.stringToDateYYYY(effective_from_s);		
	}
	public String getEffective_to_s() {
		effective_to_s = ModelUtil.dateYYYYToString(this.effective_to);		
		return effective_to_s;
	}

	public void setEffective_to_s(String effective_to_s) {
		this.effective_to_s = effective_to_s;
		this.effective_to = ModelUtil.stringToDateYYYY(effective_to_s);		
	}
	
	
	//Date-string type cast start
	
	//////////// Get-set
	public String getSor_slab_id() {
		return sor_slab_id;
	}
	public void setSor_slab_id(String sor_slab_id) {
		this.sor_slab_id = sor_slab_id;
	}
	public String getLow_limit() {
		return low_limit;
	}
	public void setLow_limit(String low_limit) {
		this.low_limit = low_limit;
	}
	public String getHigh_limit() {
		return high_limit;
	}
	public void setHigh_limit(String high_limit) {
		this.high_limit = high_limit;
	}
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}
	public String getApplication_type() {
		return application_type;
	}
	public void setApplication_type(String application_type) {
		this.application_type = application_type;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getLocation_code() {
		return location_code;
	}
	public void setLocation_code(String location_code) {
		this.location_code = location_code;
	}
	public String getLoc_include_exclude_flag() {
		return loc_include_exclude_flag;
	}
	public void setLoc_include_exclude_flag(String loc_include_exclude_flag) {
		this.loc_include_exclude_flag = loc_include_exclude_flag;
	}
	public String getRate() {
		return rate;
	}
	public void setRate(String rate) {
		this.rate = rate;
	}
	public Date getEffective_from() {
		return effective_from;
	}
	public void setEffective_from(Date effective_from) {
		this.effective_from = effective_from;
	}
	public Date getEffective_to() {
		return effective_to;
	}
	public void setEffective_to(Date effective_to) {
		this.effective_to = effective_to;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getActive_deactive_flag() {
		return active_deactive_flag;
	}
	public void setActive_deactive_flag(String active_deactive_flag) {
		this.active_deactive_flag = active_deactive_flag;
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
	
	
	

}
