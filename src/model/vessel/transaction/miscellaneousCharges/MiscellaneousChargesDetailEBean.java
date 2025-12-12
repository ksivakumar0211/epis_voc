package model.vessel.transaction.miscellaneousCharges;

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
@IdClass(MiscellaneousChargesDetailPK.class)
@Table(name="VS_TD_BILL_MISC_ASS")
public class MiscellaneousChargesDetailEBean implements IAuditEBean, Serializable 
{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String bill_misc_no; 
	@Id private String srl_no;
	 
	private String st_appli_flag; 
	
	private String tds_appli_flag;
	@Transient private String tdsSppliFlagDesc;
	
	private String amt; 
	private String st_amt; 
	private String tot_amt; 
	private String remarks; 
	private String tds; 
	private String edu_cess; 
	private String h_edu_cess;
	private String gl_code;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date service_dt; 
	@Transient private String service_dt_s;
	
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String servicedesc;
	@Transient private String servicetypedesc;
	@Transient private String service_type_cd;
	
	@Transient private String incomeDesc;
	
	
	public String getServicetypedesc() {
		return servicetypedesc;
	}
	public void setServicetypedesc(String servicetypedesc) {
		this.servicetypedesc = servicetypedesc;
	}
	public String getService_type_cd() {
		return service_type_cd;
	}
	public void setService_type_cd(String service_type_cd) {
		this.service_type_cd = service_type_cd;
	}
	@ManyToOne
	@JoinColumn(name = "bill_misc_no", insertable = false, updatable = false)
	private MiscellaneousChargesEBean miscellaneousChargesEBean;
	
	
	public MiscellaneousChargesEBean getMiscellaneousChargesEBean() {
		return miscellaneousChargesEBean;
	}
	public void setMiscellaneousChargesEBean(
			MiscellaneousChargesEBean miscellaneousChargesEBean) {
		this.miscellaneousChargesEBean = miscellaneousChargesEBean;
	}
	
	
	public String getServicedesc() {
		return servicedesc;
	}
	public void setServicedesc(String servicedesc) {
		this.servicedesc = servicedesc;
	}
	public String getBill_misc_no() {
		return bill_misc_no;
	}
	public void setBill_misc_no(String bill_misc_no) {
		this.bill_misc_no = bill_misc_no;
	}
	public String getSrl_no() {
		return srl_no;
	}
	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}
	public String getSt_appli_flag() {
		return st_appli_flag;
	}
	public void setSt_appli_flag(String st_appli_flag) {
		this.st_appli_flag = st_appli_flag;
	}
	public String getAmt() {
		return amt;
	}
	public void setAmt(String amt) {
		this.amt = amt;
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
	public String getTds_appli_flag() {
		return tds_appli_flag;
	}
	public void setTds_appli_flag(String tds_appli_flag) {
		this.tds_appli_flag = tds_appli_flag;
	}
	public String getTdsSppliFlagDesc() {
		return tdsSppliFlagDesc;
	}
	public void setTdsSppliFlagDesc(String tdsSppliFlagDesc) {
		this.tdsSppliFlagDesc = tdsSppliFlagDesc;
	}
	public String getIncomeDesc() {
		return incomeDesc;
	}
	public void setIncomeDesc(String incomeDesc) {
		this.incomeDesc = incomeDesc;
	}

}

	
