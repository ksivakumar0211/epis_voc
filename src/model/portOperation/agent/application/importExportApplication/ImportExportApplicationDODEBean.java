package model.portOperation.agent.application.importExportApplication;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumns;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(ImportExportApplicationDODPK.class)
@Table(name="PO_TDFD_IA_EA_CONT_CARGO")
public class ImportExportApplicationDODEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;

	@Id private String ia_ea_no; 
	@Id private String ia_ea_amend_srl_no; 
	@Id private String container_srl_no; 
	@Id private String item_no; 
	private String bill_lading_no; 
	private String forwarding_agent_cd; 
	private String consignee_name; 
	private String consignor_name; 
	private String notifying_party; 
	private String line_no; 
	private String sub_line_no; 
	
	private String cargo_cd; 
	@Transient private String cargo_name; 
	@Transient private String pcs_cargo_cd;
	
	private String description_of_goods; 
	private String no_of_packages; 
	private String packing_uom; 
	private String marks_on_packages; 
	private String quantity_weight; 
	
	private String quantity_uom; 
	@Transient private String quantity_uom_name; 
	@Transient private String pcs_uom_code;
	
	private String imo_class; 
	private String un_no; 
	private String measurement_in_volume; 
	private String measurement_uom; 
	private String approved_reject_flag; 
	private String approved_reject_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date approved_reject_on;
	@Transient private String approved_reject_on_s;
	
	private String approved_reject_remarks; 
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private String hazardious_cargo; 
	@Transient private String hazardious_cargo_desc; 
	private String fob_cif; 
	
	private String port_of_loading; 
	@Transient private String port_of_loading_name; 
	@Transient private String pcs_loading_port_cd;
	
	private String port_of_discharge; 
	@Transient private String port_of_discharge_name; 
	@Transient private String pcs_discharge_port_cd;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="ia_ea_no",referencedColumnName="ia_ea_no",insertable=false, updatable=false),
				 	@JoinColumn(name="ia_ea_amend_srl_no",referencedColumnName="ia_ea_amend_srl_no",insertable=false, updatable=false),
				 	@JoinColumn(name="container_srl_no",referencedColumnName="container_srl_no",insertable=false, updatable=false)
				  }
				)
	private ImportExportApplicationContainerDetailEBean containerDODDtl;

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_of_loading", insertable = false, updatable = false)
	private PortEBean loadingPortContainer;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_of_discharge", insertable = false, updatable = false)
	private PortEBean dischargePortContainer;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "quantity_uom", insertable = false, updatable = false)
	private UOMEBean quantity;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
	private CargoEBean cargo;
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getIa_ea_amend_srl_no() {
		return ia_ea_amend_srl_no;
	}

	public void setIa_ea_amend_srl_no(String ia_ea_amend_srl_no) {
		this.ia_ea_amend_srl_no = ia_ea_amend_srl_no;
	}

	public String getContainer_srl_no() {
		return container_srl_no;
	}

	public void setContainer_srl_no(String container_srl_no) {
		this.container_srl_no = container_srl_no;
	}

	public String getItem_no() {
		return item_no;
	}

	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

	public String getBill_lading_no() {
		return bill_lading_no;
	}

	public void setBill_lading_no(String bill_lading_no) {
		this.bill_lading_no = bill_lading_no;
	}

	public String getForwarding_agent_cd() {
		return forwarding_agent_cd;
	}

	public void setForwarding_agent_cd(String forwarding_agent_cd) {
		this.forwarding_agent_cd = forwarding_agent_cd;
	}

	public String getConsignee_name() {
		return consignee_name;
	}

	public void setConsignee_name(String consignee_name) {
		this.consignee_name = consignee_name;
	}

	public String getConsignor_name() {
		return consignor_name;
	}

	public void setConsignor_name(String consignor_name) {
		this.consignor_name = consignor_name;
	}

	public String getNotifying_party() {
		return notifying_party;
	}

	public void setNotifying_party(String notifying_party) {
		this.notifying_party = notifying_party;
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

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getDescription_of_goods() {
		return description_of_goods;
	}

	public void setDescription_of_goods(String description_of_goods) {
		this.description_of_goods = description_of_goods;
	}

	public String getNo_of_packages() {
		return no_of_packages;
	}

	public void setNo_of_packages(String no_of_packages) {
		this.no_of_packages = no_of_packages;
	}

	public String getPacking_uom() {
		return packing_uom;
	}

	public void setPacking_uom(String packing_uom) {
		this.packing_uom = packing_uom;
	}

	public String getMarks_on_packages() {
		return marks_on_packages;
	}

	public void setMarks_on_packages(String marks_on_packages) {
		this.marks_on_packages = marks_on_packages;
	}

	public String getQuantity_weight() {
		return quantity_weight;
	}

	public void setQuantity_weight(String quantity_weight) {
		this.quantity_weight = quantity_weight;
	}

	public String getQuantity_uom() {
		return quantity_uom;
	}

	public void setQuantity_uom(String quantity_uom) {
		this.quantity_uom = quantity_uom;
	}

	public String getImo_class() {
		return imo_class;
	}

	public void setImo_class(String imo_class) {
		this.imo_class = imo_class;
	}

	public String getUn_no() {
		return un_no;
	}

	public void setUn_no(String un_no) {
		this.un_no = un_no;
	}

	public String getMeasurement_in_volume() {
		return measurement_in_volume;
	}

	public void setMeasurement_in_volume(String measurement_in_volume) {
		this.measurement_in_volume = measurement_in_volume;
	}

	public String getMeasurement_uom() {
		return measurement_uom;
	}

	public void setMeasurement_uom(String measurement_uom) {
		this.measurement_uom = measurement_uom;
	}

	public String getApproved_reject_flag() {
		return approved_reject_flag;
	}

	public void setApproved_reject_flag(String approved_reject_flag) {
		this.approved_reject_flag = approved_reject_flag;
	}

	public String getApproved_reject_by() {
		return approved_reject_by;
	}

	public void setApproved_reject_by(String approved_reject_by) {
		this.approved_reject_by = approved_reject_by;
	}

	public Date getApproved_reject_on() {
		return approved_reject_on;
	}

	public void setApproved_reject_on(Date approved_reject_on) {
		this.approved_reject_on = approved_reject_on;
	}

	public String getApproved_reject_on_s() {
		approved_reject_on_s=ModelUtil.dateTimeYYYYToString(this.approved_reject_on);
		return approved_reject_on_s;
	}

	public void setApproved_reject_on_s(String approved_reject_on_s) {
		this.approved_reject_on_s = approved_reject_on_s;
		this.approved_reject_on=ModelUtil.stringToDateTimeYYYY(approved_reject_on_s);
	}

	public String getApproved_reject_remarks() {
		return approved_reject_remarks;
	}

	public void setApproved_reject_remarks(String approved_reject_remarks) {
		this.approved_reject_remarks = approved_reject_remarks;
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

	public ImportExportApplicationContainerDetailEBean getContainerDODDtl() {
		return containerDODDtl;
	}

	public void setContainerDODDtl(
			ImportExportApplicationContainerDetailEBean containerDODDtl) {
		this.containerDODDtl = containerDODDtl;
	}

	public String getCargo_name() {
		if(this.cargo != null)
			return this.cargo.getCargo_cd_desc();
		return cargo_name;
	}

	public void setCargo_name(String cargo_name) {
		this.cargo_name = cargo_name;
	}

	public String getHazardious_cargo() {
		return hazardious_cargo;
	}

	public void setHazardious_cargo(String hazardious_cargo) {
		this.hazardious_cargo = hazardious_cargo;
	}

	public String getFob_cif() {
		return fob_cif;
	}

	public void setFob_cif(String fob_cif) {
		this.fob_cif = fob_cif;
	}

	public String getPort_of_loading() {
		return port_of_loading;
	}

	public void setPort_of_loading(String port_of_loading) {
		this.port_of_loading = port_of_loading;
	}

	public String getPort_of_loading_name() {
		if(this.loadingPortContainer != null)
			return this.loadingPortContainer.getPort_nm();
		return port_of_loading_name;
	}

	public void setPort_of_loading_name(String port_of_loading_name) {
		this.port_of_loading_name = port_of_loading_name;
	}

	public String getPort_of_discharge() {
		return port_of_discharge;
	}

	public void setPort_of_discharge(String port_of_discharge) {
		this.port_of_discharge = port_of_discharge;
	}

	public String getPort_of_discharge_name() {
		if(this.dischargePortContainer != null)
			return this.dischargePortContainer.getPort_nm();
		return port_of_discharge_name;
	}

	public void setPort_of_discharge_name(String port_of_discharge_name) {
		this.port_of_discharge_name = port_of_discharge_name;
	}

	public PortEBean getLoadingPortContainer() {
		return loadingPortContainer;
	}

	public void setLoadingPortContainer(PortEBean loadingPortContainer) {
		this.loadingPortContainer = loadingPortContainer;
	}

	public PortEBean getDischargePortContainer() {
		return dischargePortContainer;
	}

	public void setDischargePortContainer(PortEBean dischargePortContainer) {
		this.dischargePortContainer = dischargePortContainer;
	}

	public String getQuantity_uom_name() {
		if(this.quantity != null)
			return this.quantity.getUom_desc();
		return quantity_uom_name;
	}

	public void setQuantity_uom_name(String quantity_uom_name) {
		this.quantity_uom_name = quantity_uom_name;
	}

	public UOMEBean getQuantity() {
		return quantity;
	}

	public void setQuantity(UOMEBean quantity) {
		this.quantity = quantity;
	}

	public CargoEBean getCargo() {
		return cargo;
	}

	public void setCargo(CargoEBean cargo) {
		this.cargo = cargo;
	}

	public String getPcs_cargo_cd() {
		if(this.cargo != null)
			return this.cargo.getPcs_cargo_cd();
		return pcs_cargo_cd;
	}

	public void setPcs_cargo_cd(String pcs_cargo_cd) {
		this.pcs_cargo_cd = pcs_cargo_cd;
	}

	public String getPcs_uom_code() {
		if(this.quantity != null)
			return this.quantity.getPcs_uom_cd();
		return pcs_uom_code;
	}

	public void setPcs_uom_code(String pcs_uom_code) {
		this.pcs_uom_code = pcs_uom_code;
	}

	public String getPcs_loading_port_cd() {
		if(this.loadingPortContainer != null)
			return this.loadingPortContainer.getPcs_port_cd();
		return pcs_loading_port_cd;
	}

	public void setPcs_loading_port_cd(String pcs_loading_port_cd) {
		this.pcs_loading_port_cd = pcs_loading_port_cd;
	}

	public String getPcs_discharge_port_cd() {
		if(this.dischargePortContainer != null)
			return this.dischargePortContainer.getPcs_port_cd();
		return pcs_discharge_port_cd;
	}

	public void setPcs_discharge_port_cd(String pcs_discharge_port_cd) {
		this.pcs_discharge_port_cd = pcs_discharge_port_cd;
	}

	public String getHazardious_cargo_desc() {
		if(this.hazardious_cargo.equals("Y"))
			return "Yes";
		if(this.hazardious_cargo.equals("N"))
			return "No";

		return hazardious_cargo_desc;
	}

	public void setHazardious_cargo_desc(String hazardious_cargo_desc) {
		this.hazardious_cargo_desc = hazardious_cargo_desc;
	}
}
