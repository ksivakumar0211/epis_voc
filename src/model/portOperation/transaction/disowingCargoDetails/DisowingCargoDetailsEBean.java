package model.portOperation.transaction.disowingCargoDetails;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;

import javax.persistence.Id;

import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.master.consigneeExporterMaster.ConsigneeExporterMasterEBean;
import model.cargoOperation.transaction.rentalOccupancy.GroundMastVwEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoEndorsementViewEBean;
import model.vessel.master.uom.UOMEBean;
import model.view.TransitLocationsVwEBean;

@Entity
@Table(name="PO_TH_DISOWING_CARGO_DETAILS")
public class DisowingCargoDetailsEBean implements Serializable,IAuditEBean{

	private static final long serialVersionUID = 1L;

	@Id private String unclaim_no;
	
	private String allotment_no;
	
	private String agent_cd;
	@Transient private String agent_nm;

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="agent_cd" , referencedColumnName="party_cd",insertable=false , updatable=false)
	private AgentRegistrationEBean agent;
	
	private String vessel_no;
	@Transient private String vessel_name;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="vessel_no" ,insertable=false , updatable=false, referencedColumnName="vessel_no")
	private VesselInfoEndorsementViewEBean vesselInfoEndorsementViewEBean;
		
	private String cargo_cd;
	@Transient private String cargo_desc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="cargo_cd" ,insertable=false , updatable=false)
	private CargoEBean cargo;
	
	private String consignee;
	@Transient private String consignee_desc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "consignee" , insertable = false , updatable = false)
	private ConsigneeExporterMasterEBean consigneeExporterMasterEBean;
	
	private String bags_admitted;
	private String qty_admitted;
	private String bags_delivered; 
	private String qty_delivered;
	private String area;
	private String igm_be_num;
	private String container_no;
	private String remarks;
	private String advance_amt;
	private String landed_val;
	
	private String location_id;
	@Transient private String location_desc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="location_id" , insertable=false , updatable=false)
	private TransitLocationsVwEBean transitLocationsVwEBean;
	
	private String line_cd;
	private String reference;
	private String authorized_by;
	
	@Temporal(TemporalType.DATE)
	private Date unclaim_date;
	@Transient private String unclaim_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date allotment_date;
	@Transient private String allotment_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date last_rent_claimed_dt;
	@Transient private String last_rent_claimed_dt_s;
	
	@Temporal(TemporalType.DATE)
	private Date rent_paid_date_upto;
	@Transient private String rent_paid_date_upto_s;

	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	
	private String uom;
	@Transient private String uom_desc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(insertable=false, updatable=false, name="uom")
	private UOMEBean uomEBean;
	
	private String zone,no_of_packs, no_of_20ft_empty_container;
	private String no_of_40ft_empty_container ;
	
	private String warehouse_type;
	@Transient private String warehouse_type_desc;
	@Transient private GroundMastVwEBean groundMastVwEBean;
	
	private String foreign_coastal;
	@Transient private String foreign_coastal_desc;
	
	private String import_export_flag;
	@Transient private String import_export_flag_desc;
	
	private String fob_cif_value;
	@Transient private String fob_cif_value_desc;
		
	private String rental_transit_flag;
	@Transient private String rental_transit_flag_desc;
	
	private String weekly_monthly;
	@Transient private String weekly_monthly_desc;
	
	@Temporal(TemporalType.DATE)
	private Date from_date; 
	@Transient private String from_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date to_date;
	@Transient private String to_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date lld_gate_in_date;
	@Transient private String lld_gate_in_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date auction_date;
	@Transient private String auction_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date date_of_clearance;
	@Transient private String date_of_clearance_s;
	
	public String getUnclaim_no() {
		return unclaim_no;
	}

	public void setUnclaim_no(String unclaim_no) {
		this.unclaim_no = unclaim_no;
	}

	public String getAllotment_no() {
		return allotment_no;
	}

	public void setAllotment_no(String allotment_no) {
		this.allotment_no = allotment_no;
	}

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getConsignee() {
		return consignee;
	}

	public void setConsignee(String consignee) {
		this.consignee = consignee;
	}

	public String getBags_admitted() {
		return bags_admitted;
	}

	public void setBags_admitted(String bags_admitted) {
		this.bags_admitted = bags_admitted;
	}

	public String getQty_admitted() {
		return qty_admitted;
	}

	public void setQty_admitted(String qty_admitted) {
		this.qty_admitted = qty_admitted;
	}

	public String getBags_delivered() {
		return bags_delivered;
	}

	public void setBags_delivered(String bags_delivered) {
		this.bags_delivered = bags_delivered;
	}

	public String getQty_delivered() {
		return qty_delivered;
	}

	public void setQty_delivered(String qty_delivered) {
		this.qty_delivered = qty_delivered;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getIgm_be_num() {
		return igm_be_num;
	}

	public void setIgm_be_num(String igm_be_num) {
		this.igm_be_num = igm_be_num;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getAdvance_amt() {
		return advance_amt;
	}

	public void setAdvance_amt(String advance_amt) {
		this.advance_amt = advance_amt;
	}

	public String getLanded_val() {
		return landed_val;
	}

	public void setLanded_val(String landed_val) {
		this.landed_val = landed_val;
	}

	public String getLocation_id() {
		return location_id;
	}

	public void setLocation_id(String location_id) {
		this.location_id = location_id;
	}

	public String getLine_cd() {
		return line_cd;
	}

	public void setLine_cd(String line_cd) {
		this.line_cd = line_cd;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getAuthorized_by() {
		return authorized_by;
	}

	public void setAuthorized_by(String authorized_by) {
		this.authorized_by = authorized_by;
	}

	public Date getUnclaim_date() {
		return unclaim_date;
	}

	public void setUnclaim_date(Date unclaim_date) {
		this.unclaim_date = unclaim_date;
	}

	public Date getAllotment_date() {
		return allotment_date;
	}

	public void setAllotment_date(Date allotment_date) {
		this.allotment_date = allotment_date;
	}

	public Date getLast_rent_claimed_dt() {
		return last_rent_claimed_dt;
	}

	public void setLast_rent_claimed_dt(Date last_rent_claimed_dt) {
		this.last_rent_claimed_dt = last_rent_claimed_dt;
	}

	public Date getRent_paid_date_upto() {
		return rent_paid_date_upto;
	}

	public void setRent_paid_date_upto(Date rent_paid_date_upto) {
		this.rent_paid_date_upto = rent_paid_date_upto;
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

	public String getUnclaim_date_s() {
		return ModelUtil.dateYYYYToString(this.unclaim_date);	
	}

	public void setUnclaim_date_s(String unclaim_date_s) {
		this.unclaim_date=ModelUtil.stringToDateYYYY(unclaim_date_s);	
	}

	public String getAllotment_date_s() {
		return ModelUtil.dateYYYYToString(this.allotment_date);	
	}

	public void setAllotment_date_s(String allotment_date_s) {
		this.allotment_date=ModelUtil.stringToDateYYYY(allotment_date_s);	
	}

	public String getLast_rent_claimed_dt_s() {
		return ModelUtil.dateYYYYToString(this.last_rent_claimed_dt);	
	}

	public void setLast_rent_claimed_dt_s(String last_rent_claimed_dt_s) {
		this.last_rent_claimed_dt=ModelUtil.stringToDateYYYY(last_rent_claimed_dt_s);	
	}

	public String getRent_paid_date_upto_s() {
		return ModelUtil.dateYYYYToString(this.rent_paid_date_upto);	
	}

	public void setRent_paid_date_upto_s(String rent_paid_date_upto_s) {
		this.rent_paid_date_upto=ModelUtil.stringToDateYYYY(rent_paid_date_upto_s);
	}

	public String getVessel_name() {
		if(vesselInfoEndorsementViewEBean != null){
			this.setVessel_name(this.vesselInfoEndorsementViewEBean.getVessel_name());
		}
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getAgent_nm() {
		if(this.agent != null){
			return this.agent.getAgent_nm();
		}
		return agent_nm;
	}

	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}

	public String getCargo_desc() {
		if(this.cargo != null){
			return this.cargo.getCargo_cd_desc();
		}
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}



	public VesselInfoEndorsementViewEBean getVesselInfoEndorsementViewEBean() {
		return vesselInfoEndorsementViewEBean;
	}

	public void setVesselInfoEndorsementViewEBean(
			VesselInfoEndorsementViewEBean vesselInfoEndorsementViewEBean) {
		this.vesselInfoEndorsementViewEBean = vesselInfoEndorsementViewEBean;
	}



	public String getConsignee_desc() {
		if(this.consigneeExporterMasterEBean != null){
			return consigneeExporterMasterEBean.getConsign_name();
		}
		return consignee_desc;
	}

	public void setConsignee_desc(String consignee_desc) {
		this.consignee_desc = consignee_desc;
	}

	public ConsigneeExporterMasterEBean getConsigneeExporterMasterEBean() {
		return consigneeExporterMasterEBean;
	}

	public void setConsigneeExporterMasterEBean(
			ConsigneeExporterMasterEBean consigneeExporterMasterEBean) {
		this.consigneeExporterMasterEBean = consigneeExporterMasterEBean;
	}

	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}


	public String getZone() {
		return zone;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}

	public String getFob_cif_value() {
		return fob_cif_value;
	}

	public void setFob_cif_value(String fob_cif_value) {
		this.fob_cif_value = fob_cif_value;
	}

	public String getNo_of_packs() {
		return no_of_packs;
	}

	public void setNo_of_packs(String no_of_packs) {
		this.no_of_packs = no_of_packs;
	}

	public String getImport_export_flag() {
		return import_export_flag;
	}

	public void setImport_export_flag(String import_export_flag) {
		this.import_export_flag = import_export_flag;
	}

	public String getNo_of_20ft_empty_container() {
		return no_of_20ft_empty_container;
	}

	public void setNo_of_20ft_empty_container(String no_of_20ft_empty_container) {
		this.no_of_20ft_empty_container = no_of_20ft_empty_container;
	}

	public String getNo_of_40ft_empty_container() {
		return no_of_40ft_empty_container;
	}

	public void setNo_of_40ft_empty_container(String no_of_40ft_empty_container) {
		this.no_of_40ft_empty_container = no_of_40ft_empty_container;
	}

	public String getRental_transit_flag() {
		return rental_transit_flag;
	}

	public void setRental_transit_flag(String rental_transit_flag) {
		this.rental_transit_flag = rental_transit_flag;
	}

	public String getWarehouse_type() {
		return warehouse_type;
	}

	public void setWarehouse_type(String warehouse_type) {
		this.warehouse_type = warehouse_type;
	}

	public String getWeekly_monthly() {
		return weekly_monthly;
	}

	public void setWeekly_monthly(String weekly_monthly) {
		this.weekly_monthly = weekly_monthly;
	}

	public String getForeign_coastal() {
		return foreign_coastal;
	}

	public void setForeign_coastal(String foreign_coastal) {
		this.foreign_coastal = foreign_coastal;
	}

	public Date getFrom_date() {
		return from_date;
	}

	public void setFrom_date(Date from_date) {
		this.from_date = from_date;
	}

	public Date getTo_date() {
		return to_date;
	}

	public void setTo_date(Date to_date) {
		this.to_date = to_date;
	}

	public Date getLld_gate_in_date() {
		return lld_gate_in_date;
	}

	public void setLld_gate_in_date(Date lld_gate_in_date) {
		this.lld_gate_in_date = lld_gate_in_date;
	}

	public Date getAuction_date() {
		return auction_date;
	}

	public void setAuction_date(Date auction_date) {
		this.auction_date = auction_date;
	}

	public Date getDate_of_clearance() {
		return date_of_clearance;
	}

	public void setDate_of_clearance(Date date_of_clearance) {
		this.date_of_clearance = date_of_clearance;
	}

	public String getFrom_date_s() {
		return ModelUtil.dateYYYYToString(this.from_date);
	}

	public void setFrom_date_s(String from_date_s) {
		this.from_date=ModelUtil.stringToDateYYYY(from_date_s);
	}

	public String getTo_date_s() {
		return ModelUtil.dateYYYYToString(this.to_date);
	}

	public void setTo_date_s(String to_date_s) {
		this.to_date=ModelUtil.stringToDateYYYY(to_date_s);
	}

	public String getLld_gate_in_date_s() {
		return ModelUtil.dateYYYYToString(this.lld_gate_in_date);
	}

	public void setLld_gate_in_date_s(String lld_gate_in_date_s) {
		this.lld_gate_in_date=ModelUtil.stringToDateYYYY(lld_gate_in_date_s);
	}

	public String getAuction_date_s() {
		return ModelUtil.dateYYYYToString(this.auction_date);
	}

	public void setAuction_date_s(String auction_date_s) {
		this.auction_date=ModelUtil.stringToDateYYYY(auction_date_s);
	}

	public String getDate_of_clearance_s() {
		return ModelUtil.dateYYYYToString(this.date_of_clearance);
	}

	public void setDate_of_clearance_s(String date_of_clearance_s) {
		this.date_of_clearance=ModelUtil.stringToDateYYYY(date_of_clearance_s);
	}
	
	public String getUom_desc() {
		if(this.uomEBean != null){
			return uomEBean.getUom_desc();
		}
		return uom_desc;
	}

	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}

	public UOMEBean getUomEBean() {
		return uomEBean;
	}

	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}

	public String getWarehouse_type_desc() {
		if(this.groundMastVwEBean != null){
			return groundMastVwEBean.getWarehouse_type_desc();
		}
		return warehouse_type_desc;
	}

	public void setWarehouse_type_desc(String warehouse_type_desc) {
		this.warehouse_type_desc = warehouse_type_desc;
	}

	public GroundMastVwEBean getGroundMastVwEBean() {
		return groundMastVwEBean;
	}

	public void setGroundMastVwEBean(GroundMastVwEBean groundMastVwEBean) {
		this.groundMastVwEBean = groundMastVwEBean;
	}

	public String getForeign_coastal_desc() {
		return foreign_coastal_desc;
	}

	public void setForeign_coastal_desc(String foreign_coastal_desc) {
		this.foreign_coastal_desc = foreign_coastal_desc;
	}

	public String getImport_export_flag_desc() {
		return import_export_flag_desc;
	}

	public void setImport_export_flag_desc(String import_export_flag_desc) {
		this.import_export_flag_desc = import_export_flag_desc;
	}

	public String getFob_cif_value_desc() {
		return fob_cif_value_desc;
	}

	public void setFob_cif_value_desc(String fob_cif_value_desc) {
		this.fob_cif_value_desc = fob_cif_value_desc;
	}

	public String getRental_transit_flag_desc() {
		return rental_transit_flag_desc;
	}

	public void setRental_transit_flag_desc(String rental_transit_flag_desc) {
		this.rental_transit_flag_desc = rental_transit_flag_desc;
	}

	public String getWeekly_monthly_desc() {
		return weekly_monthly_desc;
	}

	public void setWeekly_monthly_desc(String weekly_monthly_desc) {
		this.weekly_monthly_desc = weekly_monthly_desc;
	}

	public String getLocation_desc() {
		if(transitLocationsVwEBean != null){
			return transitLocationsVwEBean.getLocation_name();
		}
		return location_desc;
	}

	public void setLocation_desc(String location_desc) {
		this.location_desc = location_desc;
	}

	public TransitLocationsVwEBean getTransitLocationsVwEBean() {
		return transitLocationsVwEBean;
	}

	public void setTransitLocationsVwEBean(
			TransitLocationsVwEBean transitLocationsVwEBean) {
		this.transitLocationsVwEBean = transitLocationsVwEBean;
	}

	public AgentRegistrationEBean getAgent() {
		return agent;
	}

	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}

	public CargoEBean getCargo() {
		return cargo;
	}

	public void setCargo(CargoEBean cargo) {
		this.cargo = cargo;
	}
	
	
	
}
