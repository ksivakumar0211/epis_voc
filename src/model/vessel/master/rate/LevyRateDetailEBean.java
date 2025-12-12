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
@Table(name="VS_M_LEVY_RATE")
public class LevyRateDetailEBean implements IAuditEBean,Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id private String levy_cd; //1
	
   private String lavy_class_cd;//2
   private String rate_cd; //3
   private String levy_details; //4
   private String levy_sl;//5 
   private String port_call_from; //6
   private String port_call_to;//7
   private String vice_versa_flag;//8
   
   /* The following line is commented by Achintya on 10-OCT-2012,
    * as because the following field is not an Date field now,
    * it is just a normal AlphaNumeric Field as per DB */
//   @Temporal(TemporalType.TIMESTAMP)
   
   private String period_from;//9
   
   /* The following line is commented by Achintya on 10-OCT-2012,
    * as because the following field is not an Date field now,
    * it is just a normal AlphaNumeric Field as per DB */
//   @Temporal(TemporalType.TIMESTAMP)
   
   private String period_to; //10
   
   private String uom_cd;//11
   private String unit_applicable_per;//12
   private String applicable_rate_cd; //13
   private String vessel_type_cd;//14
   private String free_period_uom_cd;//15
   private String free_period;//16
   private String levy_rate_inr;//17 
   private String levy_rate_usd;//18
   private String part_thereof_flag; //19
   @Temporal(TemporalType.DATE)
   private Date valid_from; //20
   @Temporal(TemporalType.DATE)
   private Date valid_upto; //21
   private String created_by;//22 
   @Temporal(TemporalType.TIMESTAMP)
   private Date created_on; //23
   private String modified_by; //24
   @Temporal(TemporalType.TIMESTAMP)
   private Date modified_on; //25
   private String del_flag; //26
   private String levy_applied_flag; //27
   private String applied_levy_cd;//28
   private String non_work_prd_hld_flag; //29
   private String priority_berth_period; //30
   private String priority_berth_percent; //31
   private String outsting_priority_period;//32
   private String outsting_priority_percent; //33
   private String loc_cat_from;//34
   private String loc_cat_to; //35
   private String loc_cd_from; //36
   private String loc_cd_to; //37
   private String cargo_handle_rate_per_mt; //38
//   private String cargo_type;//39 OK 
   private String dust_cargo_flag;//39 OK 
   private String priority_no; //40 //later added
   
