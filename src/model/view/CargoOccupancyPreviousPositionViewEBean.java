package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyDetailEBean;


@Entity
@Table(name="STORE_POSITION_VW115")
public class CargoOccupancyPreviousPositionViewEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String position_id;
	private String warehouse_type;
	private String warehouse_type_desc;
	private String warehouse_id;
	private String warehouse_desc;
	private String bay_id;
	private String bay_desc;
	private String row_id;
	private String row_desc;
	private String position_length;
	private String position_width;
	private String store_order_id;
	private String operation_type;
	private String quantity;
	private String uom;
	private String occu_from_date;
	private String occu_to_date;
	private String curr_pos_id;
	private String prev_pos_id;
	
	// Ayan Start

//		@OneToOne(cascade = CascadeType.ALL)
//		@JoinColumn(name = "position_id")
//		@Transient private CargoOccupancyDetailEBean occupancyDetail;
			
	// Ayan End
		
	public String getPosition_id() {
		return position_id;
	}
	public void setPosition_id(String position_id) {
		this.position_id = position_id;
	}
	public String getWarehouse_desc() {
		return warehouse_desc;
	}
	public void setWarehouse_desc(String warehouse_desc) {
		this.warehouse_desc = warehouse_desc;
	}
	public String getBay_desc() {
		return bay_desc;
	}
	public void setBay_desc(String bay_desc) {
		this.bay_desc = bay_desc;
	}
//	public CargoOccupancyDetailEBean getOccupancyDetail() {
//		return occupancyDetail;
//	}
//	public void setOccupancyDetail(CargoOccupancyDetailEBean occupancyDetail) {
//		this.occupancyDetail = occupancyDetail;
//	}
	public String getWarehouse_type() {
		return warehouse_type;
	}
	public void setWarehouse_type(String warehouse_type) {
		this.warehouse_type = warehouse_type;
	}
	public String getWarehouse_type_desc() {
		return warehouse_type_desc;
	}
	public void setWarehouse_type_desc(String warehouse_type_desc) {
		this.warehouse_type_desc = warehouse_type_desc;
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
	public String getRow_desc() {
		return row_desc;
	}
	public void setRow_desc(String row_desc) {
		this.row_desc = row_desc;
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
	public String getStore_order_id() {
		return store_order_id;
	}
	public void setStore_order_id(String store_order_id) {
		this.store_order_id = store_order_id;
	}
	public String getOperation_type() {
		return operation_type;
	}
	public void setOperation_type(String operation_type) {
		this.operation_type = operation_type;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getOccu_from_date() {
		return occu_from_date;
	}
	public void setOccu_from_date(String occu_from_date) {
		this.occu_from_date = occu_from_date;
	}
	public String getOccu_to_date() {
		return occu_to_date;
	}
	public void setOccu_to_date(String occu_to_date) {
		this.occu_to_date = occu_to_date;
	}
	public String getCurr_pos_id() {
		return curr_pos_id;
	}
	public void setCurr_pos_id(String curr_pos_id) {
		this.curr_pos_id = curr_pos_id;
	}
	public String getPrev_pos_id() {
		return prev_pos_id;
	}
	public void setPrev_pos_id(String prev_pos_id) {
		this.prev_pos_id = prev_pos_id;
	}
}
