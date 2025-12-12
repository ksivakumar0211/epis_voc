package model.portOperation.transaction.wharfageEndorsement;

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

import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.vessel.master.uom.UOMEBean;


@Entity
@IdClass(WharfageEndorsementActualPK.class)
@Table(name="PO_TD_WHARF_ENDORSEMENT_ACTUAL") 

public class WharfageEndorsementActualDetailEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String ref_endorsement_no;
	@Id private String ref_endorsement_dtl_no; //Composite PK
	private String cargo_cd; 
	@Transient private String cargoDesc;
	private String appl_no; 
	private String item_no; 
	private String hazardious_cargo;
	@Transient private String hazardiousCargoDesc;
	private String fob_cif; 
	private String trade_type; 
	@Transient private String tradeTypeDesc;
	private String cargo_category; 
	@Transient private String cargoCategoryDesc;
	private String quantity_weight;
	private String quantity_uom; 
	@Transient private String quantityUomDesc;
	private String qty_tons; 
	private String assess_amt;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP) private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP) private Date modified_on;
	
	private String assess_rate;
	@Transient private String amount;
	
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	@ManyToOne
	@JoinColumn(name="ref_endorsement_no",referencedColumnName="ref_endorsement_no",insertable=false, updatable=false)
	
	private WharfageEndorsementHeaderEBean endorsementHeader;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
	private CargoEBean cargoBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "quantity_uom", insertable = false, updatable = false)
	private UOMEBean uomBean;
	
	public String getRef_endorsement_no() {
		return ref_endorsement_no;
	}
	public void setRef_endorsement_no(String ref_endorsement_no) {
		this.ref_endorsement_no = ref_endorsement_no;
	}
	public String getRef_endorsement_dtl_no() {
		return ref_endorsement_dtl_no;
	}
	public void setRef_endorsement_dtl_no(String ref_endorsement_dtl_no) {
		this.ref_endorsement_dtl_no = ref_endorsement_dtl_no;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getAppl_no() {
		return appl_no;
	}
	public void setAppl_no(String appl_no) {
		this.appl_no = appl_no;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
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
	public String getTrade_type() {
		return trade_type;
	}
	public void setTrade_type(String trade_type) {
		this.trade_type = trade_type;
	}
	public String getCargo_category() {
		return cargo_category;
	}
	public void setCargo_category(String cargo_category) {
		this.cargo_category = cargo_category;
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
	public String getQty_tons() {
		return qty_tons;
	}
	public void setQty_tons(String qty_tons) {
		this.qty_tons = qty_tons;
	}
	public String getAssess_amt() {
		return assess_amt;
	}
	public void setAssess_amt(String assess_amt) {
		this.assess_amt = assess_amt;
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
	public WharfageEndorsementHeaderEBean getEndorsementHeader() {
		return endorsementHeader;
	}
	public void setEndorsementHeader(
			WharfageEndorsementHeaderEBean endorsementHeader) {
		this.endorsementHeader = endorsementHeader;
	}
	public CargoEBean getCargoBean() {
		return cargoBean;
	}
	public void setCargoBean(CargoEBean cargoBean) {
		this.cargoBean = cargoBean;
	}
	public String getCargoDesc() {
		if(this.cargoBean != null)
		{
			return this.cargoBean.getCargo_cd_desc();
		}
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	public String getHazardiousCargoDesc() {
		if(this.hazardious_cargo != null)
		{
			if(this.hazardious_cargo.equalsIgnoreCase("Y"))
				return "Yes";
			if(this.hazardious_cargo.equalsIgnoreCase("N"))
				return "No";
		}
		return hazardiousCargoDesc;
	}
	public void setHazardiousCargoDesc(String hazardiousCargoDesc) {
		this.hazardiousCargoDesc = hazardiousCargoDesc;
	}
	public String getTradeTypeDesc() {
		if(this.trade_type != null)
		{
			if(this.trade_type.equalsIgnoreCase("F"))
				return "Foreign";
			if(this.trade_type.equalsIgnoreCase("C"))
				return "Costal";
		}
		return tradeTypeDesc;
	}
	public void setTradeTypeDesc(String tradeTypeDesc) {
		this.tradeTypeDesc = tradeTypeDesc;
	}
	public String getCargoCategoryDesc() {
		if(this.cargo_category != null)
		{
			if(this.cargo_category.equalsIgnoreCase("D"))
				return "Dry Bulk";
			if(this.cargo_category.equalsIgnoreCase("B"))
				return "Break Bulk";
			if(this.cargo_category.equalsIgnoreCase("L"))
				return "Liquid Bulk";
		}
		return cargoCategoryDesc;
	}
	public void setCargoCategoryDesc(String cargoCategoryDesc) {
		this.cargoCategoryDesc = cargoCategoryDesc;
	}
	public String getQuantityUomDesc() {
		if(this.uomBean != null)
		{
			return this.uomBean.getUom_desc();
		}
		return quantityUomDesc;
	}
	public void setQuantityUomDesc(String quantityUomDesc) {
		this.quantityUomDesc = quantityUomDesc;
	}
	public UOMEBean getUomBean() {
		return uomBean;
	}
	public void setUomBean(UOMEBean uomBean) {
		this.uomBean = uomBean;
	}
	public String getAssess_rate() {
		return assess_rate;
	}
	public void setAssess_rate(String assess_rate) {
		this.assess_rate = assess_rate;
	}
	
	
}
