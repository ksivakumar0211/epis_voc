package model.portOperation.application.bermanOutgoingXml.logTable;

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

@Entity
@IdClass(BermanApplicationDODPK.class)
@Table(name = "VS_TDOFD_BERMAN_CAR_PCS_LT")
public class BermanApplicationDODLTEBean implements Serializable{

	private static final long serialVersionUID = 1L;
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	
	BermanApplicationDODLTEBean(){}
	@Id
	private String car_dtl_number;
	@Id
	private String car_sum_number;
	@Id
	private String berman_document_number;
	@Id
	private String berman_ammendment_number;
	private String record_type;
	private String hs_code;
	private String cargo_desc;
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
	
	private String cargo_tonnage;
	
	@ManyToOne
	@JoinColumns({			
			@JoinColumn(name = "car_sum_number", referencedColumnName = "car_sum_number", insertable = false, updatable = false),
			@JoinColumn(name = "berman_document_number", referencedColumnName = "berman_document_number", insertable = false, updatable = false),
			@JoinColumn(name = "berman_ammendment_number", referencedColumnName = "berman_ammendment_number", insertable = false, updatable = false) })
	private CargoSummeryDetailsLTEBean cargoSummeryDetails;
	
	
	
	public String getCar_dtl_number() {
		return car_dtl_number;
	}
	public void setCar_dtl_number(String car_dtl_number) {
		this.car_dtl_number = car_dtl_number;
	}
	public String getCar_sum_number() {
		return car_sum_number;
	}
	public void setCar_sum_number(String car_sum_number) {
		this.car_sum_number = car_sum_number;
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
	public String getHs_code() {
		return hs_code;
	}
	public void setHs_code(String hs_code) {
		this.hs_code = hs_code;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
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
	public String getCargo_tonnage() {
		return cargo_tonnage;
	}
	public void setCargo_tonnage(String cargo_tonnage) {
		this.cargo_tonnage = cargo_tonnage;
	}
	public CargoSummeryDetailsLTEBean getCargoSummeryDetails() {
		return cargoSummeryDetails;
	}
	public void setCargoSummeryDetails(
			CargoSummeryDetailsLTEBean cargoSummeryDetails) {
		this.cargoSummeryDetails = cargoSummeryDetails;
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
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

}
