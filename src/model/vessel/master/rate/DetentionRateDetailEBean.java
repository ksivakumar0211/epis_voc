package model.vessel.master.rate;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="VS_M_DETENTION_RATE")
public class DetentionRateDetailEBean implements IAuditEBean,Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id private String deten_chrg_cd; 
	
	private String rate_cd; 
	private String deten_chrg_sl; 
	private String deten_chrg_details; 
	private String uom_cd; 
	private String unit_applicable_per;
	private String unit_applicable_upto;
	private String deten_chrg_inr; 
	private String deten_chrg_usd; 
	@Temporal(TemporalType.DATE)
	private Date valid_from; 
	@Temporal(TemporalType.DATE)
	private Date valid_upto; 
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	private String del_flag; 
	private String part_thereof_flag;
	
	
	public String getDeten_chrg_cd() {
		return deten_chrg_cd;
	}
	public void setDeten_chrg_cd(String deten_chrg_cd) {
		this.deten_chrg_cd = deten_chrg_cd;
	}
	public String getRate_cd() {
		return rate_cd;
	}
	public void setRate_cd(String rate_cd) {
		this.rate_cd = rate_cd;
	}
	public String getDeten_chrg_sl() {
		return deten_chrg_sl;
	}
	public void setDeten_chrg_sl(String deten_chrg_sl) {
		this.deten_chrg_sl = deten_chrg_sl;
	}
	public String getDeten_chrg_details() {
		return deten_chrg_details;
	}
	public void setDeten_chrg_details(String deten_chrg_details) {
		this.deten_chrg_details = deten_chrg_details;
	}
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}
	public String getUnit_applicable_per() {
		return unit_applicable_per;
	}
	public void setUnit_applicable_per(String unit_applicable_per) {
		this.unit_applicable_per = unit_applicable_per;
	}
	public String getUnit_applicable_upto() {
		return unit_applicable_upto;
	}
	public void setUnit_applicable_upto(String unit_applicable_upto) {
		this.unit_applicable_upto = unit_applicable_upto;
	}
	public String getDeten_chrg_inr() {
		return deten_chrg_inr;
	}
	public void setDeten_chrg_inr(String deten_chrg_inr) {
		this.deten_chrg_inr = deten_chrg_inr;
	}
	public String getDeten_chrg_usd() {
		return deten_chrg_usd;
	}
	public void setDeten_chrg_usd(String deten_chrg_usd) {
		this.deten_chrg_usd = deten_chrg_usd;
	}
	public Date getValid_from() {
		return valid_from;
	}
	public void setValid_from(Date valid_from) {
		this.valid_from = valid_from;
	}
	public Date getValid_upto() {
		return valid_upto;
	}
	public void setValid_upto(Date valid_upto) {
		this.valid_upto = valid_upto;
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
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}
	public String getPart_thereof_flag() {
		return part_thereof_flag;
	}
	public void setPart_thereof_flag(String part_thereof_flag) {
		this.part_thereof_flag = part_thereof_flag;
	}
	
	@Transient 
	private String valid_from_s,valid_upto_s,delFlagDesc,uom_desc,servicekey,closer_flag;

	
	public String getCloser_flag() {
		return closer_flag;
	}
	public void setCloser_flag(String closer_flag) {
		this.closer_flag = closer_flag;
	}
	public String getServicekey() {
		return servicekey;
	}
	public void setServicekey(String servicekey) {
		this.servicekey = servicekey;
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

	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}


	public String getValid_from_s() {
		valid_from_s = ModelUtil.dateYYYYToString(this.valid_from);

		return valid_from_s;
	}
	public void setValid_from_s(String valid_from_s) {
		this.valid_from_s = valid_from_s;
		this.valid_from = ModelUtil.stringToDateYYYY(valid_from_s);

	}

	public String getValid_upto_s() {
		valid_upto_s = ModelUtil.dateYYYYToString(this.valid_upto);
		return valid_upto_s;
	}
	public void setValid_upto_s(String valid_upto_s) {
		this.valid_upto_s = valid_upto_s;
		this.valid_upto = ModelUtil.stringToDateYYYY(valid_upto_s);
	}
	
	@ManyToOne
	@JoinColumn(name = "rate_cd", insertable = false, updatable = false)
	private  RateEBean rateEBean;

	public RateEBean getRateEBean() {
		return rateEBean;
	}
	public void setRateEBean(RateEBean rateEBean) {
		this.rateEBean = rateEBean;
	}
	
	@OneToMany(mappedBy="detentionRateDetailEBean",cascade=CascadeType.ALL)
	private List<RecursiveDetentionDODEBean> recursiveDetentionDODEBean;


	public List<RecursiveDetentionDODEBean> getRecursiveDetentionDODEBean() {
		return recursiveDetentionDODEBean;
	}
	public void setRecursiveDetentionDODEBean(
			List<RecursiveDetentionDODEBean> recursiveDetentionDODEBean) {
		this.recursiveDetentionDODEBean = recursiveDetentionDODEBean;
	}
	
	
}
