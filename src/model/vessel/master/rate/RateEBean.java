package model.vessel.master.rate;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;



@Entity
@Table(name="VS_M_NORMAL_RATE")
public class RateEBean implements IAuditEBean,Serializable  {
	private static final long serialVersionUID = 1L;
	
		
	@Id private String rate_cd;//1  total 45 fields in table == EBean field result ok
	
	private String service_cd;//2
	private String vsl_type_cd; //44
	private String rate_details;//3
	private String owned_by_port_flag;//4
	private String min_size;//5
	private String max_size;//6
	private String loc_cat_from;//7
	private String loc_cat_to;//8
	private String loc_cd_from; //45
	private String loc_cd_to;//9
	private String vice_versa_flag;//10
	private String uom_cd;//11
	private String unit_applicable_per;//12
	private String unit_applicable_upto;//13
	private String applicable_rate_cd;//14
	private String inside_rate_inr;//15
	private String inside_rate_usd;//16
	private String in_convt_usd_to_inr_flag;//17
	private String outside_rate_inr;//18
	private String outside_rate_usd;//19
	private String out_convt_usd_to_inr_flag;//20
	private String inside_min_charge_inr;//21
	private String inside_min_charge_usd;//22
	private String outside_min_charge_inr;//23
	private String outside_min_charge_usd;//24
	private String bsd_grt_flag;//25
	private String bsd_occur_flag;//26
	private String bsd_timeperiod_flag;//27
	private String part_thereof_flag;//28
	private String free_period_uom_cd;//29
	private String free_period;//30 
	private String free_period_nationality;//31
	@Temporal(TemporalType.DATE)
	private Date valid_from; //32
	@Temporal(TemporalType.DATE)
	private Date valid_upto; //33
	private String del_flag;//34
	private String more_than_10t_bola_pull_flag; //35
	private String not_utilized_inr; //36
	private String not_utilized_usd; //37
	private String double_bank_percent; //38
	private String ready_to_sail_period_hour;//39 
	private String created_by;//40
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; //41
	private String modified_by; //42
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;//43
	private String closer_flag;
	
	
	@OneToMany(mappedBy="rateEBean",cascade=CascadeType.ALL)
	private List<ExemptionRateDetailEBean> exemptionRateDetailEBean;
	
	@OneToMany(mappedBy="rateEBean",cascade=CascadeType.ALL)
	private List<LevyRateDetailEBean> levyRateDetailEBean;
	
	@OneToMany(mappedBy="rateEBean",cascade=CascadeType.ALL)
	private List<CancellationRateDetailEBean> cancellationRateDetailEBean;
	
	@OneToMany(mappedBy="rateEBean",cascade=CascadeType.ALL)
	private List<DetentionRateDetailEBean> detentionRateDetailEBean;
	
	
	
	
	
	public List<LevyRateDetailEBean> getLevyRateDetailEBean() {
		return levyRateDetailEBean;
	}

	public void setLevyRateDetailEBean(List<LevyRateDetailEBean> levyRateDetailEBean) {
		this.levyRateDetailEBean = levyRateDetailEBean;
	}

	public List<CancellationRateDetailEBean> getCancellationRateDetailEBean() {
		return cancellationRateDetailEBean;
	}

	public void setCancellationRateDetailEBean(
			List<CancellationRateDetailEBean> cancellationRateDetailEBean) {
		this.cancellationRateDetailEBean = cancellationRateDetailEBean;
	}

	

	public List<DetentionRateDetailEBean> getDetentionRateDetailEBean() {
		return detentionRateDetailEBean;
	}

	public void setDetentionRateDetailEBean(
			List<DetentionRateDetailEBean> detentionRateDetailEBean) {
		this.detentionRateDetailEBean = detentionRateDetailEBean;
	}

	public List<ExemptionRateDetailEBean> getExemptionRateDetailEBean() {
		return exemptionRateDetailEBean;
	}

	public void setExemptionRateDetailEBean(
			List<ExemptionRateDetailEBean> exemptionRateDetailEBean) {
		this.exemptionRateDetailEBean = exemptionRateDetailEBean;
	}


	@Transient 
	private String valid_from_s,valid_upto_s,vessel_type_flag,location_flag,unit_flag,duration_flag,time_flag,notutilized_flag,vesseltype,loc_name_from,loc_name_to;
	@Transient 
	private String loc_catName_from,loc_catName_to,uom_desc,application_rate_detail,free_uom_desc,double_banking_flag,delFlagDesc;
	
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

