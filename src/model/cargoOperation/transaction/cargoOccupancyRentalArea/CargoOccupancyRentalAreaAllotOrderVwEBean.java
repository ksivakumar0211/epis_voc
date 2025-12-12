package model.cargoOperation.transaction.cargoOccupancyRentalArea;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.cargoOperation.transaction.rentalOccupancy.RentalOccupancyDetEBean;
import model.cargoOperation.transaction.rentalOccupancy.RentalOccupancyHdrEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_ALLOT_ORDER_CO_VW")

public class CargoOccupancyRentalAreaAllotOrderVwEBean implements Serializable{

	private static final long serialVersionUID = 1L;
	@Id private String allotment_order_no;
	
	@Temporal(TemporalType.DATE)
	private Date allotment_order_date;
	@Transient private String allotment_order_date_s;
	
	private String cargo_code;
	private String cargo_desc;	
	private String warehouse_type;
	private String warehouse_type_desc;
	private String warehouse_id;
	private String warehouse_desc;
	private String ground_category;
	private String unit_length;
	private String unit_width;
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "allotment_order_no",referencedColumnName = "allotment_no")
	@Transient private RentalOccupancyHdrEBean rental;
	
	public String getAllotment_order_no() {
		return allotment_order_no;
	}
	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}
	public String getCargo_code() {
		return cargo_code;
	}
	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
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
	public String getWarehouse_desc() {
		return warehouse_desc;
	}
	public void setWarehouse_desc(String warehouse_desc) {
		this.warehouse_desc = warehouse_desc;
	}
	public String getGround_category() {
		return ground_category;
	}
	public void setGround_category(String ground_category) {
		this.ground_category = ground_category;
	}
	public String getUnit_length() {
		return unit_length;
	}
	public void setUnit_length(String unit_length) {
		this.unit_length = unit_length;
	}
	public String getUnit_width() {
		return unit_width;
	}
	public void setUnit_width(String unit_width) {
		this.unit_width = unit_width;
	}
	public Date getAllotment_order_date() {
		return allotment_order_date;
	}
	public void setAllotment_order_date(Date allotment_order_date) {
		this.allotment_order_date = allotment_order_date;
	}
	public String getAllotment_order_date_s() {
		allotment_order_date_s=ModelUtil.dateYYYYToString(this.allotment_order_date);
		return allotment_order_date_s;
	}
	public void setAllotment_order_date_s(String allotment_order_date_s) {
		this.allotment_order_date_s = allotment_order_date_s;
		this.allotment_order_date=ModelUtil.stringToDateYYYY(allotment_order_date_s);
	}
	public RentalOccupancyHdrEBean getRental() {
		return rental;
	}
	public void setRental(RentalOccupancyHdrEBean rental) {
		this.rental = rental;
	}

	
	
}
