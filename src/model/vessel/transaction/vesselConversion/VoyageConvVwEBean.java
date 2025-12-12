package model.vessel.transaction.vesselConversion;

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
@Table(name="VS_VOYAGE_CONVT_VW")
public class VoyageConvVwEBean implements Serializable {
	
private static final long serialVersionUID = 1L;

	@Id
	private String vsl_no;
	private String calinv_vcn;
	private String prev_status;
	private String status_foreign_coastal;

	@Temporal(TemporalType.TIMESTAMP)
	private Date conv_date;
	@Transient
	private String conv_date_s;
	
	
	public String getVsl_no() {
		return vsl_no;
	}
	public void setVsl_no(String vsl_no) {
		this.vsl_no = vsl_no;
	}
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getPrev_status() {
		return prev_status;
	}
	public void setPrev_status(String prev_status) {
		this.prev_status = prev_status;
	}
	public String getStatus_foreign_coastal() {
		return status_foreign_coastal;
	}
	public void setStatus_foreign_coastal(String status_foreign_coastal) {
		this.status_foreign_coastal = status_foreign_coastal;
	}
	public Date getConv_date() {
		return conv_date;
	}
	public void setConv_date(Date conv_date) {
		this.conv_date = conv_date;
	}
	public String getConv_date_s() {
		
		conv_date_s=ModelUtil.dateTimeYYYYToString(conv_date);
		return conv_date_s;
	}
	public void setConv_date_s(String conv_date_s) {
		this.conv_date_s = conv_date_s;
		this.conv_date=ModelUtil.stringToDateTimeYYYY(conv_date_s);
	}
}
