package model.vessel.transaction.vesselEndorsement;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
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
@IdClass(VesselEndorsementDetailPK.class)
@Table(name="VS_TD_BILL_ENDR")
public class VesselEndorsementDetailEBean implements IAuditEBean, Serializable {


	
private static final long serialVersionUID = 1L;
	
	
	@Id private String bill_endr_no,endr_sl_no; 
	
	private String actual_serv_id; 
	private String service_cd; 
	private String rate_cd; 
	private String basic_amt; 
	private String exmp_amt; 
	private String levy_amt; 
	private String detention_amt; 
	private String not_util_amt; 
	private String cancel_amt; 
	private String bill_amt; 
	private String bill_paid_amt; 
	private String bill_due_amt; 
	private String terms_condt_cd; 
	private String dtl_remarks; 
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String port_conv_flag;
	private String dredging_levy; 
	private String service_tax; 
	private String tds; 
	private String edu_cess;
	private String h_edu_cess; 
	private String gl_code;
	private String ousting_prio_chrg;
	private String port_dues_trip; 
	private String berth_hire_hour ;
	private String trade_notice_exmp_amt; 
	private String trade_notice_exmp_cd; 
	private String gross_amt;
	private String actual_party_cd;
	private String rate;
	private String loc_cd_to;
	private String fc_flag;
	@Temporal(TemporalType.TIMESTAMP)
	private Date hour_calc_st_dt;
	@Temporal(TemporalType.TIMESTAMP)
	private Date hour_calc_end_dt;
	private String ser_wise_ex_rate;
	
	
	public String getSer_wise_ex_rate() {
		return ser_wise_ex_rate;
	}
	public void setSer_wise_ex_rate(String ser_wise_ex_rate) {
		this.ser_wise_ex_rate = ser_wise_ex_rate;
	}
	
	public Date getHour_calc_st_dt() {
		return hour_calc_st_dt;
	}
	public void setHour_calc_st_dt(Date hour_calc_st_dt) {
		this.hour_calc_st_dt = hour_calc_st_dt;
	}
	public Date getHour_calc_end_dt() {
		return hour_calc_end_dt;
	}
	public void setHour_calc_end_dt(Date hour_calc_end_dt) {
		this.hour_calc_end_dt = hour_calc_end_dt;
	}
	
	@ManyToOne
	@JoinColumn(name = "bill_endr_no", insertable = false, updatable = false)
	private VesselEndorsementEBean vesselEndorsementEBean;
	
	
	public VesselEndorsementEBean getVesselEndorsementEBean() {
		return vesselEndorsementEBean;
	}
	public void setVesselEndorsementEBean(
			VesselEndorsementEBean vesselEndorsementEBean) {
		this.vesselEndorsementEBean = vesselEndorsementEBean;
	}
	
	
	@OneToMany(mappedBy="vesselEndorsementDetailEBean",cascade=CascadeType.ALL)
	private List<VesselEndorsementDetaiLevyEBean> vesselEndorsementDetaiLevyEBean;
	
	
	@OneToMany(mappedBy="vesselEndorsementDetailEBean",cascade=CascadeType.ALL)
	private List<VesselEndorsementDetailExemptionEBean> vesselEndorsementDetailExemptionEBean;
	
	public List<VesselEndorsementDetailExemptionEBean> getVesselEndorsementDetailExemptionEBean() {
		return vesselEndorsementDetailExemptionEBean;
	}
	public void setVesselEndorsementDetailExemptionEBean(
			List<VesselEndorsementDetailExemptionEBean> vesselEndorsementDetailExemptionEBean) {
		this.vesselEndorsementDetailExemptionEBean = vesselEndorsementDetailExemptionEBean;
	}
	public List<VesselEndorsementDetailDetentionEBean> getVesselEndorsementDetailDetentionEBean() {
		return vesselEndorsementDetailDetentionEBean;
	}
	public void setVesselEndorsementDetailDetentionEBean(
			List<VesselEndorsementDetailDetentionEBean> vesselEndorsementDetailDetentionEBean) {
		this.vesselEndorsementDetailDetentionEBean = vesselEndorsementDetailDetentionEBean;
	}


