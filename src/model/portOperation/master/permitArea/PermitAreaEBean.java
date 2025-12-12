/*********************************************************************
*
* File Name:				PermitAreaEBean.java
* Date of Creation:		    27-JUN-2012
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

package model.portOperation.master.permitArea;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.master.permitLicenseTollRate.PermitLicenseTollRateEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.IAuditEBean;
import model.vessel.master.location.LocationEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_M_PERMIT_AREA") 
public class PermitAreaEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String permit_area_id; //PK.
	
	private String permit_area;
	private String zone_id;
	private String location_id;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String modified_by;
	
	private String active_flag;

	// NON - DB Field.
	@Transient
	private String zoneDesc,locationDesc;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "zone_id", insertable = false, updatable = false)
	private ZoneEBean zoneEBean;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "location_id", insertable = false, updatable = false)
	private LocationEBean locationEBean;
	
	
	// Prosenjit Start //
			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name = "permit_area_id")
			@Transient private PermitLicenseTollRateEBean permitTollEBean;
			
			@Transient
			private String actDesc;
			
			public String getActDesc() {
				if(this.active_flag != null)
				{
					if(this.active_flag.equals("Y"))
						return "Yes";
					 else 
						 if(this.active_flag.equals("N"))
								return "No";
						else
							return "...";
				}
				return actDesc;
			}

			public void setActDesc(String actDesc) {
				this.actDesc = actDesc;
			}
	// Prosenjit End //
	
	
	
	public String getPermit_area_id() {
		return permit_area_id;
	}

	public void setPermit_area_id(String permit_area_id) {
		this.permit_area_id = permit_area_id;
	}

	public String getPermit_area() {
		return permit_area;
	}

	public void setPermit_area(String permit_area) {
		this.permit_area = permit_area;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getLocation_id() {
		return location_id;
	}

	public void setLocation_id(String location_id) {
		this.location_id = location_id;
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

	public String getActive_flag() {
		return active_flag;
	}

	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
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

	public String getLocationDesc() {
		if(this.locationEBean != null)
		{
			return this.locationEBean.getLocation_name();
		}
		return locationDesc;
	}

	public void setLocationDesc(String locationDesc) {
		this.locationDesc = locationDesc;
	}

	public ZoneEBean getZoneEBean() {
		return zoneEBean;
	}

	public void setZoneEBean(ZoneEBean zoneEBean) {
		this.zoneEBean = zoneEBean;
	}

	public LocationEBean getLocationEBean() {
		return locationEBean;
	}

	public void setLocationEBean(LocationEBean locationEBean) {
		this.locationEBean = locationEBean;
	}

	public PermitLicenseTollRateEBean getPermitTollEBean() {
		return permitTollEBean;
	}

	public void setPermitTollEBean(PermitLicenseTollRateEBean permitTollEBean) {
		this.permitTollEBean = permitTollEBean;
	}
}// End of EBean Class.
