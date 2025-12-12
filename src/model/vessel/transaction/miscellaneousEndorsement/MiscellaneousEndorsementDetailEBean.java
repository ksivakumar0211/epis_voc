package model.vessel.transaction.miscellaneousEndorsement;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@IdClass(MiscEndorsementDtlPK.class)
@Table(name="VS_TD_MISC_END")

public class MiscellaneousEndorsementDetailEBean  implements IAuditEBean,Serializable {
	
private static final long serialVersionUID = 1L;
	
	@Id private String endr_no;
	@Id private String misc_cfs_no;
	
	private String service_amt;
	private String st_amt;
	private String tot_amt;
	private String remarks;
	private String tds;
	private String edu_cess;
	private String h_edu_cess;
	private String gl_code;
		
	private String asst_amt;
	private String asst_st_amt;
	private String asst_edu_cess;
	private String asst_h_edu_cess;
	private String asst_tds;
	private String asst_tot_amt;
	
	private String refund_amt;
	private String refund_st_amt;
	private String refund_edu_cess;
	private String refund_h_edu_cess;
	private String refund_tds;
	private String refund_tot_amt;
	
	private String st_appli_flag;
	@Transient private String stAppliFlagDesc;
	
	private String tds_appli_flag;
	@Transient private String tdsAppliFlagDesc;
	
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Temporal(TemporalType.DATE)
	private Date service_dt;
	@Transient private String service_dt_s;
	
	@Transient private String incomeDesc;
	
	@ManyToOne
	@JoinColumn(name = "endr_no", insertable = false, updatable = false)
	private MiscellaneousEndorsementEBean miscEndorsementEBean;
	

	public String getEndr_no() {
		return endr_no;
	}

	public void setEndr_no(String endr_no) {
		this.endr_no = endr_no;
	}

	public String getSt_amt() {
		return st_amt;
	}

	public void setSt_amt(String st_amt) {
		this.st_amt = st_amt;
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

	public String getRefund_amt() {
		return refund_amt;
	}

	public void setRefund_amt(String refund_amt) {
		this.refund_amt = refund_amt;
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

	public Date getService_dt() {
		return service_dt;
	}

	public void setService_dt(Date service_dt) {
		this.service_dt = service_dt;
	}

	public String getService_dt_s() {
		service_dt_s=ModelUtil.dateYYYYToString(this.service_dt);
		return service_dt_s;
	}

	public void setService_dt_s(String service_dt_s) {
		this.service_dt_s = service_dt_s;
		this.service_dt=ModelUtil.stringToDateYYYY(service_dt_s);
	}

	public MiscellaneousEndorsementEBean getMiscEndorsementEBean() {
		return miscEndorsementEBean;
	}

	public void setMiscEndorsementEBean(
			MiscellaneousEndorsementEBean miscEndorsementEBean) {
		this.miscEndorsementEBean = miscEndorsementEBean;
	}

	public String getIncomeDesc() {
		return incomeDesc;
	}

	public void setIncomeDesc(String incomeDesc) {
		this.incomeDesc = incomeDesc;
	}

	public String getMisc_cfs_no() {
		return misc_cfs_no;
	}

	public void setMisc_cfs_no(String misc_cfs_no) {
		this.misc_cfs_no = misc_cfs_no;
	}

	public String getService_amt() {
		return service_amt;
	}

	public void setService_amt(String service_amt) {
		this.service_amt = service_amt;
	}

	public String getAsst_amt() {
		return asst_amt;
	}

	public void setAsst_amt(String asst_amt) {
		this.asst_amt = asst_amt;
	}

	public String getAsst_st_amt() {
		return asst_st_amt;
	}

	public void setAsst_st_amt(String asst_st_amt) {
		this.asst_st_amt = asst_st_amt;
	}

	public String getAsst_edu_cess() {
		return asst_edu_cess;
	}

	public void setAsst_edu_cess(String asst_edu_cess) {
		this.asst_edu_cess = asst_edu_cess;
	}

	public String getAsst_h_edu_cess() {
		return asst_h_edu_cess;
	}

	public void setAsst_h_edu_cess(String asst_h_edu_cess) {
		this.asst_h_edu_cess = asst_h_edu_cess;
	}

	public String getAsst_tds() {
		return asst_tds;
	}

	public void setAsst_tds(String asst_tds) {
		this.asst_tds = asst_tds;
	}

	public String getAsst_tot_amt() {
		return asst_tot_amt;
	}

	public void setAsst_tot_amt(String asst_tot_amt) {
		this.asst_tot_amt = asst_tot_amt;
	}

	public String getRefund_st_amt() {
		return refund_st_amt;
	}

	public void setRefund_st_amt(String refund_st_amt) {
		this.refund_st_amt = refund_st_amt;
	}

	public String getRefund_edu_cess() {
		return refund_edu_cess;
	}

	public void setRefund_edu_cess(String refund_edu_cess) {
		this.refund_edu_cess = refund_edu_cess;
	}

	public String getRefund_h_edu_cess() {
		return refund_h_edu_cess;
	}

	public void setRefund_h_edu_cess(String refund_h_edu_cess) {
		this.refund_h_edu_cess = refund_h_edu_cess;
	}

	public String getRefund_tds() {
		return refund_tds;
	}

	public void setRefund_tds(String refund_tds) {
		this.refund_tds = refund_tds;
	}

	public String getRefund_tot_amt() {
		return refund_tot_amt;
	}

	public void setRefund_tot_amt(String refund_tot_amt) {
		this.refund_tot_amt = refund_tot_amt;
	}
}
