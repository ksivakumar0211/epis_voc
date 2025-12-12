package model.portOperation.transaction.cargoRelease;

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
@Table(name="SB_SHUTOUT_VW153")
public class SbShutoutVw153EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String ia_ea_no; 

	private String sb_no;
	
	@Temporal(TemporalType.DATE)
	private Date  application_date;
	@Transient private String  application_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date  sb_date;
	@Transient private String sb_date_s;
	
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public Date getApplication_date() {
		return application_date;
	}
	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}
	public String getApplication_date_s() {
		application_date_s=ModelUtil.dateToString(this.application_date);
		return application_date_s;
	}
	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date=ModelUtil.stringToDate(application_date_s);
	}
	public Date getSb_date() {
		return sb_date;
	}
	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}
	public String getSb_date_s() {
		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
	}

}
