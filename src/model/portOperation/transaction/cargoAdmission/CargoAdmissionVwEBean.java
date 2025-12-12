package model.portOperation.transaction.cargoAdmission;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;



@Entity
@Table(name="PO_T_CARGO_ADMISION_VW")
public class CargoAdmissionVwEBean implements Serializable {

private static final long serialVersionUID = 1L;

	@Id private String cargo_admision_doc_no; 
	
	private String ea_appl_no;
	private String admission_qty; 
	private String uom; 
	private String uom_desc; 
	private String admission_date;
	private String ea_date;
	private String sb_no;
	private String sb_dt;
	private String status_flag;
	@Transient private String statusFlagDesc; 
	
	
	public String getCargo_admision_doc_no() {
		return cargo_admision_doc_no;
	}
	public void setCargo_admision_doc_no(String cargo_admision_doc_no) {
		this.cargo_admision_doc_no = cargo_admision_doc_no;
	}
	public String getEa_appl_no() {
		return ea_appl_no;
	}
	public void setEa_appl_no(String ea_appl_no) {
		this.ea_appl_no = ea_appl_no;
	}
	public String getAdmission_qty() {
		return admission_qty;
	}
	public void setAdmission_qty(String admission_qty) {
		this.admission_qty = admission_qty;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	
	public String getAdmission_date() {
		return admission_date;
	}
	public void setAdmission_date(String admission_date) {
		this.admission_date = admission_date;
	}
	public String getEa_date() {
		return ea_date;
	}
	public void setEa_date(String ea_date) {
		this.ea_date = ea_date;
	}
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public String getSb_dt() {
		return sb_dt;
	}
	public void setSb_dt(String sb_dt) {
		this.sb_dt = sb_dt;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getStatusFlagDesc() {
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
}
