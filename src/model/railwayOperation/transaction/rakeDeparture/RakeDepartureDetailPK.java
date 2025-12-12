package model.railwayOperation.transaction.rakeDeparture;

import java.io.Serializable;

public class RakeDepartureDetailPK implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String departure_rake_no; 
	private String wagon_no;
	public RakeDepartureDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RakeDepartureDetailPK(String departure_rake_no, String wagon_no) {
		super();
		this.departure_rake_no = departure_rake_no;
		this.wagon_no = wagon_no;
	}
	
	public int hashCode() {
        return (int) departure_rake_no.hashCode() + wagon_no.hashCode() ;
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof RakeDepartureDetailPK)) return false;
        RakeDepartureDetailPK pk = (RakeDepartureDetailPK) obj;
        
        return pk.departure_rake_no.equals(departure_rake_no) && pk.wagon_no.equals(wagon_no);
    }
	
	public String getDeparture_rake_no() {
		return departure_rake_no;
	}
	public void setDeparture_rake_no(String departure_rake_no) {
		this.departure_rake_no = departure_rake_no;
	}
	public String getWagon_no() {
		return wagon_no;
	}
	public void setWagon_no(String wagon_no) {
		this.wagon_no = wagon_no;
	} 

}
