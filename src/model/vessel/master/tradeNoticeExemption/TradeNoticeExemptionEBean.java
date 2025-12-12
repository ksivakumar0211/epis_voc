package model.vessel.master.tradeNoticeExemption;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="VS_M_TRADE_NOTICE_EXMP") 
public class TradeNoticeExemptionEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String exemp_cd; // PK
	
	private String exemp_details;
	private String rate_per;
	private String remarks;
	private String del_flag;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_from;
	@Transient private String valid_from_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_upto;
	@Transient private String valid_upto_s;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@Transient
	private String delFlagDesc;


	public String getExemp_cd() {
		return exemp_cd;
	}


	public void setExemp_cd(String exemp_cd) {
		this.exemp_cd = exemp_cd;
	}


	public String getExemp_details() {
		return exemp_details;
	}


	public void setExemp_details(String exemp_details) {
		this.exemp_details = exemp_details;
	}


	public String getRate_per() {
		return rate_per;
	}


	public void setRate_per(String rate_per) {
		this.rate_per = rate_per;
	}


	public String getRemarks() {
		return remarks;
	}


	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}


	public String getDel_flag() {
		return del_flag;
	}


	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}


	public Date getValid_from() {
		return valid_from;
	}


	public void setValid_from(Date valid_from) {
		this.valid_from = valid_from;
	}


	public String getValid_from_s() {
		valid_from_s=ModelUtil.dateTimeYYYYToString(this.valid_from);
		return valid_from_s;
	}


	public void setValid_from_s(String valid_from_s) {
		this.valid_from_s = valid_from_s;
		this.valid_from=ModelUtil.stringToDateTimeYYYY(valid_from_s);
	}


	public Date getValid_upto() {
		return valid_upto;
	}


	public void setValid_upto(Date valid_upto) {
		this.valid_upto = valid_upto;
	}


	public String getValid_upto_s() {
		valid_upto_s=ModelUtil.dateTimeYYYYToString(this.valid_upto);
		return valid_upto_s;
	}


	public void setValid_upto_s(String valid_upto_s) {
		this.valid_upto_s = valid_upto_s;
		this.valid_upto=ModelUtil.stringToDateTimeYYYY(valid_upto_s);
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


	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}


	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

}
