package model.portOperation.master.scheduleOfFreePeriod;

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

import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.configuration.TabDetPCSEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.IAuditEBean;


@Entity
@Table(name="PO_M_FREE_PERIOD_SOR")
public class ScheduleOfFreePeriodEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String sor_slab_id; 
	
	private String free_period_cargo_cd; 
	private String cargo_cd; 
	private String zone_id; 
	private String free_period_days; 
	private String remarks; 
	
	private String application_type; 
	@Transient private String applicationTypeDesc;
	
	private String active_deactive_flag; 
	@Transient private String activeDeactiveFlagDesc;
	
	private String cargo_include_exclude_flag; 
	@Transient private String cargoIncludeExcludeFlagDesc;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	@Transient private TabDetPCSEBean tabDetPCSEBean;
	@Transient private String freePeriodCargoDesc;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "zone_id", insertable = false, updatable = false)
	private ZoneEBean zoneEBean;
	@Transient private String zoneDesc;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
	private CargoEBean cargoEBean;
	@Transient private String cargoDesc;
	
	public String getSor_slab_id() {
		return sor_slab_id;
	}
	public void setSor_slab_id(String sor_slab_id) {
		this.sor_slab_id = sor_slab_id;
	}
	public String getFree_period_cargo_cd() {
		return free_period_cargo_cd;
	}
	public void setFree_period_cargo_cd(String free_period_cargo_cd) {
		this.free_period_cargo_cd = free_period_cargo_cd;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_include_exclude_flag() {
		return cargo_include_exclude_flag;
	}
	public void setCargo_include_exclude_flag(String cargo_include_exclude_flag) {
		this.cargo_include_exclude_flag = cargo_include_exclude_flag;
	}
	public String getCargoIncludeExcludeFlagDesc() {
		if(this.cargo_include_exclude_flag != null)
		{
		if(this.cargo_include_exclude_flag.equals(""))
			return "Select";
			else 
				if(this.cargo_include_exclude_flag.equals("I"))
						return "Include";
				else 
					if(this.cargo_include_exclude_flag.equals("E"))
						return "Exclude";
					else
						return "...";
		}
		return cargoIncludeExcludeFlagDesc;
	}
	public void setCargoIncludeExcludeFlagDesc(String cargoIncludeExcludeFlagDesc) {
		this.cargoIncludeExcludeFlagDesc = cargoIncludeExcludeFlagDesc;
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
	public String getFree_period_days() {
		return free_period_days;
	}
	public void setFree_period_days(String free_period_days) {
		this.free_period_days = free_period_days;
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
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public String getFreePeriodCargoDesc() {
		if(this.tabDetPCSEBean != null)
		{
			return this.tabDetPCSEBean.getDescript();
		}
		return freePeriodCargoDesc;
	}
	public void setFreePeriodCargoDesc(String freePeriodCargoDesc) {
		this.freePeriodCargoDesc = freePeriodCargoDesc;
	}
	public ZoneEBean getZoneEBean() {
		return zoneEBean;
	}
	public void setZoneEBean(ZoneEBean zoneEBean) {
		this.zoneEBean = zoneEBean;
	}
	public String getZoneDesc() {
		if(this.zoneEBean != null)
		{
			return this.zoneEBean.getZone();
		}
		return zoneDesc;
	}
	public void setZoneDesc(String zoneDesc) {
		this.zoneDesc = zoneDesc;
	}
	public CargoEBean getCargoEBean() {
		return cargoEBean;
	}
	public void setCargoEBean(CargoEBean cargoEBean) {
		this.cargoEBean = cargoEBean;
	}
	public String getCargoDesc() {
		if(this.cargoEBean != null)
		{
			return this.cargoEBean.getCargo_cd_desc();
		}
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	public String getActiveDeactiveFlagDesc() {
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
		return activeDeactiveFlagDesc;
	}
	public void setActiveDeactiveFlagDesc(String activeDeactiveFlagDesc) {
		this.activeDeactiveFlagDesc = activeDeactiveFlagDesc;
	}
	public String getApplicationTypeDesc() {
		if(this.application_type != null)
		{
		if(this.application_type.equals(""))
			return "Both";
			else 
				if(this.application_type.equals("I"))
						return "Import";
				else 
					if(this.application_type.equals("E"))
						return "Export";
					else
						return "...";
		}
		return applicationTypeDesc;
	}
	public void setApplicationTypeDesc(String applicationTypeDesc) {
		this.applicationTypeDesc = applicationTypeDesc;
	}
	public TabDetPCSEBean getTabDetPCSEBean() {
		return tabDetPCSEBean;
	}
	public void setTabDetPCSEBean(TabDetPCSEBean tabDetPCSEBean) {
		this.tabDetPCSEBean = tabDetPCSEBean;
	}

}
