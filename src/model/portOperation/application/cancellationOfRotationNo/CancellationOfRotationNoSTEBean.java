package model.portOperation.application.cancellationOfRotationNo;

import java.io.File;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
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
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(CancellationOfRotationNoPK.class)
@Table(name="PO_TH_CHSAE04_CAN_ROTNO_PCS_ST")
public class CancellationOfRotationNoSTEBean implements IAuditEBean, Serializable 
{
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	
	private static final long serialVersionUID = 1L;
	
	@Id private String chsae04_document_number;
	@Id private String chsae04_amendment_number;
	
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
	private String chsae04_common_ref_number;
	private String message_type;
	private String site_id;
	private String rotation_no;
	
	@Temporal(TemporalType.TIMESTAMP)//Date // Comes From The XML
	private Date rotation_dt;
	@Transient private String rotation_dt_s;
	
	private String cancel_status;
	
	@Temporal(TemporalType.TIMESTAMP)//Date //Comes From The XML
	private Date cancel_status_date;
	@Transient private String cancel_status_date_s;
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)//Date
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)//Date
	private Date modified_on;
	
	@Temporal(TemporalType.TIMESTAMP)//Date
	private Date pcs_client_time;
	
	@Temporal(TemporalType.TIMESTAMP)//Date
	private Date msg_trailer_date;
	
	private String status_flag;
	private String chsae04_closure;
	private String chsae04_activity;
	private String zone_id;
	
	@Transient private String status_flag_desc;
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
			
	public String getChsae04_document_number() {
		return chsae04_document_number;
	}
	public void setChsae04_document_number(String chsae04_document_number) {
		this.chsae04_document_number = chsae04_document_number;
	}
	public String getChsae04_amendment_number() {
		return chsae04_amendment_number;
	}
	public void setChsae04_amendment_number(String chsae04_amendment_number) {
		this.chsae04_amendment_number = chsae04_amendment_number;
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
	public String getChsae04_common_ref_number() {
		return chsae04_common_ref_number;
	}
	public void setChsae04_common_ref_number(String chsae04_common_ref_number) {
		this.chsae04_common_ref_number = chsae04_common_ref_number;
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
	public String getRotation_no() {
		return rotation_no;
	}
	public void setRotation_no(String rotation_no) {
		this.rotation_no = rotation_no;
	}
	public Date getRotation_dt() {
		return rotation_dt;
	}
	public void setRotation_dt(Date rotation_dt) {
		this.rotation_dt = rotation_dt;
	}
	public String getRotation_dt_s() {
		rotation_dt_s = this.pcsDateFormatString(this.rotation_dt);
		return rotation_dt_s;
	}
	public void setRotation_dt_s(String rotation_dt_s) {
		this.rotation_dt_s = rotation_dt_s;
		this.rotation_dt=this.stringPcsDateFormat(rotation_dt_s);
		
	}
	public String getCancel_status() {
		return cancel_status;
	}
	public void setCancel_status(String cancel_status) {
		this.cancel_status = cancel_status;
	}
	public Date getCancel_status_date() {
		return cancel_status_date;
	}
	public void setCancel_status_date(Date cancel_status_date) {
		this.cancel_status_date = cancel_status_date;
	}
	public String getCancel_status_date_s() {
		cancel_status_date_s = this.pcsDateFormatString(this.cancel_status_date);
		return cancel_status_date_s;
	}
	public void setCancel_status_date_s(String cancel_status_date_s) {
		this.cancel_status_date_s = cancel_status_date_s;
		this.cancel_status_date=this.stringPcsDateFormat(cancel_status_date_s);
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
	public String getChsae04_closure() {
		return chsae04_closure;
	}
	public void setChsae04_closure(String chsae04_closure) {
		this.chsae04_closure = chsae04_closure;
	}
	public String getChsae04_activity() {
		return chsae04_activity;
	}
	public void setChsae04_activity(String chsae04_activity) {
		this.chsae04_activity = chsae04_activity;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getStatus_flag_desc() {
		if(this.status_flag.equals("D"))
			return "Draft";
		if(this.status_flag.equals("S"))
			return "Submit";
		/*if(this.status_flag.equals("A"))
			return "Approve";
		if(this.status_flag.equals("N"))
			return "Reject";
		if(this.status_flag.equals("B"))
			return "Return";*/
		return status_flag_desc;
	}
	public void setStatus_flag_desc(String status_flag_desc) {
		this.status_flag_desc = status_flag_desc;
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
