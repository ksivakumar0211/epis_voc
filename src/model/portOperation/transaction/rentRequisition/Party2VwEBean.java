package model.portOperation.transaction.rentRequisition;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@IdClass(partyPK.class)
@Table(name="PO_T_PARTY_2VW")
public class Party2VwEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	private String party_cd;
	private String agent_nm;
	private String active_flag;
	@Transient private String activeFlagDesc;
	@Id private String agent_category;
	
	private String message_field;//added by Nivedita
	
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
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public String getActiveFlagDesc() {
		if (this.active_flag != null) {
			if (this.active_flag.equals("Y"))
				return "Yes";
			else if (this.active_flag.equals("N"))
				return "No";
			else
				return "...";
		}
		return activeFlagDesc;
	}
	public void setActiveFlagDesc(String activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	public String getMessage_field() {
		return message_field;
	}
	public void setMessage_field(String message_field) {
		this.message_field = message_field;
	}
	
	//Amritava Start
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "party_cd")
//	@Transient prvate RentRequisitionEBean rentRequisitionEBean;

	
	//Amritava End
	
	

}
