/*********************************************************************
*
* File Name:				LicenseRentRateMasterEBean.java
* Date of Creation:		    01-August-2012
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
package model.portOperation.master.licenseRentRateMaster;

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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.master.generalMaster.GeneralMasterDtlEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;

@Entity
@Table(name="PO_M_RENT_LICENSE_SOR") 

public class LicenseRentRateMasterEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String sor_slab_id;   //PK
	private String low_limit; 
	private String high_limit; 
	private String location_code;
	private String unit_qty; 
	private String unit_qty_uom_cd; 
	private String unit_time; 
	private String unit_time_uom_cd; 
	private String zone_id; 
	private String rate;
	@Temporal(TemporalType.TIMESTAMP)
	private Date effective_from;
	//	FOR NON - DB Field
	@Transient private String effective_from_s;
	@Temporal(TemporalType.TIMESTAMP)
	private Date effective_to;
	//	FOR NON - DB Field
	@Transient private String effective_to_s;
	private String remarks;
	private String active_deactive_flag;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String activeDeactiveDesc;
	@Transient private String zoneDesc;
	@Transient private String locationDesc;
	@Transient private String uomQtyDesc;
	@Transient private String uomTimeDesc;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="unit_qty_uom_cd",insertable=false,updatable=false)
	private UOMEBean uomBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="unit_time_uom_cd",insertable=false,updatable=false)
	private UOMEBean uomTimeBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="zone_id",insertable=false,updatable=false)
	private ZoneEBean zoneBean;
	
	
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

	public String getLocation_code() {
		return location_code;
	}

	public void setLocation_code(String location_code) {
		this.location_code = location_code;
	}

	public String getUnit_qty() {
		return unit_qty;
	}

	public void setUnit_qty(String unit_qty) {
		this.unit_qty = unit_qty;
	}

	public String getUnit_qty_uom_cd() {
		return unit_qty_uom_cd;
	}

	public void setUnit_qty_uom_cd(String unit_qty_uom_cd) {
		this.unit_qty_uom_cd = unit_qty_uom_cd;
	}

	public String getUnit_time() {
		return unit_time;
	}

	public void setUnit_time(String unit_time) {
		this.unit_time = unit_time;
	}

	public String getUnit_time_uom_cd() {
		return unit_time_uom_cd;
	}

	public void setUnit_time_uom_cd(String unit_time_uom_cd) {
		this.unit_time_uom_cd = unit_time_uom_cd;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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

	public String getEffective_from_s() {
		this.effective_from_s = ModelUtil.dateYYYYToString(effective_from);
		return effective_from_s;
	}
	
	public void setEffective_from_s(String effective_from_s) {
		this.effective_from_s = effective_from_s;
		this.effective_from = ModelUtil.stringToDateYYYY(effective_from_s);
	}

	public Date getEffective_to() {
		return effective_to;
	}

	public void setEffective_to(Date effective_to) {
		this.effective_to = effective_to;
	}

	public String getEffective_to_s() {
		this.effective_to_s = ModelUtil.dateYYYYToString(effective_to);
		return effective_to_s;
	}
	
	public void setEffective_to_s(String effective_to_s) {
		this.effective_to_s = effective_to_s;
		this.effective_to = ModelUtil.stringToDateYYYY(effective_to_s);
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

	public String getActiveDeactiveDesc() {
		if(this.active_deactive_flag != null)
		{
			if(this.active_deactive_flag.equalsIgnoreCase("Y"))
				return "Yes";
			else if(this.active_deactive_flag.equalsIgnoreCase("N"))
				return "No";
			else
				return "....";
		}
		return activeDeactiveDesc;
	}

	public void setActiveDeactiveDesc(String activeDeactiveDesc) {
		this.activeDeactiveDesc = activeDeactiveDesc;
	}

	public String getZoneDesc() {
		if(this.zoneBean != null)
		{
			return this.zoneBean.getZone();
		}
		return zoneDesc;
	}

	public void setZoneDesc(String zoneDesc) {
		this.zoneDesc = zoneDesc;
	}

	public String getLocationDesc() {
		return locationDesc;
	}

	public void setLocationDesc(String locationDesc) {
		this.locationDesc = locationDesc;
	}

	public String getUomQtyDesc() {
		if(this.uomBean != null)
		{
			return this.uomBean.getUom_desc();
		}
		return uomQtyDesc;
	}

	public void setUomQtyDesc(String uomQtyDesc) {
		this.uomQtyDesc = uomQtyDesc;
	}

	public String getUomTimeDesc() {
		if(this.uomTimeBean != null)
		{
			return this.uomTimeBean.getUom_desc();
		}
		return uomTimeDesc;
	}

	public void setUomTimeDesc(String uomTimeDesc) {
		this.uomTimeDesc = uomTimeDesc;
	}

	public UOMEBean getUomBean() {
		return uomBean;
	}

	public void setUomBean(UOMEBean uomBean) {
		this.uomBean = uomBean;
	}

	public UOMEBean getUomTimeBean() {
		return uomTimeBean;
	}

	public void setUomTimeBean(UOMEBean uomTimeBean) {
		this.uomTimeBean = uomTimeBean;
	}

	public ZoneEBean getZoneBean() {
		return zoneBean;
	}

	public void setZoneBean(ZoneEBean zoneBean) {
		this.zoneBean = zoneBean;
	}
}