	@OneToMany(mappedBy="vesselEndorsementDetailEBean",cascade=CascadeType.ALL)
	private List<VesselEndorsementDetailDetentionEBean> vesselEndorsementDetailDetentionEBean;
	
	
	
	
	public List<VesselEndorsementDetaiLevyEBean> getVesselEndorsementDetaiLevyEBean() {
		return vesselEndorsementDetaiLevyEBean;
	}
	public void setVesselEndorsementDetaiLevyEBean(
			List<VesselEndorsementDetaiLevyEBean> vesselEndorsementDetaiLevyEBean) {
		this.vesselEndorsementDetaiLevyEBean = vesselEndorsementDetaiLevyEBean;
	}


	@Transient
	private String terms_condt_details,service_desc,rate_Details,port_conv_flagDesc,servicekey, exempcode,exempdetail,berthtype,coldmoveflag,coldmoveflagDesc,exmpRate,exmpDetail,voyagestatus,grossamount,tot_service_tax;
	@Transient
	private String hour,basic_amount,addl_charges,cranage_charges,tanker_charge,hour_calc_st_dt_s,hour_calc_end_dt_s,locName; //locname used for report;
	
	
	public String getLocName() {
		return locName;
	}
	public void setLocName(String locName) {
		this.locName = locName;
	}
	public String getHour_calc_st_dt_s() {
		hour_calc_st_dt_s=ModelUtil.dateTimeYYYYToString(this.hour_calc_st_dt);
		return hour_calc_st_dt_s;
	}
	public void setHour_calc_st_dt_s(String hour_calc_st_dt_s) {
		this.hour_calc_st_dt_s = hour_calc_st_dt_s;
		this.hour_calc_st_dt=ModelUtil.stringToDateTimeYYYY(hour_calc_st_dt_s);
	}
	public String getHour_calc_end_dt_s() {
		hour_calc_end_dt_s=ModelUtil.dateTimeYYYYToString(this.hour_calc_end_dt);
		return hour_calc_end_dt_s;
	}
	public void setHour_calc_end_dt_s(String hour_calc_end_dt_s) {
		this.hour_calc_end_dt_s = hour_calc_end_dt_s;
		this.hour_calc_end_dt=ModelUtil.stringToDateTimeYYYY(hour_calc_end_dt_s);
	}
	
	
	public String getHour() {
		return hour;
	}
	public void setHour(String hour) {
		this.hour = hour;
	}
	public String getBasic_amount() {
		return basic_amount;
	}
	public void setBasic_amount(String basic_amount) {
		this.basic_amount = basic_amount;
	}
	public String getAddl_charges() {
		return addl_charges;
	}
	public void setAddl_charges(String addl_charges) {
		this.addl_charges = addl_charges;
	}
	public String getCranage_charges() {
		return cranage_charges;
	}
	public void setCranage_charges(String cranage_charges) {
		this.cranage_charges = cranage_charges;
	}
	public String getTanker_charge() {
		return tanker_charge;
	}
	public void setTanker_charge(String tanker_charge) {
		this.tanker_charge = tanker_charge;
	}
	public String getTot_service_tax() {
		return tot_service_tax;
	}
	public void setTot_service_tax(String tot_service_tax) {
		this.tot_service_tax = tot_service_tax;
	}
	public String getGrossamount() {
		return grossamount;
	}
	public void setGrossamount(String grossamount) {
		this.grossamount = grossamount;
	}
	public String getLoc_cd_to() {
		return loc_cd_to;
	}
	public void setLoc_cd_to(String loc_cd_to) {
		this.loc_cd_to = loc_cd_to;
	}
	public String getVoyagestatus() {
		return voyagestatus;
	}
	public void setVoyagestatus(String voyagestatus) {
		this.voyagestatus = voyagestatus;
	}
	public String getTerms_condt_details() {
		return terms_condt_details;
	}
	public void setTerms_condt_details(String terms_condt_details) {
		this.terms_condt_details = terms_condt_details;
	}
	public String getService_desc() {
		return service_desc;
	}
	public void setService_desc(String service_desc) {
		this.service_desc = service_desc;
	}
	public String getRate_Details() {
		return rate_Details;
	}
	public void setRate_Details(String rate_Details) {
		this.rate_Details = rate_Details;
	}
  public String getPort_conv_flagDesc() {
		
		if(this.port_conv_flag != null)
		{
			if(this.port_conv_flag.equals("N"))
				return "No";
			else 
				if(this.port_conv_flag.equals("Y"))
					return "Yes";
				else
					return "";
		}
		return port_conv_flagDesc;
	}
	public void setPort_conv_flagDesc(String port_conv_flagDesc) {
		this.port_conv_flagDesc = port_conv_flagDesc;
	}
	public String getServicekey() {
		return servicekey;
	}
	public void setServicekey(String servicekey) {
		this.servicekey = servicekey;
	}
	public String getExempcode() {
		return exempcode;
	}
	public void setExempcode(String exempcode) {
		this.exempcode = exempcode;
	}
	public String getExempdetail() {
		return exempdetail;
	}
	public void setExempdetail(String exempdetail) {
		this.exempdetail = exempdetail;
	}
	public String getBill_endr_no() {
		return bill_endr_no;
	}
	public void setBill_endr_no(String bill_endr_no) {
		this.bill_endr_no = bill_endr_no;
	}
	public String getEndr_sl_no() {
		return endr_sl_no;
	}
	public void setEndr_sl_no(String endr_sl_no) {
		this.endr_sl_no = endr_sl_no;
	}
	public String getActual_serv_id() {
		return actual_serv_id;
	}
	public void setActual_serv_id(String actual_serv_id) {
		this.actual_serv_id = actual_serv_id;
	}
	public String getService_cd() {
		return service_cd;
	}
	public void setService_cd(String service_cd) {
		this.service_cd = service_cd;
	}
	public String getRate_cd() {
		return rate_cd;
	}
	public void setRate_cd(String rate_cd) {
		this.rate_cd = rate_cd;
	}
	public String getBasic_amt() {
		return basic_amt;
	}
	public void setBasic_amt(String basic_amt) {
		this.basic_amt = basic_amt;
	}
	public String getExmp_amt() {
		return exmp_amt;
	}
	public void setExmp_amt(String exmp_amt) {
		this.exmp_amt = exmp_amt;
	}
	public String getLevy_amt() {
		return levy_amt;
	}
	public void setLevy_amt(String levy_amt) {
		this.levy_amt = levy_amt;
	}
	public String getDetention_amt() {
		return detention_amt;
	}
	public void setDetention_amt(String detention_amt) {
		this.detention_amt = detention_amt;
	}
	public String getNot_util_amt() {
		return not_util_amt;
	}
	public void setNot_util_amt(String not_util_amt) {
		this.not_util_amt = not_util_amt;
	}
	public String getCancel_amt() {
		return cancel_amt;
	}
	public void setCancel_amt(String cancel_amt) {
		this.cancel_amt = cancel_amt;
	}
	public String getBill_amt() {
		return bill_amt;
	}
	public void setBill_amt(String bill_amt) {
		this.bill_amt = bill_amt;
	}
	public String getBill_paid_amt() {
		return bill_paid_amt;
	}
	public void setBill_paid_amt(String bill_paid_amt) {
		this.bill_paid_amt = bill_paid_amt;
	}
	public String getBill_due_amt() {
		return bill_due_amt;
	}
	public void setBill_due_amt(String bill_due_amt) {
		this.bill_due_amt = bill_due_amt;
	}
	public String getTerms_condt_cd() {
		return terms_condt_cd;
	}
	public void setTerms_condt_cd(String terms_condt_cd) {
		this.terms_condt_cd = terms_condt_cd;
	}
	public String getDtl_remarks() {
		return dtl_remarks;
	}
	public void setDtl_remarks(String dtl_remarks) {
		this.dtl_remarks = dtl_remarks;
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
	public String getPort_conv_flag() {
		return port_conv_flag;
	}
	public void setPort_conv_flag(String port_conv_flag) {
		this.port_conv_flag = port_conv_flag;
	}
	public String getDredging_levy() {
		return dredging_levy;
	}
	public void setDredging_levy(String dredging_levy) {
		this.dredging_levy = dredging_levy;
	}
	public String getService_tax() {
		return service_tax;
	}
	public void setService_tax(String service_tax) {
		this.service_tax = service_tax;
	}
	public String getTds() {
		return tds;
	}
	public void setTds(String tds) {
		this.tds = tds;
	}
	public String getEdu_cess() {
		return edu_cess;
	}
	public void setEdu_cess(String edu_cess) {
		this.edu_cess = edu_cess;
	}
	public String getH_edu_cess() {
		return h_edu_cess;
	}
	public void setH_edu_cess(String h_edu_cess) {
		this.h_edu_cess = h_edu_cess;
	}
	public String getGl_code() {
		return gl_code;
	}
	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}
	public String getOusting_prio_chrg() {
		return ousting_prio_chrg;
	}
	public void setOusting_prio_chrg(String ousting_prio_chrg) {
		this.ousting_prio_chrg = ousting_prio_chrg;
	}
	public String getPort_dues_trip() {
		return port_dues_trip;
	}
	public void setPort_dues_trip(String port_dues_trip) {
		this.port_dues_trip = port_dues_trip;
	}
	public String getBerth_hire_hour() {
		return berth_hire_hour;
	}
	public void setBerth_hire_hour(String berth_hire_hour) {
		this.berth_hire_hour = berth_hire_hour;
	}
	public String getTrade_notice_exmp_amt() {
		return trade_notice_exmp_amt;
	}
	public void setTrade_notice_exmp_amt(String trade_notice_exmp_amt) {
		this.trade_notice_exmp_amt = trade_notice_exmp_amt;
	}
	public String getTrade_notice_exmp_cd() {
		return trade_notice_exmp_cd;
	}
	public void setTrade_notice_exmp_cd(String trade_notice_exmp_cd) {
		this.trade_notice_exmp_cd = trade_notice_exmp_cd;
	}
	public String getGross_amt() {
		return gross_amt;
	}
	public void setGross_amt(String gross_amt) {
		this.gross_amt = gross_amt;
	}
	public String getRate() {
		return rate;
	}
	public void setRate(String rate) {
		this.rate = rate;
	}
	public String getBerthtype() {
		return berthtype;
	}
	public void setBerthtype(String berthtype) {
		this.berthtype = berthtype;
	}
	public String getColdmoveflag() {
		return coldmoveflag;
	}
	public void setColdmoveflag(String coldmoveflag) {
		this.coldmoveflag = coldmoveflag;
	}
	public String getExmpRate() {
		return exmpRate;
	}
	public void setExmpRate(String exmpRate) {
		this.exmpRate = exmpRate;
	}
	public String getExmpDetail() {
		return exmpDetail;
	}
	public void setExmpDetail(String exmpDetail) {
		this.exmpDetail = exmpDetail;
	}
	public String getActual_party_cd() {
		return actual_party_cd;
	}
	public void setActual_party_cd(String actual_party_cd) {
		this.actual_party_cd = actual_party_cd;
	}
	public String getColdmoveflagDesc() {
		return coldmoveflagDesc;
	}
	public void setColdmoveflagDesc(String coldmoveflagDesc) {
		this.coldmoveflagDesc = coldmoveflagDesc;
	}
	public String getFc_flag() {
		return fc_flag;
	}
	public void setFc_flag(String fc_flag) {
		this.fc_flag = fc_flag;
	}
	
	
}
