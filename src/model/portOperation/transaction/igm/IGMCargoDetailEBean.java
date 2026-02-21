package model.portOperation.transaction.igm;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;
import model.vessel.master.uom.UOMEBean;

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

@Entity
@IdClass(IGMCargoDetailPK.class)
@Table(name="PO_TD_CHPOI03_IGM_CARGO_PCS")
public class IGMCargoDetailEBean implements IAuditEBean,Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String chpoi03_document_number;
	@Id private String chpoi03_amendment_number;
	@Id private String chpoi03_srl_no;
	
	private String message_type;
	private String custom_house_code;
	private String imo_code_of_vessel;
	private String vessel_code;
	private String voyage_no;
	private String igm_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_date;
	
	private String line_no;
	private String sub_line_no;
	private String bl_no;
	
	/// Date field modified by PROSENJIT on 24.08.2012, as instructed by Subhabrata da.
	@Temporal(TemporalType.DATE)
	private Date bl_date;
	@Transient
	private String bl_date_s;
	/// End of modification.
	
	private String port_of_loading;
	@Transient private String port_of_loading_desc;
	@Transient private String pcs_port_of_loading_desc;
	//For Port Of Loading (starts)
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "port_of_loading", insertable = false, updatable = false)
	private PortEBean loadPortBean;
	//For Port Of Loading (ends)
	
	private String port_of_destination;
	@Transient private String port_of_destination_desc;
	@Transient private String pcs_port_of_destination_desc;
	//For Port Of Destination (starts)
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "port_of_destination", insertable = false, updatable = false)
	private PortEBean destPortBean;
	//For Port Of Destination (ends)
	
	private String house_bl_no;
	
	@Temporal(TemporalType.DATE)
	private Date house_bl_date;
	
	private String importer_name;
	private String address_1;
	private String address_2;
	private String address_3;
	
	private String name_of_any_other_np;
	private String np_address_1;
	private String np_address_2;
	private String np_address_3;
	
	private String nature_of_cargo;
	@Transient private String nature_of_cargo_desc;
	@Transient private String pcs_nature_of_cargo_desc;
	//For Nature Of Cargo (starts)
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "nature_of_cargo", insertable = false, updatable = false)
	private POScargoTypeEBean cargoTypeEBean;
	//For Nature Of Cargo (ends)
	
	private String item_type;
	private String cargo_movement;
	
	private String port_of_discharge;
	@Transient private String port_of_discharge_desc;
	@Transient private String pcs_port_of_discharge_desc;
	//For Port Of Destination (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_of_destination", insertable = false, updatable = false)
	private PortEBean portOfDischargeEBean;
	//For Port Of Destination (ends)
	
	private String number_of_packages;
	
	private String type_of_packages;
	@Transient private String type_of_packages_desc;
	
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
	private String uno_code;
	private String imo_code;
	private String transit_bond_no;
	
	private String carrier_agency_code;
	@Transient private String carrier_agency_desc;
	@Transient private String pcs_carrier_agency_desc;
	//For MLO (starts)
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "carrier_agency_code", insertable = false, updatable = false)
	private AgentRegistrationEBean carrierAgencyCdEBean;
	//For MLO (ends)
	
	private String mode_of_transport;
	
	private String mlo_code;
	@Transient private String mlo_desc;
	@Transient private String pcs_mlo_desc;
	//For MLO (starts)
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.LAZY)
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
		 @JoinColumn(name="chpoi03_document_number",referencedColumnName="chpoi03_document_number",insertable=false, updatable=false),
		 @JoinColumn(name="chpoi03_amendment_number",referencedColumnName="chpoi03_amendment_number",insertable=false, updatable=false)
		}
	)
	private IGMHeaderEBean igmManifestHeader;
	
	public String getChpoi03_srl_no() {
		return chpoi03_srl_no;
	}

	public void setChpoi03_srl_no(String chpoi03_srl_no) {
		this.chpoi03_srl_no = chpoi03_srl_no;
	}

	public String getChpoi03_document_number() {
		return chpoi03_document_number;
	}

	public void setChpoi03_document_number(String chpoi03_document_number) {
		this.chpoi03_document_number = chpoi03_document_number;
	}

	public String getChpoi03_amendment_number() {
		return chpoi03_amendment_number;
	}

	public void setChpoi03_amendment_number(String chpoi03_amendment_number) {
		this.chpoi03_amendment_number = chpoi03_amendment_number;
	}

	public String getMessage_type() {
		return message_type;
	}

	public void setMessage_type(String message_type) {
		this.message_type = message_type;
	}

	public String getCustom_house_code() {
		return custom_house_code;
	}

	public void setCustom_house_code(String custom_house_code) {
		this.custom_house_code = custom_house_code;
	}

	public String getImo_code_of_vessel() {
		return imo_code_of_vessel;
	}

	public void setImo_code_of_vessel(String imo_code_of_vessel) {
		this.imo_code_of_vessel = imo_code_of_vessel;
	}

	public String getVessel_code() {
		return vessel_code;
	}

	public void setVessel_code(String vessel_code) {
		this.vessel_code = vessel_code;
	}

	public String getVoyage_no() {
		return voyage_no;
	}

	public void setVoyage_no(String voyage_no) {
		this.voyage_no = voyage_no;
	}

	public String getIgm_no() {
		return igm_no;
	}

	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}

	public Date getIgm_date() {
		return igm_date;
	}

	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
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

	public String getBl_no() {
		return bl_no;
	}

	public void setBl_no(String bl_no) {
		this.bl_no = bl_no;
	}

	public Date getBl_date() {
		return bl_date;
	}

	public void setBl_date(Date bl_date) {
		this.bl_date = bl_date;
	}

	public String getPort_of_loading() {
		return port_of_loading;
	}

	public void setPort_of_loading(String port_of_loading) {
		this.port_of_loading = port_of_loading;
	}

	public String getPort_of_loading_desc() {
		if (this.loadPortBean != null)
		{
			return this.loadPortBean.getPort_nm();
		}
		return port_of_loading_desc;
	}

	public void setPort_of_loading_desc(String port_of_loading_desc) {
		this.port_of_loading_desc = port_of_loading_desc;
	}

	
	public String getPcs_port_of_loading_desc() {
		if (this.loadPortBean != null)
		{
			return this.loadPortBean.getPcs_port_cd();
		}
		return pcs_port_of_loading_desc;
	}

	public void setPcs_port_of_loading_desc(String pcs_port_of_loading_desc) {
		this.pcs_port_of_loading_desc = pcs_port_of_loading_desc;
	}

	public PortEBean getLoadPortBean() {
		return loadPortBean;
	}

	public void setLoadPortBean(PortEBean loadPortBean) {
		this.loadPortBean = loadPortBean;
	}

	
	public String getPort_of_destination() {
		return port_of_destination;
	}

	public void setPort_of_destination(String port_of_destination) {
		this.port_of_destination = port_of_destination;
	}

	public String getPort_of_destination_desc() {
		if (this.destPortBean != null)
		{
			return this.destPortBean.getPort_nm();
		}
		return port_of_destination_desc;
	}

	public void setPort_of_destination_desc(String port_of_destination_desc) {
		this.port_of_destination_desc = port_of_destination_desc;
	}

	public String getPcs_port_of_destination_desc() {
		if (this.destPortBean != null)
		{
			return this.destPortBean.getPcs_port_cd();
		}
		return pcs_port_of_destination_desc;
	}

	public void setPcs_port_of_destination_desc(String pcs_port_of_destination_desc) {
		this.pcs_port_of_destination_desc = pcs_port_of_destination_desc;
	}

	public PortEBean getDestPortBean() {
		return destPortBean;
	}

	public void setDestPortBean(PortEBean destPortBean) {
		this.destPortBean = destPortBean;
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

	public String getImporter_name() {
		return importer_name;
	}

	public void setImporter_name(String importer_name) {
		this.importer_name = importer_name;
	}

	public String getAddress_1() {
		return address_1;
	}

	public void setAddress_1(String address_1) {
		this.address_1 = address_1;
	}

	public String getAddress_2() {
		return address_2;
	}

	public void setAddress_2(String address_2) {
		this.address_2 = address_2;
	}

	public String getAddress_3() {
		return address_3;
	}

	public void setAddress_3(String address_3) {
		this.address_3 = address_3;
	}

	public String getName_of_any_other_np() {
		return name_of_any_other_np;
	}

	public void setName_of_any_other_np(String name_of_any_other_np) {
		this.name_of_any_other_np = name_of_any_other_np;
	}

	public String getNp_address_1() {
		return np_address_1;
	}

	public void setNp_address_1(String np_address_1) {
		this.np_address_1 = np_address_1;
	}

	public String getNp_address_2() {
		return np_address_2;
	}

	public void setNp_address_2(String np_address_2) {
		this.np_address_2 = np_address_2;
	}

	public String getNp_address_3() {
		return np_address_3;
	}

	public void setNp_address_3(String np_address_3) {
		this.np_address_3 = np_address_3;
	}

	public String getNature_of_cargo() {
		return nature_of_cargo;
	}

	public void setNature_of_cargo(String nature_of_cargo) {
		this.nature_of_cargo = nature_of_cargo;
	}

	public String getNature_of_cargo_desc() {
		if (this.cargoTypeEBean != null)
		{
			return this.cargoTypeEBean.getCargo_type_desc();
		}
		return nature_of_cargo_desc;
	}

	public void setNature_of_cargo_desc(String nature_of_cargo_desc) {
		this.nature_of_cargo_desc = nature_of_cargo_desc;
	}

	
	public String getPcs_nature_of_cargo_desc() {
		if (this.cargoTypeEBean != null)
		{
			return this.cargoTypeEBean.getPcs_cargo_type_cd();
		}
		return pcs_nature_of_cargo_desc;
	}

	public void setPcs_nature_of_cargo_desc(String pcs_nature_of_cargo_desc) {
		this.pcs_nature_of_cargo_desc = pcs_nature_of_cargo_desc;
	}

	public POScargoTypeEBean getCargoTypeEBean() {
		return cargoTypeEBean;
	}

	public void setCargoTypeEBean(POScargoTypeEBean cargoTypeEBean) {
		this.cargoTypeEBean = cargoTypeEBean;
	}

	public String getItem_type() {
		return item_type;
	}

	public void setItem_type(String item_type) {
		this.item_type = item_type;
	}

	public String getCargo_movement() {
		return cargo_movement;
	}

	public void setCargo_movement(String cargo_movement) {
		this.cargo_movement = cargo_movement;
	}

	public String getPort_of_discharge() {
		return port_of_discharge;
	}

	public void setPort_of_discharge(String port_of_discharge) {
		this.port_of_discharge = port_of_discharge;
	}

	public String getPort_of_discharge_desc() {
		if (this.portOfDischargeEBean != null)
		{
			return this.portOfDischargeEBean.getPcs_port_cd();
		}
		return port_of_discharge_desc;
	}

	public void setPort_of_discharge_desc(String port_of_discharge_desc) {
		this.port_of_discharge_desc = port_of_discharge_desc;
	}

	public String getPcs_port_of_discharge_desc() {
		if (this.portOfDischargeEBean != null)
		{
			return this.portOfDischargeEBean.getPcs_port_cd();
		}
		return pcs_port_of_discharge_desc;
	}

	public void setPcs_port_of_discharge_desc(String pcs_port_of_discharge_desc) {
		this.pcs_port_of_discharge_desc = pcs_port_of_discharge_desc;
	}

	

	public PortEBean getPortOfDischargeEBean() {
		return portOfDischargeEBean;
	}

	public void setPortOfDischargeEBean(PortEBean portOfDischargeEBean) {
		this.portOfDischargeEBean = portOfDischargeEBean;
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

	public String getType_of_packages_desc() {
		return type_of_packages_desc;
	}

	public void setType_of_packages_desc(String type_of_packages_desc) {
		this.type_of_packages_desc = type_of_packages_desc;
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

	public String getPcs_carrier_agency_desc() {
		if (this.carrierAgencyCdEBean != null)
		{
			return this.carrierAgencyCdEBean.getPcs_party_cd();
		}
		return pcs_carrier_agency_desc;
	}

	public void setPcs_carrier_agency_desc(String pcs_carrier_agency_desc) {
		this.pcs_carrier_agency_desc = pcs_carrier_agency_desc;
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

	public String getPcs_mlo_desc() {
		if (this.mloEBean != null)
		{
			return this.mloEBean.getPcs_party_cd();
		}
		return pcs_mlo_desc;
	}

	public void setPcs_mlo_desc(String pcs_mlo_desc) {
		this.pcs_mlo_desc = pcs_mlo_desc;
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

	
	
	public IGMHeaderEBean getIgmManifestHeader() {
		return igmManifestHeader;
	}

	public void setIgmManifestHeader(IGMHeaderEBean igmManifestHeader) {
		this.igmManifestHeader = igmManifestHeader;
	}
	
	public String getIgm_date_s() {
		return ModelUtil.dateTimeToString(this.igm_date);
	}

	public void setIgm_date_s(String igm_date_s) {
		this.igm_date=ModelUtil.stringToDateTime(igm_date_s);
	}
	
	
	/// Date field modified by PROSENJIT on 23.08.2012, as instructed by Subhabrata da.	
	
		public String getBl_date_s() {
			bl_date_s=ModelUtil.dateYYYYToString(this.bl_date);
			return bl_date_s;
		}

		public void setBl_date_s(String bl_date_s) {
			this.bl_date_s=bl_date_s;
			this.bl_date=ModelUtil.stringToDateYYYY(bl_date_s);
		}
	/// End of modification.
	
	public String getHouse_bl_date_s() {
		return ModelUtil.dateToString(this.house_bl_date);
	}

	public void setHouse_bl_date_s(String house_bl_date_s) {
		this.house_bl_date=ModelUtil.stringToDate(house_bl_date_s);
	}
	
}
