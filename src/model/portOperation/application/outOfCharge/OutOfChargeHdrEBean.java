/*********************************************************************
*
* File Name:				OutOfChargeHdrEBean.java
* Date of Creation:		    11-MAY-2012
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

package model.portOperation.application.outOfCharge;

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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;


@Entity
@IdClass(OutOfChargeHdrPK.class)
@Table(name="PO_TH_CHPOI10_OOC_PCS") 

public class OutOfChargeHdrEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String chpoi10_document_number;
	@Id private String chpoi10_amendment_number;   //Composite PK
	
	private String sender_qualifier; 
	private String sender_id; 
	private String receiver_id_qualifier; 
	private String receiver_id; 
	private String version_number; 
	private String test_production_flag; 
	private String message_id; 
	private String control_number; 
	private String sent_date; 
	private String sent_time; 
	private String chpoi03_common_ref_number; 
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
	
	private String document_type; 
	private String ie_code; 
	private String importer_name; 
	private String importer_address; 
	private String importer_city; 
	private String pin_code; 
	private String cha_code; 
	private String out_of_charge_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date out_of_charge_date;
	
	//	FOR NON - DB Field
	@Transient
	private String out_of_charge_date_s;
	
	private String out_of_charge_type; 
	private String nature_of_cargo; 
	private String quantity_out_of_charged; 
	private String unit_of_quantity; 
	private String number_of_packages; 
	private String country_of_origin; 
	private String assessable_value; 
	private String cif_value; 
	private String total_customs_duty_paid; 
	private String hss_iec; 
	private String hss_importer_name; 
	private String hss_importer_address; 
	private String hss_importer_address_2; 
	private String hss_importer_city; 
	private String hss_importer_pin; 

	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time; 
	
	//	FOR NON - DB Field
	@Transient
	private String pcs_client_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	
	//	FOR NON - DB Field
	@Transient
	private String msg_trailer_date_s;
	
	private String status_flag; 
	private String zone_id; 
	private String ooc_closure; 
	private String ooc_activity;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	////A new field added on 09.12.2013 according to the Tender Line Item given by Subhabrata da.
	private String cargo_ownership_change; 		
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	
	@Transient
	private String statusFlagDesc;
	
	//This Transient Field Has been used against CHA Code LOV
	@Transient
	private String agNameDesc,pcsPartyCodeDesc;
	//This Transient Field Has been used against IE Code LOV
	@Transient
	private String agNmDesc,pcsPartyCodeDesc2;
	//This Transient Field Has been used against HSS-IE Code LOV
	@Transient
	private String agentNameDesc,pcsPartyCodeDesc3;
	//This Transient Field Has been used against Unit of Quantity LOV
	@Transient
	private String uomDesc;
	
	/* ***************************************************
	 * Mapping for OutOfChargeCargoDtl Starts Here
	 * ***************************************************/
	
	@OneToMany(mappedBy="outOfChargeCargoHdr",cascade=CascadeType.ALL)
	private List<OutOfChargeCargoDtlEBean> outOfChargeCargoDtl;	
	
	/* ****************************************************
	 * Mapping for OutOfChargeCargoDtl Ends Here
	 * ****************************************************/
	
	public List<OutOfChargeCargoDtlEBean> getOutOfChargeCargoDtl() {
		return outOfChargeCargoDtl;
	}
	public void setOutOfChargeCargoDtl(List<OutOfChargeCargoDtlEBean> outOfChargeCargoDtl) {
		this.outOfChargeCargoDtl = outOfChargeCargoDtl;
	}
	
	/* ***************************************************
	 * Mapping for OutOfChargeContainerDtl Starts Here
	 * ***************************************************/
	
	@OneToMany(mappedBy="outOfChargeContHdr",cascade=CascadeType.ALL)
	private List<OutOfChargeContainerDtlEBean> outOfChargeContDtl;	
	
	/* ****************************************************
	 * Mapping for OutOfChargeContainerDtl Ends Here
	 * ****************************************************/
	
	public List<OutOfChargeContainerDtlEBean> getOutOfChargeContDtl() {
		return outOfChargeContDtl;
	}
	public void setOutOfChargeContDtl(
			List<OutOfChargeContainerDtlEBean> outOfChargeContDtl) {
		this.outOfChargeContDtl = outOfChargeContDtl;
	}
	/* ***********************************************************************
	 * Mapping for LOV Starts Here
	 * ***********************************************************************/
	//LOV for CHA Code LOV
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cha_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agRegEBean;
	
	//LOV for IE Code LOV
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ie_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agRegistrationEBean;
	
	//LOV for HSS-IE Code LOV
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "hss_iec", insertable = false, updatable = false)
	private AgentRegistrationEBean agRegistEBean;
	
	//LOV for Unit of Quantity LOV
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "unit_of_quantity", insertable = false, updatable = false)
	private UOMEBean uomEBean;
		
	/* ***********************************************************************
	 * Mapping for LOV Ends Here
	 * ***********************************************************************/
	
	public AgentRegistrationEBean getAgRegEBean() {
		return agRegEBean;
	}
	public void setAgRegEBean(AgentRegistrationEBean agRegEBean) {
		this.agRegEBean = agRegEBean;
	}
	public AgentRegistrationEBean getAgRegistrationEBean() {
		return agRegistrationEBean;
	}
	public void setAgRegistrationEBean(AgentRegistrationEBean agRegistrationEBean) {
		this.agRegistrationEBean = agRegistrationEBean;
	}
	public UOMEBean getUomEBean() {
		return uomEBean;
	}
	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}
	public String getStatusFlagDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";
			else
				if(this.status_flag.equals("S"))
					return "Submit";
				else
					return "...";
		}
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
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
	public String getSender_qualifier() {
		return sender_qualifier;
	}
	public void setSender_qualifier(String sender_qualifier) {
		this.sender_qualifier = sender_qualifier;
	}
	public String getSender_id() {
		return sender_id;
	}
	public void setSender_id(String sender_id) {
		this.sender_id = sender_id;
	}
	public String getReceiver_id_qualifier() {
		return receiver_id_qualifier;
	}
	public void setReceiver_id_qualifier(String receiver_id_qualifier) {
		this.receiver_id_qualifier = receiver_id_qualifier;
	}
	public String getReceiver_id() {
		return receiver_id;
	}
	public void setReceiver_id(String receiver_id) {
		this.receiver_id = receiver_id;
	}
	public String getVersion_number() {
		return version_number;
	}
	public void setVersion_number(String version_number) {
		this.version_number = version_number;
	}
	public String getTest_production_flag() {
		return test_production_flag;
	}
	public void setTest_production_flag(String test_production_flag) {
		this.test_production_flag = test_production_flag;
	}
	public String getMessage_id() {
		return message_id;
	}
	public void setMessage_id(String message_id) {
		this.message_id = message_id;
	}
	public String getControl_number() {
		return control_number;
	}
	public void setControl_number(String control_number) {
		this.control_number = control_number;
	}
	public String getSent_date() {
		return sent_date;
	}
	public void setSent_date(String sent_date) {
		this.sent_date = sent_date;
	}
	public String getSent_time() {
		return sent_time;
	}
	public void setSent_time(String sent_time) {
		this.sent_time = sent_time;
	}
	public String getChpoi03_common_ref_number() {
		return chpoi03_common_ref_number;
	}
	public void setChpoi03_common_ref_number(String chpoi03_common_ref_number) {
		this.chpoi03_common_ref_number = chpoi03_common_ref_number;
	}
	public String getMessage_type() {
		return message_type;
	}
	public void setMessage_type(String message_type) {
		this.message_type = message_type;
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
	public String getDocument_type() {
		return document_type;
	}
	public void setDocument_type(String document_type) {
		this.document_type = document_type;
	}
	public String getIe_code() {
		return ie_code;
	}
	public void setIe_code(String ie_code) {
		this.ie_code = ie_code;
	}
	public String getImporter_name() {
		return importer_name;
	}
	public void setImporter_name(String importer_name) {
		this.importer_name = importer_name;
	}
	public String getImporter_address() {
		return importer_address;
	}
	public void setImporter_address(String importer_address) {
		this.importer_address = importer_address;
	}
	public String getImporter_city() {
		return importer_city;
	}
	public void setImporter_city(String importer_city) {
		this.importer_city = importer_city;
	}
	public String getPin_code() {
		return pin_code;
	}
	public void setPin_code(String pin_code) {
		this.pin_code = pin_code;
	}
	public String getCha_code() {
		return cha_code;
	}
	public void setCha_code(String cha_code) {
		this.cha_code = cha_code;
	}
	public String getOut_of_charge_no() {
		return out_of_charge_no;
	}
	public void setOut_of_charge_no(String out_of_charge_no) {
		this.out_of_charge_no = out_of_charge_no;
	}
	public Date getOut_of_charge_date() {
		return out_of_charge_date;
	}
	public void setOut_of_charge_date(Date out_of_charge_date) {
		this.out_of_charge_date = out_of_charge_date;
	}
	public String getOut_of_charge_type() {
		return out_of_charge_type;
	}
	public void setOut_of_charge_type(String out_of_charge_type) {
		this.out_of_charge_type = out_of_charge_type;
	}
	public String getNature_of_cargo() {
		return nature_of_cargo;
	}
	public void setNature_of_cargo(String nature_of_cargo) {
		this.nature_of_cargo = nature_of_cargo;
	}
	public String getQuantity_out_of_charged() {
		return quantity_out_of_charged;
	}
	public void setQuantity_out_of_charged(String quantity_out_of_charged) {
		this.quantity_out_of_charged = quantity_out_of_charged;
	}
	public String getUnit_of_quantity() {
		return unit_of_quantity;
	}
	public void setUnit_of_quantity(String unit_of_quantity) {
		this.unit_of_quantity = unit_of_quantity;
	}
	public String getNumber_of_packages() {
		return number_of_packages;
	}
	public void setNumber_of_packages(String number_of_packages) {
		this.number_of_packages = number_of_packages;
	}
	public String getCountry_of_origin() {
		return country_of_origin;
	}
	public void setCountry_of_origin(String country_of_origin) {
		this.country_of_origin = country_of_origin;
	}
	public String getAssessable_value() {
		return assessable_value;
	}
	public void setAssessable_value(String assessable_value) {
		this.assessable_value = assessable_value;
	}
	public String getCif_value() {
		return cif_value;
	}
	public void setCif_value(String cif_value) {
		this.cif_value = cif_value;
	}
	public String getTotal_customs_duty_paid() {
		return total_customs_duty_paid;
	}
	public void setTotal_customs_duty_paid(String total_customs_duty_paid) {
		this.total_customs_duty_paid = total_customs_duty_paid;
	}
	public String getHss_iec() {
		return hss_iec;
	}
	public void setHss_iec(String hss_iec) {
		this.hss_iec = hss_iec;
	}
	public String getHss_importer_name() {
		return hss_importer_name;
	}
	public void setHss_importer_name(String hss_importer_name) {
		this.hss_importer_name = hss_importer_name;
	}
	public String getHss_importer_address() {
		return hss_importer_address;
	}
	public void setHss_importer_address(String hss_importer_address) {
		this.hss_importer_address = hss_importer_address;
	}
	public String getHss_importer_address_2() {
		return hss_importer_address_2;
	}
	public void setHss_importer_address_2(String hss_importer_address_2) {
		this.hss_importer_address_2 = hss_importer_address_2;
	}
	public String getHss_importer_city() {
		return hss_importer_city;
	}
	public void setHss_importer_city(String hss_importer_city) {
		this.hss_importer_city = hss_importer_city;
	}
	public String getHss_importer_pin() {
		return hss_importer_pin;
	}
	public void setHss_importer_pin(String hss_importer_pin) {
		this.hss_importer_pin = hss_importer_pin;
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
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getOoc_closure() {
		return ooc_closure;
	}
	public void setOoc_closure(String ooc_closure) {
		this.ooc_closure = ooc_closure;
	}
	public String getOoc_activity() {
		return ooc_activity;
	}
	public void setOoc_activity(String ooc_activity) {
		this.ooc_activity = ooc_activity;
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
	public String getCustom_house_code() {
		return custom_house_code;
	}
	public void setCustom_house_code(String custom_house_code) {
		this.custom_house_code = custom_house_code;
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
	public String getOut_of_charge_date_s() {
		return ModelUtil.dateYYYYToString(this.out_of_charge_date);
	}
	public void setOut_of_charge_date_s(String out_of_charge_date_s) {
		this.out_of_charge_date = ModelUtil.stringToDateYYYY(out_of_charge_date_s);
	}
	public String getPcs_client_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.pcs_client_time);
	}
	public void setPcs_client_time_s(String pcs_client_time_s) {
		this.pcs_client_time = ModelUtil.stringToDateTimeYYYY(pcs_client_time_s);
	}
	public String getMsg_trailer_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.msg_trailer_date);
	}
	public void setMsg_trailer_date_s(String msg_trailer_date_s) {
		this.msg_trailer_date = ModelUtil.stringToDateTimeYYYY(msg_trailer_date_s);
	}
	public String getAgNameDesc() {
		if(this.agRegEBean != null)
		{
			return this.agRegEBean.getAgent_nm();
		}
		return agNameDesc;
	}
	public void setAgNameDesc(String agNameDesc) {
		this.agNameDesc = agNameDesc;
	}
	public String getPcsPartyCodeDesc() {
		if(this.agRegEBean != null)
		{
			return this.agRegEBean.getPcs_party_cd();
		}
		return pcsPartyCodeDesc;
	}
	public void setPcsPartyCodeDesc(String pcsPartyCodeDesc) {
		this.pcsPartyCodeDesc = pcsPartyCodeDesc;
	}
	public String getAgNmDesc() {
		if(this.agRegistrationEBean != null)
		{
			return this.agRegistrationEBean.getAgent_nm();
		}
		return agNmDesc;
	}
	public void setAgNmDesc(String agNmDesc) {
		this.agNmDesc = agNmDesc;
	}
	public String getPcsPartyCodeDesc2() {
		if(this.agRegistrationEBean != null)
		{
			return this.agRegistrationEBean.getPcs_party_cd();
		}
		return pcsPartyCodeDesc2;
	}
	public void setPcsPartyCodeDesc2(String pcsPartyCodeDesc2) {
		this.pcsPartyCodeDesc2 = pcsPartyCodeDesc2;
	}
	public String getUomDesc() {
		if(this.uomEBean != null)
		{
			return this.uomEBean.getUom_desc();
		}
		return uomDesc;
	}
	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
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
	public String getAgentNameDesc() {
		if(this.agRegistEBean !=  null)
		{
			return this.agRegistEBean.getAgent_nm();
		}
		return agentNameDesc;
	}
	public void setAgentNameDesc(String agentNameDesc) {
		this.agentNameDesc = agentNameDesc;
	}
	public String getPcsPartyCodeDesc3() {
		if(this.agRegistEBean != null)
		{
			return this.agRegistEBean.getPcs_party_cd();
		}
		return pcsPartyCodeDesc3;
	}
	public void setPcsPartyCodeDesc3(String pcsPartyCodeDesc3) {
		this.pcsPartyCodeDesc3 = pcsPartyCodeDesc3;
	}
	public AgentRegistrationEBean getAgRegistEBean() {
		return agRegistEBean;
	}
	public void setAgRegistEBean(AgentRegistrationEBean agRegistEBean) {
		this.agRegistEBean = agRegistEBean;
	}
	public String getCargo_ownership_change() {
		return cargo_ownership_change;
	}
	public void setCargo_ownership_change(String cargo_ownership_change) {
		this.cargo_ownership_change = cargo_ownership_change;
	}
	
}
