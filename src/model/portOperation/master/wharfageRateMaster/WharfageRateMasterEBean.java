/*********************************************************************
*
* File Name:				WharfageRateMasterEBean.java
* Date of Creation:		    26-July-2012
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
package model.portOperation.master.wharfageRateMaster;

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
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;

@Entity
@Table(name="PO_M_WHARFAGE_SOR") 

public class WharfageRateMasterEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String sor_slab_id; //PK
	private String cargo_cd;
	private String cargo_desc; 
	@Transient private String actual_cargo_desc; // Populated from CargoEBean
	
	private String advelorum_flag; 
	private String zone_id; 
	@Transient private String zoneDesc;	 // Transient field added on 17.10.2012,as instructed by Subhabrata da.
	
	private String foreign_coastal_flag; 
	private String uom_cd; 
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
	
	
	/***** One-to-One mapping start for Zone, as instructed by Subhabrata da on 17.10.2012. ******/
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
	/***** One-to-One mapping end for Zone, as instructed by Subhabrata da on 17.10.2012. ******/
	///// Get-set for Zone-transient added on 17.10.2012 by Prosenjit.  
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
	///// End of Get-set for Zone-transient addition on 17.10.2012 by Prosenjit.  
	
	@Transient private String advelorumDesc;
	@Transient private String foreignCoastalDesc;
	@Transient private String activeDeactiveDesc;
	@Transient private String uomDesc;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="cargo_cd",insertable=false,updatable=false)
	private CargoEBean cargoBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="uom_cd",insertable=false,updatable=false)
	private UOMEBean uomBean;
	
	public String getSor_slab_id() {
		return sor_slab_id;
	}
	public void setSor_slab_id(String sor_slab_id) {
		this.sor_slab_id = sor_slab_id;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getAdvelorum_flag() {
		return advelorum_flag;
	}
	public void setAdvelorum_flag(String advelorum_flag) {
		this.advelorum_flag = advelorum_flag;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getForeign_coastal_flag() {
		return foreign_coastal_flag;
	}
	public void setForeign_coastal_flag(String foreign_coastal_flag) {
		this.foreign_coastal_flag = foreign_coastal_flag;
	}
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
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
	public String getAdvelorumDesc() {
		if(this.advelorum_flag != null)
		{
			if(this.advelorum_flag.equalsIgnoreCase("Y"))
				return "Yes";
			else if(this.advelorum_flag.equalsIgnoreCase("N"))
					return "No";
			else
				return "....";
		}
		return advelorumDesc;
	}
	public void setAdvelorumDesc(String advelorumDesc) {
		this.advelorumDesc = advelorumDesc;
	}
	public String getForeignCoastalDesc() {
		if(this.foreign_coastal_flag != null)
		{
			if(this.foreign_coastal_flag.equalsIgnoreCase("F"))
				return "Foreign";
			else if(this.foreign_coastal_flag.equalsIgnoreCase("C"))
				return "Coastal";
			else
				return "....";
		}
		return foreignCoastalDesc;
	}
	public void setForeignCoastalDesc(String foreignCoastalDesc) {
		this.foreignCoastalDesc = foreignCoastalDesc;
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
	public CargoEBean getCargoBean() {
		return cargoBean;
	}
	public void setCargoBean(CargoEBean cargoBean) {
		this.cargoBean = cargoBean;
	}
	public String getUomDesc() {
		if(this.uomBean != null)
		{
			return this.uomBean.getUom_desc();
		}
		return uomDesc;
	}
	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}
	public UOMEBean getUomBean() {
		return uomBean;
	}
	public void setUomBean(UOMEBean uomBean) {
		this.uomBean = uomBean;
	}
	public String getActual_cargo_desc() {
		if(this.cargoBean != null)
			return this.cargoBean.getCargo_cd_desc();
		return actual_cargo_desc;
	}
	public void setActual_cargo_desc(String actual_cargo_desc) {
		this.actual_cargo_desc = actual_cargo_desc;
	}
}
