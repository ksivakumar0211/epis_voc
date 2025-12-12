package model.view;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name="PO_CALINV_VCN_LOG_VW")
public class CargoLogSheetVcnViewEBean implements Serializable{ 
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String calinv_vcn; 
	private String vessel_name; 
	private String status_foreign_coastal; 
	private String status_foreign_coastal_desc; 
	private String vessel_type_code; 
	private String vessel_type;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date actual_time_in;
	@Transient private String actual_time_in_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date actual_time_out;
	@Transient private String actual_time_out_s;
	
	
	private String vessel_no;
	private String sail_out;
	private String zone_id;

	@Temporal(TemporalType.TIMESTAMP)
	private Date anchorage_dt;
	@Transient private String anchorage_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sailed_date;
	@Transient private String sailed_date_s;
	
	public String getCalinv_vcn() {
		return calinv_vcn;
	}


	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}


	public String getVessel_name() {
		return vessel_name;
	}


	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}


	public String getStatus_foreign_coastal() {
		return status_foreign_coastal;
	}


	public void setStatus_foreign_coastal(String status_foreign_coastal) {
		this.status_foreign_coastal = status_foreign_coastal;
	}


	public String getStatus_foreign_coastal_desc() {
		return status_foreign_coastal_desc;
	}


	public void setStatus_foreign_coastal_desc(String status_foreign_coastal_desc) {
		this.status_foreign_coastal_desc = status_foreign_coastal_desc;
	}


	public String getVessel_type_code() {
		return vessel_type_code;
	}


	public void setVessel_type_code(String vessel_type_code) {
		this.vessel_type_code = vessel_type_code;
	}


	public String getVessel_type() {
		return vessel_type;
	}


	public void setVessel_type(String vessel_type) {
		this.vessel_type = vessel_type;
	}


	public Date getActual_time_in() {
		return actual_time_in;
	}


	public void setActual_time_in(Date actual_time_in) {
		this.actual_time_in = actual_time_in;
	}


	public String getActual_time_in_s() {
		actual_time_in_s=ModelUtil.dateTimeYYYYToString(this.actual_time_in);
		return actual_time_in_s;
	}
	
	public void setActual_time_in_s(String actual_time_in_s) {
		this.actual_time_in_s = actual_time_in_s;
		this.actual_time_in=ModelUtil.stringToDateTimeYYYY(actual_time_in_s);
	}


	public Date getActual_time_out() {
		return actual_time_out;
	}


	public void setActual_time_out(Date actual_time_out) {
		this.actual_time_out = actual_time_out;
	}


	public String getActual_time_out_s() {
		actual_time_out_s=ModelUtil.dateTimeYYYYToString(this.actual_time_out);
		return actual_time_out_s;
	}
	
	public void setActual_time_out_s(String actual_time_out_s) {
		this.actual_time_out_s = actual_time_out_s;
		this.actual_time_out=ModelUtil.stringToDateTimeYYYY(actual_time_out_s);
	} 


	public String getVessel_no() {
		return vessel_no;
	}


	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}


	public String getSail_out() {
		return sail_out;
	}


	public void setSail_out(String sail_out) {
		this.sail_out = sail_out;
	}


	public String getZone_id() {
		return zone_id;
	}


	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}


	public Date getAnchorage_dt() {
		return anchorage_dt;
	}


	public void setAnchorage_dt(Date anchorage_dt) {
		this.anchorage_dt = anchorage_dt;
	}


	public String getAnchorage_dt_s() {
		return anchorage_dt_s;
	}


	public void setAnchorage_dt_s(String anchorage_dt_s) {
		this.anchorage_dt_s = anchorage_dt_s;
	}


	public Date getSailed_date() {
		return sailed_date;
	}


	public void setSailed_date(Date sailed_date) {
		this.sailed_date = sailed_date;
	}


	public String getSailed_date_s() {
		return sailed_date_s;
	}


	public void setSailed_date_s(String sailed_date_s) {
		this.sailed_date_s = sailed_date_s;
	}

}
