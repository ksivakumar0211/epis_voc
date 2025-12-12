package model.vessel.transaction.vesselMiscellaneousAssessment;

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
@Table(name="VS_T_MISC_ASS")
public class VesselMiscellaneousAssessmentEBean  implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String misc_cfs_no;
	
	
	private String vessel_no;
	private String agent_cd;
	private String agent_cat;
	private String gl_code;
	private String service_amt;
	private String penalty_amount;
	private String st_amt;
	private String edu_cess;
	private String h_edu_cess;
	private String tds;
	private String tot_amt;
	private String remarks;
	private String zone_id;
	
	@Transient private String glDesc;
	
	@Transient private String account_no;
	
	private String payment_mode_flag;
	@Transient private String paymentModeFlagDesc;
	
	private String endor_appli_flag;
	@Transient private String endorAppliFlagDesc;
	
	private String st_appli_flag;
	@Transient private String stAppliFlagDesc;
	
	private String tds_appli_flag;
	@Transient private String tdsAppliFlagDesc;
	
	private String marine_trafic_flag;
	@Transient private String marineTrafficFlagDesc;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date misc_cfs_dt;
	@Transient private String misc_cfs_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date service_dt;
	@Transient private String service_dt_s;
	
	
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String agent;
	@Transient private String vesselName;
	@Transient private String mvMtFlag;
	@Transient private String vcn,endr_no;
	@Transient private String voyagestatus;
	@Transient private String grt;
	@Transient private String nrt;
	@Transient private String loa;
	
	
	public String getMisc_cfs_no() {
		return misc_cfs_no;
	}
	public void setMisc_cfs_no(String misc_cfs_no) {
		this.misc_cfs_no = misc_cfs_no;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getAgent_cat() {
		return agent_cat;
	}
	public void setAgent_cat(String agent_cat) {
		this.agent_cat = agent_cat;
	}
	public String getGl_code() {
		return gl_code;
	}
	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}
	public String getService_amt() {
		return service_amt;
	}
	public void setService_amt(String service_amt) {
		this.service_amt = service_amt;
	}
	public String getPenalty_amount() {
		return penalty_amount;
	}
	public void setPenalty_amount(String penalty_amount) {
		this.penalty_amount = penalty_amount;
	}
	public String getSt_amt() {
		return st_amt;
	}
	public void setSt_amt(String st_amt) {
		this.st_amt = st_amt;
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
	public String getTds() {
		return tds;
	}
	public void setTds(String tds) {
		this.tds = tds;
	}
	public String getTot_amt() {
		return tot_amt;
	}
	public void setTot_amt(String tot_amt) {
		this.tot_amt = tot_amt;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getPayment_mode_flag() {
		return payment_mode_flag;
	}
	public void setPayment_mode_flag(String payment_mode_flag) {
		this.payment_mode_flag = payment_mode_flag;
	}
	public String getPaymentModeFlagDesc() {
		if(this.payment_mode_flag != null)
		{
			if(this.payment_mode_flag.equals("P"))
				return "PCS";
			else
				if(this.payment_mode_flag.equals("E"))
					return "EDI";
				else
					if(this.payment_mode_flag.equals("S"))
						return "SAP";
					else
						return "...";
		}
		return paymentModeFlagDesc;
	}
	public void setPaymentModeFlagDesc(String paymentModeFlagDesc) {
		this.paymentModeFlagDesc = paymentModeFlagDesc;
	}
	public String getEndor_appli_flag() {
		return endor_appli_flag;
	}
	public void setEndor_appli_flag(String endor_appli_flag) {
		this.endor_appli_flag = endor_appli_flag;
	}
	public String getEndorAppliFlagDesc() {
		return endorAppliFlagDesc;
	}
	public void setEndorAppliFlagDesc(String endorAppliFlagDesc) {
		this.endorAppliFlagDesc = endorAppliFlagDesc;
	}
	public String getSt_appli_flag() {
		return st_appli_flag;
	}
	public void setSt_appli_flag(String st_appli_flag) {
		this.st_appli_flag = st_appli_flag;
	}
	public String getStAppliFlagDesc() {
		return stAppliFlagDesc;
	}
	public void setStAppliFlagDesc(String stAppliFlagDesc) {
		this.stAppliFlagDesc = stAppliFlagDesc;
	}
	public String getTds_appli_flag() {
		return tds_appli_flag;
	}
	public void setTds_appli_flag(String tds_appli_flag) {
		this.tds_appli_flag = tds_appli_flag;
	}
	public String getTdsAppliFlagDesc() {
		return tdsAppliFlagDesc;
	}
	public void setTdsAppliFlagDesc(String tdsAppliFlagDesc) {
		this.tdsAppliFlagDesc = tdsAppliFlagDesc;
	}
	public String getMarine_trafic_flag() {
		return marine_trafic_flag;
	}
	public void setMarine_trafic_flag(String marine_trafic_flag) {
		this.marine_trafic_flag = marine_trafic_flag;
	}
	public String getMarineTrafficFlagDesc() {
		return marineTrafficFlagDesc;
	}
	public void setMarineTrafficFlagDesc(String marineTrafficFlagDesc) {
		this.marineTrafficFlagDesc = marineTrafficFlagDesc;
	}
	public Date getMisc_cfs_dt() {
		return misc_cfs_dt;
	}
	public void setMisc_cfs_dt(Date misc_cfs_dt) {
		this.misc_cfs_dt = misc_cfs_dt;
	}
	public String getMisc_cfs_dt_s() {
		misc_cfs_dt_s=ModelUtil.dateTimeYYYYToString(this.misc_cfs_dt);
		return misc_cfs_dt_s;
	}
	public void setMisc_cfs_dt_s(String misc_cfs_dt_s) {
		this.misc_cfs_dt_s = misc_cfs_dt_s;
		this.misc_cfs_dt=ModelUtil.stringToDateTimeYYYY(misc_cfs_dt_s);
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
	public String getGlDesc() {
		return glDesc;
	}
	public void setGlDesc(String glDesc) {
		this.glDesc = glDesc;
	}
	public String getAgent() {
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getMvMtFlag() {
		return mvMtFlag;
	}
	public void setMvMtFlag(String mvMtFlag) {
		this.mvMtFlag = mvMtFlag;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getVoyagestatus() {
		return voyagestatus;
	}
	public void setVoyagestatus(String voyagestatus) {
		this.voyagestatus = voyagestatus;
	}
	public String getGrt() {
		return grt;
	}
	public void setGrt(String grt) {
		this.grt = grt;
	}
	public String getNrt() {
		return nrt;
	}
	public void setNrt(String nrt) {
		this.nrt = nrt;
	}
	public String getLoa() {
		return loa;
	}
	public void setLoa(String loa) {
		this.loa = loa;
	}
	public Date getService_dt() {
		return service_dt;
	}
	public void setService_dt(Date service_dt) {
		this.service_dt = service_dt;
	}
	public String getService_dt_s() {
		service_dt_s=ModelUtil.dateTimeYYYYToString(this.service_dt);
		return service_dt_s;
	}
	public void setService_dt_s(String service_dt_s) {
		this.service_dt_s = service_dt_s;
		this.service_dt=ModelUtil.stringToDateTimeYYYY(service_dt_s);
	}
	public String getEndr_no() {
		return endr_no;
	}
	public void setEndr_no(String endr_no) {
		this.endr_no = endr_no;
	}
	public String getAccount_no() {
		return account_no;
	}
	public void setAccount_no(String account_no) {
		this.account_no = account_no;
	}
	
	
}
