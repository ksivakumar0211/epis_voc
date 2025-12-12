package model.portOperation.transaction.storageOrder;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.vessel.master.detention.DetentionEBean;

@Entity
@Table(name="PO_T_PARTY_1VW122")
public class Party1Vw122EBean implements Serializable {
	
private static final long serialVersionUID = 1L;
	
	@Id private String party_cd; 
	
	private String agent_nm;
	private String active_flag;
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "party_cd")
	@Transient private StorageOrderEBean storeEBean;
	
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
	public StorageOrderEBean getStoreEBean() {
		return storeEBean;
	}
	public void setStoreEBean(StorageOrderEBean storeEBean) {
		this.storeEBean = storeEBean;
	}

}
