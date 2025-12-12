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
@Table(name="VS_M_EXEMPTION_RATE")
public class ExemptionRateDetailEBean implements IAuditEBean,Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id private String exem_cd; //25
	
	private String rate_cd; //1
	private String exem_rate_details; //2
	private String exem_sl; //3
	private String next_last_port_call; //4
	private String port_operation_flag;//5
	private String non_abvl_berth_flag; //6
	private String ship_idle_flag; //7
	private String tranship_flag; //8
	private String uom_cd;//9
	private String unit_applicable_per;//10 
	private String min_charge_inr; //11
	private String min_charge_usd; //12
	private String max_charge_inr; //13
	private String max_charge_usd; //14
	private String free_period_uom_cd; //15
	private String free_period; //16
	@Temporal(TemporalType.DATE)
	private Date valid_from; //17
	@Temporal(TemporalType.DATE)
	private Date valid_upto; //18
	private String created_by; //19
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; //20
	private String modified_by; //21
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; //22
	private String del_flag; //23
	private String wrf_crane_faclty_avl_flag; //24
	
	
	@ManyToOne
	@JoinColumn(name = "rate_cd", insertable = false, updatable = false)
	private  RateEBean rateEBean;
	
	public RateEBean getRateEBean() {
		return rateEBean;
	}

	public void setRateEBean(RateEBean rateEBean) {
		this.rateEBean = rateEBean;
	}
	@Transient 
	private String valid_from_s,valid_upto_s,based_on_port_call_flag,free_uom_desc,uom_desc,next_last_port_call_Desc,max_charge,min_charge,delFlagDesc;
	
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
					this.max_charge=this.max_charge_inr+" INR , "+this.max_charge_usd+" USD";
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
			this.min_charge=this.min_charge_inr+" INR , " + this.min_charge_usd+" USD";
		}
		return min_charge;
	}
	
	@Transient
	private String period_limit;
	public String getPeriod_limit() {
		
		if(this.free_period==null)
		   {
			free_period="";
		   }
		   if(this.free_period.trim().equals(""))
			{
				 return period_limit;
			}
		   if(!this.free_period.trim().equals("")&& !this.free_period_uom_cd.trim().equals(""))
		   {
			   this.period_limit =this.free_period +" "+ this.free_uom_desc;
		   }
		return period_limit;
	}
	
	public void setMin_charge(String min_charge) {
		this.min_charge = min_charge;
	}
	public String getNext_last_port_call_Desc() {
		return next_last_port_call_Desc;
	}
	public void setNext_last_port_call_Desc(String next_last_port_call_Desc) {
		this.next_last_port_call_Desc = next_last_port_call_Desc;
	}
	public String getFree_uom_desc() {
		return free_uom_desc;
	}
	public void setFree_uom_desc(String free_uom_desc) {
		this.free_uom_desc = free_uom_desc;
	}
	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public String getBased_on_port_call_flag() {
		return based_on_port_call_flag;
	}
	public void setBased_on_port_call_flag(String based_on_port_call_flag) {
		this.based_on_port_call_flag = based_on_port_call_flag;
	}
	public String getExem_cd() {
		return exem_cd;
	}
	public void setExem_cd(String exem_cd) {
		this.exem_cd = exem_cd;
	}
	public String getRate_cd() {
		return rate_cd;
	}
	public void setRate_cd(String rate_cd) {
		this.rate_cd = rate_cd;
	}
	public String getExem_rate_details() {
		return exem_rate_details;
	}
	public void setExem_rate_details(String exem_rate_details) {
		this.exem_rate_details = exem_rate_details;
	}
	public String getExem_sl() {
		return exem_sl;
	}
	public void setExem_sl(String exem_sl) {
		this.exem_sl = exem_sl;
	}
	public String getNext_last_port_call() {
		return next_last_port_call;
	}
	public void setNext_last_port_call(String next_last_port_call) {
		this.next_last_port_call = next_last_port_call;
	}
	public String getPort_operation_flag() {
		return port_operation_flag;
	}
	public void setPort_operation_flag(String port_operation_flag) {
		this.port_operation_flag = port_operation_flag;
	}
	public String getNon_abvl_berth_flag() {
		return non_abvl_berth_flag;
	}
	public void setNon_abvl_berth_flag(String non_abvl_berth_flag) {
		this.non_abvl_berth_flag = non_abvl_berth_flag;
	}
	public String getShip_idle_flag() {
		return ship_idle_flag;
	}
	public void setShip_idle_flag(String ship_idle_flag) {
		this.ship_idle_flag = ship_idle_flag;
	}
	public String getTranship_flag() {
		return tranship_flag;
	}
	public void setTranship_flag(String tranship_flag) {
		this.tranship_flag = tranship_flag;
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
	public String getFree_period_uom_cd() {
		return free_period_uom_cd;
	}
	public void setFree_period_uom_cd(String free_period_uom_cd) {
		this.free_period_uom_cd = free_period_uom_cd;
	}
	public String getFree_period() {
		return free_period;
	}
	public void setFree_period(String free_period) {
		this.free_period = free_period;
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
	public String getWrf_crane_faclty_avl_flag() {
		return wrf_crane_faclty_avl_flag;
	}
	public void setWrf_crane_faclty_avl_flag(String wrf_crane_faclty_avl_flag) {
		this.wrf_crane_faclty_avl_flag = wrf_crane_faclty_avl_flag;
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
	
}
