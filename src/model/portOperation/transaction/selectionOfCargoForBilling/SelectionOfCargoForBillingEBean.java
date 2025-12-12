/*********************************************************************
*
* File Name:				SelectionOfCargoForBillingEBean.java
* Date of Creation:		    07-JUL-2012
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

package model.portOperation.transaction.selectionOfCargoForBilling;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_T_UNCLAIMED_CAR_CHG_TR")
public class SelectionOfCargoForBillingEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String assess_doc_no; // PK
	
	@Temporal(TemporalType.DATE)
	private Date assess_date;
	//NON-DB Field
	@Transient
	String assess_date_s;
		
	private String i_e_t_flag;
	private String logsheet_id;	
	private String logsheet_srlno;
	private String dock_challanno;
	private String store_order_id;
	private String weight_qty;
	private String uom;
	private String foreign_costal;
	private String cargo_code;
	private String fob_cif_value;
	private String charge;
	private String wharfage_demurrage_charge;
	private String wharfage_exemption_flag;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date from_date;
	//NON-DB Field
	@Transient
	String from_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date to_date;
	//NON-DB Field
	@Transient
	String to_date_s;
	
	private String assess_closure;
	private String assess_activity;
	private String assessed_amount;
	private String bill_amount;
	private String remarks;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String zone_id;
	
	//NON-DB Field
	@Transient
	private String uomDesc,cargoDesc,ietFlagDesc,foreignCostalDesc,wharfageDemurrageChargeDesc;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="uom",insertable=false,updatable=false)
	private SelectionOfCargoForBillingUOMViewEBean selectionOfCargoForBillingUOMViewEBean;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="cargo_code",insertable=false,updatable=false)
	private SelectionOfCargoForBillingCargoViewEBean selectionOfCargoForBillingCargoViewEBean;	
	
	public String getAssess_doc_no() {
		return assess_doc_no;
	}
	public void setAssess_doc_no(String assess_doc_no) {
		this.assess_doc_no = assess_doc_no;
	}
	public Date getAssess_date() {
		return assess_date;
	}
	public void setAssess_date(Date assess_date) {
		this.assess_date = assess_date;
	}
	public String getAssess_date_s() {
		return ModelUtil.dateYYYYToString(this.assess_date);
//		return assess_date_s;
	}
	public void setAssess_date_s(String assess_date_s) {
		this.assess_date = ModelUtil.stringToDateYYYY(assess_date_s);
		this.assess_date_s = assess_date_s;
	}
	public String getI_e_t_flag() {
		return i_e_t_flag;
	}
	public void setI_e_t_flag(String i_e_t_flag) {
		this.i_e_t_flag = i_e_t_flag;
	}
	public String getLogsheet_id() {
		return logsheet_id;
	}
	public void setLogsheet_id(String logsheet_id) {
		this.logsheet_id = logsheet_id;
	}
	public String getLogsheet_srlno() {
		return logsheet_srlno;
	}
	public void setLogsheet_srlno(String logsheet_srlno) {
		this.logsheet_srlno = logsheet_srlno;
	}
	public String getDock_challanno() {
		return dock_challanno;
	}
	public void setDock_challanno(String dock_challanno) {
		this.dock_challanno = dock_challanno;
	}
	public String getStore_order_id() {
		return store_order_id;
	}
	public void setStore_order_id(String store_order_id) {
		this.store_order_id = store_order_id;
	}	
	public String getWeight_qty() {
		return weight_qty;
	}
	public void setWeight_qty(String weight_qty) {
		this.weight_qty = weight_qty;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getForeign_costal() {
		return foreign_costal;
	}
	public void setForeign_costal(String foreign_costal) {
		this.foreign_costal = foreign_costal;
	}
	public String getCargo_code() {
		return cargo_code;
	}
	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}
	public String getFob_cif_value() {
		return fob_cif_value;
	}
	public void setFob_cif_value(String fob_cif_value) {
		this.fob_cif_value = fob_cif_value;
	}
	public String getCharge() {
		return charge;
	}
	public void setCharge(String charge) {
		this.charge = charge;
	}
	public String getWharfage_demurrage_charge() {
		return wharfage_demurrage_charge;
	}
	public void setWharfage_demurrage_charge(String wharfage_demurrage_charge) {
		this.wharfage_demurrage_charge = wharfage_demurrage_charge;
	}
	public String getWharfage_exemption_flag() {
		return wharfage_exemption_flag;
	}
	public void setWharfage_exemption_flag(String wharfage_exemption_flag) {
		this.wharfage_exemption_flag = wharfage_exemption_flag;
	}
	public Date getFrom_date() {
		return from_date;
	}
	public void setFrom_date(Date from_date) {
		this.from_date = from_date;
	}
	public String getFrom_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.from_date);
//		return from_date_s;
	}
	public void setFrom_date_s(String from_date_s) {
		this.from_date = ModelUtil.stringToDateTime(from_date_s);
		this.from_date_s = from_date_s;
	}
	public Date getTo_date() {		
		return to_date;
	}
	public void setTo_date(Date to_date) {
		this.to_date = to_date;
	}
	public String getTo_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.to_date);
//		return to_date_s;
	}
	public void setTo_date_s(String to_date_s) {
		this.to_date = ModelUtil.stringToDateTime(to_date_s);
		this.to_date_s = to_date_s;
	}
	public String getAssess_closure() {
		return assess_closure;
	}
	public void setAssess_closure(String assess_closure) {
		this.assess_closure = assess_closure;
	}
	public String getAssess_activity() {
		return assess_activity;
	}
	public void setAssess_activity(String assess_activity) {
		this.assess_activity = assess_activity;
	}	
	public String getAssessed_amount() {
		return assessed_amount;
	}
	public void setAssessed_amount(String assessed_amount) {
		this.assessed_amount = assessed_amount;
	}
	public String getBill_amount() {
		return bill_amount;
	}
	public void setBill_amount(String bill_amount) {
		this.bill_amount = bill_amount;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	public String getUomDesc() {
		if(this.selectionOfCargoForBillingUOMViewEBean != null)
		{
			return this.selectionOfCargoForBillingUOMViewEBean.getUom_desc();
		}
		return uomDesc;
	}
	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}
	public String getCargoDesc() {
		if(this.selectionOfCargoForBillingCargoViewEBean != null)
		{
			return this.selectionOfCargoForBillingCargoViewEBean.getCargo_cd_desc();
		}
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	public SelectionOfCargoForBillingUOMViewEBean getSelectionOfCargoForBillingUOMViewEBean() {
		return selectionOfCargoForBillingUOMViewEBean;
	}
	public void setSelectionOfCargoForBillingUOMViewEBean(
			SelectionOfCargoForBillingUOMViewEBean selectionOfCargoForBillingUOMViewEBean) {
		this.selectionOfCargoForBillingUOMViewEBean = selectionOfCargoForBillingUOMViewEBean;
	}
	public SelectionOfCargoForBillingCargoViewEBean getSelectionOfCargoForBillingCargoViewEBean() {
		return selectionOfCargoForBillingCargoViewEBean;
	}
	public void setSelectionOfCargoForBillingCargoViewEBean(
			SelectionOfCargoForBillingCargoViewEBean selectionOfCargoForBillingCargoViewEBean) {
		this.selectionOfCargoForBillingCargoViewEBean = selectionOfCargoForBillingCargoViewEBean;
	}
	public String getIetFlagDesc() {
		if(this.i_e_t_flag != null)
		{
			if(this.i_e_t_flag.equals("I"))
				return "Import";
			else if(this.i_e_t_flag.equals("E"))
				return "Export";
			else if(this.i_e_t_flag.equals("T"))
				return "Transhipment";
			else
				return "...";
		}
		return ietFlagDesc;
	}
	public void setIetFlagDesc(String ietFlagDesc) {
		this.ietFlagDesc = ietFlagDesc;
	}
	public String getForeignCostalDesc() {
		if(this.foreign_costal != null)
		{
			if(this.foreign_costal.equals("F"))
				return "Foreign";
			else if(this.foreign_costal.equals("C"))
				return "Costal";
			else
				return "...";
		}
		return foreignCostalDesc;
	}
	public void setForeignCostalDesc(String foreignCostalDesc) {
		this.foreignCostalDesc = foreignCostalDesc;
	}
	public String getWharfageDemurrageChargeDesc() {
		if(this.wharfage_demurrage_charge != null)
		{
			if(this.wharfage_demurrage_charge.equals("W"))
				return "Wharfage";
			else if(this.wharfage_demurrage_charge.equals("D"))
				return "Demurrage";
			else if(this.wharfage_demurrage_charge.equals("B"))
				return "Both";
			else
				return "...";
		}
		return wharfageDemurrageChargeDesc;
	}
	public void setWharfageDemurrageChargeDesc(String wharfageDemurrageChargeDesc) {
		this.wharfageDemurrageChargeDesc = wharfageDemurrageChargeDesc;
	}	
}
