package model.cargoOperation.transaction.igmEgmClosure;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.cargoOperation.transaction.iaEaClosure.IaEaClosureEBean;
import model.util.ModelUtil;


@Entity
@Table(name="PO_IAEA_IGM_EGM_VW") 
public class IgmEgmViewEBean implements Serializable {
	 
	private static final long serialVersionUID = 1L;

	@Id private String ia_ea_no;				// Composite PK.
	
	// Priyanka Added :STARTS
	
	private String cfs_no;
	private String consignee_exporter_code;
	private String org_des_port;
	private String sb_no;
	private String foreign_costal;
	private String ship_store_flg;
	private String igm_no;
	private String actual_no_of_packages;
	
	@Temporal(TemporalType.DATE)
	private Date sb_date;
	@Transient String sb_date_s;  
	
	@Temporal(TemporalType.DATE)
	private Date cfs_date;
	@Transient String cfs_date_s;  
	
	// Priyanka Added :ENDS
	
	private String cargo_cd;
	private String application_type;
	private String agent_name;
	private String party_cd;
	private String vcn;
	private String item_no;
	
//	@Id private String cargo_cd;				// Composite PK. 	// Priyanka Commented	
		
	private String cargo_cd_desc;
	private String quantity_uom;
	private String uom_desc;
	private String quantity_weight;
	private String pol_flag;
	private String no_of_packages;
	private String vessel_no;
	private String vessel_name;
//	private String igm_sb_no;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient String igm_date_s; 
	
	private String line_no;
	private String sub_line_no;
	private String filed_quantity; 
	private String actual_quantity; 
	private String filed_quantity_mt; 
	private String actual_quantity_mt; 
	private String filed_fob_cif; 
	private String actual_fob_cif;
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumns({
//		@JoinColumn(name="ia_ea_no", referencedColumnName="ia_ea_no", insertable=false, updatable=false),
//		@JoinColumn(name="cargo_cd", referencedColumnName="cargo_cd", insertable=false, updatable=false)
//			})
//	@Transient private IgmEgmClosureEBean igmEgmEBean;
	
	/* New DB-fields added by Soumita on 30.07.2013 */
	private String assess_qty;
	private String assess_st;
	private String assess_total;
	private String actual_qty;
	private String actual_st;
	private String actual_total;
	private String refund_qty;
	private String refund_st;
	private String refund_total; 
	/* Adding Ends : Soumita */
	   
	// Priyanka Starts
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "ia_ea_no")
	@Transient private IaEaClosureEBean iaEaEBean;
	
	//Priyanka Ends
	
	/**	Date-string type cast **/
	public String getIgm_date_s() {
		igm_date_s = ModelUtil.dateYYYYToString(this.igm_date);
		return igm_date_s;
	}
	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date = ModelUtil.stringToDateYYYY(igm_date_s);
	}
	/**	Date-string type cast end **/
	
	
	//Get-set methods.
	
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
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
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
	public IaEaClosureEBean getIaEaEBean() {
		return iaEaEBean;
	}
	public void setIaEaEBean(IaEaClosureEBean iaEaEBean) {
		this.iaEaEBean = iaEaEBean;
	}
	public String getFiled_quantity() {
		return filed_quantity;
	}
	public void setFiled_quantity(String filed_quantity) {
		this.filed_quantity = filed_quantity;
	}
	public String getActual_quantity() {
		return actual_quantity;
	}
	public void setActual_quantity(String actual_quantity) {
		this.actual_quantity = actual_quantity;
	}
	public String getFiled_quantity_mt() {
		return filed_quantity_mt;
	}
	public void setFiled_quantity_mt(String filed_quantity_mt) {
		this.filed_quantity_mt = filed_quantity_mt;
	}
	public String getActual_quantity_mt() {
		return actual_quantity_mt;
	}
	public void setActual_quantity_mt(String actual_quantity_mt) {
		this.actual_quantity_mt = actual_quantity_mt;
	}
	public String getFiled_fob_cif() {
		return filed_fob_cif;
	}
	public void setFiled_fob_cif(String filed_fob_cif) {
		this.filed_fob_cif = filed_fob_cif;
	}
	public String getActual_fob_cif() {
		return actual_fob_cif;
	}
	public void setActual_fob_cif(String actual_fob_cif) {
		this.actual_fob_cif = actual_fob_cif;
	}
	public String getCfs_no() {
		return cfs_no;
	}
	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}
	public String getConsignee_exporter_code() {
		return consignee_exporter_code;
	}
	public void setConsignee_exporter_code(String consignee_exporter_code) {
		this.consignee_exporter_code = consignee_exporter_code;
	}
	public String getOrg_des_port() {
		return org_des_port;
	}
	public void setOrg_des_port(String org_des_port) {
		this.org_des_port = org_des_port;
	}
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public String getForeign_costal() {
		return foreign_costal;
	}
	public void setForeign_costal(String foreign_costal) {
		this.foreign_costal = foreign_costal;
	}
	public String getShip_store_flg() {
		return ship_store_flg;
	}
	public void setShip_store_flg(String ship_store_flg) {
		this.ship_store_flg = ship_store_flg;
	}
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}
	public String getActual_no_of_packages() {
		return actual_no_of_packages;
	}
	public void setActual_no_of_packages(String actual_no_of_packages) {
		this.actual_no_of_packages = actual_no_of_packages;
	}
	public Date getCfs_date() {
		return cfs_date;
	}
	public void setCfs_date(Date cfs_date) {
		this.cfs_date = cfs_date;
	}
	public String getCfs_date_s() {
		cfs_date_s = ModelUtil.dateYYYYToString(this.cfs_date);
		return cfs_date_s;
	}
	public void setCfs_date_s(String cfs_date_s) {
		this.cfs_date_s = cfs_date_s;
		this.cfs_date = ModelUtil.stringToDateYYYY(cfs_date_s);
	}
	public Date getSb_date() {
		return sb_date;
	}
	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}
	public String getSb_date_s() {
		sb_date_s = ModelUtil.dateYYYYToString(this.sb_date);
		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date = ModelUtil.stringToDateYYYY(sb_date_s);
	}
	public String getAssess_qty() {
		return assess_qty;
	}
	public void setAssess_qty(String assess_qty) {
		this.assess_qty = assess_qty;
	}
	public String getAssess_st() {
		return assess_st;
	}
	public void setAssess_st(String assess_st) {
		this.assess_st = assess_st;
	}
	public String getAssess_total() {
		return assess_total;
	}
	public void setAssess_total(String assess_total) {
		this.assess_total = assess_total;
	}
	public String getActual_qty() {
		return actual_qty;
	}
	public void setActual_qty(String actual_qty) {
		this.actual_qty = actual_qty;
	}
	public String getActual_st() {
		return actual_st;
	}
	public void setActual_st(String actual_st) {
		this.actual_st = actual_st;
	}
	public String getActual_total() {
		return actual_total;
	}
	public void setActual_total(String actual_total) {
		this.actual_total = actual_total;
	}
	public String getRefund_qty() {
		return refund_qty;
	}
	public void setRefund_qty(String refund_qty) {
		this.refund_qty = refund_qty;
	}
	public String getRefund_st() {
		return refund_st;
	}
	public void setRefund_st(String refund_st) {
		this.refund_st = refund_st;
	}
	public String getRefund_total() {
		return refund_total;
	}
	public void setRefund_total(String refund_total) {
		this.refund_total = refund_total;
	}
	
	
	
}
