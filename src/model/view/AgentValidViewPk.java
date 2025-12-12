package model.view;

import java.io.Serializable;


public class AgentValidViewPk implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String party_cd;
	private String agent_category;
	public AgentValidViewPk() {
		super();
		// TODO Auto-generated constructor stub
	}
	public AgentValidViewPk(String party_cd, String agent_category) {
		super();
		this.party_cd = party_cd;
		this.agent_category = agent_category;
	}
	
	@Override
	public int hashCode() {
		 return (int) party_cd.hashCode() + agent_category.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof AgentValidViewPk)) return false;
        AgentValidViewPk pk = (AgentValidViewPk) obj;
        
        return pk.party_cd.equals(party_cd) && pk.agent_category.equals(agent_category);
	}
	
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
}
