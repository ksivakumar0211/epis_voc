package model.containerOperations.transaction.containerMovement;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;


import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="CT_T_CONTAINER_MOVEMENT")
public class ContainerMovementEBean implements IAuditEBean, Serializable{
	private static final long serialVersionUID = 1L;
	@Id private String 	container_move_id;
	private String container_no,container_size,loading_status,vessel_no,ia_ea_no,item_no,cargo_code,bags,quantity,vehicle_no,from_location,
	to_location,from_loc_id,to_loc_id,entry_datetime,chit_no,created_by,modified_by,zone_id,party_cd,sical_line_code,sical_line_name;
	@Temporal(TemporalType.TIMESTAMP)
	private Date movement_date;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public String getContainer_move_id() {
		return container_move_id;
	}
	public void setContainer_move_id(String container_move_id) {
		this.container_move_id = container_move_id;
	}
	public String getContainer_no() {
		return container_no;
	}
	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}
	public String getContainer_size() {
		return container_size;
	}
	public void setContainer_size(String container_size) {
		this.container_size = container_size;
	}
	public String getLoading_status() {
		return loading_status;
	}
	public void setLoading_status(String loading_status) {
		this.loading_status = loading_status;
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
	public String getCargo_code() {
		return cargo_code;
	}
	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}
	public String getBags() {
		return bags;
	}
	public void setBags(String bags) {
		this.bags = bags;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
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
	public String getFrom_loc_id() {
		return from_loc_id;
	}
	public void setFrom_loc_id(String from_loc_id) {
		this.from_loc_id = from_loc_id;
	}
	public String getTo_loc_id() {
		return to_loc_id;
	}
	public void setTo_loc_id(String to_loc_id) {
		this.to_loc_id = to_loc_id;
	}
	public String getEntry_datetime() {
		return entry_datetime;
	}
	public void setEntry_datetime(String entry_datetime) {
		this.entry_datetime = entry_datetime;
	}
	public String getChit_no() {
		return chit_no;
	}
	public void setChit_no(String chit_no) {
		this.chit_no = chit_no;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getSical_line_code() {
		return sical_line_code;
	}
	public void setSical_line_code(String sical_line_code) {
		this.sical_line_code = sical_line_code;
	}
	public String getSical_line_name() {
		return sical_line_name;
	}
	public void setSical_line_name(String sical_line_name) {
		this.sical_line_name = sical_line_name;
	}
	public Date getMovement_date() {
		return movement_date;
	}
	public void setMovement_date(Date movement_date) {
		this.movement_date = movement_date;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	
	@Transient private String toLocationName,toLocCatDesc,locationName,locCatDesc,cargoDesc,vesselName,party_name,containerStatus,shift,movement_date_s;
	public String getMovement_date_s() {
		movement_date_s=ModelUtil.dateTimeYYYYToString(this.movement_date);
		return movement_date_s;
	}
	public void setMovement_date_s(String movement_date_s) {
		this.movement_date_s = movement_date_s;
		this.movement_date=ModelUtil.stringToDateTimeYYYY(movement_date_s);
	}
	public String getToLocationName() {
		return toLocationName;
	}
	public void setToLocationName(String toLocationName) {
		this.toLocationName = toLocationName;
	}
	public String getToLocCatDesc() {
		return toLocCatDesc;
	}
	public void setToLocCatDesc(String toLocCatDesc) {
		this.toLocCatDesc = toLocCatDesc;
	}
	public String getLocationName() {
		return locationName;
	}
	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}
	public String getLocCatDesc() {
		return locCatDesc;
	}
	public void setLocCatDesc(String locCatDesc) {
		this.locCatDesc = locCatDesc;
	}
	public String getCargoDesc() {
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public String getContainerStatus() {
		return containerStatus;
	}
	public void setContainerStatus(String containerStatus) {
		this.containerStatus = containerStatus;
	}
	
	
	
}
