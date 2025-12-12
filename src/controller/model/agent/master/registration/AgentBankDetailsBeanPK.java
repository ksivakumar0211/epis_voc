package controller.model.agent.master.registration;

import java.io.Serializable;

import javax.persistence.Embeddable;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;


@Embeddable
public class AgentBankDetailsBeanPK implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String agent_bank_code;
	
	@OneToOne
	@JoinColumn(name="party_cd", referencedColumnName="party_cd")
	private AgentRegistrationBean agent;

	public String getAgent_bank_code() {
		return agent_bank_code;
	}

	public void setAgent_bank_code(String agent_bank_code) {
		this.agent_bank_code = agent_bank_code;
	}


	public AgentRegistrationBean getAgent() {
		return agent;
	}

	public void setAgent(AgentRegistrationBean agent) {
		this.agent = agent;
	}
	
	
}
