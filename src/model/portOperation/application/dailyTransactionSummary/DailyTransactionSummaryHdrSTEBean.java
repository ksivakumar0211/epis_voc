/*********************************************************************
*
* File Name:				DailyTransactionSummaryHdrSTEBean.java
* Date of Creation:		    06-JUN-2012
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


package model.portOperation.application.dailyTransactionSummary;

import java.io.File;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.persistence.OneToMany;
import javax.persistence.CascadeType;


import model.util.IAuditEBean;
import java.util.Date;
import java.util.List;


@Entity
@IdClass(DailyTransactionSummaryHdrPK.class)
@Table(name="PO_TH_DLYSUM_PCS_ST") 
public class DailyTransactionSummaryHdrSTEBean implements IAuditEBean, Serializable {
	
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	
	private static final long serialVersionUID = 1L;
	
	@Id private String dlysum_document_number;
	@Id private String dlysum_amendment_number;
	
	private String record_type;
	private String bank_code;
	private String port_code;
	private String port_accnt_no;
	private String credited_amt;
	private String debited_amt;
	private String balance_amt;
	private String cheque_deposite_not_credite;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_of_trans;//Date
	@Transient private String date_of_trans_s;//Comes From XML
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_generation_date;//Date
	@Transient private String msg_generation_date_s;//Comes From XML
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_generation_time;//Date
	@Transient private String msg_generation_time_s;//Comes From XML
	
	private String status_flag;
	private String dlysum_closure;
	private String dlysum_activity;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;//Date
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;//Date
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;//Date
		
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;//Date
		
	private String zone_id;
	private String common_ref_number;
	
	
	@Transient private String status_flag_desc;
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	
	
	@OneToMany(mappedBy="dlyTranSumHdrSt",cascade=CascadeType.ALL)
	private List<DailyTransactionSummaryDtlSTEBean> dlyTranSumDtlSt;
	
		
	public List<DailyTransactionSummaryDtlSTEBean> getDlyTranSumDtlSt() {
		return dlyTranSumDtlSt;
	}
	public void setDlyTranSumDtlSt(
			List<DailyTransactionSummaryDtlSTEBean> dlyTranSumDtlSt) {
		this.dlyTranSumDtlSt = dlyTranSumDtlSt;
	}
	
	public String getDlysum_document_number() {
		return dlysum_document_number;
	}
	public void setDlysum_document_number(String dlysum_document_number) {
		this.dlysum_document_number = dlysum_document_number;
	}
	public String getDlysum_amendment_number() {
		return dlysum_amendment_number;
	}
	public void setDlysum_amendment_number(String dlysum_amendment_number) {
		this.dlysum_amendment_number = dlysum_amendment_number;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public String getBank_code() {
		return bank_code;
	}
	public void setBank_code(String bank_code) {
		this.bank_code = bank_code;
	}
	public String getPort_code() {
		return port_code;
	}
	public void setPort_code(String port_code) {
		this.port_code = port_code;
	}
	public String getPort_accnt_no() {
		return port_accnt_no;
	}
	public void setPort_accnt_no(String port_accnt_no) {
		this.port_accnt_no = port_accnt_no;
	}
	public String getCredited_amt() {
		return credited_amt;
	}
	public void setCredited_amt(String credited_amt) {
		this.credited_amt = credited_amt;
	}
	public String getDebited_amt() {
		return debited_amt;
	}
	public void setDebited_amt(String debited_amt) {
		this.debited_amt = debited_amt;
	}
	public String getBalance_amt() {
		return balance_amt;
	}
	public void setBalance_amt(String balance_amt) {
		this.balance_amt = balance_amt;
	}
	public String getCheque_deposite_not_credite() {
		return cheque_deposite_not_credite;
	}
	public void setCheque_deposite_not_credite(String cheque_deposite_not_credite) {
		this.cheque_deposite_not_credite = cheque_deposite_not_credite;
	}
	public Date getDate_of_trans() {
		return date_of_trans;
	}
	public void setDate_of_trans(Date date_of_trans) {
		this.date_of_trans = date_of_trans;
	}
	public String getDate_of_trans_s() {
		date_of_trans_s = this.pcsDateFormatString(this.date_of_trans);
		return date_of_trans_s;
	}
	public void setDate_of_trans_s(String date_of_trans_s) {
		this.date_of_trans_s = date_of_trans_s;
		this.date_of_trans=this.stringPcsDateFormat(date_of_trans_s);
	}
	public Date getMsg_generation_date() {
		return msg_generation_date;
	}
	public void setMsg_generation_date(Date msg_generation_date) {
		this.msg_generation_date = msg_generation_date;
	}
	public String getMsg_generation_date_s() {
		msg_generation_date_s = this.pcsDateFormatString(this.msg_generation_date);
		return msg_generation_date_s;
	}
	public void setMsg_generation_date_s(String msg_generation_date_s) {
		this.msg_generation_date_s = msg_generation_date_s;
		this.msg_generation_date=this.stringPcsDateFormat(msg_generation_date_s);
	}
	public Date getMsg_generation_time() {
		return msg_generation_time;
	}
	public void setMsg_generation_time(Date msg_generation_time) {
		this.msg_generation_time = msg_generation_time;
	}
	public String getMsg_generation_time_s() {
		msg_generation_time_s = this.pcsDateFormatString(this.msg_generation_time);
		return msg_generation_time_s;
	}
	public void setMsg_generation_time_s(String msg_generation_time_s) {
		this.msg_generation_time_s = msg_generation_time_s;
		this.msg_generation_time=this.stringPcsDateFormat(msg_generation_time_s);
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getDlysum_closure() {
		return dlysum_closure;
	}
	public void setDlysum_closure(String dlysum_closure) {
		this.dlysum_closure = dlysum_closure;
	}
	public String getDlysum_activity() {
		return dlysum_activity;
	}
	public void setDlysum_activity(String dlysum_activity) {
		this.dlysum_activity = dlysum_activity;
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
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getCommon_ref_number() {
		return common_ref_number;
	}
	public void setCommon_ref_number(String common_ref_number) {
		this.common_ref_number = common_ref_number;
	}
	public String getStatus_flag_desc() {
		if(this.status_flag.equals("D"))
			return "Draft";
		if(this.status_flag.equals("S"))
			return "Submit";
		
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
