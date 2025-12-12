/*********************************************************************
*
* File Name:				OwingRailwayEBean.java
* Date of Creation:		    21-JUN-2012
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

package model.railwayOperation.master.owingRailway;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingDetailEBean;
import model.railwayOperation.transaction.placementForUnloading.PlacementForUnloadingDtlEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.util.IAuditEBean;

@Entity
@Table(name = "RO_M_OR_RAIL")
public class OwingRailwayEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String or_cd; // PK
	
	private String man_or_cd;
	private String or_desc;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	// Priyanka Starts:Mapping with Rake Generation For Wagon Type //

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "wagon_type_cd")
	@Transient private WagonDetailEBean wagonDetailEBean;
			
	// Priyanka Ends:Mapping with Rake Generation For Wagon Type //
			
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "or_cd")
	@Transient private PlacementForLoadingDetailEBean placementForLoadingDetailEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "or_cd")
	@Transient private PlacementForUnloadingDtlEBean placementForUnloadingDtlEBean;
	
				
	public String getOr_cd() {
		return or_cd;
	}
	public void setOr_cd(String or_cd) {
		this.or_cd = or_cd;
	}
	public String getMan_or_cd() {
		return man_or_cd;
	}
	public void setMan_or_cd(String man_or_cd) {
		this.man_or_cd = man_or_cd;
	}
	public String getOr_desc() {
		return or_desc;
	}
	public void setOr_desc(String or_desc) {
		this.or_desc = or_desc;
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
	public WagonDetailEBean getWagonDetailEBean() {
		return wagonDetailEBean;
	}
	public void setWagonDetailEBean(WagonDetailEBean wagonDetailEBean) {
		this.wagonDetailEBean = wagonDetailEBean;
	}
	public PlacementForLoadingDetailEBean getPlacementForLoadingDetailEBean() {
		return placementForLoadingDetailEBean;
	}
	public void setPlacementForLoadingDetailEBean(
			PlacementForLoadingDetailEBean placementForLoadingDetailEBean) {
		this.placementForLoadingDetailEBean = placementForLoadingDetailEBean;
	}
	public PlacementForUnloadingDtlEBean getPlacementForUnloadingDtlEBean() {
		return placementForUnloadingDtlEBean;
	}
	public void setPlacementForUnloadingDtlEBean(
			PlacementForUnloadingDtlEBean placementForUnloadingDtlEBean) {
		this.placementForUnloadingDtlEBean = placementForUnloadingDtlEBean;
	}	
	
}
