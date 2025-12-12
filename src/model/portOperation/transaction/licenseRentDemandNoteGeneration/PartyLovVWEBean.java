package model.portOperation.transaction.licenseRentDemandNoteGeneration;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="po_demand_note_party_vw_180")

public class PartyLovVWEBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private String party_cd;
	private String agent_nm;
	private String srlno;
	
	/*Getter Setters Start*/
	
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getAgent_nm() {
		return agent_nm;
	}
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}
	public String getSrlno() {
		return srlno;
	}
	public void setSrlno(String srlno) {
		this.srlno = srlno;
	}
	
	/*Getter Setters End*/
	
	

}
