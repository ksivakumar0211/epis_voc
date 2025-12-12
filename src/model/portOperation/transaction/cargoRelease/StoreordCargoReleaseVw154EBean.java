package model.portOperation.transaction.cargoRelease;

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

import model.util.ModelUtil;

@Entity
@Table(name="po_storeord_cargorelease_vw154")
public class StoreordCargoReleaseVw154EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String store_order_id; 
	
	private String vcn;
	private String party_cd;
	private String i_e_t_flag; 
	private String ia_ea_no; 
	private String item_no; 
	private String cargo_cd; 
	private String quantity; 
	private String uom;
	private String igm_no; 
	private String line_no; 
	private String sub_line_no; 
	private String sb_no;
	private String party_name;
	private String cargo_cd_desc;
	private String uom_desc;
	private String be_no;
	private String be_qty;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient private String igm_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date sb_date; 
	@Transient private String sb_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date application_date;
	@Transient private String application_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date alloc_from_date; 
	@Transient private String alloc_from_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date alloc_to_date; 
	@Transient private String alloc_to_date_s;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "store_order_id")
	@Transient private CargoReleaseEBean cargoReleaseEBean;
	
	
	public String getStore_order_id() {
		return store_order_id;
	}
	public void setStore_order_id(String store_order_id) {
		this.store_order_id = store_order_id;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getI_e_t_flag() {
		return i_e_t_flag;
	}
	public void setI_e_t_flag(String i_e_t_flag) {
		this.i_e_t_flag = i_e_t_flag;
	}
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
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public Date getAlloc_from_date() {
		return alloc_from_date;
	}
	public void setAlloc_from_date(Date alloc_from_date) {
		this.alloc_from_date = alloc_from_date;
	}
	public String getAlloc_from_date_s() {
		alloc_from_date_s=ModelUtil.dateToString(this.alloc_from_date);
		return alloc_from_date_s;
	}
	public void setAlloc_from_date_s(String alloc_from_date_s) {
		this.alloc_from_date_s = alloc_from_date_s;
		this.alloc_to_date=ModelUtil.stringToDate(alloc_to_date_s);
	}
	public Date getAlloc_to_date() {
		return alloc_to_date;
	}
	public void setAlloc_to_date(Date alloc_to_date) {
		this.alloc_to_date = alloc_to_date;
	}
	public String getAlloc_to_date_s() {
		alloc_to_date_s=ModelUtil.dateToString(this.alloc_to_date);
		return alloc_to_date_s;
	}
	public void setAlloc_to_date_s(String alloc_to_date_s) {
		this.alloc_to_date_s = alloc_to_date_s;
		this.alloc_to_date=ModelUtil.stringToDate(alloc_to_date_s);
	}
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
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
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public Date getIgm_date() {
		return igm_date;
	}
	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
	}
	public String getIgm_date_s() {
		igm_date_s=ModelUtil.dateToString(this.igm_date);
		return igm_date_s;
	}
	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date=ModelUtil.stringToDate(igm_date_s);
	}
	public Date getSb_date() {
		return sb_date;
	}
	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}
	public String getSb_date_s() {
		sb_date_s=ModelUtil.dateToString(this.sb_date);
		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date=ModelUtil.stringToDate(sb_date_s);
	}
	public Date getApplication_date() {
		return application_date;
	}
	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}
	public String getApplication_date_s() {
		application_date_s=ModelUtil.dateToString(this.application_date);
		return application_date_s;
	}
	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date=ModelUtil.stringToDate(application_date_s);
	}
	public CargoReleaseEBean getCargoReleaseEBean() {
		return cargoReleaseEBean;
	}
	public void setCargoReleaseEBean(CargoReleaseEBean cargoReleaseEBean) {
		this.cargoReleaseEBean = cargoReleaseEBean;
	}
	
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}
	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public String getBe_no() {
		return be_no;
	}
	public void setBe_no(String be_no) {
		this.be_no = be_no;
	}
	public String getBe_qty() {
		return be_qty;
	}
	public void setBe_qty(String be_qty) {
		this.be_qty = be_qty;
	}

	
}
