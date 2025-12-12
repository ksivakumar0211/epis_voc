package model.containerOperations.master.linerPartyMapping;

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

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;

@Entity
@Table(name="CT_M_SICAL_PORT_AGENT_MAP_BKP")
public class LinerPartyMappingEBean implements IAuditEBean , Serializable{
	
	private static final long serialVersionUID = 1L;

	@Id private String sical_line_code;
	
	private String sical_line_name;
	private String party_cd	;
	private String terminal_operator;
	private String party_name;
	
	private String sap_line_cd	;
	@Transient private String sap_line_name;
	@OneToOne(fetch= FetchType.EAGER)
	@JoinColumn(name="sap_line_cd" , insertable=false, updatable=false)
	private AgentRegistrationEBean agentForLineEBean;
	
	private String sap_paying_party_cd;
	@Transient private String sap_paying_party_name;
	@OneToOne(fetch= FetchType.EAGER)
	@JoinColumn(name="sap_paying_party_cd" , insertable=false, updatable=false)
	private AgentRegistrationEBean agentForPartyEBean;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	public String getSical_line_code() {
		return sical_line_code;
	}
	public void setSical_line_code(String sical_line_code) {
		this.sical_line_code = sical_line_code;
	}
	public String getSical_line_name() {
		return sical_line_name;
	}
	public void setSical_line_name(String sical_line_name) {
		this.sical_line_name = sical_line_name;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getTerminal_operator() {
		return terminal_operator;
	}
	public void setTerminal_operator(String terminal_operator) {
		this.terminal_operator = terminal_operator;
	}
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public String getSap_line_cd() {
		return sap_line_cd;
	}
	public void setSap_line_cd(String sap_line_cd) {
		this.sap_line_cd = sap_line_cd;
	}
	public String getSap_line_name() {
		if(agentForLineEBean != null){
			return agentForLineEBean.getAgent_nm();
		}
		return sap_line_name;
	}
	public void setSap_line_name(String sap_line_name) {
		this.sap_line_name = sap_line_name;
	}
	public String getSap_paying_party_cd() {
		return sap_paying_party_cd;
	}
	public void setSap_paying_party_cd(String sap_paying_party_cd) {
		this.sap_paying_party_cd = sap_paying_party_cd;
	}
	public String getSap_paying_party_name() {
		if(agentForPartyEBean != null){
			return agentForPartyEBean.getAgent_nm();
		}
		return sap_paying_party_name;
	}
	public void setSap_paying_party_name(String sap_paying_party_name) {
		this.sap_paying_party_name = sap_paying_party_name;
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
	public AgentRegistrationEBean getAgentForLineEBean() {
		return agentForLineEBean;
	}
	public void setAgentForLineEBean(AgentRegistrationEBean agentForLineEBean) {
		this.agentForLineEBean = agentForLineEBean;
	}
	public AgentRegistrationEBean getAgentForPartyEBean() {
		return agentForPartyEBean;
	}
	public void setAgentForPartyEBean(AgentRegistrationEBean agentForPartyEBean) {
		this.agentForPartyEBean = agentForPartyEBean;
	}
	
}
