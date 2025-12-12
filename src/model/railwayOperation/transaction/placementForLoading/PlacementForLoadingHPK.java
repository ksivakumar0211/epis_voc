package model.railwayOperation.transaction.placementForLoading;

import java.io.Serializable;

public class PlacementForLoadingHPK implements Serializable {
	private static final long serialVersionUID = 1L;
	private String rake_no;
	private String side_cd;
	public PlacementForLoadingHPK(){super();}
	
	public PlacementForLoadingHPK(String rake_no, String side_cd) {
		super();
		this.rake_no = rake_no;
		this.side_cd = side_cd;
	}
	
	public int hashCode() {
        return (int) rake_no.hashCode() + side_cd.hashCode();
    }
	
public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof PlacementForLoadingHPK)) return false;
        PlacementForLoadingHPK pk = (PlacementForLoadingHPK) obj;
        return pk.rake_no.equals(rake_no) && pk.side_cd.equals(side_cd);
    }

public String getRake_no() {
	return rake_no;
}

public void setRake_no(String rake_no) {
	this.rake_no = rake_no;
}

public String getSide_cd() {
	return side_cd;
}

public void setSide_cd(String side_cd) {
	this.side_cd = side_cd;
}

	
}
