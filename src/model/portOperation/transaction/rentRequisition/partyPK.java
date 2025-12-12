package model.portOperation.transaction.rentRequisition;

import java.io.Serializable;

import model.vessel.transaction.actualBerthing.ActualBerthingDtlPK;

public class partyPK implements Serializable {


	private static final long serialVersionUID = 1L;

	private String party_cd;
	private String agent_category;
	
	
	public partyPK() {super();}

	public partyPK(String party_cd, String agent_category) {
		super();
		this.party_cd = party_cd;
		this.agent_category = agent_category;
	}

	public int hashCode() {
        return (int) party_cd.hashCode() + agent_category.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ActualBerthingDtlPK)) return false;
        partyPK pk = (partyPK) obj;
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

