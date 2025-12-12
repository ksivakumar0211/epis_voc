/*********************************************************************
*
* File Name:				PermitAreaViewEBean.java
* Date of Creation:		    27-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent a view in a database..  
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

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PO_M_PERMIT_AREA_VW") 
public class PermitAreaViewEBean implements Serializable  {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String permit_area_id; // PK.
	
	private String permit_area;
	private String zone;
	private String location;
	private String active_flag;
	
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
	public String getZone() {
		return zone;
	}
	public void setZone(String zone) {
		this.zone = zone;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}	
}
