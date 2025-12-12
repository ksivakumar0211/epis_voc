package model.railwayOperation.transaction.rakeGeneration;

import java.io.Serializable;



public class VesselDetailPK implements Serializable 
{
private static final long serialVersionUID = 1L;
	
	private String rake_no; 
	private String srl_no;
//	private String vessel_no; 
	
	
	public VesselDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public VesselDetailPK(String rake_no,String srl_no) {
		super();
		this.rake_no = rake_no;
		this.srl_no  = srl_no;
		//this.vessel_no = vessel_no;
	}
	
	public int hashCode() {
       // return (int) rake_no.hashCode() + vessel_no.hashCode();
		return (int) rake_no.hashCode() + srl_no.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof VesselDetailPK)) return false;
        VesselDetailPK pk = (VesselDetailPK) obj;
        
       // return pk.rake_no.equals(rake_no) && pk.vessel_no.equals(vessel_no);
        return pk.rake_no.equals(rake_no) && pk.srl_no.equals(srl_no);
        
    }

	public String getRake_no() {
		return rake_no;
	}

	public void setRake_no(String rake_no) {
		this.rake_no = rake_no;
	}

	public String getSrl_no() {
		return srl_no;
	}

	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}

	/*public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}*/

	
	
}
