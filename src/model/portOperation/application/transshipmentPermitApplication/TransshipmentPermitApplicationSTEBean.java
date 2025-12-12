package model.portOperation.application.transshipmentPermitApplication;

import java.io.File;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import model.util.IAuditEBean;

@Entity
@IdClass(TransshipmentPermitApplicationPK.class)
@Table(name="PO_T_CHPOI13_PERMIT_PCS_ST")
public class TransshipmentPermitApplicationSTEBean implements IAuditEBean, Serializable 

{
	
@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	
	private static final long serialVersionUID = 1L;
	@Id private String chpoi13_document_number; //PK
	@Id private String chpoi13_amendment_number; 
	
	
	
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
	private String chpoi13_common_ref_number;
	private String message_type; 
	private String custom_house_code;
	private String smtp_no; 
	private String destination_code;
	private String carrier_code;
	private String bond_no;
	private String line_no;
	private String sub_line_no;
	private String consignee_name;
	private String cargo_description;
	private String container_no;
	private String container_type;
	private String seal_no;
	private String no_of_packages;
	private String unit_of_packages;
	private String gross_qty_vol;
	private String unit_of_qty;
	private String terminal_op_code;
	private String pcs_client_time;
	private String msg_trailer_date; 
	private String chpoi13_closure;
	private String chpoi13_activity; 
	private String status_flag;
	@Transient private String status_flag_desc;
	private String igm_no; 
	private String zone_id;
	
private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	//Date Comes From XML//
	@Temporal(TemporalType.TIMESTAMP)
	private Date smtp_date; 
	@Transient private String smtp_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_date; 
	@Transient private String igm_date_s;
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	
		/* Status Flag Desc:*/
	public String getStatus_flag_desc() {
		if(this.status_flag.equals("D"))
			return "Draft";
		if(this.status_flag.equals("S"))
			return "Submit";
		if(this.status_flag.equals("A"))
			return "Approve";
		if(this.status_flag.equals("N"))
			return "Reject";
		if(this.status_flag.equals("B"))
			return "Return";
		return status_flag_desc;
	}
	public void setStatus_flag_desc(String status_flag_desc) {
		this.status_flag_desc = status_flag_desc;
	}	
	
	
	public static DateFormat getPcsDateFormat() {
		return pcsDateFormat;
	}
	public static void setPcsDateFormat(DateFormat pcsDateFormat) {
		TransshipmentPermitApplicationSTEBean.pcsDateFormat = pcsDateFormat;
	}
	
	public String getChpoi13_document_number() {
		return chpoi13_document_number;
	}
	public void setChpoi13_document_number(String chpoi13_document_number) {
		this.chpoi13_document_number = chpoi13_document_number;
	}
	public String getChpoi13_amendment_number() {
		return chpoi13_amendment_number;
	}
	public void setChpoi13_amendment_number(String chpoi13_amendment_number) {
		this.chpoi13_amendment_number = chpoi13_amendment_number;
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
	public String getChpoi13_common_ref_number() {
		return chpoi13_common_ref_number;
	}
	public void setChpoi13_common_ref_number(String chpoi13_common_ref_number) {
		this.chpoi13_common_ref_number = chpoi13_common_ref_number;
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
	public String getSmtp_no() {
		return smtp_no;
	}
	public void setSmtp_no(String smtp_no) {
		this.smtp_no = smtp_no;
	}
	public String getDestination_code() {
		return destination_code;
	}
	public void setDestination_code(String destination_code) {
		this.destination_code = destination_code;
	}
	public String getCarrier_code() {
		return carrier_code;
	}
	public void setCarrier_code(String carrier_code) {
		this.carrier_code = carrier_code;
	}
	public String getBond_no() {
		return bond_no;
	}
	public void setBond_no(String bond_no) {
		this.bond_no = bond_no;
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
	public String getConsignee_name() {
		return consignee_name;
	}
	public void setConsignee_name(String consignee_name) {
		this.consignee_name = consignee_name;
	}
	public String getCargo_description() {
		return cargo_description;
	}
	public void setCargo_description(String cargo_description) {
		this.cargo_description = cargo_description;
	}
	public String getContainer_no() {
		return container_no;
	}
	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}
	public String getContainer_type() {
		return container_type;
	}
	public void setContainer_type(String container_type) {
		this.container_type = container_type;
	}
	public String getSeal_no() {
		return seal_no;
	}
	public void setSeal_no(String seal_no) {
		this.seal_no = seal_no;
	}
	public String getNo_of_packages() {
		return no_of_packages;
	}
	public void setNo_of_packages(String no_of_packages) {
		this.no_of_packages = no_of_packages;
	}
	public String getUnit_of_packages() {
		return unit_of_packages;
	}
	public void setUnit_of_packages(String unit_of_packages) {
		this.unit_of_packages = unit_of_packages;
	}
	public String getGross_qty_vol() {
		return gross_qty_vol;
	}
	public void setGross_qty_vol(String gross_qty_vol) {
		this.gross_qty_vol = gross_qty_vol;
	}
	public String getUnit_of_qty() {
		return unit_of_qty;
	}
	public void setUnit_of_qty(String unit_of_qty) {
		this.unit_of_qty = unit_of_qty;
	}
	public String getTerminal_op_code() {
		return terminal_op_code;
	}
	public void setTerminal_op_code(String terminal_op_code) {
		this.terminal_op_code = terminal_op_code;
	}
	public String getPcs_client_time() {
		return pcs_client_time;
	}
	public void setPcs_client_time(String pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}
	public String getMsg_trailer_date() {
		return msg_trailer_date;
	}
	public void setMsg_trailer_date(String msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}
	public String getChpoi13_closure() {
		return chpoi13_closure;
	}
	public void setChpoi13_closure(String chpoi13_closure) {
		this.chpoi13_closure = chpoi13_closure;
	}
	public String getChpoi13_activity() {
		return chpoi13_activity;
	}
	public void setChpoi13_activity(String chpoi13_activity) {
		this.chpoi13_activity = chpoi13_activity;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
	public Date getSmtp_date() {
		return smtp_date;
	}
	public void setSmtp_date(Date smtp_date) {
		this.smtp_date = smtp_date;
	}
	public String getSmtp_date_s() {
		smtp_date_s=this.pcsDateFormatString(this.smtp_date);	
		return smtp_date_s;
	}
	public void setSmtp_date_s(String smtp_date_s) {
		this.smtp_date_s = smtp_date_s;
		this.smtp_date=this.stringPcsDateFormat(smtp_date_s);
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
