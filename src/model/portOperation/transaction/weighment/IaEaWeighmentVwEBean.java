package model.portOperation.transaction.weighment;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.util.ModelUtil;


@Entity
@IdClass(IaEaWeighmentVwPK.class)
@Table(name="PO_TH_IA_EA_VW_WEIGHMENT")
public class IaEaWeighmentVwEBean  implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String ia_ea_no;
	@Id private String item_no;
	
	private String application_type;
	private String agent_name;
	private String party_cd;
	private String cargo_cd;
	private String cargo_desc;
	private String cargo_type_desc;
	private String cargo_type_cd;
	private String vcn;
	private String quantity_weight;
	private String quantity_uom;
	private String uom_desc;
	private String ref_cfs_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ref_assessment_date;
	@Transient private String ref_assessment_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ia_ea_date;
	@Transient private String ia_ea_date_s;
	
	private String assessed_weight;
	private String qty_already_weighed;
	private String balance_qty;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumns(
			  {
			 	@JoinColumn(name="ia_ea_no",referencedColumnName="ia_ea_no",insertable=false, updatable=false),
			 	@JoinColumn(name="item_no",referencedColumnName="item_no",insertable=false, updatable=false)
			  }
			)
	@Transient private WeighmentEBean weighmentEBean;
	
	/** Date field type Cast **/
	public String getRef_assessment_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.ref_assessment_date);		
	}
	public void setRef_assessment_date_s(String ref_assessment_date_s) {
		this.ref_assessment_date=ModelUtil.stringToDateTimeYYYY(ref_assessment_date_s);	
		this.ref_assessment_date_s = ref_assessment_date_s;
	}
	
	public String getIa_ea_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.ia_ea_date);		
	}
	public void setIa_ea_date_s(String ia_ea_date_s) {
		this.ia_ea_date=ModelUtil.stringToDateTimeYYYY(ia_ea_date_s);	
		this.ia_ea_date_s = ia_ea_date_s;
	}
	/** End of Date field type Cast **/
	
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
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getCargo_type_desc() {
		return cargo_type_desc;
	}
	public void setCargo_type_desc(String cargo_type_desc) {
		this.cargo_type_desc = cargo_type_desc;
	}
	public String getCargo_type_cd() {
		return cargo_type_cd;
	}
	public void setCargo_type_cd(String cargo_type_cd) {
		this.cargo_type_cd = cargo_type_cd;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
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
	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public Date getIa_ea_date() {
		return ia_ea_date;
	}
	public void setIa_ea_date(Date ia_ea_date) {
		this.ia_ea_date = ia_ea_date;
	}
	/*public String getIa_ea_date_s() {
		return ia_ea_date_s;
	}
	public void setIa_ea_date_s(String ia_ea_date_s) {
		this.ia_ea_date_s = ia_ea_date_s;
	}*/
	public String getRef_cfs_no() {
		return ref_cfs_no;
	}
	public void setRef_cfs_no(String ref_cfs_no) {
		this.ref_cfs_no = ref_cfs_no;
	}
	public Date getRef_assessment_date() {
		return ref_assessment_date;
	}
	public void setRef_assessment_date(Date ref_assessment_date) {
		this.ref_assessment_date = ref_assessment_date;
	}
	public WeighmentEBean getWeighmentEBean() {
		return weighmentEBean;
	}
	public void setWeighmentEBean(WeighmentEBean weighmentEBean) {
		this.weighmentEBean = weighmentEBean;
	}
	public String getAssessed_weight() {
		return assessed_weight;
	}
	public void setAssessed_weight(String assessed_weight) {
		this.assessed_weight = assessed_weight;
	}
	public String getQty_already_weighed() {
		return qty_already_weighed;
	}
	public void setQty_already_weighed(String qty_already_weighed) {
		this.qty_already_weighed = qty_already_weighed;
	}
	public String getBalance_qty() {
		return balance_qty;
	}
	public void setBalance_qty(String balance_qty) {
		this.balance_qty = balance_qty;
	}
	
	
	
}
