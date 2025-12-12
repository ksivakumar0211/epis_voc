/*********************************************************************
*
* File Name:				VehicleType1EBean.java
* Date of Creation:		    03-July-2012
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


package model.portOperation.transaction.permitApplication;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "VEHICLE_TYPE_VW40")

public class VehicleType1EBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String veh_type_id; 
	private String veh_type;
	private String active_flag;
	
	public String getVeh_type_id() {
		return veh_type_id;
	}
	public void setVeh_type_id(String veh_type_id) {
		this.veh_type_id = veh_type_id;
	}
	public String getVeh_type() {
		return veh_type;
	}
	public void setVeh_type(String veh_type) {
		this.veh_type = veh_type;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
}
