package model.portOperation.transaction.cargoMovement;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.ImportExportApplicationViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_T_CARGO_MOVEMENT_CR")

public class CargoMovementEBean implements IAuditEBean, Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id private String cargo_move_id; // PK
	
	private String chit_no;
	private String vessel_no;
	private String ia_ea_no;
	private String item_no;
	private String in_out_flag;
	private String entry_datetime;
	private String gate_id;
	private String vehicle_no;
	private String from_location;
	private String to_location;
	private String cargo;
	private String qty;
	private String uom;
	private String number_of_bags;
	@Temporal(TemporalType.TIMESTAMP)
	private Date movement_date;
	@Transient
	private String movement_date_s;
	private String zone_id;
	private String party_code;
	private String vehicle_status;
	private String no_of_trip;
	@Transient
	private String cargoCdDesc;
	@Transient
	private String locationName;
	@Transient
	private String locCatDesc;
//	@Transient
//	private String uomDesc;
	@Transient
	private String vesselName;
	@Transient
	private String toLocationName;
	@Transient
	private String toLocCatDesc;
	@Transient
	private String inOutFlagDesc;
//	@Transient
//	private String gateName;
	@Transient
	private String agentName;
	@Transient
	private String vehicleStatusDesc;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumns({
		@JoinColumn(name="ia_ea_no", referencedColumnName="ia_ea_no", insertable=false, updatable=false),
		@JoinColumn(name="item_no", referencedColumnName="item_no", insertable=false, updatable=false)
			})
	private ImportExportApplicationViewEBean ia_ea;
	
	@Transient
	private String filedQuantity;
	
	@Transient
	private String shift;
	
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "from_location")
	@Transient private CargoMoveLocVwEBean cargoMoveLocVwEBean;
	
	/*@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "gate_id")
	@Transient private GateIdVWEBean gateIdVWEBean;*/
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "uom")
//	@Transient private UOMEBean UOM;
	
	
	/*@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "vessel_no")
	@Transient private PortInfoViewEBean portInfoViewEBean;*/
	
	public String getCargo_move_id() {
		return cargo_move_id;
	}
	public void setCargo_move_id(String cargo_move_id) {
		this.cargo_move_id = cargo_move_id;
	}
	public String getChit_no() {
		return chit_no;
	}
	public void setChit_no(String chit_no) {
		this.chit_no = chit_no;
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
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getCargoCdDesc() {
		if(this.ia_ea != null)
			return this.ia_ea.getCargo_cd_desc();
		return cargoCdDesc;
	}
	public void setCargoCdDesc(String cargoCdDesc) {
		this.cargoCdDesc = cargoCdDesc;
	}
	public ImportExportApplicationViewEBean getIa_ea() {
		return ia_ea;
	}
	public void setIa_ea(ImportExportApplicationViewEBean ia_ea) {
		this.ia_ea = ia_ea;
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
	/*public UOMEBean getUOM() {
		return UOM;
	}
	public void setUOM(UOMEBean uOM) {
		UOM = uOM;
	}
	public String getUomDesc() {
		if(this.UOM != null)
			return this.UOM.getUom_desc();
		return uomDesc;
	}
	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}*/
	/*public PortInfoViewEBean getPortInfoViewEBean() {
		return portInfoViewEBean;
	}
	public void setPortInfoViewEBean(PortInfoViewEBean portInfoViewEBean) {
		this.portInfoViewEBean = portInfoViewEBean;
	}*/
	public String getVesselName() {
		if(this.ia_ea != null)
			return this.ia_ea.getVessel_name();
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getToLocationName() {
		if(this.cargoMoveLocVwEBean != null)
			return this.cargoMoveLocVwEBean.getLocation_name();
		return toLocationName;
	}
	public void setToLocationName(String toLocationName) {
		this.toLocationName = toLocationName;
	}
	public String getToLocCatDesc() {
		if(this.cargoMoveLocVwEBean != null)
			return this.cargoMoveLocVwEBean.getLoc_cat_desc();
		return toLocCatDesc;
	}
	public void setToLocCatDesc(String toLocCatDesc) {
		this.toLocCatDesc = toLocCatDesc;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	public String getIn_out_flag() {
		return in_out_flag;
	}
	public void setIn_out_flag(String in_out_flag) {
		this.in_out_flag = in_out_flag;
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
	public String getInOutFlagDesc() {
		if(this.in_out_flag != null)
		{
			if(this.in_out_flag.equals("I"))
				return "In";
			else 
				if(this.in_out_flag.equals("O"))
					return "Out";
				else
					return "...";
		}
		return inOutFlagDesc;
	}
	public void setInOutFlagDesc(String inOutFlagDesc) {
		this.inOutFlagDesc = inOutFlagDesc;
	}
	/*public GateIdVWEBean getGateIdVWEBean() {
		return gateIdVWEBean;
	}
	public void setGateIdVWEBean(GateIdVWEBean gateIdVWEBean) {
		this.gateIdVWEBean = gateIdVWEBean;
	}
	public String getGateName() {
		if(this.gateIdVWEBean != null)
			return this.gateIdVWEBean.getGate_name();
		return gateName;
	}
	public void setGateName(String gateName) {
		this.gateName = gateName;
	}*/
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
	public String getAgentName() {
		if(this.ia_ea != null)
			return this.ia_ea.getAgent_name();
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public String getVehicleStatusDesc() {
		if(this.vehicle_status != null)
		{
			if(this.vehicle_status.equals("E"))
				return "Empty";
			else 
				if(this.vehicle_status.equals("L"))
					return "LOaded";
				else
					return "...";
		}
		return vehicleStatusDesc;
	}
	public void setVehicleStatusDesc(String vehicleStatusDesc) {
		this.vehicleStatusDesc = vehicleStatusDesc;
	}
	public String getFiledQuantity() {
		return filedQuantity;
	}
	public void setFiledQuantity(String filedQuantity) {
		this.filedQuantity = filedQuantity;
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
