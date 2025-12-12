package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.cargoOperation.transaction.transitIn.TransitMovementEBean;

@Entity
@Table(name="PO_TH_IA_EA_TO_VW")

public class TransitOutIaEaNoVwEBean implements Serializable{
private static final long serialVersionUID = 1L;
	
	@Id	private String ia_ea_no; 
	
	private String application_type;
	private String agent_name;
	private String party_cd;
	private String vcn;
	private String item_no;
	private String cargo_cd;
	private String cargo_cd_desc;
	private String quantity_uom;
	private String uom_desc;
	private String quantity_weight;
	private String pol_flag;
	private String no_of_packages;
	private String vessel_no;
	private String qty_tons;
	private String transit_in_chit_no;
	private String filed_quantity;    
	private String balance_quantity;
	private String entered_quantity;
	private String vessel_name; 
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "ia_ea_no")
	@Transient private TransitMovementEBean transitMovEBean;

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getApplication_type() {
		return application_type;
	}

	public void setApplication_type(String application_type) {
		this.application_type = application_type;
	}

	public String getAgent_name() {
		return agent_name;
	}

	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}

	public String getParty_cd() {
		return party_cd;
	}

	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getItem_no() {
		return item_no;
	}

	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}

	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}

	public String getQuantity_uom() {
		return quantity_uom;
	}

	public void setQuantity_uom(String quantity_uom) {
		this.quantity_uom = quantity_uom;
	}

	public String getUom_desc() {
		return uom_desc;
	}

	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}

	public String getQuantity_weight() {
		return quantity_weight;
	}

	public void setQuantity_weight(String quantity_weight) {
		this.quantity_weight = quantity_weight;
	}

	public String getPol_flag() {
		return pol_flag;
	}

	public void setPol_flag(String pol_flag) {
		this.pol_flag = pol_flag;
	}

	public String getNo_of_packages() {
		return no_of_packages;
	}

	public void setNo_of_packages(String no_of_packages) {
		this.no_of_packages = no_of_packages;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getQty_tons() {
		return qty_tons;
	}

	public void setQty_tons(String qty_tons) {
		this.qty_tons = qty_tons;
	}

	public TransitMovementEBean getTransitMovEBean() {
		return transitMovEBean;
	}

	public void setTransitMovEBean(TransitMovementEBean transitMovEBean) {
		this.transitMovEBean = transitMovEBean;
	}

	public String getTransit_in_chit_no() {
		return transit_in_chit_no;
	}

	public void setTransit_in_chit_no(String transit_in_chit_no) {
		this.transit_in_chit_no = transit_in_chit_no;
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

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}	
	
	
}
