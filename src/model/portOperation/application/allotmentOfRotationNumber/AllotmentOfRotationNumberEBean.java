/*********************************************************************
*
* File Name:				StowagePlanHdrEBean.java
* Date of Creation:		    16-MAY-2012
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
package model.portOperation.application.allotmentOfRotationNumber;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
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

import controller.common.pageControl.CntCombo;
import model.portOperation.application.dailyTransactionSummary.VesProCalINVEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;



@Entity
@IdClass(AllotmentOfRotationNumberPK.class)
@Table(name="PO_TH_CHSAE02_ALT_ROTNO_PCS") 

public class AllotmentOfRotationNumberEBean implements IAuditEBean, Serializable{
private static final long serialVersionUID = 1L;
	
	@Id private String chsae02_document_number;
	@Id private String chsae02_amendment_number;   //Composite PK
	
	//private String record_type; 
	private String sender_qualifier;
	private String receiver_id_qualifier; 
	private String sender_id;
	private String status_flag; 
	private String test_production_flag;
	private String message_id;
	private String control_number;
	private String modified_by; 
	private String sent_time; 
	public String zone_id;
	
	private String chsae02_common_ref_number;
	private String message_type;
	private String site_id;
	private String imo_code;
	private String vessel_code;
	private String voyage_no;
	private String igm_no;
	private String shipping_line_cd;
	private String shipping_agent_code;
	private String rotation_no;
	private String ammendment_status;
	private String chsae02_closure;
	private String chsae02_activity;
	private String created_by;	
	private String pcs_client_time;
	private String sent_date;   
	
	/* IMO CODE LOV starts*/
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "imo_code", insertable = false, updatable = false,referencedColumnName="calinv_vcn")
	private VesProCalINVEBean vesProCalEBean;
		
	@Transient
	private String calinv_vcn;
	@Transient
	private String imo_number;
	@Transient
	private String call_sign;
	
	
	public VesProCalINVEBean getVesProCalEBean() {
		return vesProCalEBean;
	}
	public void setVesProCalEBean(VesProCalINVEBean vesProCalEBean) {
		this.vesProCalEBean = vesProCalEBean;
	}
	public String getCalinv_vcn() {
		if(this.vesProCalEBean!=null){
			return this.vesProCalEBean.getCalinv_vcn();	
		}
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getImo_number() {
		if(this.vesProCalEBean!=null){
			return this.vesProCalEBean.getImo_number();	
		}
		return imo_number;
	}
	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	
	}
	public String getCall_sign() {
		if(this.vesProCalEBean!=null){
			return this.vesProCalEBean.getCall_sign();	
		}
		return call_sign;
	}
	public void setCall_sign(String call_sign) {
		this.call_sign = call_sign;
	}
	
	/* IMO CODE LOV end*/
	
	
		/*Shipping Agent Code LOV starts*/

	@Transient
	private String party_cd;

	@Transient
	private String pcs_party_cd;
	@Transient
	private String agent_nm;

	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "shipping_agent_code", insertable = false, updatable = false)
	
	private AgentRegistrationEBean agentEBean;
	public String getParty_cd() {
		if(this.agentEBean!=null){
			return this.agentEBean.getParty_cd();	
		}
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getPcs_party_cd() {
		if(this.agentEBean!=null){
			return this.agentEBean.getPcs_party_cd();	
		}
		return pcs_party_cd;
	}
	public void setPcs_party_cd(String pcs_party_cd) {
		this.pcs_party_cd = pcs_party_cd;
	}
	public String getAgent_nm() {
		if(this.agentEBean!=null){
			return this.agentEBean.getAgent_nm();	
		}
		return agent_nm;
	}
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}
	public AgentRegistrationEBean getAgentEBean() {
		return agentEBean;
	}
	public void setAgentEBean(AgentRegistrationEBean agentEBean) {
		this.agentEBean = agentEBean;
	}
	
	/*Shipping Agent Code LOV End*/
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;  //date
	@Transient
	private String msg_trailer_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_date;            //date
	@Transient
	private String igm_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date rotation_dt;           //date
	@Transient
	private String rotation_dt_s;
	
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String statusFlagDesc;
	
