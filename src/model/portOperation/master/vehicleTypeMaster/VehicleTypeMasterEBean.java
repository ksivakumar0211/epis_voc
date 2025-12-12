
/*********************************************************************
*
* File Name:				VehicleTypeMasterEBean.java
* Date of Creation:		    25-Jun-2012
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
package model.portOperation.master.vehicleTypeMaster;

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

import model.portOperation.transaction.gateIn.GateInEBean;
import model.util.IAuditEBean;

@Entity
@Table(name="PO_M_VEHICLE_TYPE")
public class VehicleTypeMasterEBean implements IAuditEBean, Serializable
{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String veh_type_id;//PK
	
	private String veh_type;
	private String carrying_capacity;
	private String uom_cd;
	
	
	/* Achintya Start - Mapped with GateInEBean */
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "veh_type_id")
	@Transient private GateInEBean gateInEBean;
		
	/* Achintya End */
	
	
	//For UOM CD Lookup (starts)
	@Transient private String uom_desc;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom_cd", insertable = false, updatable = false)
	
	private VSMUOMVWEBean vsUomVwEBean; 
	
	//For UOM CD Lookup (ends)
	
	//Getter Setters For Look Up Mapping Of VSMUOMVWEBean Start
	
	public String getUom_desc() {
		if(this.vsUomVwEBean!=null){		
			return this.vsUomVwEBean.getUom_desc();
		}
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	
	public VSMUOMVWEBean getVsUomVwEBean() {
		return vsUomVwEBean;
	}
	public void setVsUomVwEBean(VSMUOMVWEBean vsUomVwEBean) {
		this.vsUomVwEBean = vsUomVwEBean;
	}

	//Getter Setters for Look Up Mapping Of VSMUOMVWEBean End

	private String toll_amt;
	private String currency_cd;
	private String active_flag;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)private Date modified_on;
	
	private String monthly_toll_amt; 
	
	@Transient
	private String currencyCodeDesc;
	@Transient
	private String activeFlagDesc;
	
	//Getter Setters Start Here
	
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
	public String getCarrying_capacity() {
		return carrying_capacity;
	}
	public void setCarrying_capacity(String carrying_capacity) {
		this.carrying_capacity = carrying_capacity;
	}
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}
	public String getToll_amt() {
		return toll_amt;
	}
	public void setToll_amt(String toll_amt) {
		this.toll_amt = toll_amt;
	}
	public String getCurrency_cd() {
		return currency_cd;
	}
	public void setCurrency_cd(String currency_cd) {
		this.currency_cd = currency_cd;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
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
	
	public String getMonthly_toll_amt() {
		return monthly_toll_amt;
	}
	public void setMonthly_toll_amt(String monthly_toll_amt) {
		this.monthly_toll_amt = monthly_toll_amt;
	}
	
	public String getCurrencyCodeDesc() {
		if (this.currency_cd != null) {
			if (this.currency_cd.equals("I"))
				return "INR";
			else if (this.active_flag.equals("D"))
				return "Dollar";
			else
				return "...";
		}
		return currencyCodeDesc;
	}
	public void setCurrencyCodeDesc(String currencyCodeDesc) {
		this.currencyCodeDesc = currencyCodeDesc;
	}
	
	public String getActiveFlagDesc() {
		if (this.active_flag != null) {
			if (this.active_flag.equals("Y"))
				return "Yes";
			else if (this.active_flag.equals("N"))
				return "No";
			else
				return "...";
		}
		return activeFlagDesc;
	}
	public void setActiveFlagDesc(String activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}
	public GateInEBean getGateInEBean() {
		return gateInEBean;
	}
	public void setGateInEBean(GateInEBean gateInEBean) {
		this.gateInEBean = gateInEBean;
	}
	
	//Getter Setters End Here

}
