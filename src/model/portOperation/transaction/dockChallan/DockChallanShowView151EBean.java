/*********************************************************************
*
* File Name:				DockChallanShowView151EBean.java
* Date of Creation:		    20-JULY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.portOperation.transaction.dockChallan;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name="PO_T_DOCK_CHALLAN_vw151") 


public class DockChallanShowView151EBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String dc_doc_number; //PK
	private String cargo_admision_doc_no; 
	private String dc_time; 
	private String dc_issued_to; 
	private String contact_no; 
	private String party_name; 
	private String vechile_no; 
	private String cargo_desc; 
	private String dc_qty; 
	private String uom_desc; 
	private String package_desc; 
	private String status;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	
	public String getDc_doc_number() {
		return dc_doc_number;
	}
	public void setDc_doc_number(String dc_doc_number) {
		this.dc_doc_number = dc_doc_number;
	}
	public String getCargo_admision_doc_no() {
		return cargo_admision_doc_no;
	}
	public void setCargo_admision_doc_no(String cargo_admision_doc_no) {
		this.cargo_admision_doc_no = cargo_admision_doc_no;
	}
	public String getDc_time() {
		return dc_time;
	}
	public void setDc_time(String dc_time) {
		this.dc_time = dc_time;
	}
	public String getDc_issued_to() {
		return dc_issued_to;
	}
	public void setDc_issued_to(String dc_issued_to) {
		this.dc_issued_to = dc_issued_to;
	}
	public String getContact_no() {
		return contact_no;
	}
	public void setContact_no(String contact_no) {
		this.contact_no = contact_no;
	}
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public String getVechile_no() {
		return vechile_no;
	}
	public void setVechile_no(String vechile_no) {
		this.vechile_no = vechile_no;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getDc_qty() {
		return dc_qty;
	}
	public void setDc_qty(String dc_qty) {
		this.dc_qty = dc_qty;
	}
	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public String getPackage_desc() {
		return package_desc;
	}
	public void setPackage_desc(String package_desc) {
		this.package_desc = package_desc;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
}
