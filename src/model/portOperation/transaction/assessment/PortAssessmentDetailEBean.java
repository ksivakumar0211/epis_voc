package model.portOperation.transaction.assessment;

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
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(PortAssessmentDetailPK.class)
@Table(name="PO_TD_ASSESSMENT")
public class PortAssessmentDetailEBean implements IAuditEBean, Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String ref_assessment_no; 
	@Id private String ref_cfs_no;
	@Id private String ref_assessment_dtl_no;
	
	private String cargo_cd;
	@Transient private String cargo_name;
	
	private String appl_no;
	private String item_no;
	
	private String hazardious_cargo;
	@Transient private String hazardious_cargo_desc;
	
	private String fob_cif;
	
	private String trade_type;
	@Transient private String trade_type_desc;
	
	private String cargo_category;
	@Transient private String cargo_category_desc;
	
	private String quantity_weight; 
	
	private String quantity_uom;
	@Transient private String quantity_uom_name;
	
	private String qty_tons; 
	private String assess_amt;
	
	private String created_by;
	private Date created_on;
	
	private String modified_by;
	private Date modified_on;
	
	private String assess_rate;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="ref_assessment_no",referencedColumnName="ref_assessment_no",insertable=false, updatable=false),
				 	@JoinColumn(name="ref_cfs_no",referencedColumnName="ref_cfs_no",insertable=false, updatable=false)
				  }
				)
	private PortAssessmentHeaderEBean assessmentHeader;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "quantity_uom", insertable = false, updatable = false)
	private UOMEBean uom;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
	private CargoEBean cargo;
	
	public String getRef_assessment_no() {
		return ref_assessment_no;
	}
	public void setRef_assessment_no(String ref_assessment_no) {
		this.ref_assessment_no = ref_assessment_no;
	}
	public String getRef_assessment_dtl_no() {
		return ref_assessment_dtl_no;
	}
	public void setRef_assessment_dtl_no(String ref_assessment_dtl_no) {
		this.ref_assessment_dtl_no = ref_assessment_dtl_no;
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
	public PortAssessmentHeaderEBean getAssessmentHeader() {
		return assessmentHeader;
	}
	public void setAssessmentHeader(PortAssessmentHeaderEBean assessmentHeader) {
		this.assessmentHeader = assessmentHeader;
	}
	public String getCargo_name() {
		if(this.cargo != null)
			return this.cargo.getCargo_cd_desc();
		return cargo_name;
	}
	public void setCargo_name(String cargo_name) {
		this.cargo_name = cargo_name;
	}
	public String getHazardious_cargo_desc() {
		return hazardious_cargo_desc;
	}
	public void setHazardious_cargo_desc(String hazardious_cargo_desc) {
		this.hazardious_cargo_desc = hazardious_cargo_desc;
	}
	public String getTrade_type_desc() {
		if(this.trade_type != null)
		{
			if(this.trade_type.equals("F"))
				return "Foreign";
			if(this.trade_type.equals("C"))
				return "Costal";	
		}
		return trade_type_desc;
	}
	public void setTrade_type_desc(String trade_type_desc) {
		this.trade_type_desc = trade_type_desc;
	}
	public String getQuantity_uom_name() {
		if(this.uom != null)
			return this.uom.getUom_desc();
		return quantity_uom_name;
	}
	public void setQuantity_uom_name(String quantity_uom_name) {
		this.quantity_uom_name = quantity_uom_name;
	}
	public UOMEBean getUom() {
		return uom;
	}
	public void setUom(UOMEBean uom) {
		this.uom = uom;
	}
	public String getCargo_category_desc() {
		if(this.cargo_category != null)
		{
			if(this.cargo_category.equals("D"))
				return "Dry Bulk";
			if(this.cargo_category.equals("B"))
				return "Break Bulk";
			if(this.cargo_category.equals("L"))
				return "Liquid Bulk";
		}
		return cargo_category_desc;
	}
	public void setCargo_category_desc(String cargo_category_desc) {
		this.cargo_category_desc = cargo_category_desc;
	}
	public CargoEBean getCargo() {
		return cargo;
	}
	public void setCargo(CargoEBean cargo) {
		this.cargo = cargo;
	}
	public String getRef_cfs_no() {
		return ref_cfs_no;
	}
	public void setRef_cfs_no(String ref_cfs_no) {
		this.ref_cfs_no = ref_cfs_no;
	}
	public String getAssess_rate() {
		return assess_rate;
	}
	public void setAssess_rate(String assess_rate) {
		this.assess_rate = assess_rate;
	}
}
