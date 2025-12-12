/*********************************************************************
*
* File Name:				StoreDetailEBean.java
* Date of Creation:		    30-APR-2012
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
package model.portOperation.master.store;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.common.PortWarehouseViewEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyDetailEBean;
import model.util.IAuditEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;



@Entity
@Table(name="PO_MD_STORE_POSITION_TR")

public class StoreDetailEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String position_id; // PK
	
	private String position_type;
	@Transient private String position_type_desc;
	
	private String warehouse_id; 
	private String warehouse_desc; 
	private String bay_id; 
	private String bay_desc; 
	private String row_id; 
	private String row_desc; 
	private String percent_occupancy;
	private String actual_qty; 
	private String actual_qty_uom; 
	private String actual_weight; 
	private String actual_wt_uom; 
	private String occupancy_type_flag; 
	private String position_defunct_flag; 
	private String occupancy_remarks;
	

	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String square_area;
	@Transient
	private String positionFlagDesc;
	
	private String position_length;
	private String position_width;
	
	// Ayan Start
	
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "position_type", insertable = false, updatable = false)
		private PortWarehouseViewEBean wareHouseTypeBean;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "uom_cd")
		@Transient private CargoOccupancyDetailEBean occupancyDetail;
		
	// Ayan End
	
	
	public String getPositionFlagDesc() {
		if (this.position_defunct_flag != null) {
			if (this.position_defunct_flag.equals("Y"))
				return "No";
			else if (this.position_defunct_flag.equals("N"))
				return "Yes";
			else
				return "...";
		}
		return positionFlagDesc;
	}
	public void setPositionFlagDesc(String positionFlagDesc) {
		this.positionFlagDesc = positionFlagDesc;
	}
	
	/* ********************************************************************
	 * Mapping For StoreHeader Starts Here
	 * ********************************************************************/
	@ManyToOne
	@JoinColumns({@JoinColumn(name="warehouse_id",referencedColumnName="warehouse_id",insertable=false, updatable=false)
		        })
	private StoreHdrEBean storeHdr;
	
	/* ********************************************************************
	 * Mapping For StoreHeader Ends Here
	 * ********************************************************************/
	
	public StoreHdrEBean getStoreHdr() {
		return storeHdr;
	}
	public void setStoreHdr(StoreHdrEBean storeHdr) {
		this.storeHdr = storeHdr;
	}
	
	public String getPosition_id() {
		return position_id;
	}
	public void setPosition_id(String position_id) {
		this.position_id = position_id;
	}
	public String getPosition_type() {
		return position_type;
	}
	public void setPosition_type(String position_type) {
		this.position_type = position_type;
	}
	public String getWarehouse_id() {
		return warehouse_id;
	}
	public void setWarehouse_id(String warehouse_id) {
		this.warehouse_id = warehouse_id;
	}
	public String getWarehouse_desc() {
		
		return warehouse_desc;
	}
	public void setWarehouse_desc(String warehouse_desc) {
		this.warehouse_desc = warehouse_desc;
	}
	public String getBay_id() {
		return bay_id;
	}
	public void setBay_id(String bay_id) {
		this.bay_id = bay_id;
	}
	public String getBay_desc() {
		return bay_desc;
	}
	public void setBay_desc(String bay_desc) {
		this.bay_desc = bay_desc;
	}
	public String getRow_id() {
		return row_id;
	}
	public void setRow_id(String row_id) {
		this.row_id = row_id;
	}
	public String getRow_desc() {
		return row_desc;
	}
	public void setRow_desc(String row_desc) {
		this.row_desc = row_desc;
	}
	public String getPercent_occupancy() {
		return percent_occupancy;
	}
	public void setPercent_occupancy(String percent_occupancy) {
		this.percent_occupancy = percent_occupancy;
	}
	public String getActual_qty() {
		return actual_qty;
	}
	public void setActual_qty(String actual_qty) {
		this.actual_qty = actual_qty;
	}
	public String getActual_qty_uom() {
		return actual_qty_uom;
	}
	public void setActual_qty_uom(String actual_qty_uom) {
		this.actual_qty_uom = actual_qty_uom;
	}
	public String getActual_weight() {
		return actual_weight;
	}
	public void setActual_weight(String actual_weight) {
		this.actual_weight = actual_weight;
	}
	public String getActual_wt_uom() {
		return actual_wt_uom;
	}
	public void setActual_wt_uom(String actual_wt_uom) {
		this.actual_wt_uom = actual_wt_uom;
	}
	public String getOccupancy_type_flag() {
		return occupancy_type_flag;
	}
	public void setOccupancy_type_flag(String occupancy_type_flag) {
		this.occupancy_type_flag = occupancy_type_flag;
	}
	public String getPosition_defunct_flag() {
		return position_defunct_flag;
	}
	public void setPosition_defunct_flag(String position_defunct_flag) {
		this.position_defunct_flag = position_defunct_flag;
	}
	public String getOccupancy_remarks() {
		return occupancy_remarks;
	}
	public void setOccupancy_remarks(String occupancy_remarks) {
		this.occupancy_remarks = occupancy_remarks;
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
	public String getSquare_area() {
		return square_area;
	}
	public void setSquare_area(String square_area) {
		this.square_area = square_area;
	}
	public String getPosition_length() {
		return position_length;
	}
	public void setPosition_length(String position_length) {
		this.position_length = position_length;
	}
	public String getPosition_width() {
		return position_width;
	}
	public void setPosition_width(String position_width) {
		this.position_width = position_width;
	}
	public String getPosition_type_desc() {
		if(this.wareHouseTypeBean != null)
			return this.wareHouseTypeBean.getDescript();
		return position_type_desc;
	}
	public void setPosition_type_desc(String position_type_desc) {
		this.position_type_desc = position_type_desc;
	}
	public PortWarehouseViewEBean getWareHouseTypeBean() {
		return wareHouseTypeBean;
	}
	public void setWareHouseTypeBean(PortWarehouseViewEBean wareHouseTypeBean) {
		this.wareHouseTypeBean = wareHouseTypeBean;
	}
	public CargoOccupancyDetailEBean getOccupancyDetail() {
		return occupancyDetail;
	}
	public void setOccupancyDetail(CargoOccupancyDetailEBean occupancyDetail) {
		this.occupancyDetail = occupancyDetail;
	}
	
}
