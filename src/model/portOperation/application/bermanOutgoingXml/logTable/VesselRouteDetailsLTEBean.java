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
@IdClass(VesselRouteDetailsDtlPK.class)
@Table(name = "VS_TD_BERMAN_ROUTE_PCS_LT")
public class VesselRouteDetailsLTEBean implements Serializable{
	
	VesselRouteDetailsLTEBean(){}
	
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	private static final long serialVersionUID = 1L;
	@Id
	private String route_number;
	@Id
	private String berman_document_number;
	@Id
	private String berman_ammendment_number;
	private String record_type;
	private String vcn;
	private String act_visit_seq_no;
	private String port_code;
	private String message;
	
	private String created_by;
	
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
	
	public String getRoute_number() {
		return route_number;
	}
	public void setRoute_number(String route_number) {
		this.route_number = route_number;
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
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getAct_visit_seq_no() {
		return act_visit_seq_no;
	}
	public void setAct_visit_seq_no(String act_visit_seq_no) {
		this.act_visit_seq_no = act_visit_seq_no;
	}
	public String getPort_code() {
		return port_code;
	}
	public void setPort_code(String port_code) {
		this.port_code = port_code;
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
		} catch (Exception e) {					//'ParseException' has been commented on 26.11.2012.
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
