/*********************************************************************
*
* File Name:				CargoAdmissionView150EBean.java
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

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="PO_T_CARGO_ADMISION_TR_VW150") 


public class CargoAdmissionView150EBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String cargo_admision_doc_no; //PK 
	private String admission_date; 
	private String ea_appl_no; 
	private String ea_date; 
	private String item_no;
	private String admission_qty; 
	private String uom; 
	private String uom_desc; 
	private String package_cd; 
	private String pack_desc; 
	private String cargo_cd; 
	private String cargo_desc; 
	private String sb_no; 
	private String sb_dt;
	/* Added by Soumita on 15.12.2012 */
	private String dc_qty;
	private String pending_qty;
	/* Adding Ends */
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_admision_doc_no")
	@Transient private DockChallanEBean dockChallanInBatchEBean;
	public DockChallanEBean getDockChallanInBatchEBean() {
		return dockChallanInBatchEBean;
	}
	public void setDockChallanInBatchEBean(DockChallanEBean dockChallanInBatchEBean) {
		this.dockChallanInBatchEBean = dockChallanInBatchEBean;
	}
	
	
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
	public String getEa_appl_no() {
		return ea_appl_no;
	}
	public void setEa_appl_no(String ea_appl_no) {
		this.ea_appl_no = ea_appl_no;
	}
	public String getEa_date() {
		return ea_date;
	}
	public void setEa_date(String ea_date) {
		this.ea_date = ea_date;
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
	public String getPackage_cd() {
		return package_cd;
	}
	public void setPackage_cd(String package_cd) {
		this.package_cd = package_cd;
	}
	public String getPack_desc() {
		return pack_desc;
	}
	public void setPack_desc(String pack_desc) {
		this.pack_desc = pack_desc;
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
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	
	/* Added by Soumita on 15.12.2012 to include Pending Qty in Cargo Admission LOV*/
	public String getDc_qty() {
		return dc_qty;
	}
	public void setDc_qty(String dc_qty) {
		this.dc_qty = dc_qty;
	}
	public String getPending_qty() {
		return pending_qty;
	}
	public void setPending_qty(String pending_qty) {
		this.pending_qty = pending_qty;
	}
	
	/* Adding Ends : Soumita */
}
