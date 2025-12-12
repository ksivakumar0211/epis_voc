/*********************************************************************
*
* File Name:				UserDetailZoneEBean.java
* Date of Creation:		    07-MAY-2012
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

package model.systemAdministration.master.user;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.systemAdministration.master.zone.ZoneEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(UserDetailZonePK.class)
@Table(name = "TC_SA_MD_USER_ZONE")
public class UserDetailZoneEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	
	private static final long serialVersionUID = 1L;

	@Id private String user_id, zone_id; /* Composite PK */
	
	private String default_zone;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String zoneDesc;
	
	@ManyToOne
	@JoinColumns(
			{@JoinColumn(name="user_id", insertable=false, updatable=false)}
			)
    private UserEBean userEBean;
	
	
	@Transient
	private String defaultZoneDesc;
	
	@ManyToOne
	@JoinColumns(
			{@JoinColumn(name="zone_id", insertable=false, updatable=false)}
			)
    private ZoneEBean zoneEBean;
	
	public String getUser_id() {
		return user_id;
	}
	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getDefault_zone() {
		return default_zone;
	}
	public void setDefault_zone(String default_zone) {
		this.default_zone = default_zone;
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
	public UserEBean getUserEBean() {
		return userEBean;
	}
	public void setUserEBean(UserEBean userEBean) {
		this.userEBean = userEBean;
	}
	public String getDefaultZoneDesc() {
		if(this.default_zone != null)
		{
			if(this.default_zone.equals("Y"))
				return "Yes";
			else if(this.default_zone.equals("N"))
				return "No";
		}
		return defaultZoneDesc;
	}
	public void setDefaultZoneDesc(String defaultZoneDesc) {
		this.defaultZoneDesc = defaultZoneDesc;
	}
	public ZoneEBean getZoneEBean() {
		return zoneEBean;
	}
	public void setZoneEBean(ZoneEBean zoneEBean) {
		this.zoneEBean = zoneEBean;
	}
	
}
