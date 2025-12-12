/*********************************************************************
*
* File Name:				EquipmentAllocationXMLToMLOVEBean.java
* Date of Creation:		    24-SEP-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Demi POJO required for Multi-Select Lookup .  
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


package model.equipment.application.equipmentAllocation;

import java.io.Serializable;

import javax.persistence.Transient;

public class EquipmentAllocationXMLToMLOVEBean implements Serializable {
		
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/* Field Value coming from 25092012 - Start */
	@Transient private String equipment_type;
	@Transient private String equi_type_desc;
	@Transient private String equipment_no;
	@Transient private String equi_descritpion;
	/* Field Value coming from 25092012 - End */
	
	@Transient private String startTime_s;
	@Transient private String endTime_s;
	@Transient private String locationdesc;
	@Transient private String locationCd;
	
	
	
	
	public String getLocationCd() {
		return locationCd;
	}
	public void setLocationCd(String locationCd) {
		this.locationCd = locationCd;
	}
	public String getLocationdesc() {
		return locationdesc;
	}
	public void setLocationdesc(String locationdesc) {
		this.locationdesc = locationdesc;
	}
	public String getEquipment_type() {
		return equipment_type;
	}
	public void setEquipment_type(String equipment_type) {
		this.equipment_type = equipment_type;
	}
	public String getEqui_type_desc() {
		return equi_type_desc;
	}
	public void setEqui_type_desc(String equi_type_desc) {
		this.equi_type_desc = equi_type_desc;
	}
	public String getEquipment_no() {
		return equipment_no;
	}
	public void setEquipment_no(String equipment_no) {
		this.equipment_no = equipment_no;
	}
	public String getEqui_descritpion() {
		return equi_descritpion;
	}
	public void setEqui_descritpion(String equi_descritpion) {
		this.equi_descritpion = equi_descritpion;
	}
	public String getStartTime_s() {
		return startTime_s;
	}
	public void setStartTime_s(String startTime_s) {
		this.startTime_s = startTime_s;
	}
	public String getEndTime_s() {
		return endTime_s;
	}
	public void setEndTime_s(String endTime_s) {
		this.endTime_s = endTime_s;
	} 
}
