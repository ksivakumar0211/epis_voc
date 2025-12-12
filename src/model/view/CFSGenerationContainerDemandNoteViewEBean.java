package model.view;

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
import model.util.ModelUtil;


@Entity
@Table(name="PO_CT_DEMAND_NOTE_CFS_VW") 
public class CFSGenerationContainerDemandNoteViewEBean implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String process_id;
	@Id private String demand_note_id; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date demand_note_gen_date;
	@Transient private String demand_note_gen_date_s;
	
	private String party_cd;
	private String sical_line_code;
	private String total_no_of_cont;
	private String total_rent_charge;
	private String service_tax;
	private String edu_cess;
	private String higher_edu_cess;
	private String less_tds; 
	private String grand_total_amt;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	private String payment_mode;
	private String confirmation_flag;
	private String demand_note_type;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agent;
	@Transient private String agentNm;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "sical_line_code", insertable = false, updatable = false)
	private SicalLineEBean sical;
	@Transient private String lineNm;
	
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
	public String getTotal_no_of_cont() {
		return total_no_of_cont;
	}
	public void setTotal_no_of_cont(String total_no_of_cont) {
		this.total_no_of_cont = total_no_of_cont;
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
	public String getLess_tds() {
		return less_tds;
	}
	public void setLess_tds(String less_tds) {
		this.less_tds = less_tds;
	}
	public String getGrand_total_amt() {
		return grand_total_amt;
	}
	public void setGrand_total_amt(String grand_total_amt) {
		this.grand_total_amt = grand_total_amt;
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
	public String getProcess_id() {
		return process_id;
	}
	public void setProcess_id(String process_id) {
		this.process_id = process_id;
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public String getConfirmation_flag() {
		return confirmation_flag;
	}
	public void setConfirmation_flag(String confirmation_flag) {
		this.confirmation_flag = confirmation_flag;
	}
	public String getDemand_note_type() {
		return demand_note_type;
	}
	public void setDemand_note_type(String demand_note_type) {
		this.demand_note_type = demand_note_type;
	}
	public String getDemand_note_gen_date_s() {
		demand_note_gen_date_s=ModelUtil.dateYYYYToString(this.demand_note_gen_date);
		return demand_note_gen_date_s;
	}
	public void setDemand_note_gen_date_s(String demand_note_gen_date_s) {
		this.demand_note_gen_date_s = demand_note_gen_date_s;
		this.demand_note_gen_date=ModelUtil.stringToDateYYYY(demand_note_gen_date_s);
	}
	public String getAgentNm() {
		if (this.agent != null)
		{
			return this.agent.getAgent_nm();
		}
		return agentNm;
	}
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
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
	public String getLineNm() {
		if (this.sical != null)
		{
			return this.sical.getSical_line_name();
		}
		return lineNm;
	}
	public void setLineNm(String lineNm) {
		this.lineNm = lineNm;
	}
}
