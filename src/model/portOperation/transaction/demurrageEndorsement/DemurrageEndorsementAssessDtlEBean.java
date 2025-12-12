package model.portOperation.transaction.demurrageEndorsement;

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

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(AssessmentDetailPK.class)
@Table(name="PO_TD_DEMU_ENDORSEMENT_ASSESS")
public class DemurrageEndorsementAssessDtlEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String ref_endorsement_no; 
	@Id private String ref_assessment_no;
	@Id private String ref_assessment_dtl_no; 
	@Id private String ref_cfs_no;
	@Id private String allotment_order_no;	
	@Id private String party_code;
	@Transient private AgentRegistrationEBean agentRegEBean;
	@Transient private String partyDesc;
	
	private String ref_cfs_amend_no;
	private String process_id;
	
	@Temporal(TemporalType.DATE)
	private Date assess_date; 
	@Transient private String assess_date_s;
	
	private String demand_note_id;				//New field added on 27.03.2013 by Prosenjit Dutta.
	
	private String schedule_id;
	
	@Temporal(TemporalType.DATE)
	private Date interval_start_date; 
	@Transient private String interval_start_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date interval_end_date; 
	@Transient private String interval_end_date_s;
			
	private String interval_days;	
	private String rent_rate;
	private String unit_area;
	private String rented_area;	
	private String rent_amount;
	private String assess_amt;
	
	private String created_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	////////////Many to One Mapping for Endorsement Detail - Header  //////////////	
	@ManyToOne
	@JoinColumn(name = "ref_endorsement_no", referencedColumnName="ref_endorsement_no", insertable = false, updatable = false)
	private DemurrageEndorsementHdrEBean assesmntHeaderEBean;
	public DemurrageEndorsementHdrEBean getAssesmntHeaderEBean() {
		return assesmntHeaderEBean;
	}
	public void setAssesmntHeaderEBean(
			DemurrageEndorsementHdrEBean assesmntHeaderEBean) {
		this.assesmntHeaderEBean = assesmntHeaderEBean;
	}
	
	/** get-set for non-db fields **/
	public AgentRegistrationEBean getAgentRegEBean() {
		return agentRegEBean;
	}
	public void setAgentRegEBean(AgentRegistrationEBean agentRegEBean) {
		this.agentRegEBean = agentRegEBean;
	}
	public String getPartyDesc() {
		if (this.agentRegEBean != null)
		{
			return this.agentRegEBean.getAgent_nm();
		}
		return partyDesc;
	}
	public void setPartyDesc(String partyDesc) {
		this.partyDesc = partyDesc;
	}
	
	
	/** Get-set methods for db fields. **/
	public String getRef_endorsement_no() {
		return ref_endorsement_no;
	}
	public void setRef_endorsement_no(String ref_endorsement_no) {
		this.ref_endorsement_no = ref_endorsement_no;
	}
	public String getRef_assessment_no() {
		return ref_assessment_no;
	}
	public void setRef_assessment_no(String ref_assessment_no) {
		this.ref_assessment_no = ref_assessment_no;
	}
	public String getRef_assessment_dtl_no() {
		return ref_assessment_dtl_no;
	}
	public void setRef_assessment_dtl_no(String ref_assessment_dtl_no) {
		this.ref_assessment_dtl_no = ref_assessment_dtl_no;
	}
	public String getRef_cfs_no() {
		return ref_cfs_no;
	}
	public void setRef_cfs_no(String ref_cfs_no) {
		this.ref_cfs_no = ref_cfs_no;
	}
	public String getRef_cfs_amend_no() {
		return ref_cfs_amend_no;
	}
	public void setRef_cfs_amend_no(String ref_cfs_amend_no) {
		this.ref_cfs_amend_no = ref_cfs_amend_no;
	}
	public String getProcess_id() {
		return process_id;
	}
	public void setProcess_id(String process_id) {
		this.process_id = process_id;
	}
	public String getAllotment_order_no() {
		return allotment_order_no;
	}
	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public String getSchedule_id() {
		return schedule_id;
	}
	public void setSchedule_id(String schedule_id) {
		this.schedule_id = schedule_id;
	}
	public Date getInterval_start_date() {
		return interval_start_date;
	}
	public void setInterval_start_date(Date interval_start_date) {
		this.interval_start_date = interval_start_date;
	}
	public String getInterval_start_date_s() {
		//return interval_start_date_s;
		return ModelUtil.dateYYYYToString(this.interval_start_date);
	}
	public void setInterval_start_date_s(String interval_start_date_s) {
		this.interval_start_date_s = interval_start_date_s;
		this.interval_start_date = ModelUtil.stringToDateYYYY(interval_start_date_s);
	}
	public Date getInterval_end_date() {
		return interval_end_date;
	}
	public void setInterval_end_date(Date interval_end_date) {
		this.interval_end_date = interval_end_date;
	}
	public String getInterval_end_date_s() {
		//return interval_end_date_s;
		return ModelUtil.dateYYYYToString(this.interval_end_date);	
	}
	public void setInterval_end_date_s(String interval_end_date_s) {
		this.interval_end_date_s = interval_end_date_s;
		this.interval_end_date = ModelUtil.stringToDateYYYY(interval_end_date_s);
	}
	public String getInterval_days() {
		return interval_days;
	}
	public void setInterval_days(String interval_days) {
		this.interval_days = interval_days;
	}
	public String getRent_rate() {
		return rent_rate;
	}
	public void setRent_rate(String rent_rate) {
		this.rent_rate = rent_rate;
	}
	public String getUnit_area() {
		return unit_area;
	}
	public void setUnit_area(String unit_area) {
		this.unit_area = unit_area;
	}
	public String getRented_area() {
		return rented_area;
	}
	public void setRented_area(String rented_area) {
		this.rented_area = rented_area;
	}
	public String getRent_amount() {
		return rent_amount;
	}
	public void setRent_amount(String rent_amount) {
		this.rent_amount = rent_amount;
	}
	public String getAssess_amt() {
		return assess_amt;
	}
	public void setAssess_amt(String assess_amt) {
		this.assess_amt = assess_amt;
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
	public Date getAssess_date() {
		return assess_date;
	}
	public void setAssess_date(Date assess_date) {
		this.assess_date = assess_date;
	}
	public String getAssess_date_s() {
		//return assess_date_s;
		return ModelUtil.dateYYYYToString(this.assess_date);		
	}
	public void setAssess_date_s(String assess_date_s) {
		this.assess_date_s = assess_date_s;
		this.assess_date = ModelUtil.stringToDateYYYY(assess_date_s);
	}
	public String getDemand_note_id() {
		return demand_note_id;
	}
	public void setDemand_note_id(String demand_note_id) {
		this.demand_note_id = demand_note_id;
	}
	
	
}
