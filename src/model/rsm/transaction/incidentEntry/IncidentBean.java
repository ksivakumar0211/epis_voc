package model.rsm.transaction.incidentEntry;

import java.io.Serializable;

public class IncidentBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private String vcn;
	
	private String vesselName;
	
	private String ca_code_agent;
	
	private String ca_code_pcs;

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getCa_code_agent() {
		return ca_code_agent;
	}

	public void setCa_code_agent(String ca_code_agent) {
		this.ca_code_agent = ca_code_agent;
	}

	public String getCa_code_pcs() {
		return ca_code_pcs;
	}

	public void setCa_code_pcs(String ca_code_pcs) {
		this.ca_code_pcs = ca_code_pcs;
	}
	
	

}
