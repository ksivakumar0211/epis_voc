package model.portOperation.application.dailyTransactionSummary;

import java.io.File;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;

@Entity
@IdClass(DailyTransactionSummaryDtlPK.class)
@Table(name="PO_TD_DLYSUM_PCS_ST") 
public class DailyTransactionSummaryDtlSTEBean implements IAuditEBean, Serializable {
	
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	
	private static final long serialVersionUID = 1L;
	
	@Id private String dts_number;
	@Id private String dlysum_document_number;
	@Id private String dlysum_amendment_number;
	
	private String record_number;
	private String vcn;
	private String imo_no;
	private String bill_no;
	@Temporal(TemporalType.TIMESTAMP)
	private Date bill_date;
	@Transient private String bill_date_s;//Date Comes From XML
	
	private String transaction_type;
	private String party_code;
	private String party_name;
	private String total_amt;
	private String mode_of_transaction;
	private String dd_cheque_accnt_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date dd_cheque_date;
	@Transient private String dd_cheque_date_s;//Date Comes From XML
	
	
	private String bank_scroll_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date bank_scroll_date;
	@Transient private String bank_scroll_date_s;//Date Comes From XML
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date payment_date; 
	@Transient private String payment_date_s;//Date Comes From XML
	
	private String checksum;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;//Date
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;//Date
	
	//private String message;
	
	@Transient private String status_flag_desc;
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	
	@ManyToOne
	@JoinColumns(
				  {
				 
				 	@JoinColumn(name="dlysum_document_number", referencedColumnName="dlysum_document_number", insertable=false, updatable=false),
				 	@JoinColumn(name="dlysum_amendment_number", referencedColumnName="dlysum_amendment_number", insertable=false, updatable=false)
				  }
				)
	private DailyTransactionSummaryHdrSTEBean dlyTranSumHdrSt;
	
	
	
	public DailyTransactionSummaryHdrSTEBean getDlyTranSumHdrSt() {
		return dlyTranSumHdrSt;
	}
	public void setDlyTranSumHdrSt(DailyTransactionSummaryHdrSTEBean dlyTranSumHdrSt) {
		this.dlyTranSumHdrSt = dlyTranSumHdrSt;
	}
	
	public String getDts_number() {
		return dts_number;
	}
	public void setDts_number(String dts_number) {
		this.dts_number = dts_number;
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
	public String getRecord_number() {
		return record_number;
	}
	public void setRecord_number(String record_number) {
		this.record_number = record_number;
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
	public String getBill_no() {
		return bill_no;
	}
	public void setBill_no(String bill_no) {
		this.bill_no = bill_no;
	}
	public Date getBill_date() {
		return bill_date;
	}
	public void setBill_date(Date bill_date) {
		this.bill_date = bill_date;
	}
	public String getBill_date_s() {
		bill_date_s = this.pcsDateFormatString(this.bill_date);
		return bill_date_s;
	}
	public void setBill_date_s(String bill_date_s) {
		this.bill_date_s = bill_date_s;
		this.bill_date=this.stringPcsDateFormat(bill_date_s);
	}
	public String getTransaction_type() {
		return transaction_type;
	}
	public void setTransaction_type(String transaction_type) {
		this.transaction_type = transaction_type;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public String getTotal_amt() {
		return total_amt;
	}
	public void setTotal_amt(String total_amt) {
		this.total_amt = total_amt;
	}
	public String getMode_of_transaction() {
		return mode_of_transaction;
	}
	public void setMode_of_transaction(String mode_of_transaction) {
		this.mode_of_transaction = mode_of_transaction;
	}
	public String getDd_cheque_accnt_no() {
		return dd_cheque_accnt_no;
	}
	public void setDd_cheque_accnt_no(String dd_cheque_accnt_no) {
		this.dd_cheque_accnt_no = dd_cheque_accnt_no;
	}
	public Date getDd_cheque_date() {
		return dd_cheque_date;
	}
	public void setDd_cheque_date(Date dd_cheque_date) {
		this.dd_cheque_date = dd_cheque_date;
	}
	public String getDd_cheque_date_s() {
		dd_cheque_date_s = this.pcsDateFormatString(this.dd_cheque_date);
		return dd_cheque_date_s;
	}
	public void setDd_cheque_date_s(String dd_cheque_date_s) {
		this.dd_cheque_date_s = dd_cheque_date_s;
		this.dd_cheque_date=this.stringPcsDateFormat(dd_cheque_date_s);
	}
	public String getBank_scroll_no() {
		return bank_scroll_no;
	}
	public void setBank_scroll_no(String bank_scroll_no) {
		this.bank_scroll_no = bank_scroll_no;
	}
	public String getBank_scroll_date_s() {
		bank_scroll_date_s = this.pcsDateFormatString(this.bank_scroll_date);
		return bank_scroll_date_s;
	}
	public void setBank_scroll_date_s(String bank_scroll_date_s) {
		this.bank_scroll_date_s = bank_scroll_date_s;
		this.bank_scroll_date=this.stringPcsDateFormat(bank_scroll_date_s);
	}
	public Date getPayment_date() {
		return payment_date;
	}
	public void setPayment_date(Date payment_date) {
		this.payment_date = payment_date;
	}
	public String getPayment_date_s() {
		payment_date_s = this.pcsDateFormatString(this.payment_date);
		return payment_date_s;
	}
	public void setPayment_date_s(String payment_date_s) {
		this.payment_date_s = payment_date_s;
		this.payment_date=this.stringPcsDateFormat(payment_date_s);
		
	}
	public String getChecksum() {
		return checksum;
	}
	public void setChecksum(String checksum) {
		this.checksum = checksum;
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
	/*public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}*/
	public String getStatus_flag_desc() {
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
