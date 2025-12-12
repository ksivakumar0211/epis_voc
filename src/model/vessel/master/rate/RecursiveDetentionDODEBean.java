package model.vessel.master.rate;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="VS_M_RECUR_DETEN_RATE")
public class RecursiveDetentionDODEBean implements IAuditEBean,Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id private String recur_deten_chrg_cd;
	
	private String deten_chrg_cd;
	private String recur_sl; 
	private String recur_deten_chrg_detl; 
	private String uom_cd;
	private String unit_applicable_per; 
	private String recur_deten_chrg_inr; 
	private String recur_deten_chrg_usd; 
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
	
	
	
	
	public String getRecur_deten_chrg_cd() {
		return recur_deten_chrg_cd;
	}
	public void setRecur_deten_chrg_cd(String recur_deten_chrg_cd) {
		this.recur_deten_chrg_cd = recur_deten_chrg_cd;
	}
	public String getDeten_chrg_cd() {
		return deten_chrg_cd;
	}
	public void setDeten_chrg_cd(String deten_chrg_cd) {
		this.deten_chrg_cd = deten_chrg_cd;
	}
	public String getRecur_sl() {
		return recur_sl;
	}
	public void setRecur_sl(String recur_sl) {
		this.recur_sl = recur_sl;
	}
	public String getRecur_deten_chrg_detl() {
		return recur_deten_chrg_detl;
	}
	public void setRecur_deten_chrg_detl(String recur_deten_chrg_detl) {
		this.recur_deten_chrg_detl = recur_deten_chrg_detl;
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
	public String getRecur_deten_chrg_inr() {
		return recur_deten_chrg_inr;
	}
	public void setRecur_deten_chrg_inr(String recur_deten_chrg_inr) {
		this.recur_deten_chrg_inr = recur_deten_chrg_inr;
	}
	public String getRecur_deten_chrg_usd() {
		return recur_deten_chrg_usd;
	}
	public void setRecur_deten_chrg_usd(String recur_deten_chrg_usd) {
		this.recur_deten_chrg_usd = recur_deten_chrg_usd;
	}
	

	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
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
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	
	
	
	@Transient 
	private String valid_from_s,valid_upto_s,delFlagDesc,uom_desc;

	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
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
	@JoinColumn(name = "deten_chrg_cd", insertable = false, updatable = false)
	private  DetentionRateDetailEBean detentionRateDetailEBean;




	public DetentionRateDetailEBean getDetentionRateDetailEBean() {
		return detentionRateDetailEBean;
	}
	public void setDetentionRateDetailEBean(
			DetentionRateDetailEBean detentionRateDetailEBean) {
		this.detentionRateDetailEBean = detentionRateDetailEBean;
	}

	
	
}
