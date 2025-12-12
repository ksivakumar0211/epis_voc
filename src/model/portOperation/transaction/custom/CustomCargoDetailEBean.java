package model.portOperation.transaction.custom;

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

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.portOperation.transaction.igm.IGMHeaderPK;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(CustomCargoDetailPK.class)
@Table(name="PO_TD_CUSTOM_DOC_CAR")
public class CustomCargoDetailEBean implements IAuditEBean,Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String custom_doc_id;
	@Id private String srl_no;
	
	private String line_no;
	private String sub_line_no;
	private String fob_cif_value;
	
	private String  port_of_loading;
	@Transient private String port_of_loading_desc;
	//For Port Of Loading (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_of_loading", insertable = false, updatable = false)
	private PortEBean portOfLoadingBean;
	//For Port Of Loading (ends)
	
	private String  port_of_destination;
	@Transient private String port_of_destination_desc;
	//For Port Of Loading (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_of_destination", insertable = false, updatable = false)
	private PortEBean portOfDestinationBean;
	//For Port Of Loading (ends)
	
	private String house_bl_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date house_bl_date;
	@Transient private String house_bl_date_s;
	
	private String importer_name;
	private String address;
	private String number_of_packages;
	private String type_of_packages;
	private String gross_weight;
	
	private String unit_of_weight;
	@Transient private String unit_of_weight_desc;
	//For Unit Of Volume Lookup (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "unit_of_weight", insertable = false, updatable = false)
	private UOMEBean uomWtEBean;
	//For Unit Of Volume Lookup (ends)
	
	private String gross_volume;
	
	private String unit_of_volume;
	@Transient private String unit_of_volume_desc;
	//For Unit Of Volume Lookup (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "unit_of_volume", insertable = false, updatable = false)
	private UOMEBean uomVolEBean;
	//For Unit Of Volume Lookup (ends)
	
	private String marks_of_numbers;
	private String goods_description;
	
	private String cargo_cd;
	@Transient private String cargo_desc;
	//For Cargo Lookup (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
	private CargoEBean cargoEBean;
	//For Cargo Lookup (ends)
	
	private String uno_code;
	private String imo_code;
	private String transit_bond_no;
	
	private String carrier_agency_code;
	@Transient private String carrier_agency_desc;
	//For Carrier Agency (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "carrier_agency_code", insertable = false, updatable = false)
	private AgentRegistrationEBean carrierAgencyCdEBean;
	//For Carrier Agency (ends)
	
	private String mode_of_transport;
	@Transient private String modeOfTransportDesc;
	
	
	private String mlo_code;
	@Transient private String mlo_desc;
	//For MLO (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "mlo_code", insertable = false, updatable = false)
	private AgentRegistrationEBean mloEBean;
	//For MLO (ends)
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@ManyToOne
	@JoinColumns(
		{
		 @JoinColumn(name="custom_doc_id",referencedColumnName="custom_doc_id",insertable=false, updatable=false)
		}
	)
	private CustomHeaderEBean customHeader;

	
	//Getter And Setter Methods starts
	
	public String getCustom_doc_id() {
		return custom_doc_id;
	}

	public void setCustom_doc_id(String custom_doc_id) {
		this.custom_doc_id = custom_doc_id;
	}

	public String getSrl_no() {
		return srl_no;
	}

	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}

	public String getLine_no() {
		return line_no;
	}

	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}

	public String getSub_line_no() {
		return sub_line_no;
	}

	public void setSub_line_no(String sub_line_no) {
		this.sub_line_no = sub_line_no;
	}

	public String getFob_cif_value() {
		return fob_cif_value;
	}

	public void setFob_cif_value(String fob_cif_value) {
		this.fob_cif_value = fob_cif_value;
	}

	public String getPort_of_loading() {
		return port_of_loading;
	}

	public void setPort_of_loading(String port_of_loading) {
		this.port_of_loading = port_of_loading;
	}

	public String getPort_of_loading_desc() {
		if (this.portOfLoadingBean != null)
		{
			return this.portOfLoadingBean.getPort_nm();
		}
		return port_of_loading_desc;
	}

	public void setPort_of_loading_desc(String port_of_loading_desc) {
		this.port_of_loading_desc = port_of_loading_desc;
	}

	public PortEBean getPortOfLoadingBean() {
		return portOfLoadingBean;
	}

	public void setPortOfLoadingBean(PortEBean portOfLoadingBean) {
		this.portOfLoadingBean = portOfLoadingBean;
	}

	public String getPort_of_destination() {
		return port_of_destination;
	}

	public void setPort_of_destination(String port_of_destination) {
		this.port_of_destination = port_of_destination;
	}

	public String getPort_of_destination_desc() {
		if (this.portOfDestinationBean != null)
		{
			return this.portOfDestinationBean.getPort_nm();
		}
		return port_of_destination_desc;
	}

	public void setPort_of_destination_desc(String port_of_destination_desc) {
		this.port_of_destination_desc = port_of_destination_desc;
	}

	public PortEBean getPortOfDestinationBean() {
		return portOfDestinationBean;
	}

	public void setPortOfDestinationBean(PortEBean portOfDestinationBean) {
		this.portOfDestinationBean = portOfDestinationBean;
	}

	public String getHouse_bl_no() {
		return house_bl_no;
	}

	public void setHouse_bl_no(String house_bl_no) {
		this.house_bl_no = house_bl_no;
	}

	public Date getHouse_bl_date() {
		return house_bl_date;
	}

	public void setHouse_bl_date(Date house_bl_date) {
		this.house_bl_date = house_bl_date;
	}

	public String getHouse_bl_date_s() {
		house_bl_date_s=ModelUtil.dateToString(this.house_bl_date);
		return house_bl_date_s;
	}

	public void setHouse_bl_date_s(String house_bl_date_s) {
		this.house_bl_date_s = house_bl_date_s;
		this.house_bl_date=ModelUtil.stringToDate(house_bl_date_s);
	}

	public String getImporter_name() {
		return importer_name;
	}

	public void setImporter_name(String importer_name) {
		this.importer_name = importer_name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getNumber_of_packages() {
		return number_of_packages;
	}

	public void setNumber_of_packages(String number_of_packages) {
		this.number_of_packages = number_of_packages;
	}

	public String getType_of_packages() {
		return type_of_packages;
	}

	public void setType_of_packages(String type_of_packages) {
		this.type_of_packages = type_of_packages;
	}

	public String getGross_weight() {
		return gross_weight;
	}

	public void setGross_weight(String gross_weight) {
		this.gross_weight = gross_weight;
	}

	public String getUnit_of_weight() {
		return unit_of_weight;
	}

	public void setUnit_of_weight(String unit_of_weight) {
		this.unit_of_weight = unit_of_weight;
	}

	public String getUnit_of_weight_desc() {
		if (this.uomWtEBean != null)
		{
			return this.uomWtEBean.getUom_desc();
		}
		return unit_of_weight_desc;
	}

	public void setUnit_of_weight_desc(String unit_of_weight_desc) {
		this.unit_of_weight_desc = unit_of_weight_desc;
	}

	public UOMEBean getUomWtEBean() {
		return uomWtEBean;
	}

	public void setUomWtEBean(UOMEBean uomWtEBean) {
		this.uomWtEBean = uomWtEBean;
	}

	public String getGross_volume() {
		return gross_volume;
	}

	public void setGross_volume(String gross_volume) {
		this.gross_volume = gross_volume;
	}

	public String getUnit_of_volume() {
		return unit_of_volume;
	}

	public void setUnit_of_volume(String unit_of_volume) {
		this.unit_of_volume = unit_of_volume;
	}

	public String getUnit_of_volume_desc() {
		if (this.uomVolEBean != null)
		{
			return this.uomVolEBean.getUom_desc();
		}
		return unit_of_volume_desc;
	}

	public void setUnit_of_volume_desc(String unit_of_volume_desc) {
		this.unit_of_volume_desc = unit_of_volume_desc;
	}

	public UOMEBean getUomVolEBean() {
		return uomVolEBean;
	}

	public void setUomVolEBean(UOMEBean uomVolEBean) {
		this.uomVolEBean = uomVolEBean;
	}

	public String getMarks_of_numbers() {
		return marks_of_numbers;
	}

	public void setMarks_of_numbers(String marks_of_numbers) {
		this.marks_of_numbers = marks_of_numbers;
	}

	public String getGoods_description() {
		return goods_description;
	}

	public void setGoods_description(String goods_description) {
		this.goods_description = goods_description;
	}

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getCargo_desc() {
		if (this.cargoEBean != null)
		{
			return this.cargoEBean.getCargo_cd_desc();
		}
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}

	public CargoEBean getCargoEBean() {
		return cargoEBean;
	}

	public void setCargoEBean(CargoEBean cargoEBean) {
		this.cargoEBean = cargoEBean;
	}

	public String getUno_code() {
		return uno_code;
	}

	public void setUno_code(String uno_code) {
		this.uno_code = uno_code;
	}

	public String getImo_code() {
		return imo_code;
	}

	public void setImo_code(String imo_code) {
		this.imo_code = imo_code;
	}

	public String getTransit_bond_no() {
		return transit_bond_no;
	}

	public void setTransit_bond_no(String transit_bond_no) {
		this.transit_bond_no = transit_bond_no;
	}

	public String getCarrier_agency_code() {
		return carrier_agency_code;
	}

	public void setCarrier_agency_code(String carrier_agency_code) {
		this.carrier_agency_code = carrier_agency_code;
	}

	public String getCarrier_agency_desc() {
		if (this.carrierAgencyCdEBean != null)
		{
			return this.carrierAgencyCdEBean.getAgent_nm();
		}
		return carrier_agency_desc;
	}

	public void setCarrier_agency_desc(String carrier_agency_desc) {
		this.carrier_agency_desc = carrier_agency_desc;
	}

	public AgentRegistrationEBean getCarrierAgencyCdEBean() {
		return carrierAgencyCdEBean;
	}

	public void setCarrierAgencyCdEBean(AgentRegistrationEBean carrierAgencyCdEBean) {
		this.carrierAgencyCdEBean = carrierAgencyCdEBean;
	}

	public String getMode_of_transport() {
		return mode_of_transport;
	}

	public void setMode_of_transport(String mode_of_transport) {
		this.mode_of_transport = mode_of_transport;
	}

	
	public String getModeOfTransportDesc() {
		if(this.getMode_of_transport() != null)
		{
			if(this.getMode_of_transport().equals("R"))
				return "Rail";
			else 
				if(this.getMode_of_transport().equals("D"))
					return "Road";
				else
					return "...";
		}
		return modeOfTransportDesc;
	}

	public void setModeOfTransportDesc(String modeOfTransportDesc) {
		this.modeOfTransportDesc = modeOfTransportDesc;
	}

	public String getMlo_code() {
		return mlo_code;
	}

	public void setMlo_code(String mlo_code) {
		this.mlo_code = mlo_code;
	}

	public String getMlo_desc() {
		if (this.mloEBean != null)
		{
			return this.mloEBean.getAgent_nm();
		}
		return mlo_desc;
	}

	public void setMlo_desc(String mlo_desc) {
		this.mlo_desc = mlo_desc;
	}

	public AgentRegistrationEBean getMloEBean() {
		return mloEBean;
	}

	public void setMloEBean(AgentRegistrationEBean mloEBean) {
		this.mloEBean = mloEBean;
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

	public CustomHeaderEBean getCustomHeader() {
		return customHeader;
	}

	public void setCustomHeader(CustomHeaderEBean customHeader) {
		this.customHeader = customHeader;
	}

	
	//Getter And Setter Methods ends
	
}
