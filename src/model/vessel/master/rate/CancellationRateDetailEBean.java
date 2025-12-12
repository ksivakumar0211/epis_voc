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
@Table(name="VS_M_CANCELLATION_RATE")
public class CancellationRateDetailEBean implements IAuditEBean,Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id private String cancel_chrg_cd; //1
	
	private String rate_cd; //2
	private String cancel_sl; //3
	private String cancel_chrg_details; //4
	private String max_perd_limit_uom_cd; //5
	private String max_perd_limit_unit_appl_per; //6
	private String calc_frm_tm_of_appln_flag; //7
	private String calc_frm_comm_of_serv_flag; //8
	private String uom_cd; //21 OK
	private String unit_applicable_per; //9
	private String min_charge_inr; //10
	private String min_charge_usd; //11
	private String max_charge_inr; //12
	private String max_charge_usd; //13
	@Temporal(TemporalType.DATE)
	private Date valid_from;//14
	@Temporal(TemporalType.DATE)
	private Date valid_upto;//15
	private String created_by;//16 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; //17
	private String modified_by; //18
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; //19
	private String del_flag;//20
	
	
	public String getCancel_chrg_cd() {
		return cancel_chrg_cd;
	}
	public void setCancel_chrg_cd(String cancel_chrg_cd) {
		this.cancel_chrg_cd = cancel_chrg_cd;
	}
	public String getRate_cd() {
		return rate_cd;
	}
	public void setRate_cd(String rate_cd) {
		this.rate_cd = rate_cd;
	}
	public String getCancel_sl() {
		return cancel_sl;
	}
	public void setCancel_sl(String cancel_sl) {
		this.cancel_sl = cancel_sl;
	}
	public String getCancel_chrg_details() {
		return cancel_chrg_details;
	}
	public void setCancel_chrg_details(String cancel_chrg_details) {
		this.cancel_chrg_details = cancel_chrg_details;
	}
	public String getMax_perd_limit_uom_cd() {
		return max_perd_limit_uom_cd;
	}
	public void setMax_perd_limit_uom_cd(String max_perd_limit_uom_cd) {
		this.max_perd_limit_uom_cd = max_perd_limit_uom_cd;
	}
	public String getMax_perd_limit_unit_appl_per() {
		return max_perd_limit_unit_appl_per;
	}
	public void setMax_perd_limit_unit_appl_per(String max_perd_limit_unit_appl_per) {
		this.max_perd_limit_unit_appl_per = max_perd_limit_unit_appl_per;
	}
	public String getCalc_frm_tm_of_appln_flag() {
		return calc_frm_tm_of_appln_flag;
	}
	public void setCalc_frm_tm_of_appln_flag(String calc_frm_tm_of_appln_flag) {
		this.calc_frm_tm_of_appln_flag = calc_frm_tm_of_appln_flag;
	}
	public String getCalc_frm_comm_of_serv_flag() {
		return calc_frm_comm_of_serv_flag;
	}
	public void setCalc_frm_comm_of_serv_flag(String calc_frm_comm_of_serv_flag) {
		this.calc_frm_comm_of_serv_flag = calc_frm_comm_of_serv_flag;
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
	public String getMin_charge_inr() {
		return min_charge_inr;
	}
	public void setMin_charge_inr(String min_charge_inr) {
		this.min_charge_inr = min_charge_inr;
	}
	public String getMin_charge_usd() {
		return min_charge_usd;
	}
	public void setMin_charge_usd(String min_charge_usd) {
		this.min_charge_usd = min_charge_usd;
	}
	public String getMax_charge_inr() {
		return max_charge_inr;
	}
	public void setMax_charge_inr(String max_charge_inr) {
		this.max_charge_inr = max_charge_inr;
	}
	public String getMax_charge_usd() {
		return max_charge_usd;
	}
	public void setMax_charge_usd(String max_charge_usd) {
		this.max_charge_usd = max_charge_usd;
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
	
	
	@Transient 
	private String valid_from_s,valid_upto_s,max_charge,min_charge,delFlagDesc,period_uom_desc,uom_desc;
	
	public String getPeriod_uom_desc() {
		return period_uom_desc;
	}
	public void setPeriod_uom_desc(String period_uom_desc) {
		this.period_uom_desc = period_uom_desc;
	}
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
	public String getMax_charge() {
	  	  
		   if(this.max_charge_inr==null)
		   {
			   max_charge_inr="";
		   }
		  if(this.max_charge_usd==null)
		   {
			   max_charge_usd="";
		   }
				if(this.max_charge_inr.trim().equals("") && this.max_charge_usd.trim().equals("") )
				{
					 return max_charge;
				}
				else if(this.max_charge_usd.trim().equals("")&& !this.max_charge_inr.trim().equals(""))
				{
					this.max_charge=this.max_charge_inr+" INR";
				}
			   else if(this.max_charge_inr.trim().equals("") && !this.max_charge_usd.trim().equals("") )
				{
					this.max_charge=this.max_charge_usd+" USD";
				}
			   else if(!this.max_charge_inr.trim().equals("") && !this.max_charge_usd.trim().equals("") )
				{
					this.max_charge=this.max_charge_inr+" INR , " +this.max_charge_usd+" USD";
				}
			
		      return max_charge;
	}
	public void setMax_charge(String max_charge) {
		this.max_charge = max_charge;
	}
	
	
	public String getMin_charge() {
		
		
		
		 if(this.min_charge_inr==null)
		   {
			 min_charge_inr="";
		   }
		   if(this.min_charge_usd==null)
		   {
			   min_charge_usd="";
		   }
		 
		if(this.min_charge_inr.trim().equals("") && this.min_charge_usd.trim().equals("") )
		{
			 return min_charge;
		}
		else if(this.min_charge_usd.trim().equals("")&& !this.min_charge_inr.trim().equals(""))
		{
			this.min_charge=this.min_charge_inr+" INR";
		}
	   else if(this.min_charge_inr.trim().equals("") && !this.min_charge_usd.trim().equals("") )
		{
			this.min_charge=this.min_charge_usd+" USD";
		}
	   else if(!this.min_charge_inr.trim().equals("") && !this.min_charge_usd.trim().equals("") )
		{
			this.min_charge=this.min_charge_inr+" INR , "+this.min_charge_usd+" USD";
		}
		return min_charge;
	}
	
	
	
	public void setMin_charge(String min_charge) {
		this.min_charge = min_charge;
	}
	@Transient
	private String period_limit;
	public String getPeriod_limit() {
		
		if(this.max_perd_limit_unit_appl_per==null)
		   {
			max_perd_limit_unit_appl_per="";
		   }
		  if(this.max_perd_limit_unit_appl_per.trim().equals(""))
			{
				 return period_limit;
			}
		  if(!this.max_perd_limit_unit_appl_per.trim().equals("")&& !this.max_perd_limit_uom_cd.trim().equals(""))
		   {
			   this.period_limit =this.max_perd_limit_unit_appl_per +" "+ this.period_uom_desc;
		   }
		return period_limit;
	}
	public void setPeriod_limit(String period_limit) {
		this.period_limit = period_limit;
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
	
	
	
	
}
