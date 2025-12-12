package model.containerOperations.master.sicalSAPPartyMapping;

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
@Table(name = "CT_M_SICAL_PORT_AGENT_MST_MAP")
public class SicalSAPPartyMappingEBean implements IAuditEBean ,Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id 
	private String sical_party_cd;
	
	private String sical_party_name;
	
	private String sical_sap_party_cd;
	@Transient
	private String sical_sap_party_name;
	@OneToOne(fetch= FetchType.EAGER)
	@JoinColumn(name="sical_sap_party_cd" , insertable=false, updatable=false)
	private AgentRegistrationEBean agentForLineEBean;
	
	private String remarks;
	
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	//Getter And Setter Methods (starts)
	public String getSical_party_cd() {
		return sical_party_cd;
	}
	public void setSical_party_cd(String sical_party_cd) {
		this.sical_party_cd = sical_party_cd;
	}
	public String getSical_party_name() {
		return sical_party_name;
	}
	public void setSical_party_name(String sical_party_name) {
		this.sical_party_name = sical_party_name;
	}
	public String getSical_sap_party_cd() {
		return sical_sap_party_cd;
	}
	public void setSical_sap_party_cd(String sical_sap_party_cd) {
		this.sical_sap_party_cd = sical_sap_party_cd;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	public String getSical_sap_party_name() {
		if(agentForLineEBean != null){
			return agentForLineEBean.getAgent_nm();
		}
		return sical_sap_party_name;
	}
	public void setSical_sap_party_name(String sical_sap_party_name) {
		this.sical_sap_party_name = sical_sap_party_name;
	}
	public AgentRegistrationEBean getAgentForLineEBean() {
		return agentForLineEBean;
	}
	public void setAgentForLineEBean(AgentRegistrationEBean agentForLineEBean) {
		this.agentForLineEBean = agentForLineEBean;
	}
	
	//Getter And Setter Methods (ends)
}