public String getPriority_no() {
	return priority_no;
}
public void setPriority_no(String priority_no) {
	this.priority_no = priority_no;
}
public String getLevy_cd() {
	return levy_cd;
}
public void setLevy_cd(String levy_cd) {
	this.levy_cd = levy_cd;
}
public String getLavy_class_cd() {
	return lavy_class_cd;
}
public void setLavy_class_cd(String lavy_class_cd) {
	this.lavy_class_cd = lavy_class_cd;
}
public String getRate_cd() {
	return rate_cd;
}
public void setRate_cd(String rate_cd) {
	this.rate_cd = rate_cd;
}
public String getLevy_details() {
	return levy_details;
}
public void setLevy_details(String levy_details) {
	this.levy_details = levy_details;
}
public String getLevy_sl() {
	return levy_sl;
}
public void setLevy_sl(String levy_sl) {
	this.levy_sl = levy_sl;
}
public String getPort_call_from() {
	return port_call_from;
}
public void setPort_call_from(String port_call_from) {
	this.port_call_from = port_call_from;
}
public String getPort_call_to() {
	return port_call_to;
}
public void setPort_call_to(String port_call_to) {
	this.port_call_to = port_call_to;
}
public String getVice_versa_flag() {
	return vice_versa_flag;
}
public void setVice_versa_flag(String vice_versa_flag) {
	this.vice_versa_flag = vice_versa_flag;
}
public String getPeriod_from() {
	return period_from;
}
public void setPeriod_from(String period_from) {
	this.period_from = period_from;
}
public String getPeriod_to() {
	return period_to;
}
public void setPeriod_to(String period_to) {
	this.period_to = period_to;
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
public String getApplicable_rate_cd() {
	return applicable_rate_cd;
}
public void setApplicable_rate_cd(String applicable_rate_cd) {
	this.applicable_rate_cd = applicable_rate_cd;
}
public String getVessel_type_cd() {
	return vessel_type_cd;
}
public void setVessel_type_cd(String vessel_type_cd) {
	this.vessel_type_cd = vessel_type_cd;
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
public String getLevy_rate_inr() {
	return levy_rate_inr;
}
public void setLevy_rate_inr(String levy_rate_inr) {
	this.levy_rate_inr = levy_rate_inr;
}
public String getLevy_rate_usd() {
	return levy_rate_usd;
}
public void setLevy_rate_usd(String levy_rate_usd) {
	this.levy_rate_usd = levy_rate_usd;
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
public String getLevy_applied_flag() {
	return levy_applied_flag;
}
public void setLevy_applied_flag(String levy_applied_flag) {
	this.levy_applied_flag = levy_applied_flag;
}
public String getApplied_levy_cd() {
	return applied_levy_cd;
}
public void setApplied_levy_cd(String applied_levy_cd) {
	this.applied_levy_cd = applied_levy_cd;
}
public String getNon_work_prd_hld_flag() {
	return non_work_prd_hld_flag;
}
public void setNon_work_prd_hld_flag(String non_work_prd_hld_flag) {
	this.non_work_prd_hld_flag = non_work_prd_hld_flag;
}
public String getPriority_berth_period() {
	return priority_berth_period;
}
public void setPriority_berth_period(String priority_berth_period) {
	this.priority_berth_period = priority_berth_period;
}
public String getPriority_berth_percent() {
	return priority_berth_percent;
}
public void setPriority_berth_percent(String priority_berth_percent) {
	this.priority_berth_percent = priority_berth_percent;
}
public String getOutsting_priority_period() {
	return outsting_priority_period;
}
public void setOutsting_priority_period(String outsting_priority_period) {
	this.outsting_priority_period = outsting_priority_period;
}
public String getOutsting_priority_percent() {
	return outsting_priority_percent;
}
public void setOutsting_priority_percent(String outsting_priority_percent) {
	this.outsting_priority_percent = outsting_priority_percent;
}
public String getLoc_cat_from() {
	return loc_cat_from;
}
public void setLoc_cat_from(String loc_cat_from) {
	this.loc_cat_from = loc_cat_from;
}
public String getLoc_cat_to() {
	return loc_cat_to;
}
public void setLoc_cat_to(String loc_cat_to) {
	this.loc_cat_to = loc_cat_to;
}
public String getLoc_cd_from() {
	return loc_cd_from;
}
public void setLoc_cd_from(String loc_cd_from) {
	this.loc_cd_from = loc_cd_from;
}
public String getLoc_cd_to() {
	return loc_cd_to;
}
public void setLoc_cd_to(String loc_cd_to) {
	this.loc_cd_to = loc_cd_to;
}
public String getCargo_handle_rate_per_mt() {
	return cargo_handle_rate_per_mt;
}
public void setCargo_handle_rate_per_mt(String cargo_handle_rate_per_mt) {
	this.cargo_handle_rate_per_mt = cargo_handle_rate_per_mt;
}

//public String getCargo_type() {
//	return cargo_type;
//}
//public void setCargo_type(String cargo_type) {
//	this.cargo_type = cargo_type;
//}
 

public String getDust_cargo_flag() {
	return dust_cargo_flag;
}
public void setDust_cargo_flag(String dust_cargo_flag) {
	this.dust_cargo_flag = dust_cargo_flag;
}

@Transient 
private String valid_from_s,valid_upto_s,delFlagDesc;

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
@JoinColumn(name = "rate_cd", insertable = false, updatable = false)
private  RateEBean rateEBean;

public RateEBean getRateEBean() {
	return rateEBean;
}
public void setRateEBean(RateEBean rateEBean) {
	this.rateEBean = rateEBean;
}


@Transient 
private String levy_class_details,uom_desc,free_uom_desc,loc_catName_from,loc_catName_to,loc_name_from,loc_name_to,application_rate_detail,vesseltype,levy_applied_detail,callingfrom,callingto;//cargo_type_name

public String getCallingfrom() {
	return callingfrom;
}
public void setCallingfrom(String callingfrom) {
	this.callingfrom = callingfrom;
}
public String getCallingto() {
	return callingto;
}
public void setCallingto(String callingto) {
	this.callingto = callingto;
}
public String getLevy_applied_detail() {
	return levy_applied_detail;
}
public void setLevy_applied_detail(String levy_applied_detail) {
	this.levy_applied_detail = levy_applied_detail;
}
//public String getCargo_type_name() {
//	return cargo_type_name;
//}
//public void setCargo_type_name(String cargo_type_name) {
//	this.cargo_type_name = cargo_type_name;
//}
public String getVesseltype() {
	return vesseltype;
}
public void setVesseltype(String vesseltype) {
	this.vesseltype = vesseltype;
}
public String getApplication_rate_detail() {
	return application_rate_detail;
}
public void setApplication_rate_detail(String application_rate_detail) {
	this.application_rate_detail = application_rate_detail;
}
public String getFree_uom_desc() {
	return free_uom_desc;
}
public String getUom_desc() {
	return uom_desc;
}
public void setUom_desc(String uom_desc) {
	this.uom_desc = uom_desc;
}
public void setFree_uom_desc(String free_uom_desc) {
	this.free_uom_desc = free_uom_desc;
}
public String getLevy_class_details() {
	return levy_class_details;
}
public void setLevy_class_details(String levy_class_details) {
	this.levy_class_details = levy_class_details;
}

public String getLoc_catName_from() {
	return loc_catName_from;
}
public void setLoc_catName_from(String loc_catName_from) {
	this.loc_catName_from = loc_catName_from;
}
public String getLoc_catName_to() {
	return loc_catName_to;
}
public void setLoc_catName_to(String loc_catName_to) {
	this.loc_catName_to = loc_catName_to;
}
public String getLoc_name_from() {
	return loc_name_from;
}
public void setLoc_name_from(String loc_name_from) {
	this.loc_name_from = loc_name_from;
}
public String getLoc_name_to() {
	return loc_name_to;
}
public void setLoc_name_to(String loc_name_to) {
	this.loc_name_to = loc_name_to;
}

}