/* Status Flag start */
	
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

	/* Status Flag End */
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	
	/*getter setter Start */
	
	public String getChsae02_document_number() {
		return chsae02_document_number;
	}
	public void setChsae02_document_number(String chsae02_document_number) {
		this.chsae02_document_number = chsae02_document_number;
	}
	public String getChsae02_amendment_number() {
		return chsae02_amendment_number;
	}
	public void setChsae02_amendment_number(String chsae02_amendment_number) {
		this.chsae02_amendment_number = chsae02_amendment_number;
	}	
	public String getSender_qualifier() {
		return sender_qualifier;
	}
	public void setSender_qualifier(String sender_qualifier) {
		this.sender_qualifier = sender_qualifier;
	}
	public String getReceiver_id_qualifier() {
		return receiver_id_qualifier;
	}
	public void setReceiver_id_qualifier(String receiver_id_qualifier) {
		this.receiver_id_qualifier = receiver_id_qualifier;
	}
	public String getSender_id() {
		return sender_id;
	}
	public void setSender_id(String sender_id) {
		this.sender_id = sender_id;
	}
	public String getVoyage_no() {
		return voyage_no;
	}
	public void setVoyage_no(String voyage_no) {
		this.voyage_no = voyage_no;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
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
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public String getSent_time() {
		return sent_time;
	}
	public void setSent_time(String sent_time) {
		this.sent_time = sent_time;
	}
	public String getChsae02_common_ref_number() {
		return chsae02_common_ref_number;
	}
	public void setChsae02_common_ref_number(String chsae02_common_ref_number) {
		this.chsae02_common_ref_number = chsae02_common_ref_number;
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
	public String getImo_code() {
		return imo_code;
	}
	public void setImo_code(String imo_code) {
		this.imo_code = imo_code;
	}
	public String getVessel_code() {
		return vessel_code;
	}
	public void setVessel_code(String vessel_code) {
		this.vessel_code = vessel_code;
	}
	
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}
	public String getShipping_line_cd() {
		return shipping_line_cd;
	}
	public void setShipping_line_cd(String shipping_line_cd) {
		this.shipping_line_cd = shipping_line_cd;
	}
	public String getShipping_agent_code() {
		return shipping_agent_code;
	}
	public void setShipping_agent_code(String shipping_agent_code) {
		this.shipping_agent_code = shipping_agent_code;
	}
	public String getRotation_no() {
		return rotation_no;
	}
	public void setRotation_no(String rotation_no) {
		this.rotation_no = rotation_no;
	}
	public String getAmmendment_status() {
		return ammendment_status;
	}
	public void setAmmendment_status(String ammendment_status) {
		this.ammendment_status = ammendment_status;
	}
	public String getChsae02_closure() {
		return chsae02_closure;
	}
	public void setChsae02_closure(String chsae02_closure) {
		this.chsae02_closure = chsae02_closure;
	}
	public String getChsae02_activity() {
		return chsae02_activity;
	}
	public void setChsae02_activity(String chsae02_activity) {
		this.chsae02_activity = chsae02_activity;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public String getPcs_client_time() {
		return pcs_client_time;
	}
	public void setPcs_client_time(String pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}
	public String getSent_date() {
		return sent_date;
	}
	public void setSent_date(String sent_date) {
		this.sent_date = sent_date;
	}
	
	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}
	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}
	public String getMsg_trailer_date_s() {
		return msg_trailer_date_s;
	}
	public void setMsg_trailer_date_s(String msg_trailer_date_s) {
		this.msg_trailer_date_s = msg_trailer_date_s;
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
		this.igm_date=ModelUtil.stringToDateTimeYYYY(igm_date_s);
	}
	public Date getRotation_dt() {
		return rotation_dt;
	}
	public void setRotation_dt(Date rotation_dt) {
		this.rotation_dt = rotation_dt;
	}
	public String getRotation_dt_s() {
		return ModelUtil.dateTimeYYYYToString(this.rotation_dt);
	}
	public void setRotation_dt_s(String rotation_dt_s) {
		this.rotation_dt=ModelUtil.stringToDateTimeYYYY(rotation_dt_s);
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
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
	
	
	
	/*getter setter End */
	

}
