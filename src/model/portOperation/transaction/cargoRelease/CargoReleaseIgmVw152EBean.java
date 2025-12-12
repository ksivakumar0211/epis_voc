package model.portOperation.transaction.cargoRelease;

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

import model.util.ModelUtil;

@Entity
@IdClass(CargoReleaseIgmVw152PK.class)
@Table(name="PO_CARGO_RELEASE_IGM_VW152")
public class CargoReleaseIgmVw152EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String ia_ea_no; 
	@Id private String item_no; 
	
	private String igm_sb_no;
	private String line_no;
	private String sub_line_no;
	private String be;
	private String out_of_charge_no;
	private String out_of_charge_type;
	private String bill_of_lading_no;
	private String cargo_cd;
	private String cargo_desc;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient private String igm_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date application_date;
	@Transient private String application_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date out_of_charge_date;
	@Transient private String out_of_charge_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date bill_of_lading_date;
	@Transient private String bill_of_lading_date_s;
	
	
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	
	public String getIgm_sb_no() {
		return igm_sb_no;
	}
	public void setIgm_sb_no(String igm_sb_no) {
		this.igm_sb_no = igm_sb_no;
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
	public String getBe() {
		return be;
	}
	public void setBe(String be) {
		this.be = be;
	}
	public String getOut_of_charge_no() {
		return out_of_charge_no;
	}
	public void setOut_of_charge_no(String out_of_charge_no) {
		this.out_of_charge_no = out_of_charge_no;
	}
	
	public String getOut_of_charge_type() {
		return out_of_charge_type;
	}
	public void setOut_of_charge_type(String out_of_charge_type) {
		this.out_of_charge_type = out_of_charge_type;
	}
	public String getBill_of_lading_no() {
		return bill_of_lading_no;
	}
	public void setBill_of_lading_no(String bill_of_lading_no) {
		this.bill_of_lading_no = bill_of_lading_no;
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
	public Date getOut_of_charge_date() {
		return out_of_charge_date;
	}
	public void setOut_of_charge_date(Date out_of_charge_date) {
		this.out_of_charge_date = out_of_charge_date;
	}
	public String getOut_of_charge_date_s() {
		out_of_charge_date_s=ModelUtil.dateToString(this.out_of_charge_date);
		return out_of_charge_date_s;
	}
	public void setOut_of_charge_date_s(String out_of_charge_date_s) {
		this.out_of_charge_date_s = out_of_charge_date_s;
		this.out_of_charge_date=ModelUtil.stringToDate(out_of_charge_date_s);
	}
	public Date getBill_of_lading_date() {
		return bill_of_lading_date;
	}
	public void setBill_of_lading_date(Date bill_of_lading_date) {
		this.bill_of_lading_date = bill_of_lading_date;
	}
	public String getBill_of_lading_date_s() {
		bill_of_lading_date_s=ModelUtil.dateToString(this.bill_of_lading_date);
		return bill_of_lading_date_s;
	}
	public void setBill_of_lading_date_s(String bill_of_lading_date_s) {
		this.bill_of_lading_date_s = bill_of_lading_date_s;
		this.bill_of_lading_date=ModelUtil.stringToDate(bill_of_lading_date_s);
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

}
