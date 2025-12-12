package model.agent.master.registration;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import java.util.Date;
import model.util.IAuditEBean;


public class AgentSignatoryDetailsEBeanPK implements Serializable {
	
	

	

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String agent_sig_code;
	private String party_cd;
	
	public AgentSignatoryDetailsEBeanPK(String agent_sig_code, String party_cd) {
		super();
		this.agent_sig_code = agent_sig_code;
		this.party_cd = party_cd;
	}
	public AgentSignatoryDetailsEBeanPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public String getAgent_sig_code() {
		return agent_sig_code;
	}
	public void setAgent_sig_code(String agent_sig_code) {
		this.agent_sig_code = agent_sig_code;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public int hashCode() {
		  return (int) agent_sig_code.hashCode() + party_cd.hashCode();
	}
	
	public boolean equals(Object obj) {
		if (obj == null)
  		return false;
      if (obj == this)
      	return true;
      if (!(obj instanceof AgentSignatoryDetailsEBeanPK))
      	return false;
      
      AgentSignatoryDetailsEBeanPK pk = (AgentSignatoryDetailsEBeanPK) obj;
      return pk.agent_sig_code.equals(agent_sig_code) && pk.party_cd.equals(party_cd);
	}
	
	
	
}
