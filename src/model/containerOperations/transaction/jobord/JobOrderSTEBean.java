package model.containerOperations.transaction.jobord;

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
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import model.util.IAuditEBean;
import model.util.ModelUtil;
@Entity
@IdClass(JobOrderPK.class)
@Table(name="CT_TH_JOBORD_PCS_ST")
public class JobOrderSTEBean implements IAuditEBean, Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	@Id private String jobord_document_number,jobord_amendment_number;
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
	private String jobord_common_ref_number;
	private String message_type;
	private String custom_house_code;
	private String vcn;
	private String imo_no;
	
	private String vessel_code;
	private String voyge_number;
	private String vessel_name;
	private String port_code;
	private String terminal_op_code;
	private String cfs_code;
	private String job_order_no;
	

	@Temporal(TemporalType.TIMESTAMP)
	private Date job_order_date;
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	
	private String status_flag;
	private String  jobord_closure;
	private String jobord_activity;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	

	private String zone_id;

	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	
	@Transient
	private String statusFlagDesc;
	@Transient
	private String job_order_date_s;
	
	@OneToMany(mappedBy="jobOrderSTEBean",cascade=CascadeType.ALL)
	private List<JobOrderSTDtlEBean> jobOrderSTDtlEBeanList;
	
	
	
	
	public List<JobOrderSTDtlEBean> getJobOrderSTDtlEBeanList() {
		return jobOrderSTDtlEBeanList;
	}
	public void setJobOrderSTDtlEBeanList(
			List<JobOrderSTDtlEBean> jobOrderSTDtlEBeanList) {
		this.jobOrderSTDtlEBeanList = jobOrderSTDtlEBeanList;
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
	
	public String getMessage_type() {
		return message_type;
	}
	public void setMessage_type(String message_type) {
		this.message_type = message_type;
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
	public String getJobord_document_number() {
		return jobord_document_number;
	}
	public void setJobord_document_number(String jobord_document_number) {
		this.jobord_document_number = jobord_document_number;
	}
	public String getJobord_amendment_number() {
		return jobord_amendment_number;
	}
	public void setJobord_amendment_number(String jobord_amendment_number) {
		this.jobord_amendment_number = jobord_amendment_number;
	}
	public String getJobord_common_ref_number() {
		return jobord_common_ref_number;
	}
	public void setJobord_common_ref_number(String jobord_common_ref_number) {
		this.jobord_common_ref_number = jobord_common_ref_number;
	}
	public String getCustom_house_code() {
		return custom_house_code;
	}
	public void setCustom_house_code(String custom_house_code) {
		this.custom_house_code = custom_house_code;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getImo_no() {
		return imo_no;
	}
	public void setImo_no(String imo_no) {
		this.imo_no = imo_no;
	}
	public String getVessel_code() {
		return vessel_code;
	}
	public void setVessel_code(String vessel_code) {
		this.vessel_code = vessel_code;
	}
	public String getVoyge_number() {
		return voyge_number;
	}
	public void setVoyge_number(String voyge_number) {
		this.voyge_number = voyge_number;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getPort_code() {
		return port_code;
	}
	public void setPort_code(String port_code) {
		this.port_code = port_code;
	}
	public String getTerminal_op_code() {
		return terminal_op_code;
	}
	public void setTerminal_op_code(String terminal_op_code) {
		this.terminal_op_code = terminal_op_code;
	}
	public String getCfs_code() {
		return cfs_code;
	}
	public void setCfs_code(String cfs_code) {
		this.cfs_code = cfs_code;
	}
	public String getJob_order_no() {
		return job_order_no;
	}
	public void setJob_order_no(String job_order_no) {
		this.job_order_no = job_order_no;
	}
	public Date getJob_order_date() {
		return job_order_date;
	}
	public void setJob_order_date(Date job_order_date) {
		this.job_order_date = job_order_date;
	}
	public String getJobord_closure() {
		return jobord_closure;
	}
	public void setJobord_closure(String jobord_closure) {
		this.jobord_closure = jobord_closure;
	}
	public String getJobord_activity() {
		return jobord_activity;
	}
	public void setJobord_activity(String jobord_activity) {
		this.jobord_activity = jobord_activity;
	}
	public String getJob_order_date_s() {
		return this.pcsDateFormatString(this.job_order_date);
	//	return ModelUtil.dateYYYYToString(this.job_order_date);
		//return job_order_date_s;
	}
	public void setJob_order_date_s(String job_order_date_s) {
		this.job_order_date=this.stringPcsDateFormat(job_order_date_s);
		//this.job_order_date=ModelUtil.stringToDateYYYY(job_order_date_s);
		this.job_order_date_s = job_order_date_s;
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
	/*public String getPcs_client_time_s() {
		return pcs_client_time_s;
	}
	public void setPcs_client_time_s(String pcs_client_time_s) {
		this.pcs_client_time_s = pcs_client_time_s;
	}*/
	/*public String getMsg_trailer_date_s() {
		return msg_trailer_date_s;
	}
	public void setMsg_trailer_date_s(String msg_trailer_date_s) {
		this.msg_trailer_date_s = msg_trailer_date_s;
	}*/
	
	


}
