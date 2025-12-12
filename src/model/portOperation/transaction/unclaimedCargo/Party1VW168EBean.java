package model.portOperation.transaction.unclaimedCargo;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.storageOrder.StorageOrderEBean;

@Entity
@Table(name="PO_T_PARTY_1VW168")
public class Party1VW168EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String party_cd;

	private String agent_nm;
	private String active_flag;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "party_cd")
	@Transient private UnclaimedCargoEBean unclaimedCargoEBeanForBillingAgent;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "party_cd")
	@Transient private UnclaimedCargoEBean unclaimedCargoEBeanForPaynigAgent;
	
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
	public UnclaimedCargoEBean getUnclaimedCargoEBeanForBillingAgent() {
		return unclaimedCargoEBeanForBillingAgent;
	}
	public void setUnclaimedCargoEBeanForBillingAgent(
			UnclaimedCargoEBean unclaimedCargoEBeanForBillingAgent) {
		this.unclaimedCargoEBeanForBillingAgent = unclaimedCargoEBeanForBillingAgent;
	}
	public UnclaimedCargoEBean getUnclaimedCargoEBeanForPaynigAgent() {
		return unclaimedCargoEBeanForPaynigAgent;
	}
	public void setUnclaimedCargoEBeanForPaynigAgent(
			UnclaimedCargoEBean unclaimedCargoEBeanForPaynigAgent) {
		this.unclaimedCargoEBeanForPaynigAgent = unclaimedCargoEBeanForPaynigAgent;
	}

}
