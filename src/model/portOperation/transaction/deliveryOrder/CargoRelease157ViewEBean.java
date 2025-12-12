package model.portOperation.transaction.deliveryOrder;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

import java.util.Date;


@Entity
@Table(name="PO_T_CARGO_RELEASE_VW157")
public class CargoRelease157ViewEBean implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	private String release_id;
	private String store_order_id; 
	private String i_e_t_flag;
	private String ia_ea_no;
	@Temporal(TemporalType.DATE)
	private Date ia_ea_date;
	@Transient
	private String ia_ea_date_s;
	private String item_no; 
	private String igm_no;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient
	private String igm_date_s;
	
	private String line_no; 
	private String sub_line_no;
	private String sb_no;
	
	@Temporal(TemporalType.DATE)
	private Date sb_date;
	@Transient
	private String sb_date_s;
	private String cargo_cd;
	
	private String cargo_cd_desc;
	private String uom;
	/* Added by Soumita on 15.12.2012 to include Pending Qty in Cargo Release LOV*/
	private String release_order_qty;
	private String delivered_qty;
	private String pending_qty;
	/*Adding Ends : Soumita */

	private String uom_desc;
	@Temporal(TemporalType.DATE)
	private Date release_date;
	@Transient
	private String release_date_s;
	
	public String getRelease_id() {
		return release_id;
	}
	public void setRelease_id(String release_id) {
		this.release_id = release_id;
	}
	public String getStore_order_id() {
		return store_order_id;
	}
	public void setStore_order_id(String store_order_id) {
		this.store_order_id = store_order_id;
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
	public Date getIa_ea_date() {
		return ia_ea_date;
	}
	public void setIa_ea_date(Date ia_ea_date) {
		this.ia_ea_date = ia_ea_date;
	}
	public String getIa_ea_date_s() {
		ia_ea_date_s=ModelUtil.dateToString(this.ia_ea_date);
		return ia_ea_date_s;
	}
	public void setIa_ea_date_s(String ia_ea_date_s) {
		this.ia_ea_date_s = ia_ea_date_s;
		this.ia_ea_date=ModelUtil.stringToDate(ia_ea_date_s);
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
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
	public String getIgm_date_s() {
		igm_date_s=ModelUtil.dateToString(this.igm_date);
		return igm_date_s;
	}
	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date=ModelUtil.stringToDate(igm_date_s);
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
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public Date getRelease_date() {
		return release_date;
	}
	public void setRelease_date(Date release_date) {
		this.release_date = release_date;
	}
	public String getRelease_date_s() {
		release_date_s=ModelUtil.dateToString(this.release_date);
		return release_date_s;
	}
	public void setRelease_date_s(String release_date_s) {
		this.release_date_s = release_date_s;
		this.release_date=ModelUtil.stringToDate(release_date_s);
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
	
	/* Added by Soumita on 15.12.2012 to include Pending Qty in Cargo Release LOV*/
	public String getRelease_order_qty() {
		return release_order_qty;
	}
	public void setRelease_order_qty(String release_order_qty) {
		this.release_order_qty = release_order_qty;
	}
	public String getDelivered_qty() {
		return delivered_qty;
	}
	public void setDelivered_qty(String delivered_qty) {
		this.delivered_qty = delivered_qty;
	}
	public String getPending_qty() {
		return pending_qty;
	}
	public void setPending_qty(String pending_qty) {
		this.pending_qty = pending_qty;
	}
	
	/* Adding Ends : Soumita */
	
	

}
