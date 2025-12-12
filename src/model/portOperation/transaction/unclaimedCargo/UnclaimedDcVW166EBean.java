package model.portOperation.transaction.unclaimedCargo;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PO_T_UNCLAIMED_DC_VW166")
public class UnclaimedDcVW166EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String cargo_admision_doc_no;

	private String admission_date;
	private String dc_doc_number;
	private String dc_time; 
	private String party_name; 
	private String cargo_name; 
	private String dc_qty;
	private String uom;
	private String package_desc;
	
	
	public String getCargo_admision_doc_no() {
		return cargo_admision_doc_no;
	}
	public void setCargo_admision_doc_no(String cargo_admision_doc_no) {
		this.cargo_admision_doc_no = cargo_admision_doc_no;
	}
	public String getAdmission_date() {
		return admission_date;
	}
	public void setAdmission_date(String admission_date) {
		this.admission_date = admission_date;
	}
	public String getDc_doc_number() {
		return dc_doc_number;
	}
	public void setDc_doc_number(String dc_doc_number) {
		this.dc_doc_number = dc_doc_number;
	}
	public String getDc_time() {
		return dc_time;
	}
	public void setDc_time(String dc_time) {
		this.dc_time = dc_time;
	}
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public String getCargo_name() {
		return cargo_name;
	}
	public void setCargo_name(String cargo_name) {
		this.cargo_name = cargo_name;
	}
	public String getDc_qty() {
		return dc_qty;
	}
	public void setDc_qty(String dc_qty) {
		this.dc_qty = dc_qty;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getPackage_desc() {
		return package_desc;
	}
	public void setPackage_desc(String package_desc) {
		this.package_desc = package_desc;
	}
	
	
}
