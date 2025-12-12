/*********************************************************************
*
* File Name:				IaEaNumberView162EBean.java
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

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PO_T_CARGO_OCCU_162") 

public class IaEaNumberView162EBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String ia_ea_no; //PK
	private String item_no;
	private String store_order_id;
	private String occupancy_id;
	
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
	public String getOccupancy_id() {
		return occupancy_id;
	}
	public void setOccupancy_id(String occupancy_id) {
		this.occupancy_id = occupancy_id;
	}
	
}
