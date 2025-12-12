package model.vessel.transaction.vesselEndorsement;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import model.util.IAuditEBean;

@Entity
@Table(name="VS_T_BILL_ENDR_ASST_HIST")
public class VesselEndorsementAssessedHistoryEBean implements IAuditEBean, Serializable{
	
private static final long serialVersionUID = 1L;
	
	@Id private String sl_no;                  
	private String bill_endr_no; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date  bill_endr_dt;           
	private String  serv_req_id;            
	private String  service_cd;            
	private String  rate_cd;               
	private String  basic_amt;           
	private String  exmp_amt;               
	private String  levy_amt ;              
	private String  not_util_amt;           
	private String  cancel_amt;            
	private String  bill_amt;             
	private String  bill_paid_amt;       
	private String  bill_due_amt;         
	private String  terms_condt_cd;        
	private String  dtl_remarks ;           
	private String  created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date  created_on;           
	private String  modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date  modified_on ;          
	private String  port_conv_flag;        
	private String  dredging_levy ;         
	private String  service_tax;           
	private String  tds;                 
	private String  edu_cess;              
	private String  h_edu_cess;           
	private String  gl_code ;               
	private String  ousting_prio_chrg ;     
	private String  port_dues_trip  ;       
	private String  berth_hire_hour;        
	private String  trade_notice_exmp_amt;  
	private String  trade_notice_exmp_cd ;  
	private String  gross_amt;             
	private String  rate;                  
	private String  loc_cd_to;             
	private String  loc_cd_from;  
	@Temporal(TemporalType.TIMESTAMP)
	private Date  hour_calc_st_dt; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date  hour_calc_end_dt;
	
	
	public String getSl_no() {
		return sl_no;
	}
	public void setSl_no(String sl_no) {
		this.sl_no = sl_no;
	}
	public String getBill_endr_no() {
		return bill_endr_no;
	}
	public void setBill_endr_no(String bill_endr_no) {
		this.bill_endr_no = bill_endr_no;
	}
	public Date getBill_endr_dt() {
		return bill_endr_dt;
	}
	public void setBill_endr_dt(Date bill_endr_dt) {
		this.bill_endr_dt = bill_endr_dt;
	}
	public String getServ_req_id() {
		return serv_req_id;
	}
	public void setServ_req_id(String serv_req_id) {
		this.serv_req_id = serv_req_id;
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
	public String getLoc_cd_to() {
		return loc_cd_to;
	}
	public void setLoc_cd_to(String loc_cd_to) {
		this.loc_cd_to = loc_cd_to;
	}
	public String getLoc_cd_from() {
		return loc_cd_from;
	}
	public void setLoc_cd_from(String loc_cd_from) {
		this.loc_cd_from = loc_cd_from;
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
	
	

}
