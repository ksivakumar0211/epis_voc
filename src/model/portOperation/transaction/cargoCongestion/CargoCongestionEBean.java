/*********************************************************************
*
* File Name:				CargoCongestionEBean.java
* Date of Creation:		    25-JULY-2012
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

package model.portOperation.transaction.cargoCongestion;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_CARGO_CONGESTION") 


public class CargoCongestionEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String congestion_id; //PK
	private String ia_ea_no; 
	private String item_no; 
	private String store_order_id; 
	private String occupency_id;
	@Temporal(TemporalType.TIMESTAMP)
	private Date congestion_date;
	//	FOR NON - DB Field
	@Transient private String congestion_date_s;
	private String port_equip_used_flg; 
	private String congestion_activity; 
	private String congestion_closure; 
	private String zone_id;
	private String handling_charge;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String equipDesc;

	public String getCongestion_id() {
		return congestion_id;
	}

	public void setCongestion_id(String congestion_id) {
		this.congestion_id = congestion_id;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getItem_no() {
		return item_no;
	}

	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

	public String getStore_order_id() {
		return store_order_id;
	}

	public void setStore_order_id(String store_order_id) {
		this.store_order_id = store_order_id;
	}

	public String getOccupency_id() {
		return occupency_id;
	}

	public void setOccupency_id(String occupency_id) {
		this.occupency_id = occupency_id;
	}

	public Date getCongestion_date() {
		return congestion_date;
	}

	public void setCongestion_date(Date congestion_date) {
		this.congestion_date = congestion_date;
	}

	public String getCongestion_date_s() {
		this.congestion_date_s = ModelUtil.dateYYYYToString(congestion_date);
		return congestion_date_s;
	}

	public void setCongestion_date_s(String congestion_date_s) {
		this.congestion_date_s = congestion_date_s;
		this.congestion_date = ModelUtil.stringToDateYYYY(congestion_date_s);
	}

	public String getPort_equip_used_flg() {
		return port_equip_used_flg;
	}

	public void setPort_equip_used_flg(String port_equip_used_flg) {
		this.port_equip_used_flg = port_equip_used_flg;
	}

	public String getCongestion_activity() {
		return congestion_activity;
	}

	public void setCongestion_activity(String congestion_activity) {
		this.congestion_activity = congestion_activity;
	}

	public String getCongestion_closure() {
		return congestion_closure;
	}

	public void setCongestion_closure(String congestion_closure) {
		this.congestion_closure = congestion_closure;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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

	public String getEquipDesc() {
		if(this.port_equip_used_flg != null)
		{
			if(this.port_equip_used_flg.equalsIgnoreCase("Y"))
				return "Yes";
			else
				if(this.port_equip_used_flg.equalsIgnoreCase("N"))
					return "No";
				else
					return "....";
		}
		return equipDesc;
	}

	public void setEquipDesc(String equipDesc) {
		this.equipDesc = equipDesc;
	}
	public String getHandling_charge() {
		return handling_charge;
	}
	public void setHandling_charge(String handling_charge) {
		this.handling_charge = handling_charge;
	}
}
