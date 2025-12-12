package model.vessel.transaction.lighterageOperation;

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
import model.vessel.transaction.servicePlan.ServicePlanDtlEBean;

@Entity
@Table(name="VS_TH_SERVICE_LIGHTERAGE")
public class LighterageOperationHeaderEBean  implements IAuditEBean,Serializable{

	
	private static final long serialVersionUID = 1L;
	@Id
	private String vessel_no;
	
	private String vsl_type_cd;
		
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP) 
	private Date created_on;//Date
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP) 
	private Date modified_on;//Date
	
	private String zone_id;
	
	@Temporal(TemporalType.TIMESTAMP) 
	private Date commence_dt;
	@Transient
	private String commence_dt_s;
	@Temporal(TemporalType.TIMESTAMP) 
	private Date completion_dt;
	@Transient
	private String completion_dt_s;
	
	
	@Transient
	private String vessel_name;
	@Transient
	private String agent;
	@Transient
	private String sv_agent;
	@Transient
	private String draft_fwd;
	@Transient
	private String draft_aft;
	@Transient
	private String grt;
	@Transient
	private String anchorage_date_s;
	
	

	
	 @OneToMany(mappedBy="lighterageOperationHeaderEBean",cascade=CascadeType.ALL)
		private List<LighterageOperationDetailEBean> lighterageOperationDetailEBean;

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getVsl_type_cd() {
		return vsl_type_cd;
	}

	public void setVsl_type_cd(String vsl_type_cd) {
		this.vsl_type_cd = vsl_type_cd;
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

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getAgent() {
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	public String getSv_agent() {
		return sv_agent;
	}

	public void setSv_agent(String sv_agent) {
		this.sv_agent = sv_agent;
	}

	public String getDraft_fwd() {
		return draft_fwd;
	}

	public void setDraft_fwd(String draft_fwd) {
		this.draft_fwd = draft_fwd;
	}

	public String getDraft_aft() {
		return draft_aft;
	}

	public void setDraft_aft(String draft_aft) {
		this.draft_aft = draft_aft;
	}

	public String getGrt() {
		return grt;
	}

	public void setGrt(String grt) {
		this.grt = grt;
	}

	public String getAnchorage_date_s() {
		return anchorage_date_s;
	}

	public void setAnchorage_date_s(String anchorage_date_s) {
		this.anchorage_date_s = anchorage_date_s;
		
	}

	public Date getCommence_dt() {
		return commence_dt;
	}

	public void setCommence_dt(Date commence_dt) {
		this.commence_dt = commence_dt;
	}

	public String getCommence_dt_s() {
		commence_dt_s=ModelUtil.dateTimeYYYYToString(this.commence_dt);
		return commence_dt_s;
	}

	public void setCommence_dt_s(String commence_dt_s) {
		this.commence_dt_s = commence_dt_s;
		this.commence_dt=ModelUtil.stringToDateTimeYYYY(commence_dt_s);
	}

	public Date getCompletion_dt() {
		return completion_dt;
	}

	public void setCompletion_dt(Date completion_dt) {
		this.completion_dt = completion_dt;
	}

	public String getCompletion_dt_s() {
		completion_dt_s=ModelUtil.dateTimeYYYYToString(this.completion_dt);
		return completion_dt_s;
	}

	public void setCompletion_dt_s(String completion_dt_s) {
		this.completion_dt_s = completion_dt_s;
		this.completion_dt=ModelUtil.stringToDateTimeYYYY(completion_dt_s);
	}

	public List<LighterageOperationDetailEBean> getLighterageOperationDetailEBean() {
		return lighterageOperationDetailEBean;
	}

	public void setLighterageOperationDetailEBean(
			List<LighterageOperationDetailEBean> lighterageOperationDetailEBean) {
		this.lighterageOperationDetailEBean = lighterageOperationDetailEBean;
	}
	
	
}

