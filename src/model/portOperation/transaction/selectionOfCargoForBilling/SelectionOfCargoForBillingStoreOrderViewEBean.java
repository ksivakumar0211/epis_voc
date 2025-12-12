/*********************************************************************
*
* File Name:				SelectionOfCargoForBillingStoreOrderViewEBean.java
* Date of Creation:		    10-JUL-2012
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

package model.portOperation.transaction.selectionOfCargoForBilling;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="STORE_ORDER_VW_87")
public class SelectionOfCargoForBillingStoreOrderViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String store_order_id; // PK
	
	private String store_order_date;
	private String cargo_desc;
	private String calinv_vcn;
	
	public String getStore_order_id() {
		return store_order_id;
	}
	public void setStore_order_id(String store_order_id) {
		this.store_order_id = store_order_id;
	}
	public String getStore_order_date() {
		return store_order_date;
	}
	public void setStore_order_date(String store_order_date) {
		this.store_order_date = store_order_date;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
}
