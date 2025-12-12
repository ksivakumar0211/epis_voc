package model.railwayOperation.transaction.rakeDeparture;

import java.io.Serializable;



public class GatePassRakePK implements Serializable{

	private static final long serialVersionUID = 1L;
	private String rake_no;
	private String gate_pass_no;
	
	public GatePassRakePK(){super();}
	
	public GatePassRakePK(String rake_no, String gate_pass_no) {
		super();
		this.rake_no = rake_no;
		this.gate_pass_no = gate_pass_no;
	}
	
	public int hashCode() {
        return (int) rake_no.hashCode() + gate_pass_no.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof GatePassRakePK)) return false;
        GatePassRakePK pk = (GatePassRakePK) obj;
        return pk.rake_no.equals(rake_no) && pk.gate_pass_no.equals(gate_pass_no);
    }

	public String getRake_no() {
		return rake_no;
	}

	public void setRake_no(String rake_no) {
		this.rake_no = rake_no;
	}

	public String getGate_pass_no() {
		return gate_pass_no;
	}

	public void setGate_pass_no(String gate_pass_no) {
		this.gate_pass_no = gate_pass_no;
	}
}
