package model.cargoOperation.transaction.transitIn;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.transaction.cargoMovement.CargoMoveLocVwEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.TransitInIaEaNoVwEBean;
import model.view.TransitLocationsVwEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_T_TRANSIT_MOVEMENT_CR")
public class TransitMovementEBean implements IAuditEBean, Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id private String transit_move_id; // PK
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date movement_date;
	@Transient
	private String movement_date_s;
	private String vessel_no;
	private String ia_ea_no;
	private String item_no;
	private String cargo;
	private String qty;
	private String uom;
	private String number_of_bags;
	private String in_out_flag;
	private String vehicle_no;
	private String from_location;
	private String to_location;
	private String entry_datetime;
	private String gate_id;
	private String chit_no;
	private String zone_id;
	private String party_code;
	private String vehicle_status;
	private String no_of_trip;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	/* Non-DB fields */
	@Transient
	private String cargoCdDesc;
	@Transient
	private String agentName;
	@Transient
	private String vehicleStatusDesc;
	@Transient
	private String locationName;
	@Transient
	private String locCatDesc;
	@Transient
	private String toLocationName;
	@Transient
	private String toLocCatDesc;
	@Transient
	private String locationName1;
	@Transient
	private String locCatDesc1;
	@Transient
	private String toLocationName1;
	@Transient
	private String toLocCatDesc1;
	@Transient
	private String vesselName;
	@Transient
	private String filed_quantity;
	@Transient
	private String balance_quantity;
	@Transient
	private String entered_quantity;
	@Transient
	private String shift;
	/* End of Non-DB fields */
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="ia_ea_no", insertable=false, updatable=false)
	private TransitInIaEaNoVwEBean transitInIaEaNo;
	
	/*@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumns({
		@JoinColumn(name="ia_ea_no", referencedColumnName="ia_ea_no", insertable=false, updatable=false),
		@JoinColumn(name="item_no", referencedColumnName="item_no", insertable=false, updatable=false)
			})
	private ImportExportApplicationViewEBean ia_ea;*/
		
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "from_location", insertable = false, updatable = false)
	private CargoMoveLocVwEBean cargoMoveLocVwEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "to_location", insertable = false, updatable = false)
	private TransitLocationsVwEBean transitLocationsVwEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "from_location", insertable = false, updatable = false)
	private TransitLocationsVwEBean fromTransitLocations;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "to_location", insertable = false, updatable = false)
	private CargoMoveLocVwEBean fromCargoMoveLoc;
	
	
	public String getTransit_move_id() {
		return transit_move_id;
	}
	public void setTransit_move_id(String transit_move_id) {
		this.transit_move_id = transit_move_id;
	}
	public Date getMovement_date() {
		return movement_date;
	}
	public void setMovement_date(Date movement_date) {
		this.movement_date = movement_date;
	}
	public String getMovement_date_s() {
		movement_date_s=ModelUtil.dateTimeYYYYToString(this.movement_date);
		return movement_date_s;
	}
	public void setMovement_date_s(String movement_date_s) {
		this.movement_date_s = movement_date_s;
		this.movement_date=ModelUtil.stringToDateTimeYYYY(this.movement_date_s);
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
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
	public String getCargo() {
		return cargo;
	}
	public void setCargo(String cargo) {
		this.cargo = cargo;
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
	public String getNumber_of_bags() {
		return number_of_bags;
	}
	public void setNumber_of_bags(String number_of_bags) {
		this.number_of_bags = number_of_bags;
	}
	public String getIn_out_flag() {
		return in_out_flag;
	}
	public void setIn_out_flag(String in_out_flag) {
		this.in_out_flag = in_out_flag;
	}
	public String getVehicle_no() {
		return vehicle_no;
	}
	public void setVehicle_no(String vehicle_no) {
		this.vehicle_no = vehicle_no;
	}
	public String getFrom_location() {
		return from_location;
	}
	public void setFrom_location(String from_location) {
		this.from_location = from_location;
	}
	public String getTo_location() {
		return to_location;
	}
	public void setTo_location(String to_location) {
		this.to_location = to_location;
	}
	public String getEntry_datetime() {
		return entry_datetime;
	}
	public void setEntry_datetime(String entry_datetime) {
		this.entry_datetime = entry_datetime;
	}
	public String getGate_id() {
		return gate_id;
	}
	public void setGate_id(String gate_id) {
		this.gate_id = gate_id;
	}
	public String getChit_no() {
		return chit_no;
	}
	public void setChit_no(String chit_no) {
		this.chit_no = chit_no;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public String getVehicle_status() {
		return vehicle_status;
	}
	public void setVehicle_status(String vehicle_status) {
		this.vehicle_status = vehicle_status;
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
	public String getCargoCdDesc() {
		if(this.transitInIaEaNo != null)
			return this.transitInIaEaNo.getCargo_cd_desc();
		return cargoCdDesc;
	}
	public void setCargoCdDesc(String cargoCdDesc) {
		this.cargoCdDesc = cargoCdDesc;
	}
	public String getAgentName() {
		if(this.transitInIaEaNo != null)
			return this.transitInIaEaNo.getAgent_name();
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	
	public String getVehicleStatusDesc() {
		return vehicleStatusDesc;
	}
	public void setVehicleStatusDesc(String vehicleStatusDesc) {
		this.vehicleStatusDesc = vehicleStatusDesc;
	}
	public CargoMoveLocVwEBean getCargoMoveLocVwEBean() {
		return cargoMoveLocVwEBean;
	}
	public void setCargoMoveLocVwEBean(CargoMoveLocVwEBean cargoMoveLocVwEBean) {
		this.cargoMoveLocVwEBean = cargoMoveLocVwEBean;
	}
	public String getLocationName() {
		if(this.cargoMoveLocVwEBean != null)
			return this.cargoMoveLocVwEBean.getLocation_name();
		return locationName;
	}
	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}
	public String getLocCatDesc() {
		if(this.cargoMoveLocVwEBean != null)
			return this.cargoMoveLocVwEBean.getLoc_cat_desc();
		return locCatDesc;
	}
	public void setLocCatDesc(String locCatDesc) {
		this.locCatDesc = locCatDesc;
	}
	public String getToLocationName() {
		if(this.transitLocationsVwEBean != null)
			return this.transitLocationsVwEBean.getLocation_name();
		return toLocationName;
	}
	public void setToLocationName(String toLocationName) {
		this.toLocationName = toLocationName;
	}
	public String getToLocCatDesc() {
		if(this.transitLocationsVwEBean != null)
			return this.transitLocationsVwEBean.getLoc_cat_desc();
		return toLocCatDesc;
	}
	public void setToLocCatDesc(String toLocCatDesc) {
		this.toLocCatDesc = toLocCatDesc;
	}
	public TransitLocationsVwEBean getTransitLocationsVwEBean() {
		return transitLocationsVwEBean;
	}
	public void setTransitLocationsVwEBean(
			TransitLocationsVwEBean transitLocationsVwEBean) {
		this.transitLocationsVwEBean = transitLocationsVwEBean;
	}
	public TransitInIaEaNoVwEBean getTransitInIaEaNo() {
		return transitInIaEaNo;
	}
	public void setTransitInIaEaNo(
			TransitInIaEaNoVwEBean transitInIaEaNo) {
		this.transitInIaEaNo = transitInIaEaNo;
	}
	/*public ImportExportApplicationViewEBean getIa_ea() {
		return ia_ea;
	}
	public void setIa_ea(ImportExportApplicationViewEBean ia_ea) {
		this.ia_ea = ia_ea;
	}*/
	public TransitLocationsVwEBean getFromTransitLocations() {
		return fromTransitLocations;
	}
	public void setFromTransitLocations(TransitLocationsVwEBean fromTransitLocations) {
		this.fromTransitLocations = fromTransitLocations;
	}
	public CargoMoveLocVwEBean getFromCargoMoveLoc() {
		return fromCargoMoveLoc;
	}
	public void setFromCargoMoveLoc(CargoMoveLocVwEBean fromCargoMoveLoc) {
		this.fromCargoMoveLoc = fromCargoMoveLoc;
	}
	public String getLocationName1() {
		if(this.fromTransitLocations != null)
			return this.fromTransitLocations.getLocation_name();
		return locationName1;
	}
	public void setLocationName1(String locationName1) {
		this.locationName1 = locationName1;
	}
	public String getLocCatDesc1() {
		if(this.fromTransitLocations != null)
			return this.fromTransitLocations.getLoc_cat_desc();
		return locCatDesc1;
	}
	public void setLocCatDesc1(String locCatDesc1) {
		this.locCatDesc1 = locCatDesc1;
	}
	public String getToLocationName1() {
		if(this.fromCargoMoveLoc != null)
			return this.fromCargoMoveLoc.getLocation_name();
		return toLocationName1;
	}
	public void setToLocationName1(String toLocationName1) {
		this.toLocationName1 = toLocationName1;
	}
	public String getToLocCatDesc1() {
		if(this.fromCargoMoveLoc != null)
			return this.fromCargoMoveLoc.getLoc_cat_desc();
		return toLocCatDesc1;
	}
	public void setToLocCatDesc1(String toLocCatDesc1) {
		this.toLocCatDesc1 = toLocCatDesc1;
	}
	public String getVesselName() {
		if(this.transitInIaEaNo != null)
			return this.transitInIaEaNo.getVessel_name();
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getFiled_quantity() {
		return filed_quantity;
	}
	public void setFiled_quantity(String filed_quantity) {
		this.filed_quantity = filed_quantity;
	}
	public String getBalance_quantity() {
		return balance_quantity;
	}
	public void setBalance_quantity(String balance_quantity) {
		this.balance_quantity = balance_quantity;
	}
	public String getEntered_quantity() {
		return entered_quantity;
	}
	public void setEntered_quantity(String entered_quantity) {
		this.entered_quantity = entered_quantity;
	}
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public String getNo_of_trip() {
		return no_of_trip;
	}
	public void setNo_of_trip(String no_of_trip) {
		this.no_of_trip = no_of_trip;
	}

}
