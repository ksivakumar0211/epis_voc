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


public class AgentBankDetailsPK implements Serializable {
	
	

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String agent_bank_code;
	private String party_cd;
	
	public AgentBankDetailsPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public AgentBankDetailsPK(String agent_bank_code, String party_cd) {
		super();
		this.agent_bank_code = agent_bank_code;
		this.party_cd = party_cd;
	}
	
	
	public String getAgent_bank_code() {
		return agent_bank_code;
	}
	public void setAgent_bank_code(String agent_bank_code) {
		this.agent_bank_code = agent_bank_code;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	
	
	public int hashCode() {
		  return (int) agent_bank_code.hashCode() + party_cd.hashCode();
	}
	
	public boolean equals(Object obj) {
		if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof AgentBankDetailsPK))
        	return false;
        
        AgentBankDetailsPK pk = (AgentBankDetailsPK) obj;
        return pk.agent_bank_code.equals(agent_bank_code) && pk.party_cd.equals(party_cd);
	}
	
}
