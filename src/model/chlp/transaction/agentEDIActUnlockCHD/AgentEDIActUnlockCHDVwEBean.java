package model.chlp.transaction.agentEDIActUnlockCHD;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="AGENT_EDI_ACCOUNT_UNLOCK_VW")
public class AgentEDIActUnlockCHDVwEBean implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id private String agent_bank_code;
	private String party_cd,agent_nm,bank_name,branch_name,account_number,agent_category,account_lock ;
	
	@Transient
	public String accountLockDesc;
	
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
	public String getAgent_nm() {
		return agent_nm;
	}
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}
	public String getBank_name() {
		return bank_name;
	}
	public void setBank_name(String bank_name) {
		this.bank_name = bank_name;
	}
	public String getBranch_name() {
		return branch_name;
	}
	public void setBranch_name(String branch_name) {
		this.branch_name = branch_name;
	}
	public String getAccount_number() {
		return account_number;
	}
	public void setAccount_number(String account_number) {
		this.account_number = account_number;
	}
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	public String getAccount_lock() {
		return account_lock;
	}
	public void setAccount_lock(String account_lock) {
		this.account_lock = account_lock;
	}
	public String getAccountLockDesc() {

		if(this.account_lock != null)
		{
			if(this.account_lock.equals("L"))
				return "Locked";
			else 
				if(this.account_lock.equals("U"))
					return "Unlocked";
				else
					return "...";
		}
		
		return accountLockDesc;
	}
	public void setAccountLockDesc(String accountLockDesc) {
		this.accountLockDesc = accountLockDesc;
	}
	


}
