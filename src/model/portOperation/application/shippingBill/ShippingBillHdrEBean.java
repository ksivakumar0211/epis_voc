/*********************************************************************
*
* File Name:				ShippingBillHdrEBean.java
* Date of Creation:		    13-JUL-2012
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

import java.io.File;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;


@Entity
@IdClass(ShippingBillHdrPK.class)
@Table(name="PO_TH_CHPOE05_SB_PCS")
public class ShippingBillHdrEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String chpoe05_document_number, chpoe05_ammend_number; /* Composite PK */
	
	private String message_type;
	private String site_id;
	private String sb_no;
	
	@Temporal(TemporalType.DATE)
	private Date sb_date;
	// NON - DB Field
	@Transient
	String sb_date_s;
	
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

	// NON - DB Field
	@Transient
	private String statusFlagDesc,unitOfQuantityDesc,portOfDestinationDesc,portOfOriginDesc,iecName;
	
	/* NON - DB Field for XML FILE UPLOAD - Start */
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	/* NON - DB Field for XML FILE UPLOAD - Start */
	
	/* *****************************************
	 * Detail Part 
	 * *****************************************/

	// Detail
	@OneToMany(mappedBy="shippingBillHdrEBean",cascade=CascadeType.ALL)
	private List<ShippingBillDetailEBean> shippingBillDetails;
	
	
	/* *****************************************
	 * Detail Part 
	 * *****************************************/
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="unit_of_quantity",insertable=false,updatable=false)
	private ShippingBillUOMViewEBean shippingBillUOMViewEBean;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="port_of_destination",insertable=false,updatable=false)
	private PortEBean portEBeanForPortOfDestination;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="port_of_origin",insertable=false,updatable=false)
	private PortEBean portEBeanForPortOfOrigin;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="iec",insertable=false,updatable=false)
	private AgentRegistrationEBean agentRegistrationEBean;
		
	
	public String getChpoe05_document_number() {
		return chpoe05_document_number;
	}

	public void setChpoe05_document_number(String chpoe05_document_number) {
		this.chpoe05_document_number = chpoe05_document_number.trim();
	}

	public String getChpoe05_ammend_number() {
		return chpoe05_ammend_number;
	}

	public void setChpoe05_ammend_number(String chpoe05_ammend_number) {
		this.chpoe05_ammend_number = chpoe05_ammend_number.trim();
	}

	public String getMessage_type() {
		return message_type;
	}

	public void setMessage_type(String message_type) {
		this.message_type = message_type.trim();
	}

	public String getSite_id() {
		return site_id;
	}

	public void setSite_id(String site_id) {
		this.site_id = site_id.trim();
	}

	public String getSb_no() {
		return sb_no;
	}

	public void setSb_no(String sb_no) {
		this.sb_no = sb_no.trim();
	}

	public Date getSb_date() {
		return sb_date;
	}

	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}

	public String getSb_date_s() {
		return ModelUtil.dateYYYYToString(this.sb_date);
//		return sb_date_s;
	}

	public void setSb_date_s(String sb_date_s) {
		this.sb_date = ModelUtil.stringToDateYYYY(sb_date_s);
		this.sb_date_s = sb_date_s;
	}

	public String getNature_of_cargo() {
		return nature_of_cargo;
	}

	public void setNature_of_cargo(String nature_of_cargo) {
		this.nature_of_cargo = nature_of_cargo.trim();
	}

	public String getGross_quantity() {
		return gross_quantity;
	}

	public void setGross_quantity(String gross_quantity) {
		this.gross_quantity = gross_quantity.trim();
	}

	public String getUnit_of_quantity() {
		return unit_of_quantity;
	}

	public void setUnit_of_quantity(String unit_of_quantity) {
		this.unit_of_quantity = unit_of_quantity.trim();
	}

	public String getTotal_fob_value() {
		return total_fob_value;
	}

	public void setTotal_fob_value(String total_fob_value) {
		this.total_fob_value = total_fob_value.trim();
	}

	public String getTotal_no_of_pkgs() {
		return total_no_of_pkgs;
	}

	public void setTotal_no_of_pkgs(String total_no_of_pkgs) {
		this.total_no_of_pkgs = total_no_of_pkgs.trim();
	}

	public String getPort_of_destination() {
		return port_of_destination;
	}

	public void setPort_of_destination(String port_of_destination) {
		this.port_of_destination = port_of_destination.trim();
	}

	public String getPort_of_origin() {
		return port_of_origin;
	}

	public void setPort_of_origin(String port_of_origin) {
		this.port_of_origin = port_of_origin.trim();
	}

	public String getIec() {
		return iec;
	}

	public void setIec(String iec) {
		this.iec = iec.trim();
	}

	public String getExporter_name() {
		return exporter_name;
	}

	public void setExporter_name(String exporter_name) {
		this.exporter_name = exporter_name.trim();
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1.trim();
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2.trim();
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city.trim();
	}

	public String getPin_code() {
		return pin_code;
	}

	public void setPin_code(String pin_code) {
		this.pin_code = pin_code.trim();
	}

	public String getCha_no() {
		return cha_no;
	}

	public void setCha_no(String cha_no) {
		this.cha_no = cha_no.trim();
	}

	public String getMarks_numbers() {
		return marks_numbers;
	}

	public void setMarks_numbers(String marks_numbers) {
		this.marks_numbers = marks_numbers.trim();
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
		this.sb_closure = sb_closure.trim();
	}

	public String getSb_activity() {
		return sb_activity;
	}

	public void setSb_activity(String sb_activity) {
		this.sb_activity = sb_activity.trim();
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

	public String getStatusFlagDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";
			else if(this.status_flag.equals("S"))
				return "Submit";
			else
				return "...";
		}
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public String getUnitOfQuantityDesc() {
		if(this.shippingBillUOMViewEBean != null)
		{
			return this.shippingBillUOMViewEBean.getUom_desc();
		}
		return unitOfQuantityDesc;
	}

	public void setUnitOfQuantityDesc(String unitOfQuantityDesc) {
		this.unitOfQuantityDesc = unitOfQuantityDesc;
	}

	public String getPortOfDestinationDesc() {
		if(this.portEBeanForPortOfDestination != null)
		{
			return this.portEBeanForPortOfDestination.getPort_nm();
		}
		return portOfDestinationDesc;
	}

	public void setPortOfDestinationDesc(String portOfDestinationDesc) {
		this.portOfDestinationDesc = portOfDestinationDesc;
	}

	public String getPortOfOriginDesc() {
		if(this.portEBeanForPortOfOrigin != null)
		{
			return this.portEBeanForPortOfOrigin.getPort_nm();
		}
		return portOfOriginDesc;
	}

	public void setPortOfOriginDesc(String portOfOriginDesc) {
		this.portOfOriginDesc = portOfOriginDesc;
	}

	public String getIecName() {
		if(this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return iecName;
	}

	public void setIecName(String iecName) {
		this.iecName = iecName;
	}

	public List<ShippingBillDetailEBean> getShippingBillDetails() {
		return shippingBillDetails;
	}

	public void setShippingBillDetails(
			List<ShippingBillDetailEBean> shippingBillDetails) {
		this.shippingBillDetails = shippingBillDetails;
	}

	public ShippingBillUOMViewEBean getShippingBillUOMViewEBean() {
		return shippingBillUOMViewEBean;
	}

	public void setShippingBillUOMViewEBean(
			ShippingBillUOMViewEBean shippingBillUOMViewEBean) {
		this.shippingBillUOMViewEBean = shippingBillUOMViewEBean;
	}

	public PortEBean getPortEBeanForPortOfDestination() {
		return portEBeanForPortOfDestination;
	}

	public void setPortEBeanForPortOfDestination(
			PortEBean portEBeanForPortOfDestination) {
		this.portEBeanForPortOfDestination = portEBeanForPortOfDestination;
	}

	public PortEBean getPortEBeanForPortOfOrigin() {
		return portEBeanForPortOfOrigin;
	}

	public void setPortEBeanForPortOfOrigin(PortEBean portEBeanForPortOfOrigin) {
		this.portEBeanForPortOfOrigin = portEBeanForPortOfOrigin;
	}

	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}

	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}

	public String getXmlPath_msg() {
		return xmlPath_msg;
	}

	public void setXmlPath_msg(String xmlPath_msg) {
		this.xmlPath_msg = xmlPath_msg;
	}

	public File getXmlPath() {
		return xmlPath;
	}

	public void setXmlPath(File xmlPath) {
		this.xmlPath = xmlPath;
	}

	public String getXmlPathContentType() {
		return xmlPathContentType;
	}

	public void setXmlPathContentType(String xmlPathContentType) {
		this.xmlPathContentType = xmlPathContentType;
	}

	public String getXmlPathFileName() {
		return xmlPathFileName;
	}

	public void setXmlPathFileName(String xmlPathFileName) {
		this.xmlPathFileName = xmlPathFileName;
	}

	public String getXmlPath_file() {
		return xmlPath_file;
	}

	public void setXmlPath_file(String xmlPath_file) {
		this.xmlPath_file = xmlPath_file;
	}
	
}
