package model.agent.application.etaAmmend;

import java.io.Serializable;

import model.agent.master.registration.AgentBankDetailsPK;

public class ETAAmmendPK implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String vessel_no;
	private String eta_amd_no;
	
	
	public ETAAmmendPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public ETAAmmendPK(String vessel_no, String eta_amd_no ) {
		super();
		this.vessel_no = vessel_no;
		this.eta_amd_no = eta_amd_no;
	}
	
	public int hashCode() {
		  return (int) vessel_no.hashCode() + eta_amd_no.hashCode();
	}
	
	public boolean equals(Object obj) {
		if (obj == null)
  		return false;
      if (obj == this)
      	return true;
      if (!(obj instanceof ETAAmmendPK))
      	return false;
      
      ETAAmmendPK pk = (ETAAmmendPK) obj;
      return pk.vessel_no.equals(vessel_no) && pk.eta_amd_no.equals(eta_amd_no);
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getEta_amd_no() {
		return eta_amd_no;
	}

	public void setEta_amd_no(String eta_amd_no) {
		this.eta_amd_no = eta_amd_no;
	}
	
	
}
