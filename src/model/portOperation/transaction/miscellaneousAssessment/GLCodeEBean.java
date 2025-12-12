package model.portOperation.transaction.miscellaneousAssessment;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;

@Entity
@Table(name="GN_M_GL")
public class GLCodeEBean implements IAuditEBean, Serializable  {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String gl_recid; // PK.
	
	private String gl_code;
	private String company_code;
	private String account_group;
	private String gl_description;
	private String activity;
	private String sub_activity;
	private String close_flag;
	private String close_on;

	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private MiscellaneousAssessmentEBean miscellaneousAssessmentEBean;
	
	public MiscellaneousAssessmentEBean getMiscellaneousAssessmentEBean() {
		return miscellaneousAssessmentEBean;
	}
	public void setMiscellaneousAssessmentEBean(
			MiscellaneousAssessmentEBean miscellaneousAssessmentEBean) {
		this.miscellaneousAssessmentEBean = miscellaneousAssessmentEBean;
	}
	// Get-set method of DB-fields.
	public String getGl_recid() {
		return gl_recid;
	}
	public void setGl_recid(String gl_recid) {
		this.gl_recid = gl_recid;
	}
	public String getGl_code() {
		return gl_code;
	}
	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}
	public String getCompany_code() {
		return company_code;
	}
	public void setCompany_code(String company_code) {
		this.company_code = company_code;
	}
	public String getAccount_group() {
		return account_group;
	}
	public void setAccount_group(String account_group) {
		this.account_group = account_group;
	}
	public String getGl_description() {
		return gl_description;
	}
	public void setGl_description(String gl_description) {
		this.gl_description = gl_description;
	}
	public String getActivity() {
		return activity;
	}
	public void setActivity(String activity) {
		this.activity = activity;
	}
	public String getSub_activity() {
		return sub_activity;
	}
	public void setSub_activity(String sub_activity) {
		this.sub_activity = sub_activity;
	}
	public String getClose_flag() {
		return close_flag;
	}
	public void setClose_flag(String close_flag) {
		this.close_flag = close_flag;
	}
	public String getClose_on() {
		return close_on;
	}
	public void setClose_on(String close_on) {
		this.close_on = close_on;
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
	
	
	
}
