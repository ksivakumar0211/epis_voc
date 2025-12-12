package model.cargoOperation.transaction.rentalOccupancy;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.master.store.StoreDetailEBean;
import model.portOperation.master.store.StoreHdrEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationDtlPK;
import model.util.IAuditEBean;
import model.util.ModelUtil;
@Entity
@Table(name="PO_TD_RENTAL_OCCUPANCY")
@IdClass(RentalOccupancyDetPK.class)
public class RentalOccupancyDetEBean implements Serializable, IAuditEBean{
	
	private static final long serialVersionUID = 1L;
	@Id private String occupancy_id;
	@Id private String srl_no;
	
	private String allotment_no, bay_from, bay_to,
	   side, units, length, breadth, area;
	
	@Transient private String warehouse_location_desc;
	private String warehouse_location;
		
	@Transient private String unit_length;
	@Transient private String unit_breadth;
	
	@Transient private String sideDesc,unitsDesc;
	
	@Temporal(TemporalType.DATE)
	private Date occupancy_date;
	@Transient private String occupancy_date_s;
	
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;	
	
	@ManyToOne
	@JoinColumn(name="occupancy_id" ,referencedColumnName="occupancy_id", insertable=false , updatable=false)
	private RentalOccupancyHdrEBean rentalOccupancyHdrEBean;
	//Getter and Setter Methods (starts)
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "warehouse_location", referencedColumnName="warehouse_id", insertable = false, updatable = false)
	private StoreHdrEBean  store;
	
	public String getOccupancy_id() {
		return occupancy_id;
	}
	public void setOccupancy_id(String occupancy_id) {
		this.occupancy_id = occupancy_id;
	}
	public String getSrl_no() {
		return srl_no;
	}
	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}
	public String getAllotment_no() {
		return allotment_no;
	}
	public void setAllotment_no(String allotment_no) {
		this.allotment_no = allotment_no;
	}
	public String getWarehouse_location() {
		return warehouse_location;
	}
	public void setWarehouse_location(String warehouse_location) {
		this.warehouse_location = warehouse_location;
	}
	public String getBay_from() {
		return bay_from;
	}
	public void setBay_from(String bay_from) {
		this.bay_from = bay_from;
	}
	public String getBay_to() {
		return bay_to;
	}
	public void setBay_to(String bay_to) {
		this.bay_to = bay_to;
	}
	public String getSide() {
		return side;
	}
	public void setSide(String side) {
		this.side = side;
	}
	public String getUnits() {
		return units;
	}
	public void setUnits(String units) {
		this.units = units;
	}
	public String getLength() {
		return length;
	}
	public void setLength(String length) {
		this.length = length;
	}
	public String getBreadth() {
		return breadth;
	}
	public void setBreadth(String breadth) {
		this.breadth = breadth;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public Date getOccupancy_date() {
		return occupancy_date;
	}
	public void setOccupancy_date(Date occupancy_date) {
		this.occupancy_date = occupancy_date;
	}
	public String getOccupancy_date_s() {
		occupancy_date_s=ModelUtil.dateYYYYToString(this.occupancy_date);
		return occupancy_date_s;
	}
	public void setOccupancy_date_s(String occupancy_date_s) {
		this.occupancy_date_s = occupancy_date_s;
		this.occupancy_date=ModelUtil.stringToDateYYYY(occupancy_date_s);
	}

	
	public String getSideDesc() {
		if(this.side != null){
			if(this.side.equals("A")){
				return "Admission"; 
			}else if(this.side.equals("B")){
				return "Both";
			}else if(this.side.equals("D")){
				return "Delivery";
			}
		}
		return sideDesc;
	}
	
	public void setSideDesc(String sideDesc) {
		this.sideDesc = sideDesc;
	}
	
	public String getUnitsDesc() {
		if(this.units != null){
			if(this.units.equals("1")){
				return "One";
			}if(this.units.equals("2")){
				return "Two";
			}
		}
		return unitsDesc;
	}
	
	public void setUnitsDesc(String unitsDesc) {
		this.unitsDesc = unitsDesc;
	}
	public RentalOccupancyHdrEBean getRentalOccupancyHdrEBean() {
		return rentalOccupancyHdrEBean;
	}
	public void setRentalOccupancyHdrEBean(
			RentalOccupancyHdrEBean rentalOccupancyHdrEBean) {
		this.rentalOccupancyHdrEBean = rentalOccupancyHdrEBean;
	}

	public void setUnit_breadth(String unit_breadth) {
		this.unit_breadth = unit_breadth;
	}
	public String getWarehouse_location_desc() {
		if(this.store != null)
			return this.store.getWarehouse_desc();
		return warehouse_location_desc;
	}
	public void setWarehouse_location_desc(String warehouse_location_desc) {
		this.warehouse_location_desc = warehouse_location_desc;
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
	public StoreHdrEBean getStore() {
		return store;
	}
	public void setStore(StoreHdrEBean store) {
		this.store = store;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	
	//Getter and Setter Methods (ends)
}
