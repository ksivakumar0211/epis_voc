package model.cargoOperation.transaction.rentalOccupancy;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.cargoOperation.transaction.cargoOccupancyRentalArea.CargoOccupancyRentalAreaAllotOrderVwEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
@Entity
@Table(name="PO_TH_RENTAL_OCCUPANCY")
public class RentalOccupancyHdrEBean implements Serializable , IAuditEBean{

	private static final long serialVersionUID = 1L;
	@Id private String occupancy_id;
	
	@Temporal(TemporalType.DATE)
	private Date occupancy_date;
	@Transient private String occupancy_date_s;
	
	private String total_area;
	private String allotment_no;
	@Transient private String wareHouseType;
	@Transient private String warehouse_type_desc,allotment_order_date,cargo_desc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="allotment_no" ,referencedColumnName="allotment_order_no",insertable=false, updatable=false)
	@Transient private CargoOccupancyRentalAreaAllotOrderVwEBean allotView;
	
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;	
	
	@Transient private String warehouse_location_desc;
	@Transient private String warehouse_location;
		
	@Transient private String unit_length;
	@Transient private String unit_breadth;

	
	
	//Header to Detail mapping starts
	@OneToMany(mappedBy="rentalOccupancyHdrEBean" , cascade=CascadeType.ALL)
	@OrderBy("occupancy_date DESC")
	private List<RentalOccupancyDetEBean> detailList;
	//Header to Detail mapping ends
	
	//Getter and Setter Methods (starts)
	public String getOccupancy_id() {
		return occupancy_id;
	}
	public void setOccupancy_id(String occupancy_id) {
		this.occupancy_id = occupancy_id;
	}
	public Date getOccupancy_date() {
		return occupancy_date;
	}
	public void setOccupancy_date(Date occupancy_date) {
		this.occupancy_date = occupancy_date;
	}
	public String getTotal_area() {
		return total_area;
	}
	public void setTotal_area(String total_area) {
		this.total_area = total_area;
	}
	public String getAllotment_no() {
		return allotment_no;
	}
	public void setAllotment_no(String allotment_no) {
		this.allotment_no = allotment_no;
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
	public String getOccupancy_date_s() {
		occupancy_date_s=ModelUtil.dateYYYYToString(this.occupancy_date);
		return occupancy_date_s;
	}
	public void setOccupancy_date_s(String occupancy_date_s) {
		this.occupancy_date_s = occupancy_date_s;
		this.occupancy_date=ModelUtil.stringToDateYYYY(occupancy_date_s);
	}
	public List<RentalOccupancyDetEBean> getDetailList() {
		return detailList;
	}
	public void setDetailList(List<RentalOccupancyDetEBean> detailList) {
		this.detailList = detailList;
	}
	public String getWareHouseType() {
		if(allotView != null){
			return allotView.getWarehouse_type();
		}
		return wareHouseType;
	}
	public void setWareHouseType(String wareHouseType) {
		this.wareHouseType = wareHouseType;
	}
	public String getWarehouse_type_desc() {
		if(allotView != null){
			return allotView.getWarehouse_type_desc();
		}
		return warehouse_type_desc;
	}
	public void setWarehouse_type_desc(String warehouse_type_desc) {
		this.warehouse_type_desc = warehouse_type_desc;
	}
	public String getAllotment_order_date() {
		if(allotView != null){
			return allotView.getAllotment_order_date_s();
		}
		return allotment_order_date;
	}
	public void setAllotment_order_date(String allotment_order_date) {
		this.allotment_order_date = allotment_order_date;
	}
	public String getCargo_desc() {
		if(allotView != null){
			return allotView.getCargo_desc();
		}
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public CargoOccupancyRentalAreaAllotOrderVwEBean getAllotView() {
		return allotView;
	}
	public void setAllotView(CargoOccupancyRentalAreaAllotOrderVwEBean allotView) {
		this.allotView = allotView;
	}
	public String getWarehouse_location_desc() {
		return warehouse_location_desc;
	}
	public void setWarehouse_location_desc(String warehouse_location_desc) {
		this.warehouse_location_desc = warehouse_location_desc;
	}
	public String getWarehouse_location() {
		return warehouse_location;
	}
	public void setWarehouse_location(String warehouse_location) {
		this.warehouse_location = warehouse_location;
	}
	public String getUnit_length() {
		return unit_length;
	}
	public void setUnit_length(String unit_length) {
		this.unit_length = unit_length;
	}
	public String getUnit_breadth() {
		return unit_breadth;
	}
	public void setUnit_breadth(String unit_breadth) {
		this.unit_breadth = unit_breadth;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	
	
	
	//Getter and Setter Methods (ends)
	
}
