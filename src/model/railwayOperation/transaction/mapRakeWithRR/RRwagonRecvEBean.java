package model.railwayOperation.transaction.mapRakeWithRR;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import javax.persistence.Table;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;



@Entity
@Table(name="RO_T_RR_WAGON_RECV")
public class RRwagonRecvEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String rake_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date rr_dt;
	@Transient private String rr_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date arrvial_dt;
	@Transient private String arrvial_dt_s;
	
	private String rr_no;
	private String agent_cd;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	//Mapping For Agent Starts //
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agent;
	
	private String agent_category;
	@Transient private String agentNm;
	//@Transient private String agent_category;
	//Mapping For Agent Ends //
	
/*	public String getAgent_category() {
		if (this.agent != null)
		{
			return this.agent.getAgent_category();
		}
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}*/
	
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	
	public String getRake_no() {
		return rake_no;
	}
	
	public void setRake_no(String rake_no) {
		this.rake_no = rake_no;
	}
	public Date getRr_dt() {
		return rr_dt;
	}
	public void setRr_dt(Date rr_dt) {
		this.rr_dt = rr_dt;
	}
	public String getRr_dt_s() {
		rr_dt_s=ModelUtil.dateTimeYYYYToString(this.rr_dt);
		return rr_dt_s;
	}
	public void setRr_dt_s(String rr_dt_s) {
		this.rr_dt_s = rr_dt_s;
		this.rr_dt=ModelUtil.stringToDateTimeYYYY(this.rr_dt_s);
	}
	public Date getArrvial_dt() {
		return arrvial_dt;
	}
	public void setArrvial_dt(Date arrvial_dt) {
		this.arrvial_dt = arrvial_dt;
	}
	public String getArrvial_dt_s() {
		arrvial_dt_s=ModelUtil.dateTimeYYYYToString(this.arrvial_dt);
		return arrvial_dt_s;
	}
	public void setArrvial_dt_s(String arrvial_dt_s) {
		this.arrvial_dt_s = arrvial_dt_s;
		this.arrvial_dt=ModelUtil.stringToDateTimeYYYY(this.arrvial_dt_s);
	}
	public String getRr_no() {
		return rr_no;
	}
	public void setRr_no(String rr_no) {
		this.rr_no = rr_no;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public AgentRegistrationEBean getAgent() {
		return agent;
	}
	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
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
	
}
