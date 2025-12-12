package model.railwayOperation.transaction.endorsement;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name = "RO_TH_ENDORSE_RAIL")
public class EndorsementHdrEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;

	@Id private String endr_bill_no; // PK

	private String agent_cd;
	private String assessed_tot_amt;
	private String assessed_tot_ser_tax;
	private String assessed_tot_tds;
	private String actual_tot_amt;
	private String actual_tot_ser_tax;
	private String actual_tot_tds;
	private String tot_refund_amt;
	private String remarks;
	private String authorized_by;
	private String income_code;
	private String zone_id;
	private String assessed_amt;
	private String actual_amt;
	private String vessel_no;
	private String vessel_name;
	private String agent_category;
	
	private Date endorse_date;
	@Transient private String endorse_date_s;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agent;
	
	@Transient private String agentNm;
	@Transient private String tot_refund_amt_abs;
	
	
	//Mapping with Detail : Starts
	
		@OneToMany(mappedBy="endorsementHdr",cascade=CascadeType.ALL)
	    private List<EndorsementDtlEBean> endorsementDtl;
		
	//Mapping with Detail : Ends
		
	public String getEndr_bill_no() {
		return endr_bill_no;
	}
	public void setEndr_bill_no(String endr_bill_no) {
		this.endr_bill_no = endr_bill_no;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getAssessed_tot_amt() {
		return assessed_tot_amt;
	}
	public void setAssessed_tot_amt(String assessed_tot_amt) {
		this.assessed_tot_amt = assessed_tot_amt;
	}
	public String getAssessed_tot_ser_tax() {
		return assessed_tot_ser_tax;
	}
	public void setAssessed_tot_ser_tax(String assessed_tot_ser_tax) {
		this.assessed_tot_ser_tax = assessed_tot_ser_tax;
	}
	public String getAssessed_tot_tds() {
		return assessed_tot_tds;
	}
	public void setAssessed_tot_tds(String assessed_tot_tds) {
		this.assessed_tot_tds = assessed_tot_tds;
	}
	public String getActual_tot_amt() {
		return actual_tot_amt;
	}
	public void setActual_tot_amt(String actual_tot_amt) {
		this.actual_tot_amt = actual_tot_amt;
	}
	public String getActual_tot_ser_tax() {
		return actual_tot_ser_tax;
	}
	public void setActual_tot_ser_tax(String actual_tot_ser_tax) {
		this.actual_tot_ser_tax = actual_tot_ser_tax;
	}
	public String getActual_tot_tds() {
		return actual_tot_tds;
	}
	public void setActual_tot_tds(String actual_tot_tds) {
		this.actual_tot_tds = actual_tot_tds;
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
	public String getIncome_code() {
		return income_code;
	}
	public void setIncome_code(String income_code) {
		this.income_code = income_code;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public Date getEndorse_date() {
		return endorse_date;
	}
	public void setEndorse_date(Date endorse_date) {
		this.endorse_date = endorse_date;
	}
	public String getEndorse_date_s() {
		endorse_date_s=ModelUtil.dateTimeYYYYToString(this.endorse_date);
		return endorse_date_s;
	}
	public void setEndorse_date_s(String endorse_date_s) {
		this.endorse_date_s = endorse_date_s;
		this.endorse_date=ModelUtil.stringToDateTimeYYYY(this.endorse_date_s);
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
	public List<EndorsementDtlEBean> getEndorsementDtl() {
		return endorsementDtl;
	}
	public String getTot_refund_amt() {
		return tot_refund_amt;
	}
	public void setTot_refund_amt(String tot_refund_amt) {
		this.tot_refund_amt = tot_refund_amt;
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
	public void setEndorsementDtl(List<EndorsementDtlEBean> endorsementDtl) {
		this.endorsementDtl = endorsementDtl;
	}
	public AgentRegistrationEBean getAgent() {
		return agent;
	}
	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}
	public String getAssessed_amt() {
		return assessed_amt;
	}
	public void setAssessed_amt(String assessed_amt) {
		this.assessed_amt = assessed_amt;
	}
	public String getActual_amt() {
		return actual_amt;
	}
	public void setActual_amt(String actual_amt) {
		this.actual_amt = actual_amt;
	}
	public String getTot_refund_amt_abs() {
		return tot_refund_amt_abs;
	}
	public void setTot_refund_amt_abs(String tot_refund_amt_abs) {
		this.tot_refund_amt_abs = tot_refund_amt_abs;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	
	
}
