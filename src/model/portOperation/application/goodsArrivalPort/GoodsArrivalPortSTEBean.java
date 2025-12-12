package model.portOperation.application.goodsArrivalPort;

import java.io.File;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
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

@Entity
@IdClass(GoodsArrivalPortPK.class)
@Table(name="PO_TH_POCHE06_GD_ARIV_PCS_ST")
public class GoodsArrivalPortSTEBean implements IAuditEBean, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String  poche06_document_number,poche06_amendment_number;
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
	private String poche06_common_ref_number;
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
	private String poche06_closure;
	private String poche06_activity;
	private String message_type;
	
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	
	@Transient
	private String statusFlagDesc;
	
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
	
	public String getMessage_type() {
		return message_type;
	}
	public void setMessage_type(String message_type) {
		this.message_type = message_type;
	}
	@OneToMany(mappedBy="goodsArrivalPortEBean",cascade=CascadeType.ALL)
	private List<GoodsArrivalPortCargoDtlSTEBean> goodsArrivalPortCargoDtlEBean;
	
	
	
	@OneToMany(mappedBy="goodsArrivalPortEBean",cascade=CascadeType.ALL)
	private List<GoodsArrivalPortContainerDtlSTEBean> goodsArrivalPortContainerDtlEBean;
	
	
	
	
	
	
	public List<GoodsArrivalPortCargoDtlSTEBean> getGoodsArrivalPortCargoDtlEBean() {
		return goodsArrivalPortCargoDtlEBean;
	}
	public void setGoodsArrivalPortCargoDtlEBean(
			List<GoodsArrivalPortCargoDtlSTEBean> goodsArrivalPortCargoDtlEBean) {
		this.goodsArrivalPortCargoDtlEBean = goodsArrivalPortCargoDtlEBean;
	}
	public List<GoodsArrivalPortContainerDtlSTEBean> getGoodsArrivalPortContainerDtlEBean() {
		return goodsArrivalPortContainerDtlEBean;
	}
	public void setGoodsArrivalPortContainerDtlEBean(
			List<GoodsArrivalPortContainerDtlSTEBean> goodsArrivalPortContainerDtlEBean) {
		this.goodsArrivalPortContainerDtlEBean = goodsArrivalPortContainerDtlEBean;
	}
	public String getPoche06_document_number() {
		return poche06_document_number;
	}
	public void setPoche06_document_number(String poche06_document_numberl) {
		this.poche06_document_number = poche06_document_numberl;
	}
	public String getPoche06_amendment_number() {
		return poche06_amendment_number;
	}
	public void setPoche06_amendment_number(String poche06_amendment_number) {
		this.poche06_amendment_number = poche06_amendment_number;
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
	public String getPoche06_common_ref_number() {
		return poche06_common_ref_number;
	}
	public void setPoche06_common_ref_number(String poche06_common_ref_number) {
		this.poche06_common_ref_number = poche06_common_ref_number;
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
	public String getPoche06_closure() {
		return poche06_closure;
	}
	public void setPoche06_closure(String poche06_closure) {
		this.poche06_closure = poche06_closure;
	}
	public String getPoche06_activity() {
		return poche06_activity;
	}
	public void setPoche06_activity(String poche06_activity) {
		this.poche06_activity = poche06_activity;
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
