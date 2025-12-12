/*********************************************************************
*
* File Name:				ShippingBillHdrSTEBean.java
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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import model.portOperation.application.shippingBill.CHPOE05Payload.Shippingbill.Sbmaster;
import model.portOperation.application.shippingBill.CHPOE05Payload.Shippingbill.Sbmaster.Sbitem;
import model.util.IAuditEBean;

@Entity
@IdClass(ShippingBillHdrSTPK.class)
@Table(name="PO_TH_CHPOE05_SB_PCS_ST")
public class ShippingBillHdrSTEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String chpoe05_document_number, chpoe05_ammend_number; /* Composite PK. */
	
	private String message_type;
	private String site_id;
	private String sb_no;
	
	@Temporal(TemporalType.DATE)
	private Date sb_date;
	
	private String nature_of_cargo;
	private String gross_quantity;
	private String unit_of_quantity;
	private String total_fob_value;
	private String total_no_of_pkgs;
	private String port_of_destination;
	private String port_of_origin;
	private String iec;
	private String exporter_name;
	private String address1;
	private String address2;
	private String city;
	private String pin_code;
	private String cha_no;
	private String marks_numbers;
	private String status_flag;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	
	private String sb_closure;
	private String sb_activity;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;

	ShippingBillHdrSTEBean()
	{		
	}
	
	ShippingBillHdrSTEBean(Sbmaster sbMaster)
	{
		/* Set Default value as instructed by Subhabrata Da. - Start */
		this.setChpoe05_document_number("PCS");
		this.setChpoe05_ammend_number("0");
		/* Set Default value - End */
		
		this.setMessage_type(sbMaster.getMessageType());
		
		this.setSite_id(sbMaster.getSiteID());
		this.setSb_no(sbMaster.getSBNO());
		
		String sbDate = sbMaster.getSBDate(); // sb Date
		
		this.setNature_of_cargo(sbMaster.getNatureOfCargo());
		this.setGross_quantity(sbMaster.getGrossQuantity());
		this.setUnit_of_quantity(sbMaster.getUnitOfQuantity());
		
		this.setTotal_fob_value(sbMaster.getTotalFOBValue());
		this.setTotal_no_of_pkgs(sbMaster.getTotalNoofPkgs());
		this.setPort_of_destination(sbMaster.getPortOfDestination());
		this.setPort_of_origin(sbMaster.getPortOfOrigin());
		this.setIec(sbMaster.getIEC());
		this.setExporter_name(sbMaster.getExporterName());
		this.setAddress1(sbMaster.getAddress1());
		//this.setAddress2(sbMaster.getAddress2());
		this.setCity(sbMaster.getCity());
		this.setPin_code(sbMaster.getPINCode());
		
		this.setCha_no(sbMaster.getCHANO());
		//this.setMarks_numbers(sbMaster.getMarksAndNumbers());
		this.setStatus_flag("S");
		
		//Added By Nivedita
		ArrayList<ShippingBillDetailSTEBean> detailListToPersist = new ArrayList<ShippingBillDetailSTEBean>();
		if(sbMaster.getSbitem().size() != 0){
			
			for(int i = 0;i<sbMaster.getSbitem().size();i++ ){
				
				ShippingBillDetailSTEBean shippingBillDetailSTEBean = new ShippingBillDetailSTEBean();
				
				int counter = i+1;
				Sbitem sbitem = sbMaster.getSbitem().get(i);
				
				shippingBillDetailSTEBean.setChpoe05_ammend_number("0");
				shippingBillDetailSTEBean.setChpoe05_document_number("PCS");
				shippingBillDetailSTEBean.setChpoe05_item_srlno(String.valueOf(counter));
				
				shippingBillDetailSTEBean.setMessage_type(sbitem.getMessageType());
				shippingBillDetailSTEBean.setInvoice_serial_number(sbitem.getInvoiceSerialNumber());
				shippingBillDetailSTEBean.setItem_no(sbitem.getItemNo());
				shippingBillDetailSTEBean.setItc_hs(sbitem.getITC());
				shippingBillDetailSTEBean.setItem_description(sbitem.getItemdescription());
				shippingBillDetailSTEBean.setQuantity(sbitem.getQuantity());
				shippingBillDetailSTEBean.setUnit_of_measurement(sbitem.getUnitofMeasurement());
				shippingBillDetailSTEBean.setFob_value(sbitem.getFOBValue());
				
				shippingBillDetailSTEBean.setModified_by(this.getModified_by());
				shippingBillDetailSTEBean.setModified_on(this.getModified_on());
				shippingBillDetailSTEBean.setCreated_by(this.getCreated_by());
				shippingBillDetailSTEBean.setCreated_on(this.getCreated_on());
				
				detailListToPersist.add(shippingBillDetailSTEBean);
			}
			this.setShippingBillDetailSTEBean(detailListToPersist);
		}
	//Added By Nivedita
		
	}
	
	
	/* *****************************************
	 * Detail Part 
	 * *****************************************/

	// Detail
	@OneToMany(mappedBy="shippingBillHdrSTEBean",cascade=CascadeType.ALL)
	private List<ShippingBillDetailSTEBean> shippingBillDetailSTEBean;
	
	
	/* *****************************************
	 * Detail Part 
	 * *****************************************/
	
	
	public String getChpoe05_document_number() {
		return chpoe05_document_number;
	}

	public List<ShippingBillDetailSTEBean> getShippingBillDetailSTEBean() {
		return shippingBillDetailSTEBean;
	}

	public void setShippingBillDetailSTEBean(
			List<ShippingBillDetailSTEBean> shippingBillDetailSTEBean) {
		this.shippingBillDetailSTEBean = shippingBillDetailSTEBean;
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

	public String getSite_id() {
		return site_id;
	}

	public void setSite_id(String site_id) {
		this.site_id = site_id;
	}

	public String getSb_no() {
		return sb_no;
	}

	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}

	public Date getSb_date() {
		return sb_date;
	}

	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}

	public String getNature_of_cargo() {
		return nature_of_cargo;
	}

	public void setNature_of_cargo(String nature_of_cargo) {
		this.nature_of_cargo = nature_of_cargo;
	}

	public String getGross_quantity() {
		return gross_quantity;
	}

	public void setGross_quantity(String gross_quantity) {
		this.gross_quantity = gross_quantity;
	}

	public String getUnit_of_quantity() {
		return unit_of_quantity;
	}

	public void setUnit_of_quantity(String unit_of_quantity) {
		this.unit_of_quantity = unit_of_quantity;
	}

	public String getTotal_fob_value() {
		return total_fob_value;
	}

	public void setTotal_fob_value(String total_fob_value) {
		this.total_fob_value = total_fob_value;
	}

	public String getTotal_no_of_pkgs() {
		return total_no_of_pkgs;
	}

	public void setTotal_no_of_pkgs(String total_no_of_pkgs) {
		this.total_no_of_pkgs = total_no_of_pkgs;
	}

	public String getPort_of_destination() {
		return port_of_destination;
	}

	public void setPort_of_destination(String port_of_destination) {
		this.port_of_destination = port_of_destination;
	}

	public String getPort_of_origin() {
		return port_of_origin;
	}

	public void setPort_of_origin(String port_of_origin) {
		this.port_of_origin = port_of_origin;
	}

	public String getIec() {
		return iec;
	}

	public void setIec(String iec) {
		this.iec = iec;
	}

	public String getExporter_name() {
		return exporter_name;
	}

	public void setExporter_name(String exporter_name) {
		this.exporter_name = exporter_name;
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getPin_code() {
		return pin_code;
	}

	public void setPin_code(String pin_code) {
		this.pin_code = pin_code;
	}

	public String getCha_no() {
		return cha_no;
	}

	public void setCha_no(String cha_no) {
		this.cha_no = cha_no;
	}

	public String getMarks_numbers() {
		return marks_numbers;
	}

	public void setMarks_numbers(String marks_numbers) {
		this.marks_numbers = marks_numbers;
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}

	public Date getPcs_client_time() {
		return pcs_client_time;
	}

	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}

	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}

	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}

	public String getSb_closure() {
		return sb_closure;
	}

	public void setSb_closure(String sb_closure) {
		this.sb_closure = sb_closure;
	}

	public String getSb_activity() {
		return sb_activity;
	}

	public void setSb_activity(String sb_activity) {
		this.sb_activity = sb_activity;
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
}
