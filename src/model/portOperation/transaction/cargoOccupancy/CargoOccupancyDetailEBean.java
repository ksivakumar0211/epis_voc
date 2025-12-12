package model.portOperation.transaction.cargoOccupancy;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.master.store.StoreDetailEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(CargoOccupancyDetailPK.class)
@Table(name="PO_TD_STORE_MOVE_OCCU")
public class CargoOccupancyDetailEBean implements IAuditEBean, Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String occupancy_id; 
	@Id private String occupancy_alloc_id; 
	
	private String curr_pos_id; 
	@Transient private String curr_pos_name;
	@Transient private String currentBay;
	@Transient private String currenRow;
	
	private String prev_pos_id; 
	@Transient private String prev_pos_name; 
	@Transient private String prevBay;
	@Transient private String prevRow;
	
	private String alloc_quantity; 
	
	private String uom; 
	@Transient private String uom_name;
	
	private String operation_type; 
	@Transient private String operation_type_name;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	
	private String modified_by; 
	private String occu_close_flag; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date start_date; 
	@Transient private String start_date_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date end_date;
	@Transient private String end_date_s;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="occupancy_id",referencedColumnName="occupancy_id",insertable=false, updatable=false)
				  }
				)
	private CargoOccupancyHeaderEBean cargoOccupancyHeader;
	
	// Ayan Start 
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "curr_pos_id", insertable = false, updatable = false)
	private StoreDetailEBean  currentPositionBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "prev_pos_id", insertable = false, updatable = false)
	private StoreDetailEBean  previousPositionBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom", insertable = false, updatable = false)
	private UOMEBean uomBean;
	
	// Ayan End
	
	
	public String getOccupancy_id() {
		return occupancy_id;
	}
	public void setOccupancy_id(String occupancy_id) {
		this.occupancy_id = occupancy_id;
	}
	public String getOccupancy_alloc_id() {
		return occupancy_alloc_id;
	}
	public void setOccupancy_alloc_id(String occupancy_alloc_id) {
		this.occupancy_alloc_id = occupancy_alloc_id;
	}
	public String getCurr_pos_id() {
		return curr_pos_id;
	}
	public void setCurr_pos_id(String curr_pos_id) {
		this.curr_pos_id = curr_pos_id;
	}
	public String getCurr_pos_name() {
		if(this.currentPositionBean != null)
			return this.currentPositionBean.getWarehouse_desc();
		return curr_pos_name;
	}
	public void setCurr_pos_name(String curr_pos_name) {
		this.curr_pos_name = curr_pos_name;
	}
	public String getPrev_pos_id() {
		return prev_pos_id;
	}
	public void setPrev_pos_id(String prev_pos_id) {
		this.prev_pos_id = prev_pos_id;
	}
	public String getPrev_pos_name() {
		if(this.previousPositionBean != null)
			return this.previousPositionBean.getWarehouse_desc();
		return prev_pos_name;
	}
	public void setPrev_pos_name(String prev_pos_name) {
		this.prev_pos_name = prev_pos_name;
	}
	public String getAlloc_quantity() {
		return alloc_quantity;
	}
	public void setAlloc_quantity(String alloc_quantity) {
		this.alloc_quantity = alloc_quantity;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getUom_name() {
		if(this.uomBean != null)
			return this.uomBean.getUom_desc();
		return uom_name;
	}
	public void setUom_name(String uom_name) {
		this.uom_name = uom_name;
	}
	public String getOperation_type() {
		return operation_type;
	}
	public void setOperation_type(String operation_type) {
		this.operation_type = operation_type;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public String getOccu_close_flag() {
		return occu_close_flag;
	}
	public void setOccu_close_flag(String occu_close_flag) {
		this.occu_close_flag = occu_close_flag;
	}
	public Date getStart_date() {
		return start_date;
	}
	public void setStart_date(Date start_date) {
		this.start_date = start_date;
	}
	public String getStart_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.start_date);	
	}
	public void setStart_date_s(String start_date_s) {
		this.start_date = ModelUtil.stringToDateTimeYYYY(start_date_s);		
	}
	public Date getEnd_date() {
		return end_date;
	}
	public void setEnd_date(Date end_date) {
		this.end_date = end_date;
	}
	public String getEnd_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.end_date);	
	}
	public void setEnd_date_s(String end_date_s) {
		this.end_date = ModelUtil.stringToDateTimeYYYY(end_date_s);		
	}
	public CargoOccupancyHeaderEBean getCargoOccupancyHeader() {
		return cargoOccupancyHeader;
	}
	public void setCargoOccupancyHeader(
			CargoOccupancyHeaderEBean cargoOccupancyHeader) {
		this.cargoOccupancyHeader = cargoOccupancyHeader;
	}
	public StoreDetailEBean getCurrentPositionBean() {
		return currentPositionBean;
	}
	public void setCurrentPositionBean(
			StoreDetailEBean currentPositionBean) {
		this.currentPositionBean = currentPositionBean;
	}
	public StoreDetailEBean getPreviousPositionBean() {
		return previousPositionBean;
	}
	public void setPreviousPositionBean(
			StoreDetailEBean previousPositionBean) {
		this.previousPositionBean = previousPositionBean;
	}
	public UOMEBean getUomBean() {
		return uomBean;
	}
	public void setUomBean(UOMEBean uomBean) {
		this.uomBean = uomBean;
	}
	public String getOperation_type_name() {
		if(this.operation_type.equals("CO"))
			return "Cargo Occupancy";
		if(this.operation_type.equals("CM"))
			return "Cargo Movement";
		if(this.operation_type.equals("CR"))
			return "Cargo Release";
		return operation_type_name;
	}
	public void setOperation_type_name(String operation_type_name) {
		this.operation_type_name = operation_type_name;
	}
	public String getCurrentBay() {
		if(this.currentPositionBean != null)
			return this.currentPositionBean.getBay_desc();
		return currentBay;
	}
	public void setCurrentBay(String currentBay) {
		this.currentBay = currentBay;
	}
	public String getCurrenRow() {
		if(this.currentPositionBean != null)
			return this.currentPositionBean.getRow_desc();
		return currenRow;
	}
	public void setCurrenRow(String currenRow) {
		this.currenRow = currenRow;
	}
	public String getPrevBay() {
		if(this.previousPositionBean != null)
			return this.previousPositionBean.getBay_desc();
		return prevBay;
	}
	public void setPrevBay(String prevBay) {
		this.prevBay = prevBay;
	}
	public String getPrevRow() {
		if(this.previousPositionBean != null)
			return this.previousPositionBean.getRow_desc();
		return prevRow;
	}
	public void setPrevRow(String prevRow) {
		this.prevRow = prevRow;
	}
}
