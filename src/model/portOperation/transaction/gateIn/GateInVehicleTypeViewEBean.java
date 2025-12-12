/*********************************************************************
*
* File Name:				GateInVehicleTypeViewEBean.java
* Date of Creation:		    04-JUL-2012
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



package model.portOperation.transaction.gateIn;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.gateInOut.GateInOutEBean;
import model.portOperation.transaction.shiftWiseGateOperation.ShiftWiseGateOperationEBean;

@Entity
@Table(name="VEHICLE_TYPE_VW")
public class GateInVehicleTypeViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String veh_type_id; // PK.
	
	private String veh_type;
	
	// Prosenjit start on 29.09.2012.
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "veh_type_id")
		@Transient private GateInOutEBean gateInOutEBeanForGateId;
		
		public GateInOutEBean getGateInOutEBeanForGateId() {
			return gateInOutEBeanForGateId;
		}
		public void setGateInOutEBeanForGateId(
				GateInOutEBean gateInOutEBeanForGateId) {
			this.gateInOutEBeanForGateId = gateInOutEBeanForGateId;
		}
		// Prosenjit end on 29.09.2012.
	
	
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
}
