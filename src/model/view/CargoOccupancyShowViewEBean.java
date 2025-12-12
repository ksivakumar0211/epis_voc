package model.view;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PO_TH_STORE_MOVE_OCCU_VW109") 
public class CargoOccupancyShowViewEBean implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String occupancy_id;
	private String operation_type; 
	private String occupancy_date; 
	private String occu_from_date; 
	private String occu_to_date; 
	private String store_order_id; 
	private String quantity; 
	private String area;
	private String area_uom; 
	private String occupancy_activity;
	
	public String getOccupancy_id() {
		return occupancy_id;
	}
	public void setOccupancy_id(String occupancy_id) {
		this.occupancy_id = occupancy_id;
	}
	public String getOperation_type() {
		return operation_type;
	}
	public void setOperation_type(String operation_type) {
		this.operation_type = operation_type;
	}
	public String getOccupancy_date() {
		return occupancy_date;
	}
	public void setOccupancy_date(String occupancy_date) {
		this.occupancy_date = occupancy_date;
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
	public String getStore_order_id() {
		return store_order_id;
	}
	public void setStore_order_id(String store_order_id) {
		this.store_order_id = store_order_id;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	
	public String getOccupancy_activity() {
		return occupancy_activity;
	}
	public void setOccupancy_activity(String occupancy_activity) {
		this.occupancy_activity = occupancy_activity;
	}
	/* Added By Soumita on 21.02.2013 */
	
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public String getArea_uom() {
		return area_uom;
	}
	public void setArea_uom(String area_uom) {
		this.area_uom = area_uom;
	}
	/* Soumita : Adding Ends */

}
