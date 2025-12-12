/*********************************************************************
*
* File Name:				ShippingBillDetailSTEBean.java
* Date of Creation:		    30-AUG-2012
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

package model.portOperation.application.shippingBill;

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

import model.util.IAuditEBean;

@Entity
@IdClass(ShippingBillDetailSTPK.class)
@Table(name="PO_TD_CHPOE05_SB_PCS_ST")
public class ShippingBillDetailSTEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String chpoe05_item_srlno, chpoe05_document_number, chpoe05_ammend_number; /* Composite PK. */
	
	private String message_type;
	private String invoice_serial_number;
	private String item_no;
	private String itc_hs;
	private String item_description;
	private String quantity;
	private String unit_of_measurement;
	private String fob_value;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="chpoe05_document_number", referencedColumnName="chpoe05_document_number", insertable=false, updatable=false),
			@JoinColumn(name="chpoe05_ammend_number", referencedColumnName="chpoe05_ammend_number", insertable=false, updatable=false)
				})
    private ShippingBillHdrSTEBean shippingBillHdrSTEBean;
	
	
	
	public String getChpoe05_item_srlno() {
		return chpoe05_item_srlno;
	}
	public void setChpoe05_item_srlno(String chpoe05_item_srlno) {
		this.chpoe05_item_srlno = chpoe05_item_srlno;
	}
	public String getChpoe05_document_number() {
		return chpoe05_document_number;
	}
	public void setChpoe05_document_number(String chpoe05_document_number) {
		this.chpoe05_document_number = chpoe05_document_number;
	}
	public String getChpoe05_ammend_number() {
		return chpoe05_ammend_number;
	}
	public void setChpoe05_ammend_number(String chpoe05_ammend_number) {
		this.chpoe05_ammend_number = chpoe05_ammend_number;
	}
	public String getMessage_type() {
		return message_type;
	}
	public void setMessage_type(String message_type) {
		this.message_type = message_type;
	}
	public String getInvoice_serial_number() {
		return invoice_serial_number;
	}
	public void setInvoice_serial_number(String invoice_serial_number) {
		this.invoice_serial_number = invoice_serial_number;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	public String getItc_hs() {
		return itc_hs;
	}
	public void setItc_hs(String itc_hs) {
		this.itc_hs = itc_hs;
	}
	public String getItem_description() {
		return item_description;
	}
	public void setItem_description(String item_description) {
		this.item_description = item_description;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	public String getUnit_of_measurement() {
		return unit_of_measurement;
	}
	public void setUnit_of_measurement(String unit_of_measurement) {
		this.unit_of_measurement = unit_of_measurement;
	}
	public String getFob_value() {
		return fob_value;
	}
	public void setFob_value(String fob_value) {
		this.fob_value = fob_value;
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
}
