/*********************************************************************
*
* File Name:				AgentDeliveryOrderEBean.java
* Date of Creation:		    03-MAY-2012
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

package model.portOperation.application.agentDeliveryOrder;

import java.io.File;
import java.io.Serializable;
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
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(AgentDeliveryOrderPK.class)
@Table(name="PO_TH_AGDORD_BL_PCS") 

public class AgentDeliveryOrderEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String agdord_document_number;
	@Id private String agdord_ammendment_no;   //Composite PK
	
	private String agdord_document_name; 
	private String agdord_document_type; 
	private String agdord_common_ref_number; 
	private String record_type; 
	private String vcn; 
	private String call_sign_vessel_code; 
	private String imo_number; 
	private String voyage_number; 
	private String igm_number; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_date;
	
	//	FOR NON - DB Field
	@Transient
	private String igm_date_s;
	
	private String igm_line_number; 
	private String igm_sub_line_number; 
	private String bill_of_lading_no; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date bill_of_lading_date;
	
	//	FOR NON - DB Field
	@Transient
	private String bill_of_lading_date_s;
	
	private String house_bill_of_lading;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date house_bill_of_lading_date;
	
	//	FOR NON - DB Field
	@Transient
	private String house_bill_of_lading_date_s;
	
	private String delivery_order_number;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date delivery_order_date;
	
	//	FOR NON - DB Field
	@Transient
	private String delivery_order_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date validity_period_up_to;
	
	//	FOR NON - DB Field
	@Transient
	private String validity_period_up_to_s;
	
	private String delivery_order_for_examination; 
	private String foreign_costal; 
	private String status_flag;
	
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
	
	private String ado_closure;
	private String ado_activity;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;
	
	@Transient
	private String statusFlagDesc;
	@Transient
	private String foreignCostalDesc;
	@Transient
	private String deliveryOrderExamDesc;
	
	@Transient
	private String vesselName;
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	
	/* ***************************************************
	 * Mapping for AgentDeliveryOrderDetail Starts Here
	 * ***************************************************/
		
	@OneToMany(mappedBy="agentDeliveryOrderHdr",cascade=CascadeType.ALL)
	private List<AgentDeliveryOrderDetailEBean> agentDeliveryOrderDtl;	
	
	/* ****************************************************
	 * Mapping for AgentDeliveryOrderDetail Ends Here
	 * ****************************************************/
	
	public List<AgentDeliveryOrderDetailEBean> getAgentDeliveryOrderDtl() {
		return agentDeliveryOrderDtl;
	}
	public void setAgentDeliveryOrderDtl(
			List<AgentDeliveryOrderDetailEBean> agentDeliveryOrderDtl) {
		this.agentDeliveryOrderDtl = agentDeliveryOrderDtl;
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
	public String getForeignCostalDesc() {
		if(this.foreign_costal != null)
		{
			if(this.foreign_costal.equals("F"))
				return "Final";
			else
				if(this.foreign_costal.equals("C"))
					return "Costal";
				else
					return "...";
		}
		return foreignCostalDesc;
	}
	public void setForeignCostalDesc(String foreignCostalDesc) {
		this.foreignCostalDesc = foreignCostalDesc;
	}
	public String getDeliveryOrderExamDesc() {
		if(this.delivery_order_for_examination != null)
		{
			if(this.delivery_order_for_examination.equals("Y"))
				return "Yes";
			else
				if(this.delivery_order_for_examination.equals("N"))
					return "No";
				else
					return "...";
		}
		return deliveryOrderExamDesc;
	}
	public void setDeliveryOrderExamDesc(String deliveryOrderExamDesc) {
		this.deliveryOrderExamDesc = deliveryOrderExamDesc;
	}
	public String getAgdord_document_number() {
		return agdord_document_number;
	}
	public void setAgdord_document_number(String agdord_document_number) {
		this.agdord_document_number = agdord_document_number;
	}
	public String getAgdord_ammendment_no() {
		return agdord_ammendment_no;
	}
	public void setAgdord_ammendment_no(String agdord_ammendment_no) {
		this.agdord_ammendment_no = agdord_ammendment_no;
	}
	public String getAgdord_document_name() {
		return agdord_document_name;
	}
	public void setAgdord_document_name(String agdord_document_name) {
		this.agdord_document_name = agdord_document_name;
	}
	public String getAgdord_document_type() {
		return agdord_document_type;
	}
	public void setAgdord_document_type(String agdord_document_type) {
		this.agdord_document_type = agdord_document_type;
	}
	public String getAgdord_common_ref_number() {
		return agdord_common_ref_number;
	}
	public void setAgdord_common_ref_number(String agdord_common_ref_number) {
		this.agdord_common_ref_number = agdord_common_ref_number;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getCall_sign_vessel_code() {
		return call_sign_vessel_code;
	}
	public void setCall_sign_vessel_code(String call_sign_vessel_code) {
		this.call_sign_vessel_code = call_sign_vessel_code;
	}
	public String getImo_number() {
		return imo_number;
	}
	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}
	public String getVoyage_number() {
		return voyage_number;
	}
	public void setVoyage_number(String voyage_number) {
		this.voyage_number = voyage_number;
	}
	public String getIgm_number() {
		return igm_number;
	}
	public void setIgm_number(String igm_number) {
		this.igm_number = igm_number;
	}
	public Date getIgm_date() {
		return igm_date;
	}
	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
	}
	public String getIgm_line_number() {
		return igm_line_number;
	}
	public void setIgm_line_number(String igm_line_number) {
		this.igm_line_number = igm_line_number;
	}
	public String getIgm_sub_line_number() {
		return igm_sub_line_number;
	}
	public void setIgm_sub_line_number(String igm_sub_line_number) {
		this.igm_sub_line_number = igm_sub_line_number;
	}
	public String getBill_of_lading_no() {
		return bill_of_lading_no;
	}
	public void setBill_of_lading_no(String bill_of_lading_no) {
		this.bill_of_lading_no = bill_of_lading_no;
	}
	public Date getBill_of_lading_date() {
		return bill_of_lading_date;
	}
	public void setBill_of_lading_date(Date bill_of_lading_date) {
		this.bill_of_lading_date = bill_of_lading_date;
	}
	public String getHouse_bill_of_lading() {
		return house_bill_of_lading;
	}
	public void setHouse_bill_of_lading(String house_bill_of_lading) {
		this.house_bill_of_lading = house_bill_of_lading;
	}
	public Date getHouse_bill_of_lading_date() {
		return house_bill_of_lading_date;
	}
	public void setHouse_bill_of_lading_date(Date house_bill_of_lading_date) {
		this.house_bill_of_lading_date = house_bill_of_lading_date;
	}
	public String getDelivery_order_number() {
		return delivery_order_number;
	}
	public void setDelivery_order_number(String delivery_order_number) {
		this.delivery_order_number = delivery_order_number;
	}
	public Date getDelivery_order_date() {
		return delivery_order_date;
	}
	public void setDelivery_order_date(Date delivery_order_date) {
		this.delivery_order_date = delivery_order_date;
	}
	public Date getValidity_period_up_to() {
		return validity_period_up_to;
	}
	public void setValidity_period_up_to(Date validity_period_up_to) {
		this.validity_period_up_to = validity_period_up_to;
	}
	public String getDelivery_order_for_examination() {
		return delivery_order_for_examination;
	}
	public void setDelivery_order_for_examination(
			String delivery_order_for_examination) {
		this.delivery_order_for_examination = delivery_order_for_examination;
	}
	public String getForeign_costal() {
		return foreign_costal;
	}
	public void setForeign_costal(String foreign_costal) {
		this.foreign_costal = foreign_costal;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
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
		this.igm_date=ModelUtil.stringToDateYYYY(igm_date_s);
	}
	public String getBill_of_lading_date_s() {
		return ModelUtil.dateYYYYToString(this.bill_of_lading_date);
	}
	public void setBill_of_lading_date_s(String bill_of_lading_date_s) {
		this.bill_of_lading_date=ModelUtil.stringToDateYYYY(bill_of_lading_date_s);
	}
	public String getHouse_bill_of_lading_date_s() {
		return ModelUtil.dateYYYYToString(this.house_bill_of_lading_date);
	}	
	public void setHouse_bill_of_lading_date_s(String house_bill_of_lading_date_s) {
		this.house_bill_of_lading_date=ModelUtil.stringToDateYYYY(house_bill_of_lading_date_s);
	}
	public String getDelivery_order_date_s() {
		return ModelUtil.dateYYYYToString(this.delivery_order_date);
	}
	public void setDelivery_order_date_s(String delivery_order_date_s) {
		this.delivery_order_date=ModelUtil.stringToDateYYYY(delivery_order_date_s);
	}
	public String getValidity_period_up_to_s() {
		return ModelUtil.dateYYYYToString(this.validity_period_up_to);
	}
	public void setValidity_period_up_to_s(String validity_period_up_to_s) {
		this.validity_period_up_to=ModelUtil.stringToDateYYYY(validity_period_up_to_s);
	}
	public Date getPcs_client_time() {
		return pcs_client_time;
	}
	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}
	public String getPcs_client_time_s() {
		return ModelUtil.dateYYYYToString(this.pcs_client_time);
	}
	public void setPcs_client_time_s(String pcs_client_time_s) {
		this.pcs_client_time = ModelUtil.stringToDateYYYY(pcs_client_time_s);
	}
	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}
	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}
	public String getMsg_trailer_date_s() {
		return ModelUtil.dateYYYYToString(this.msg_trailer_date);
	}
	public void setMsg_trailer_date_s(String msg_trailer_date_s) {
		this.msg_trailer_date = ModelUtil.stringToDateYYYY(msg_trailer_date_s);
	}
	public String getAdo_closure() {
		return ado_closure;
	}
	public void setAdo_closure(String ado_closure) {
		this.ado_closure = ado_closure;
	}
	public String getAdo_activity() {
		return ado_activity;
	}
	public void setAdo_activity(String ado_activity) {
		this.ado_activity = ado_activity;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
