package model.portOperation.application.grantOfEntryInward;

import java.io.File;
import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import model.portOperation.application.shutOutCargo.ShutOutCargoHeaderPK;

@Entity
@IdClass(GrantOfEntryInwardPK.class)
@Table(name="PO_TH_CHSAI02_GRNT_IN_PCS_ST")
public class GrantOfEntryInwardSTEBean implements Serializable{
	public GrantOfEntryInwardSTEBean(){}
	
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	private static final long serialVersionUID = 1L;
	
	@Id
	private String chsai02_document_number;
	@Id
	private String chsai02_amendment_number;
	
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
	private String chsai02_common_ref_number;
	private String message_type;
	private String custom_house_code;
	private String igm_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_date;
	@Transient private String igm_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_of_entry_inward;
	@Transient private String date_of_entry_inward_s;
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	@Transient private String created_on_s;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	@Transient private String modified_on_s;
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;
	@Transient private String pcs_client_time_s;
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	@Transient private String msg_trailer_date_s;
	
	private String status_flag;
	@Transient private String status_flag_desc;
	private String chsai02_closure;
	private String chsai02_activity;
	private String zone_id;
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	
	
	
	
	public String getChsai02_document_number() {
		return chsai02_document_number;
	}
	public void setChsai02_document_number(String chsai02_document_number) {
		this.chsai02_document_number = chsai02_document_number;
	}
	public String getChsai02_amendment_number() {
		return chsai02_amendment_number;
	}
	public void setChsai02_amendment_number(String chsai02_amendment_number) {
		this.chsai02_amendment_number = chsai02_amendment_number;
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
	public String getChsai02_common_ref_number() {
		return chsai02_common_ref_number;
	}
	public void setChsai02_common_ref_number(String chsai02_common_ref_number) {
		this.chsai02_common_ref_number = chsai02_common_ref_number;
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
		igm_date_s=this.pcsDateFormatString(this.igm_date);
		return igm_date_s;
	}
	public void setIgm_date_s(String igm_date_s) {		
		this.igm_date_s = igm_date_s;
		this.igm_date=this.stringPcsDateFormat(igm_date_s);
	}
	public Date getDate_of_entry_inward() {
		return date_of_entry_inward;
	}
	public void setDate_of_entry_inward(Date date_of_entry_inward) {
		this.date_of_entry_inward = date_of_entry_inward;
	}
	public String getDate_of_entry_inward_s() {
		date_of_entry_inward_s=this.pcsDateFormatString(this.date_of_entry_inward);
		return date_of_entry_inward_s;
	}
	public void setDate_of_entry_inward_s(String date_of_entry_inward_s) {
		this.date_of_entry_inward_s = date_of_entry_inward_s;
		this.date_of_entry_inward=this.stringPcsDateFormat(date_of_entry_inward_s);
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
	public String getCreated_on_s() {
		created_on_s=this.pcsDateFormatString(this.created_on);
		return created_on_s;
	}
	public void setCreated_on_s(String created_on_s) {
		this.created_on_s = created_on_s;
		this.created_on=this.stringPcsDateFormat(created_on_s);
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
	public String getModified_on_s() {
		modified_on_s=this.pcsDateFormatString(this.modified_on);
		return modified_on_s;
	}
	public void setModified_on_s(String modified_on_s) {
		this.modified_on_s = modified_on_s;
		this.modified_on=this.stringPcsDateFormat(modified_on_s);
	}
	public Date getPcs_client_time() {
		return pcs_client_time;
	}
	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}
	public String getPcs_client_time_s() {
		pcs_client_time_s=this.pcsDateFormatString(this.pcs_client_time);
		return pcs_client_time_s;
	}
	public void setPcs_client_time_s(String pcs_client_time_s) {
		this.pcs_client_time_s = pcs_client_time_s;
		this.pcs_client_time=this.stringPcsDateFormat(pcs_client_time_s);
	}
	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}
	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}
	public String getMsg_trailer_date_s() {
		msg_trailer_date_s=this.pcsDateFormatString(this.msg_trailer_date);
		return msg_trailer_date_s;
	}
	public void setMsg_trailer_date_s(String msg_trailer_date_s) {
		this.msg_trailer_date_s = msg_trailer_date_s;
		this.msg_trailer_date=this.stringPcsDateFormat(msg_trailer_date_s);
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getChsai02_closure() {
		return chsai02_closure;
	}
	public void setChsai02_closure(String chsai02_closure) {
		this.chsai02_closure = chsai02_closure;
	}
	public String getChsai02_activity() {
		return chsai02_activity;
	}
	public void setChsai02_activity(String chsai02_activity) {
		this.chsai02_activity = chsai02_activity;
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
	public String getStatus_flag_desc() {
				
		return status_flag_desc;
	}
	public void setStatus_flag_desc(String status_flag_desc) {
		this.status_flag_desc = status_flag_desc;
	}
	private String pcsDateFormatString(Date date) {
		if (date == null)
			return "";
		String s = pcsDateFormat.format(date);
		return s;
	}
	private Date stringPcsDateFormat(String date_s) {
		Date date = null;
		try {
			date = pcsDateFormat.parse(date_s);
		} catch (ParseException e) {
		}
		return date;
	}
}





