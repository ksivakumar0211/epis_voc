/*********************************************************************
*
* File Name:				PermitArea1VWEBean.java
* Date of Creation:		    04-July-2012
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

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderDetailEBean;

@Entity
@Table(name = "PO_M_PERMIT_AREA_1VW38")

public class PermitArea1VWEBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String permit_area_id; 
	private String permit_area;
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
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
}
