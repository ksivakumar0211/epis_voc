package model.portOperation.transaction.deliveryOrder;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PO_T_DELIVERY_ORDER_VW160")
public class DeliveryOrder160ViewEBean implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	private String do_doc_number;
	private String cargo_release_id;
	private String release_date;
	private String ia_ea_no;
	private String item_no;
	private String igm_no;
	private String igm_date;
	private String line_no;
	private String sub_line_no;
	private String sb_no;
	private String sb_date;
	private String do_time;
	private String do_issued_to;
	private String party;
	private String vechile_no;
	private String cargo;
	private String do_qty;
	private String uom;
	//private String package;
	private String status;
	public String getDo_doc_number() {
		return do_doc_number;
	}
	public void setDo_doc_number(String do_doc_number) {
		this.do_doc_number = do_doc_number;
	}
	public String getCargo_release_id() {
		return cargo_release_id;
	}
	public void setCargo_release_id(String cargo_release_id) {
		this.cargo_release_id = cargo_release_id;
	}
	public String getRelease_date() {
		return release_date;
	}
	public void setRelease_date(String release_date) {
		this.release_date = release_date;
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
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}
	public String getIgm_date() {
		return igm_date;
	}
	public void setIgm_date(String igm_date) {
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
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public String getSb_date() {
		return sb_date;
	}
	public void setSb_date(String sb_date) {
		this.sb_date = sb_date;
	}
	public String getDo_time() {
		return do_time;
	}
	public void setDo_time(String do_time) {
		this.do_time = do_time;
	}
	public String getDo_issued_to() {
		return do_issued_to;
	}
	public void setDo_issued_to(String do_issued_to) {
		this.do_issued_to = do_issued_to;
	}
	public String getParty() {
		return party;
	}
	public void setParty(String party) {
		this.party = party;
	}
	public String getVechile_no() {
		return vechile_no;
	}
	public void setVechile_no(String vechile_no) {
		this.vechile_no = vechile_no;
	}
	public String getCargo() {
		return cargo;
	}
	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
	public String getDo_qty() {
		return do_qty;
	}
	public void setDo_qty(String do_qty) {
		this.do_qty = do_qty;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	

}
