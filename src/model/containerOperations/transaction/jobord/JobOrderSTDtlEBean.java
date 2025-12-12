package model.containerOperations.transaction.jobord;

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
import model.util.ModelUtil;
@Entity
@IdClass(JobOrderDtlPK.class)
@Table(name="CT_TD_JOBORD_PCS_ST")
public class JobOrderSTDtlEBean implements IAuditEBean, Serializable{
	

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	@Id private String jobord_dtl_srlno,jobord_document_number,jobord_amendment_number;
	private String cont_no;
	private String iso_code;
	private String cont_type_code;
	@Temporal(TemporalType.TIMESTAMP)
	private Date issue_move_date;
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_of_shifting;
	private String scanning_status;
	private String message_type;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	@Transient private String issue_move_date_s,date_of_shifting_s;
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="jobord_document_number", referencedColumnName="jobord_document_number", insertable=false, updatable=false),
			@JoinColumn(name="jobord_amendment_number", referencedColumnName="jobord_amendment_number", insertable=false, updatable=false)
				})
    private JobOrderSTEBean jobOrderSTEBean;
	
	
	
	
	public JobOrderSTEBean getJobOrderSTEBean() {
		return jobOrderSTEBean;
	}
	public void setJobOrderSTEBean(JobOrderSTEBean jobOrderSTEBean) {
		this.jobOrderSTEBean = jobOrderSTEBean;
	}
	public String getIssue_move_date_s() {
		return this.pcsDateFormatString(this.issue_move_date);
		//return ModelUtil.dateYYYYToString(this.issue_move_date);
		//return issue_move_date_s;
	}
	public void setIssue_move_date_s(String issue_move_date_s) {
		//this.issue_move_date=ModelUtil.stringToDateYYYY(issue_move_date_s);
		this.issue_move_date=this.stringPcsDateFormat(issue_move_date_s);
		this.issue_move_date_s = issue_move_date_s;
	}
	public String getDate_of_shifting_s() {
		return this.pcsDateFormatString(this.date_of_shifting);
		//return ModelUtil.dateYYYYToString(this.date_of_shifting);
		//return date_of_shifting_s;
	}
	public void setDate_of_shifting_s(String date_of_shifting_s) {
		//this.date_of_shifting=ModelUtil.stringToDateYYYY(date_of_shifting_s);
		this.date_of_shifting=this.stringPcsDateFormat(date_of_shifting_s);
		this.date_of_shifting_s = date_of_shifting_s;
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
	public String getJobord_dtl_srlno() {
		return jobord_dtl_srlno;
	}
	public void setJobord_dtl_srlno(String jobord_dtl_srlno) {
		this.jobord_dtl_srlno = jobord_dtl_srlno;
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
	public String getCont_no() {
		return cont_no;
	}
	public void setCont_no(String cont_no) {
		this.cont_no = cont_no;
	}
	public String getIso_code() {
		return iso_code;
	}
	public void setIso_code(String iso_code) {
		this.iso_code = iso_code;
	}
	public String getCont_type_code() {
		return cont_type_code;
	}
	public void setCont_type_code(String cont_type_code) {
		this.cont_type_code = cont_type_code;
	}
	public Date getIssue_move_date() {
		return issue_move_date;
	}
	public void setIssue_move_date(Date issue_move_date) {
		this.issue_move_date = issue_move_date;
	}
	public Date getDate_of_shifting() {
		return date_of_shifting;
	}
	public void setDate_of_shifting(Date date_of_shifting) {
		this.date_of_shifting = date_of_shifting;
	}
	public String getScanning_status() {
		return scanning_status;
	}
	public void setScanning_status(String scanning_status) {
		this.scanning_status = scanning_status;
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
	


}
