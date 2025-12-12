package model.containerOperations.transaction.cfsGeneration;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.containerOperations.master.sicalLine.SicalLineEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
@Entity
@Table(name="CT_T_ASSESS_DEMAND_NOTE")
public class AssessedDemandNoteEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String cfs_no; 
	private String demand_note_id; 
	
	@Temporal(TemporalType.DATE)
	private Date demand_note_gen_date;
	@Transient private String demand_note_gen_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date payment_date;
	@Transient private String payment_date_s;
	
	private String rdn_type;
	
	private String party_cd; 
	@Transient private String party_name;
	
	private String sical_line_code;
	@Transient private String sical_line_code_name;
	
	@Temporal(TemporalType.DATE)
	private Date payable_date;
	@Transient private String payable_date_s;
	
	private String gl_code; 
	private String penalty_days;
	private String total_rent_charge;
	private String service_tax;
	private String edu_cess;
	private String higher_edu_cess;
	private String tot_service_tax;
	private String less_tds;
	private String penalty_amt;
	
	private String grand_total_amt;
	@Transient private String grand_total_amt_temp;
	
	private String remarks;
	private String authorized_by;
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Temporal(TemporalType.DATE)
	private Date cfs_date;
	@Transient private String cfs_date_s;
	
	@Transient private String zone_id;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agent;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "sical_line_code", insertable = false, updatable = false)
	private SicalLineEBean sical;
	
	// Added by Soumita on 20.06.2013 as instructed by Subhabrata Da 
	@Transient private String penalty_percent;
	
	public String getCfs_no() {
		return cfs_no;
	}
	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}
	public String getDemand_note_id() {
		return demand_note_id;
	}
	public void setDemand_note_id(String demand_note_id) {
		this.demand_note_id = demand_note_id;
	}
	public Date getDemand_note_gen_date() {
		return demand_note_gen_date;
	}
	public void setDemand_note_gen_date(Date demand_note_gen_date) {
		this.demand_note_gen_date = demand_note_gen_date;
	}
	public Date getPayment_date() {
		return payment_date;
	}
	public void setPayment_date(Date payment_date) {
		this.payment_date = payment_date;
	}
	public String getRdn_type() {
		return rdn_type;
	}
	public void setRdn_type(String rdn_type) {
		this.rdn_type = rdn_type;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getSical_line_code() {
		return sical_line_code;
	}
	public void setSical_line_code(String sical_line_code) {
		this.sical_line_code = sical_line_code;
	}
	public Date getPayable_date() {
		return payable_date;
	}
	public void setPayable_date(Date payable_date) {
		this.payable_date = payable_date;
	}
	public String getGl_code() {
		return gl_code;
	}
	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}
	public String getPenalty_days() {
		return penalty_days;
	}
	public void setPenalty_days(String penalty_days) {
		this.penalty_days = penalty_days;
	}
	public String getTotal_rent_charge() {
		return total_rent_charge;
	}
	public void setTotal_rent_charge(String total_rent_charge) {
		this.total_rent_charge = total_rent_charge;
	}
	public String getService_tax() {
		return service_tax;
	}
	public void setService_tax(String service_tax) {
		this.service_tax = service_tax;
	}
	public String getEdu_cess() {
		return edu_cess;
	}
	public void setEdu_cess(String edu_cess) {
		this.edu_cess = edu_cess;
	}
	public String getHigher_edu_cess() {
		return higher_edu_cess;
	}
	public void setHigher_edu_cess(String higher_edu_cess) {
		this.higher_edu_cess = higher_edu_cess;
	}
	public String getTot_service_tax() {
		return tot_service_tax;
	}
	public void setTot_service_tax(String tot_service_tax) {
		this.tot_service_tax = tot_service_tax;
	}
	public String getLess_tds() {
		return less_tds;
	}
	public void setLess_tds(String less_tds) {
		this.less_tds = less_tds;
	}
	public String getPenalty_amt() {
		return penalty_amt;
	}
	public void setPenalty_amt(String penalty_amt) {
		this.penalty_amt = penalty_amt;
	}
	public String getGrand_total_amt() {
		return grand_total_amt;
	}
	public void setGrand_total_amt(String grand_total_amt) {
		this.grand_total_amt = grand_total_amt;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getAuthorized_by() {
		return authorized_by;
	}
	public void setAuthorized_by(String authorized_by) {
		this.authorized_by = authorized_by;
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
	public String getDemand_note_gen_date_s() {
		demand_note_gen_date_s=ModelUtil.dateYYYYToString(this.demand_note_gen_date);
		return demand_note_gen_date_s;
	}
	public void setDemand_note_gen_date_s(String demand_note_gen_date_s) {
		this.demand_note_gen_date_s = demand_note_gen_date_s;
		this.demand_note_gen_date=ModelUtil.stringToDateYYYY(demand_note_gen_date_s);
	}
	public String getPayment_date_s() {
		payment_date_s=ModelUtil.dateYYYYToString(this.payment_date);
		return payment_date_s;
	}
	public void setPayment_date_s(String payment_date_s) {
		this.payment_date_s = payment_date_s;
		this.payment_date=ModelUtil.stringToDateYYYY(payment_date_s);
	}
	public String getParty_name() {
		if(this.agent != null)
			return this.agent.getAgent_nm();
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public String getPayable_date_s() {
		payable_date_s=ModelUtil.dateYYYYToString(this.payable_date);
		return payable_date_s;
	}
	public void setPayable_date_s(String payable_date_s) {
		this.payable_date_s = payable_date_s;
		this.payable_date=ModelUtil.stringToDateYYYY(payable_date_s);
	}
	public String getSical_line_code_name() {
		if(this.sical != null)
			return this.sical.getSical_line_name();
		return sical_line_code_name;
	}
	public void setSical_line_code_name(String sical_line_code_name) {
		this.sical_line_code_name = sical_line_code_name;
	}
	public String getGrand_total_amt_temp() {
		return grand_total_amt_temp;
	}
	public void setGrand_total_amt_temp(String grand_total_amt_temp) {
		this.grand_total_amt_temp = grand_total_amt_temp;
	}
	public AgentRegistrationEBean getAgent() {
		return agent;
	}
	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}
	public SicalLineEBean getSical() {
		return sical;
	}
	public void setSical(SicalLineEBean sical) {
		this.sical = sical;
	}
	public Date getCfs_date() {
		return cfs_date;
	}
	public void setCfs_date(Date cfs_date) {
		this.cfs_date = cfs_date;
	}
	public String getCfs_date_s() {
		cfs_date_s=ModelUtil.dateYYYYToString(this.cfs_date);
		return cfs_date_s;
	}
	public void setCfs_date_s(String cfs_date_s) {
		this.cfs_date_s = cfs_date_s;
		this.cfs_date=ModelUtil.stringToDateYYYY(cfs_date_s);
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getPenalty_percent() {
		return penalty_percent;
	}
	public void setPenalty_percent(String penalty_percent) {
		this.penalty_percent = penalty_percent;
	}
	
	
}
