/*********************************************************************
*
* File Name:				PlacementForLoadEmptyLoadingDtlPK.java
* Date of Creation:		    22-AUG-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To define composite primary keys.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/


package model.railwayOperation.transaction.placementForLoadEmptyLoading;

import java.io.Serializable;

public class PlacementForLoadEmptyLoadingDtlPK implements Serializable
{
private static final long serialVersionUID = 1L;
	
	private String rake_no; 
	private String wagon_no; 
	
	
	public PlacementForLoadEmptyLoadingDtlPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public PlacementForLoadEmptyLoadingDtlPK(String rake_no,String wagon_no) {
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
        if (!(obj instanceof PlacementForLoadEmptyLoadingDtlPK)) return false;
        PlacementForLoadEmptyLoadingDtlPK pk = (PlacementForLoadEmptyLoadingDtlPK) obj;
        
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
