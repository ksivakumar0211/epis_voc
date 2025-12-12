/*********************************************************************
*
* File Name:				PortWarehouseViewEBean.java
* Date of Creation:		    30-MAY-2012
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

package model.portOperation.common;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.master.store.StoreDetailEBean;
import model.portOperation.master.store.StoreHdrEBean;


@Entity
@Table(name = "PO_TABDET_WAREHOUSE_VW")
public class PortWarehouseViewEBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String field_code;
	private String descript;
	
	// Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "field_code")
	@Transient private StoreHdrEBean store;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "field_code")
	@Transient private StoreDetailEBean storeDetail;
	
	// Ayan End
	
	public String getField_code() {
		return field_code;
	}
	public void setField_code(String field_code) {
		this.field_code = field_code;
	}
	public String getDescript() {
		return descript;
	}
	public void setDescript(String descript) {
		this.descript = descript;
	}
	public StoreHdrEBean getStore() {
		return store;
	}
	public void setStore(StoreHdrEBean store) {
		this.store = store;
	}
	public StoreDetailEBean getStoreDetail() {
		return storeDetail;
	}
	public void setStoreDetail(StoreDetailEBean storeDetail) {
		this.storeDetail = storeDetail;
	}
}
