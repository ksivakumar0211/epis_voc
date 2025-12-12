/*********************************************************************
*
* File Name:				LogSheetReconciliationViewEBean.java
* Date of Creation:		    13-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent a view in a database.  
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

package model.portOperation.transaction.logSheetReconciliation;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name = "PO_TH_RECONCILE_TR_VW")
public class LogSheetReconciliationViewEBean implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String reconcile_number;
	
	@Temporal(TemporalType.DATE)
	private Date reconcile_date;
	@Transient
	String reconcile_date_s;
	
	/* The following codes are blocked by Achintya on 10-AUG-2012 
	 * as advised by Suman Da & Subhabrata Da 
	 * */
	
//	private String igm_no;
//	
//	@Temporal(TemporalType.DATE)
//	private Date igm_date;
//	@Transient
//	String igm_date_s;
//	
//	private String line_no;
//	private String sub_line_no;
//	private String cargo_desc;
//	private String tonnage;	
	/* Achintya End - 10-AUG-2012 */
	
	private String log_sheet_no;
	
	@Temporal(TemporalType.DATE)
	private Date logsheet_date;
	@Transient
	String logsheet_date_s;
	
	private String shift;
	private String location;
	private String vcn;
	private String cargo_srl_no;
	private String cargo_description;
	private String quantity;
//	private String uom;
	private String recon_closure;
	private String recon_activity;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;
	
	
	private String uom_desc;
	
	/* Altered by Achintya Start - 10-AUG-2012 */
	private String ia_ea_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ia_ea_date;
	@Transient
	String ia_ea_date_s;	
	
	private String item_no;
	private String cargo_code;
	private String iaea_cargo_cd_desc;
	private String iaea_quantity;
	private String iaea_uom;
	private String iaea_uom_desc;
	/* Altered by Achintya End - 10-AUG-2012 */

	public String getReconcile_number() {
		return reconcile_number;
	}

	public void setReconcile_number(String reconcile_number) {
		this.reconcile_number = reconcile_number;
	}

	public Date getReconcile_date() {
		return reconcile_date;
	}

	public void setReconcile_date(Date reconcile_date) {
		this.reconcile_date = reconcile_date;
	}

	public String getReconcile_date_s() {
		return ModelUtil.dateYYYYToString(this.reconcile_date);
//		return reconcile_date_s;
	}

	public void setReconcile_date_s(String reconcile_date_s) {
		this.reconcile_date = ModelUtil.stringToDateYYYY(reconcile_date_s);
		this.reconcile_date_s = reconcile_date_s;
	}

//	public String getIgm_no() {
//		return igm_no;
//	}
//
//	public void setIgm_no(String igm_no) {
//		this.igm_no = igm_no;
//	}
//
//	public Date getIgm_date() {
//		return igm_date;
//	}
//
//	public void setIgm_date(Date igm_date) {
//		this.igm_date = igm_date;
//	}
//
//	public String getIgm_date_s() {
//		return ModelUtil.dateYYYYToString(this.igm_date);
////		return igm_date_s;
//	}
//
//	public void setIgm_date_s(String igm_date_s) {
//		this.igm_date = ModelUtil.stringToDateYYYY(igm_date_s);
//		this.igm_date_s = igm_date_s;
//	}
//
//	public String getLine_no() {
//		return line_no;
//	}
//
//	public void setLine_no(String line_no) {
//		this.line_no = line_no;
//	}
//
//	public String getSub_line_no() {
//		return sub_line_no;
//	}
//
//	public void setSub_line_no(String sub_line_no) {
//		this.sub_line_no = sub_line_no;
//	}
//
//	public String getCargo_desc() {
//		return cargo_desc;
//	}
//
//	public void setCargo_desc(String cargo_desc) {
//		this.cargo_desc = cargo_desc;
//	}
//
//	public String getTonnage() {
//		return tonnage;
//	}
//
//	public void setTonnage(String tonnage) {
//		this.tonnage = tonnage;
//	}

	public String getLog_sheet_no() {
		return log_sheet_no;
	}

	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

	public Date getLogsheet_date() {
		return logsheet_date;
	}

	public void setLogsheet_date(Date logsheet_date) {
		this.logsheet_date = logsheet_date;
	}

	public String getLogsheet_date_s() {
		return ModelUtil.dateYYYYToString(this.logsheet_date);
//		return logsheet_date_s;
	}

	public void setLogsheet_date_s(String logsheet_date_s) {
		this.logsheet_date = ModelUtil.stringToDateYYYY(logsheet_date_s);
		this.logsheet_date_s = logsheet_date_s;
	}

	public String getShift() {
		return shift;
	}

	public void setShift(String shift) {
		this.shift = shift;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getCargo_srl_no() {
		return cargo_srl_no;
	}

	public void setCargo_srl_no(String cargo_srl_no) {
		this.cargo_srl_no = cargo_srl_no;
	}

	public String getCargo_description() {
		return cargo_description;
	}

	public void setCargo_description(String cargo_description) {
		this.cargo_description = cargo_description;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

//	public String getUom() {
//		return uom;
//	}
//
//	public void setUom(String uom) {
//		this.uom = uom;
//	}

	public String getRecon_closure() {
		return recon_closure;
	}

	public void setRecon_closure(String recon_closure) {
		this.recon_closure = recon_closure;
	}

	public String getRecon_activity() {
		return recon_activity;
	}

	public void setRecon_activity(String recon_activity) {
		this.recon_activity = recon_activity;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getUom_desc() {
		return uom_desc;
	}

	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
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
		return ModelUtil.dateTimeYYYYToString(this.ia_ea_date);
//		return ia_ea_date_s;
	}

	public void setIa_ea_date_s(String ia_ea_date_s) {
		this.ia_ea_date = ModelUtil.stringToDateTimeYYYY(ia_ea_date_s);
		this.ia_ea_date_s = ia_ea_date_s;
	}

	public String getItem_no() {
		return item_no;
	}

	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

	public String getCargo_code() {
		return cargo_code;
	}

	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}

	public String getIaea_cargo_cd_desc() {
		return iaea_cargo_cd_desc;
	}

	public void setIaea_cargo_cd_desc(String iaea_cargo_cd_desc) {
		this.iaea_cargo_cd_desc = iaea_cargo_cd_desc;
	}

	public String getIaea_quantity() {
		return iaea_quantity;
	}

	public void setIaea_quantity(String iaea_quantity) {
		this.iaea_quantity = iaea_quantity;
	}

	public String getIaea_uom() {
		return iaea_uom;
	}

	public void setIaea_uom(String iaea_uom) {
		this.iaea_uom = iaea_uom;
	}

	public String getIaea_uom_desc() {
		return iaea_uom_desc;
	}

	public void setIaea_uom_desc(String iaea_uom_desc) {
		this.iaea_uom_desc = iaea_uom_desc;
	}
}
