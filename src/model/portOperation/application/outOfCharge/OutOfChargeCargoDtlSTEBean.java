/*********************************************************************
*
* File Name:				OutOfChargeCargoDtlSTEBean.java
* Date of Creation:		    26-JUNE-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II; Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/
package model.portOperation.application.outOfCharge;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@IdClass(OutOfChargeCargoDtlPK.class)
@Table(name="PO_TD_CHPOI10_OOC_ITEM_PCS_ST") 

public class OutOfChargeCargoDtlSTEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String chpoi10_item_srl_no;
	@Id private String chpoi10_document_number;   
	@Id private String chpoi10_amendment_number;			 //Composite PK
	
	private String message_type; 
	private String custom_house_code; 
	private String igm_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_date;
	
	//	FOR NON - DB Field
	@Transient
	private String igm_date_s;
	
	private String line_number; 
	private String sub_line_no; 
	private String bill_of_entry_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date bill_of_entry_date;
	
	//	FOR NON - DB Field
	@Transient
	private String bill_of_entry_date_s;
	
	private String invoice_number; 
	private String item_sr_no_in_invoice; 
	private String item_description_as_declared; 
	private String hs_classification; 
	private String cif_value; 
	private String assessable_value_declared; 
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	/* ********************************************************************
	 * Mapping For OutOfChargeHeader with Composite PK Starts Here
	 * ********************************************************************/
	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="chpoi10_document_number", referencedColumnName="chpoi10_document_number", insertable=false, updatable=false),
			@JoinColumn(name="chpoi10_amendment_number", referencedColumnName="chpoi10_amendment_number", insertable=false, updatable=false)
				})
    private OutOfChargeHdrSTEBean outOfChargeCargoHdrSt;

	
	/* ********************************************************************
	 * Mapping For OutOfChargeHeader with Composite PK Ends Here
	 * ********************************************************************/
	
	public OutOfChargeHdrSTEBean getOutOfChargeCargoHdrSt() {
		return outOfChargeCargoHdrSt;
	}
	public void setOutOfChargeCargoHdrSt(OutOfChargeHdrSTEBean outOfChargeCargoHdrSt) {
		this.outOfChargeCargoHdrSt = outOfChargeCargoHdrSt;
	}
	
	public String getChpoi10_item_srl_no() {
		return chpoi10_item_srl_no;
	}
	
	public void setChpoi10_item_srl_no(String chpoi10_item_srl_no) {
		this.chpoi10_item_srl_no = chpoi10_item_srl_no;
	}
	public String getChpoi10_document_number() {
		return chpoi10_document_number;
	}
	public void setChpoi10_document_number(String chpoi10_document_number) {
		this.chpoi10_document_number = chpoi10_document_number;
	}
	public String getChpoi10_amendment_number() {
		return chpoi10_amendment_number;
	}
	public void setChpoi10_amendment_number(String chpoi10_amendment_number) {
		this.chpoi10_amendment_number = chpoi10_amendment_number;
	}
	public String getMessage_type() {
		return message_type;
	}
	public void setMessage_type(String message_type) {
		this.message_type = message_type;
	}
	public String getCustom_house_code() {
		return custom_house_code;
	}
	public void setCustom_house_code(String custom_house_code) {
		this.custom_house_code = custom_house_code;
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
	public String getLine_number() {
		return line_number;
	}
	public void setLine_number(String line_number) {
		this.line_number = line_number;
	}
	public String getSub_line_no() {
		return sub_line_no;
	}
	public void setSub_line_no(String sub_line_no) {
		this.sub_line_no = sub_line_no;
	}
	public String getBill_of_entry_no() {
		return bill_of_entry_no;
	}
	public void setBill_of_entry_no(String bill_of_entry_no) {
		this.bill_of_entry_no = bill_of_entry_no;
	}
	public Date getBill_of_entry_date() {
		return bill_of_entry_date;
	}
	public void setBill_of_entry_date(Date bill_of_entry_date) {
		this.bill_of_entry_date = bill_of_entry_date;
	}
	public String getInvoice_number() {
		return invoice_number;
	}
	public void setInvoice_number(String invoice_number) {
		this.invoice_number = invoice_number;
	}
	public String getItem_sr_no_in_invoice() {
		return item_sr_no_in_invoice;
	}
	public void setItem_sr_no_in_invoice(String item_sr_no_in_invoice) {
		this.item_sr_no_in_invoice = item_sr_no_in_invoice;
	}
	public String getItem_description_as_declared() {
		return item_description_as_declared;
	}
	public void setItem_description_as_declared(String item_description_as_declared) {
		this.item_description_as_declared = item_description_as_declared;
	}
	public String getHs_classification() {
		return hs_classification;
	}
	public void setHs_classification(String hs_classification) {
		this.hs_classification = hs_classification;
	}
	public String getCif_value() {
		return cif_value;
	}
	public void setCif_value(String cif_value) {
		this.cif_value = cif_value;
	}
	public String getAssessable_value_declared() {
		return assessable_value_declared;
	}
	public void setAssessable_value_declared(String assessable_value_declared) {
		this.assessable_value_declared = assessable_value_declared;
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
	public String getIgm_date_s() {
		return ModelUtil.dateYYYYToString(this.igm_date);
	}
	public void setIgm_date_s(String igm_date_s) {
		this.igm_date = ModelUtil.stringToDateYYYY(igm_date_s);
	}
	public String getBill_of_entry_date_s() {
		return ModelUtil.dateYYYYToString(this.bill_of_entry_date);
	}
	public void setBill_of_entry_date_s(String bill_of_entry_date_s) {
		this.bill_of_entry_date = ModelUtil.stringToDateYYYY(bill_of_entry_date_s);
	}
}
