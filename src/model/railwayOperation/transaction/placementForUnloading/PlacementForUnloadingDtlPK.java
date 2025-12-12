/*********************************************************************
*
* File Name:				PlacementForUnloadingDtlPK.java
* Date of Creation:		    21-AUG-2012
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

package model.railwayOperation.transaction.placementForUnloading;

import java.io.Serializable;

public class PlacementForUnloadingDtlPK implements Serializable
{
private static final long serialVersionUID = 1L;
	
	private String rake_no; 
	private String wagon_no; 
	private String side_cd;
	
	
	public PlacementForUnloadingDtlPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public PlacementForUnloadingDtlPK(String rake_no,String wagon_no,String side_cd) {
		super();
		this.rake_no = rake_no;
		this.wagon_no = wagon_no;
		this.side_cd = side_cd;
	}
	
	public int hashCode() {
        return (int) rake_no.hashCode() + wagon_no.hashCode()+side_cd.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof PlacementForUnloadingDtlPK)) return false;
        PlacementForUnloadingDtlPK pk = (PlacementForUnloadingDtlPK) obj;
        
        return pk.rake_no.equals(rake_no) && pk.wagon_no.equals(wagon_no)  && pk.side_cd.equals(side_cd);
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

	public String getSide_cd() {
		return side_cd;
	}

	public void setSide_cd(String side_cd) {
		this.side_cd = side_cd;
	}

}
