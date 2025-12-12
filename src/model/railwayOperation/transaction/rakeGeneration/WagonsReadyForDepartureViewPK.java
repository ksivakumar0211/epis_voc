package model.railwayOperation.transaction.rakeGeneration;
import java.io.Serializable;


public class WagonsReadyForDepartureViewPK implements Serializable 
{
private static final long serialVersionUID = 1L;
	
	private String rake_no; 
	private String wagon_no; 
	
	
	public WagonsReadyForDepartureViewPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public WagonsReadyForDepartureViewPK(String rake_no,String wagon_no) {
		super();
		this.rake_no = rake_no;
		this.wagon_no = wagon_no;
	}
	
	public int hashCode() {
        return (int) rake_no.hashCode() + wagon_no.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof WagonsReadyForDepartureViewPK)) return false;
        WagonsReadyForDepartureViewPK pk = (WagonsReadyForDepartureViewPK) obj;
        
        return pk.rake_no.equals(rake_no) && pk.wagon_no.equals(wagon_no);
    }

	public String getRake_no() {
		return rake_no;
	}

	public void setRake_no(String rake_no) {
		this.rake_no = rake_no;
	}

	public String getWagon_no() {
		return wagon_no;
	}

	public void setWagon_no(String wagon_no) {
		this.wagon_no = wagon_no;
	}

	

}
