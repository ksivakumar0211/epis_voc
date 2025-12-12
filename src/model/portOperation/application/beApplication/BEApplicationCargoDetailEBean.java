/*********************************************************************
*
* File Name:				BEApplicationCargoDetailEBean.java
* Date of Creation:		    14-MAY-2012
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

package model.portOperation.application.beApplication;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumns;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderEBean;
import model.portOperation.master.containerISOCode.ContainerISOCodeEBean;
import model.portOperation.master.pcsPackageType.PCSPackageTypeEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@IdClass(BEApplicationCargoDetailPK.class)
@Table(name="PO_TD_CHPOI09_BE_ITEM_PCS") 

public class BEApplicationCargoDetailEBean implements IAuditEBean, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	private String chpoi09_item_srl_no;//PK
	@Id
	private String chpoi09_document_number;//PK
	@Id
	private String chpoi09_amendment_number;//PK
	private String message_type;
	private String custom_house_code;
	private String igm_no;
	 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_date;
	
//	FOR NON - DB Field
	
	@Transient
	private String igm_date_s;
	
	private String line_no;
	private String sub_line_no;
	private String bl_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date bl_date;
	
//	FOR NON - DB Field
	
	@Transient
	private String bl_date_s;
	
	private String invoice_no;
	

	private String item_sr_no_in_invoice;
	

	
	private String item_desc_as_decl;
	private String hs_classification;
	private String cif_value;
	private String assessable_value_dec;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
		
	
	/* ********************************************************************
	 * Mapping For BEApplicationHdr with Composite PK Starts Here
	 * ********************************************************************/
	
	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="chpoi09_document_number", referencedColumnName="chpoi09_document_number", insertable=false, updatable=false),
			@JoinColumn(name="chpoi09_amendment_number", referencedColumnName="chpoi09_amendment_number", insertable=false, updatable=false)
				})
    private BEApplicationHdrEBean beApplicationHdr;

	
	/* ********************************************************************
	 * Mapping For BEApplicationHdr with Composite PK Ends Here
	 * ********************************************************************/
	
	public BEApplicationHdrEBean getBEApplicationHdr() {
		return beApplicationHdr;
	}
	public void setBEApplicationEBean(BEApplicationHdrEBean beApplicationHdr) {
		this.beApplicationHdr = beApplicationHdr;
	}
	public String getChpoi09_item_srl_no() {
		return chpoi09_item_srl_no;
	}
	public void setChpoi09_item_srl_no(String chpoi09_item_srl_no) {
		this.chpoi09_item_srl_no = chpoi09_item_srl_no;
	}
	public String getChpoi09_document_number() {
		return chpoi09_document_number;
	}
	public void setChpoi09_document_number(String chpoi09_document_number) {
		this.chpoi09_document_number = chpoi09_document_number;
	}
	public String getChpoi09_amendment_number() {
		return chpoi09_amendment_number;
	}
	public void setChpoi09_amendment_number(String chpoi09_amendment_number) {
		this.chpoi09_amendment_number = chpoi09_amendment_number;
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
	public String getIgm_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.igm_date);
	}

	public void setIgm_date_s(String igm_date_s) {
		this.igm_date = ModelUtil.stringToDateTimeYYYY(igm_date_s);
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
	public String getBl_no() {
		return bl_no;
	}
	public void setBl_no(String bl_no) {
		this.bl_no = bl_no;
	}
	public Date getBl_date() {
		return bl_date;
	}
	public void setBl_date(Date bl_date) {
		this.bl_date = bl_date;
	}
	public String getBl_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.bl_date);
	}

	public void setBl_date_s(String bl_date_s) {
		this.bl_date = ModelUtil.stringToDateTimeYYYY(bl_date_s);
	}

	public String getInvoice_no() {
		return invoice_no;
	}
	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}
	
	public String getItem_desc_as_decl() {
		return item_desc_as_decl;
	}
	public void setItem_desc_as_decl(String item_desc_as_decl) {
		this.item_desc_as_decl = item_desc_as_decl;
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
	public String getAssessable_value_dec() {
		return assessable_value_dec;
	}
	public void setAssessable_value_dec(String assessable_value_dec) {
		this.assessable_value_dec = assessable_value_dec;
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
	public BEApplicationHdrEBean getBeApplicationHdr() {
		return beApplicationHdr;
	}
	public void setBeApplicationHdr(BEApplicationHdrEBean beApplicationHdr) {
		this.beApplicationHdr = beApplicationHdr;
	}
	public String getItem_sr_no_in_invoice() {
		return item_sr_no_in_invoice;
	}
	public void setItem_sr_no_in_invoice(String item_sr_no_in_invoice) {
		this.item_sr_no_in_invoice = item_sr_no_in_invoice;
	}
	
	
	
	
	
	
}
