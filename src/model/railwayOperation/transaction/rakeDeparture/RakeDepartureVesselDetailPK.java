package model.railwayOperation.transaction.rakeDeparture;

import java.io.Serializable;

public class RakeDepartureVesselDetailPK implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String departure_rake_no; 
	private String vessel_no;
	
	public RakeDepartureVesselDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RakeDepartureVesselDetailPK(String departure_rake_no,
			String vessel_no) {
		super();
		this.departure_rake_no = departure_rake_no;
		this.vessel_no = vessel_no;
	}
	
	public int hashCode() {
        return (int) departure_rake_no.hashCode() + vessel_no.hashCode() ;
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof RakeDepartureVesselDetailPK)) return false;
        RakeDepartureVesselDetailPK pk = (RakeDepartureVesselDetailPK) obj;
        
        return pk.departure_rake_no.equals(departure_rake_no) && pk.vessel_no.equals(vessel_no);
    }
	
	public String getDeparture_rake_no() {
		return departure_rake_no;
	}
	public void setDeparture_rake_no(String departure_rake_no) {
		this.departure_rake_no = departure_rake_no;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	} 
}