	public String getDouble_banking_flag() {
		return double_banking_flag;
	}
	public void setDouble_banking_flag(String double_banking_flag) {
		this.double_banking_flag = double_banking_flag;
	}
	public String getFree_uom_desc() {
		return free_uom_desc;
	}
	public void setFree_uom_desc(String free_uom_desc) {
		this.free_uom_desc = free_uom_desc;
	}
	public String getApplication_rate_detail() {
		return application_rate_detail;
	}
	public void setApplication_rate_detail(String application_rate_detail) {
		this.application_rate_detail = application_rate_detail;
	}
	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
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
	public String getVesseltype() {
		return vesseltype;
	}
	public void setVesseltype(String vesseltype) {
		this.vesseltype = vesseltype;
	}
	public String getTime_flag() {
		return time_flag;
	}
	public void setTime_flag(String time_flag) {
		this.time_flag = time_flag;
	}
	public String getNotutilized_flag() {
		return notutilized_flag;
	}
	public void setNotutilized_flag(String notutilized_flag) {
		this.notutilized_flag = notutilized_flag;
	}
	public String getDuration_flag() {
		return duration_flag;
	}
	public void setDuration_flag(String duration_flag) {
		this.duration_flag = duration_flag;
	}
	public String getUnit_flag() {
		return unit_flag;
	}
	public void setUnit_flag(String unit_flag) {
		this.unit_flag = unit_flag;
	}
	public String getLocation_flag() {
		return location_flag;
	}
	public void setLocation_flag(String location_flag) {
		this.location_flag = location_flag;
	}
	public String getVessel_type_flag() {
		return vessel_type_flag;
	}
	public void setVessel_type_flag(String vessel_type_flag) {
		this.vessel_type_flag = vessel_type_flag;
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
	
	

	@Transient
	private String service_desc,service_type_key,service_type_desc;
	public String getService_desc() {

		return service_desc;
	}
	public void setService_desc(String service_desc) {
		this.service_desc = service_desc;
	}
	
	
	
	
	public String getService_type_desc() {
		return service_type_desc;
	}

	public void setService_type_desc(String service_type_desc) {
		this.service_type_desc = service_type_desc;
	}

	public String getService_type_key() {
		return service_type_key;
	}

	public void setService_type_key(String service_type_key) {
		this.service_type_key = service_type_key;
	}

	public String getRate_cd() {
		return rate_cd;
	}
	public void setRate_cd(String rate_cd) {
		this.rate_cd = rate_cd;
	}
	public String getService_cd() {
		return service_cd;
	}
	public void setService_cd(String service_cd) {
		this.service_cd = service_cd;
	}
	public String getRate_details() {
		return rate_details;
	}
	public void setRate_details(String rate_details) {
		this.rate_details = rate_details;
	}
	public String getOwned_by_port_flag() {
		return owned_by_port_flag;
	}
	public void setOwned_by_port_flag(String owned_by_port_flag) {
		this.owned_by_port_flag = owned_by_port_flag;
	}
	public String getMin_size() {
		return min_size;
	}
	public void setMin_size(String min_size) {
		this.min_size = min_size;
	}
	public String getMax_size() {
		return max_size;
	}
	public void setMax_size(String max_size) {
		this.max_size = max_size;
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
	public String getLoc_cd_to() {
		return loc_cd_to;
	}
	public void setLoc_cd_to(String loc_cd_to) {
		this.loc_cd_to = loc_cd_to;
	}
	public String getVice_versa_flag() {
		return vice_versa_flag;
	}
	public void setVice_versa_flag(String vice_versa_flag) {
		this.vice_versa_flag = vice_versa_flag;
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
	public String getApplicable_rate_cd() {
		return applicable_rate_cd;
	}
	public void setApplicable_rate_cd(String applicable_rate_cd) {
		this.applicable_rate_cd = applicable_rate_cd;
	}
	public String getInside_rate_inr() {
		return inside_rate_inr;
	}
	public void setInside_rate_inr(String inside_rate_inr) {
		this.inside_rate_inr = inside_rate_inr;
	}
	public String getInside_rate_usd() {
		return inside_rate_usd;
	}
	public void setInside_rate_usd(String inside_rate_usd) {
		this.inside_rate_usd = inside_rate_usd;
	}
	public String getIn_convt_usd_to_inr_flag() {
		return in_convt_usd_to_inr_flag;
	}
	public void setIn_convt_usd_to_inr_flag(String in_convt_usd_to_inr_flag) {
		this.in_convt_usd_to_inr_flag = in_convt_usd_to_inr_flag;
	}
	public String getOutside_rate_inr() {
		return outside_rate_inr;
	}
	public void setOutside_rate_inr(String outside_rate_inr) {
		this.outside_rate_inr = outside_rate_inr;
	}
	public String getOutside_rate_usd() {
		return outside_rate_usd;
	}
	public void setOutside_rate_usd(String outside_rate_usd) {
		this.outside_rate_usd = outside_rate_usd;
	}
	public String getOut_convt_usd_to_inr_flag() {
		return out_convt_usd_to_inr_flag;
	}
	public void setOut_convt_usd_to_inr_flag(String out_convt_usd_to_inr_flag) {
		this.out_convt_usd_to_inr_flag = out_convt_usd_to_inr_flag;
	}
	public String getInside_min_charge_inr() {
		return inside_min_charge_inr;
	}
	public void setInside_min_charge_inr(String inside_min_charge_inr) {
		this.inside_min_charge_inr = inside_min_charge_inr;
	}
	public String getInside_min_charge_usd() {
		return inside_min_charge_usd;
	}
	public void setInside_min_charge_usd(String inside_min_charge_usd) {
		this.inside_min_charge_usd = inside_min_charge_usd;
	}
	public String getOutside_min_charge_inr() {
		return outside_min_charge_inr;
	}
	public void setOutside_min_charge_inr(String outside_min_charge_inr) {
		this.outside_min_charge_inr = outside_min_charge_inr;
	}
	public String getOutside_min_charge_usd() {
		return outside_min_charge_usd;
	}
	public void setOutside_min_charge_usd(String outside_min_charge_usd) {
		this.outside_min_charge_usd = outside_min_charge_usd;
	}
	public String getBsd_grt_flag() {
		return bsd_grt_flag;
	}
	public void setBsd_grt_flag(String bsd_grt_flag) {
		this.bsd_grt_flag = bsd_grt_flag;
	}
	public String getBsd_occur_flag() {
		return bsd_occur_flag;
	}
	public void setBsd_occur_flag(String bsd_occur_flag) {
		this.bsd_occur_flag = bsd_occur_flag;
	}
	public String getBsd_timeperiod_flag() {
		return bsd_timeperiod_flag;
	}
	public void setBsd_timeperiod_flag(String bsd_timeperiod_flag) {
		this.bsd_timeperiod_flag = bsd_timeperiod_flag;
	}
	public String getPart_thereof_flag() {
		return part_thereof_flag;
	}
	public void setPart_thereof_flag(String part_thereof_flag) {
		this.part_thereof_flag = part_thereof_flag;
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
	public String getFree_period_nationality() {
		return free_period_nationality;
	}
	public void setFree_period_nationality(String free_period_nationality) {
		this.free_period_nationality = free_period_nationality;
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
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}
	public String getMore_than_10t_bola_pull_flag() {
		return more_than_10t_bola_pull_flag;
	}
	public void setMore_than_10t_bola_pull_flag(String more_than_10t_bola_pull_flag) {
		this.more_than_10t_bola_pull_flag = more_than_10t_bola_pull_flag;
	}
	public String getNot_utilized_inr() {
		return not_utilized_inr;
	}
	public void setNot_utilized_inr(String not_utilized_inr) {
		this.not_utilized_inr = not_utilized_inr;
	}
	public String getNot_utilized_usd() {
		return not_utilized_usd;
	}
	public void setNot_utilized_usd(String not_utilized_usd) {
		this.not_utilized_usd = not_utilized_usd;
	}
	public String getDouble_bank_percent() {
		return double_bank_percent;
	}
	public void setDouble_bank_percent(String double_bank_percent) {
		this.double_bank_percent = double_bank_percent;
	}
	public String getReady_to_sail_period_hour() {
		return ready_to_sail_period_hour;
	}
	public void setReady_to_sail_period_hour(String ready_to_sail_period_hour) {
		this.ready_to_sail_period_hour = ready_to_sail_period_hour;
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
	
	// added later-----
	
	public String getVsl_type_cd() {
		return vsl_type_cd;
	}
	public void setVsl_type_cd(String vsl_type_cd) {
		this.vsl_type_cd = vsl_type_cd;
	}
	public String getLoc_cd_from() {
		return loc_cd_from;
	}
	public void setLoc_cd_from(String loc_cd_from) {
		this.loc_cd_from = loc_cd_from;
	}

	//-------------------------------------------------
	public String getCloser_flag() {
		return closer_flag;
	}

	public void setCloser_flag(String closer_flag) {
		this.closer_flag = closer_flag;
	}
	
   //-----------------------------------------------------

}
