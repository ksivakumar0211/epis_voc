/*********************************************************************
*
* File Name:				LoadListGenerationIAEAViewEBean.java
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

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@IdClass(LoadListGenerationIAEAPK.class)
@Table(name="PO_T_LOAD_LIST_VW147")
public class LoadListGenerationIAEAViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String ia_ea_no, item_no; /* Composite PK. */
	
	private String store_order_id;
	private String loc_id;
	private String warehouse_id;
	private String bay_id;
	private String row_id;
	private String cargo_cd;
	private String cargo_desc;
	private String loc_name;
		
	private String application_type;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumns(
				{
					@JoinColumn(name = "ia_ea_no"),
					@JoinColumn(name = "item_no")
				}
			)	
	@Transient private LoadListGenerationEBean loadListGenerationEBean;
	
	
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
	public String getLoc_id() {
		return loc_id;
	}
	public void setLoc_id(String loc_id) {
		this.loc_id = loc_id;
	}
	public String getWarehouse_id() {
		return warehouse_id;
	}
	public void setWarehouse_id(String warehouse_id) {
		this.warehouse_id = warehouse_id;
	}
	public String getBay_id() {
		return bay_id;
	}
	public void setBay_id(String bay_id) {
		this.bay_id = bay_id;
	}
	public String getRow_id() {
		return row_id;
	}
	public void setRow_id(String row_id) {
		this.row_id = row_id;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getLoc_name() {
		return loc_name;
	}
	public void setLoc_name(String loc_name) {
		this.loc_name = loc_name;
	}
	public LoadListGenerationEBean getLoadListGenerationEBean() {
		return loadListGenerationEBean;
	}
	public void setLoadListGenerationEBean(
			LoadListGenerationEBean loadListGenerationEBean) {
		this.loadListGenerationEBean = loadListGenerationEBean;
	}
	public String getApplication_type() {
		return application_type;
	}
	public void setApplication_type(String application_type) {
		this.application_type = application_type;
	}
}
