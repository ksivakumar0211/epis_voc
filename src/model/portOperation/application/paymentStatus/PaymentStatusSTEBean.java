package model.portOperation.application.paymentStatus;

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
@IdClass(PaymentStatusPK.class)
@Table(name="PO_TH_PAYSTS_PCS_ST")
public class PaymentStatusSTEBean implements IAuditEBean, Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String paysts_document_number, paysts_amendment_number;
	private String message_id;
	private String message_type;
	private String bill_number;
	private String bank_reference_id;
	private String bank_transaction_status;
	@Temporal(TemporalType.TIMESTAMP)
	private Date bank_transaction_date;
	private String pd_account_no;
	private String service_category;
	private String gross_amount;
	private String tds_amount;
	private String net_amount;
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	private String status_flag;
	private String paysts_closure;
	private String paysts_activity;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String common_ref_number;			// new field added on 23.11.2012

	private String remarks;						// new fields added on 08.07.2013 for PCS messages.
	private String vcn;							// new fields added on 08.07.2013 for PCS messages.
	
	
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
	@Transient
	private String bank_transaction_date_s,pcs_client_time_s,msg_trailer_date_s,created_on_s,modified_on_s;
	
	
	public String getBank_transaction_date_s() {
		return this.pcsDateFormatString(this.bank_transaction_date);
		
	}
	public void setBank_transaction_date_s(String bank_transaction_date_s) {
		this.bank_transaction_date=this.stringPcsDateFormat(bank_transaction_date_s);
		
	}
	public String getPcs_client_time_s() {
		return this.pcsDateFormatString(this.pcs_client_time);
		
	}
	public void setPcs_client_time_s(String pcs_client_time_s) {
		this.pcs_client_time=this.stringPcsDateFormat(pcs_client_time_s);
		
	}
	public String getMsg_trailer_date_s() {
		return this.pcsDateFormatString(this.msg_trailer_date);
		
	}
	public void setMsg_trailer_date_s(String msg_trailer_date_s) {
		this.msg_trailer_date=this.stringPcsDateFormat(msg_trailer_date_s);
		
	}
	public String getCreated_on_s() {
		return this.pcsDateFormatString(this.created_on);
		
	}
	public void setCreated_on_s(String created_on_s) {
		this.created_on=this.stringPcsDateFormat(created_on_s);
		
	}
	public String getModified_on_s() {
		return this.pcsDateFormatString(this.modified_on);
		
	}
	public void setModified_on_s(String modified_on_s) {
		this.modified_on=this.stringPcsDateFormat(modified_on_s);
		
	}
	public String getPaysts_document_number() {
		return paysts_document_number;
	}
	public void setPaysts_document_number(String paysts_document_number) {
		this.paysts_document_number = paysts_document_number;
	}
	public String getPaysts_amendment_number() {
		return paysts_amendment_number;
	}
	public void setPaysts_amendment_number(String paysts_amendment_number) {
		this.paysts_amendment_number = paysts_amendment_number;
	}
	public String getMessage_id() {
		return message_id;
	}
	public void setMessage_id(String message_id) {
		this.message_id = message_id;
	}
	public String getMessage_type() {
		return message_type;
	}
	public void setMessage_type(String message_type) {
		this.message_type = message_type;
	}
	public String getBill_number() {
		return bill_number;
	}
	public void setBill_number(String bill_number) {
		this.bill_number = bill_number;
	}
	public String getBank_reference_id() {
		return bank_reference_id;
	}
	public void setBank_reference_id(String bank_reference_id) {
		this.bank_reference_id = bank_reference_id;
	}
	public String getBank_transaction_status() {
		return bank_transaction_status;
	}
	public void setBank_transaction_status(String bank_transaction_status) {
		this.bank_transaction_status = bank_transaction_status;
	}
	public Date getBank_transaction_date() {
		return bank_transaction_date;
	}
	public void setBank_transaction_date(Date bank_transaction_date) {
		this.bank_transaction_date = bank_transaction_date;
	}
	public String getPd_account_no() {
		return pd_account_no;
	}
	public void setPd_account_no(String pd_account_no) {
		this.pd_account_no = pd_account_no;
	}
	public String getService_category() {
		return service_category;
	}
	public void setService_category(String service_category) {
		this.service_category = service_category;
	}
	public String getGross_amount() {
		return gross_amount;
	}
	public void setGross_amount(String gross_amount) {
		this.gross_amount = gross_amount;
	}
	public String getTds_amount() {
		return tds_amount;
	}
	public void setTds_amount(String tds_amount) {
		this.tds_amount = tds_amount;
	}
	public String getNet_amount() {
		return net_amount;
	}
	public void setNet_amount(String net_amount) {
		this.net_amount = net_amount;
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
	public String getPaysts_closure() {
		return paysts_closure;
	}
	public void setPaysts_closure(String paysts_closure) {
		this.paysts_closure = paysts_closure;
	}
	public String getPaysts_activity() {
		return paysts_activity;
	}
	public void setPaysts_activity(String paysts_activity) {
		this.paysts_activity = paysts_activity;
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
		} catch (Exception e) {						//'ParseException' has been commented on 24.11.2012.
		}
		return date;
	}
	public String getCommon_ref_number() {
		return common_ref_number;
	}
	public void setCommon_ref_number(String common_ref_number) {
		this.common_ref_number = common_ref_number;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}


}
