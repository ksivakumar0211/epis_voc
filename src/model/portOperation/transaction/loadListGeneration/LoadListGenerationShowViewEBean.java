/*********************************************************************
*
* File Name:				LoadListGenerationShowViewEBean.java
* Date of Creation:		    20-JUL-2012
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

package model.portOperation.transaction.loadListGeneration;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name="PO_T_LOAD_LIST_VW149")
public class LoadListGenerationShowViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String load_list_id; // PK.
	
	private String vcn;
	private String cargo_source;
	private String ia_ea_no;
	private String item_no;
	private String store_order_id;
	private String loc_name;
	private String sb_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sb_dt;
	// NON - DB Field
	@Transient
	String sb_dt_s;
	
	private String cargo_desc;
	private String qty;
	private String uom;
	private String status;
	
	
	public String getLoad_list_id() {
		return load_list_id;
	}
	public void setLoad_list_id(String load_list_id) {
		this.load_list_id = load_list_id;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getCargo_source() {
		return cargo_source;
	}
	public void setCargo_source(String cargo_source) {
		this.cargo_source = cargo_source;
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
	public String getLoc_name() {
		return loc_name;
	}
	public void setLoc_name(String loc_name) {
		this.loc_name = loc_name;
	}
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public Date getSb_dt() {
		return sb_dt;
	}
	public void setSb_dt(Date sb_dt) {
		this.sb_dt = sb_dt;
	}
	public String getSb_dt_s() {
		return ModelUtil.dateYYYYToString(this.sb_dt);
//		return sb_dt_s;
	}
	public void setSb_dt_s(String sb_dt_s) {
		this.sb_dt = ModelUtil.stringToDateYYYY(sb_dt_s);
		this.sb_dt_s = sb_dt_s;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getQty() {
		return qty;
	}
	public void setQty(String qty) {
		this.qty = qty;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
}
