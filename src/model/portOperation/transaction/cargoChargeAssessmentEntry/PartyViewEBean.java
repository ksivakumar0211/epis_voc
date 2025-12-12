package model.portOperation.transaction.cargoChargeAssessmentEntry;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.dockChallan.DockChallanEBean;

@Entity
@Table(name="PO_T_PARTY_VW")
public class PartyViewEBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@Id 
	private String party_cd; 
	private String agent_nm;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "party_cd")
	@Transient private DockChallanEBean dockChallanInBatchEBean;
	public DockChallanEBean getDockChallanInBatchEBean() {
		return dockChallanInBatchEBean;
	}

	public void setDockChallanInBatchEBean(DockChallanEBean dockChallanInBatchEBean) {
		this.dockChallanInBatchEBean = dockChallanInBatchEBean;
	}

	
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

	
	
}
