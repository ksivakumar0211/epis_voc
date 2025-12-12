package model.portOperation.application.grantEntryOutward;

import java.io.File;
import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;


import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.igm.IgmVCNViewEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
@Entity
@IdClass(GrantEntryOutwardPK.class)
@Table(name="PO_TH_CHPOE11_GRNT_OUT_PCS")
public class GrantEntryOutwardEBean implements IAuditEBean, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String chpoe11_document_number,chpoe11_amendment_number;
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
	private String chpoe11_common_ref_number;
	private String message_type;
	private String site_id;
	private String rot_no;
	@Temporal(TemporalType.TIMESTAMP)
	private Date rot_date;
	private String ship_agent_cd;
	@Temporal(TemporalType.TIMESTAMP)
	private Date espected_date_of_load;
	@Temporal(TemporalType.TIMESTAMP)
	private Date grant_entry_out_dt;
	private String ammendment_status;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	private String status_flag;
	private String chpoe11_closure;
	private String chpoe11_activity;
	
	private String zone_id;

	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	
	@Transient
	private String statusFlagDesc;
	@Transient
	private String rot_date_s,espected_date_of_load_s,grant_entry_out_dt_s;
	
	/** LOV added by PROSENJIT on 23.08.2012, as instructed by Subhabrata da. **/
	@Transient private String agentName;
	@Transient private String pcsPartyCode;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ship_agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegEBean;
	/** End of modification. **/
	
	
	public String getRot_date_s() {
		return ModelUtil.dateYYYYToString(this.rot_date);
		
	}
	public void setRot_date_s(String rot_date_s) {
		this.rot_date=ModelUtil.stringToDateYYYY(rot_date_s);
	
	}
	public String getEspected_date_of_load_s() {
		return ModelUtil.dateYYYYToString(this.espected_date_of_load);
		
	}
	public void setEspected_date_of_load_s(String espected_date_of_load_s) {
		this.espected_date_of_load=ModelUtil.stringToDateYYYY(espected_date_of_load_s);
		
	}
	public String getGrant_entry_out_dt_s() {
		return ModelUtil.dateYYYYToString(this.grant_entry_out_dt);
		
	}
	public void setGrant_entry_out_dt_s(String grant_entry_out_dt_s) {
		this.grant_entry_out_dt=ModelUtil.stringToDateYYYY(grant_entry_out_dt_s);
		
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
	public String getChpoe11_document_number() {
		return chpoe11_document_number;
	}
	public void setChpoe11_document_number(String chpoe11_document_number) {
		this.chpoe11_document_number = chpoe11_document_number;
	}
	public String getChpoe11_amendment_number() {
		return chpoe11_amendment_number;
	}
	public void setChpoe11_amendment_number(String chpoe11_amendment_number) {
		this.chpoe11_amendment_number = chpoe11_amendment_number;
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
	public String getChpoe11_common_ref_number() {
		return chpoe11_common_ref_number;
	}
	public void setChpoe11_common_ref_number(String chpoe11_common_ref_number) {
		this.chpoe11_common_ref_number = chpoe11_common_ref_number;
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
	public String getRot_no() {
		return rot_no;
	}
	public void setRot_no(String rot_no) {
		this.rot_no = rot_no;
	}
	public Date getRot_date() {
		return rot_date;
	}
	public void setRot_date(Date rot_date) {
		this.rot_date = rot_date;
	}
	public String getShip_agent_cd() {
		return ship_agent_cd;
	}
	public void setShip_agent_cd(String ship_agent_cd) {
		this.ship_agent_cd = ship_agent_cd;
	}
	public Date getEspected_date_of_load() {
		return espected_date_of_load;
	}
	public void setEspected_date_of_load(Date espected_date_of_load) {
		this.espected_date_of_load = espected_date_of_load;
	}
	public Date getGrant_entry_out_dt() {
		return grant_entry_out_dt;
	}
	public void setGrant_entry_out_dt(Date grant_entry_out_dt) {
		this.grant_entry_out_dt = grant_entry_out_dt;
	}
	public String getAmmendment_status() {
		return ammendment_status;
	}
	public void setAmmendment_status(String ammendment_status) {
		this.ammendment_status = ammendment_status;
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
	public String getChpoe11_closure() {
		return chpoe11_closure;
	}
	public void setChpoe11_closure(String chpoe11_closure) {
		this.chpoe11_closure = chpoe11_closure;
	}
	public String getChpoe11_activity() {
		return chpoe11_activity;
	}
	public void setChpoe11_activity(String chpoe11_activity) {
		this.chpoe11_activity = chpoe11_activity;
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
	
	// Modification started by PROSENJIT on 23.08.2012, as instructed by Subhabrata da.
	
	public AgentRegistrationEBean getAgentRegEBean() {
		return agentRegEBean;
	}
	public void setAgentRegEBean(AgentRegistrationEBean agentRegEBean) {
		this.agentRegEBean = agentRegEBean;
	}
	public String getAgentName() {
		if (this.agentRegEBean != null)
		{
			return this.agentRegEBean.getAgent_nm();
		}
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public String getPcsPartyCode() {
		if (this.agentRegEBean != null)
		{
			return this.agentRegEBean.getPcs_party_cd();
		}
		return pcsPartyCode;
	}
	public void setPcsPartyCode(String pcsPartyCode) {
		this.pcsPartyCode = pcsPartyCode;
	}
	// End of modification.

}
