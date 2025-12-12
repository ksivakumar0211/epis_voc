/*********************************************************************
*
* File Name:				SelectionOfCargoForBillingShowViewEBean.java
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
@Table(name="PO_T_UNCLAIMED_CAR_CHG_TR91")
public class SelectionOfCargoForBillingShowViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String assess_doc_no; // PK.
	
	private String i_e_t_flag;
	private String logsheet_id;
	private String logsheet_srlno;
	private String dock_challanno;
	private String store_order_id;
	private String cargo_code;
	private String foreign_costal;
	private String fob_cif_value;
	private String weight_qty;
	private String uom;
	private String wharfage_demurrage_charge;	
	private String from_date;	
	private String to_date;
	
	
	public String getAssess_doc_no() {
		return assess_doc_no;
	}
	public void setAssess_doc_no(String assess_doc_no) {
		this.assess_doc_no = assess_doc_no;
	}
	public String getI_e_t_flag() {
		return i_e_t_flag;
	}
	public void setI_e_t_flag(String i_e_t_flag) {
		this.i_e_t_flag = i_e_t_flag;
	}
	public String getLogsheet_id() {
		return logsheet_id;
	}
	public void setLogsheet_id(String logsheet_id) {
		this.logsheet_id = logsheet_id;
	}
	public String getLogsheet_srlno() {
		return logsheet_srlno;
	}
	public void setLogsheet_srlno(String logsheet_srlno) {
		this.logsheet_srlno = logsheet_srlno;
	}
	public String getDock_challanno() {
		return dock_challanno;
	}
	public void setDock_challanno(String dock_challanno) {
		this.dock_challanno = dock_challanno;
	}
	public String getStore_order_id() {
		return store_order_id;
	}
	public void setStore_order_id(String store_order_id) {
		this.store_order_id = store_order_id;
	}
	public String getCargo_code() {
		return cargo_code;
	}
	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}
	public String getForeign_costal() {
		return foreign_costal;
	}
	public void setForeign_costal(String foreign_costal) {
		this.foreign_costal = foreign_costal;
	}
	public String getFob_cif_value() {
		return fob_cif_value;
	}
	public void setFob_cif_value(String fob_cif_value) {
		this.fob_cif_value = fob_cif_value;
	}
	public String getWeight_qty() {
		return weight_qty;
	}
	public void setWeight_qty(String weight_qty) {
		this.weight_qty = weight_qty;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getWharfage_demurrage_charge() {
		return wharfage_demurrage_charge;
	}
	public void setWharfage_demurrage_charge(String wharfage_demurrage_charge) {
		this.wharfage_demurrage_charge = wharfage_demurrage_charge;
	}
	public String getFrom_date() {
		return from_date;
	}
	public void setFrom_date(String from_date) {
		this.from_date = from_date;
	}
	public String getTo_date() {
		return to_date;
	}
	public void setTo_date(String to_date) {
		this.to_date = to_date;
	}
}
