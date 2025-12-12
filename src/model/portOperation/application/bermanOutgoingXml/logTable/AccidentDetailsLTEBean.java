package model.portOperation.application.bermanOutgoingXml.logTable;

import java.io.Serializable;
import java.text.DateFormat;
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

@Entity
@IdClass(AccidentDetailsDtlPK.class)
@Table(name = "VS_TD_BERMAN_ACC_PCS_LT")
public class AccidentDetailsLTEBean implements Serializable{
	
	public AccidentDetailsLTEBean() {
		// TODO Auto-generated constructor stub
	}
	
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	private static final long serialVersionUID = 1L;
	
	@Id
	private String acc_number;
	@Id
	private String berman_document_number;
	@Id
	private String berman_ammendment_number;
	
	private String rec_no;
	private String record_type;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_and_time_of_accident;
	@Transient
	private String date_and_time_of_accident_s;
	
	private String details_of_accident;
	private String party_nm_res_for_wreckage_remo;
	private String port_code_vessel_last_inspect;
	private String created_by;
	private String message;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	@Transient
	private String created_on_s;

	private String modified_by;

	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	@Transient
	private String modified_on_s;
	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name = "berman_document_number", referencedColumnName = "berman_document_number", insertable = false, updatable = false),
			@JoinColumn(name = "berman_ammendment_number", referencedColumnName = "berman_ammendment_number", insertable = false, updatable = false) })
	private BermanApplicationHdrLTEBean bermanApplicationSTEHdr;
	
	public String getAcc_number() {
		return acc_number;
	}
	public void setAcc_number(String acc_number) {
		this.acc_number = acc_number;
	}
	public String getBerman_document_number() {
		return berman_document_number;
	}
	public void setBerman_document_number(String berman_document_number) {
		this.berman_document_number = berman_document_number;
	}
	public String getBerman_ammendment_number() {
		return berman_ammendment_number;
	}
	public void setBerman_ammendment_number(String berman_ammendment_number) {
		this.berman_ammendment_number = berman_ammendment_number;
	}
	public String getRec_no() {
		return rec_no;
	}
	public void setRec_no(String rec_no) {
		this.rec_no = rec_no;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public Date getDate_and_time_of_accident() {
		return date_and_time_of_accident;
	}
	public void setDate_and_time_of_accident(Date date_and_time_of_accident) {
		this.date_and_time_of_accident = date_and_time_of_accident;
	}
	public String getDate_and_time_of_accident_s() {
		date_and_time_of_accident_s = this
				.pcsDateFormatString(this.date_and_time_of_accident);
		return date_and_time_of_accident_s;
	}
	public void setDate_and_time_of_accident_s(String date_and_time_of_accident_s) {
		this.date_and_time_of_accident_s = date_and_time_of_accident_s;
		this.date_and_time_of_accident = this
				.stringPcsDateFormat(date_and_time_of_accident_s);
	}
	public String getDetails_of_accident() {
		return details_of_accident;
	}
	public void setDetails_of_accident(String details_of_accident) {
		this.details_of_accident = details_of_accident;
	}
	public String getParty_nm_res_for_wreckage_remo() {
		return party_nm_res_for_wreckage_remo;
	}
	public void setParty_nm_res_for_wreckage_remo(
			String party_nm_res_for_wreckage_remo) {
		this.party_nm_res_for_wreckage_remo = party_nm_res_for_wreckage_remo;
	}
	public String getPort_code_vessel_last_inspect() {
		return port_code_vessel_last_inspect;
	}
	public void setPort_code_vessel_last_inspect(
			String port_code_vessel_last_inspect) {
		this.port_code_vessel_last_inspect = port_code_vessel_last_inspect;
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
		} catch (Exception e) {				//'ParseException' has been commented on 26.11.2012.
		}
		return date;
	}
	public BermanApplicationHdrLTEBean getBermanApplicationSTEHdr() {
		return bermanApplicationSTEHdr;
	}
	public void setBermanApplicationSTEHdr(
			BermanApplicationHdrLTEBean bermanApplicationSTEHdr) {
		this.bermanApplicationSTEHdr = bermanApplicationSTEHdr;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

}
