/*********************************************************************
*
* File Name:				IGMVCNViewPK.java
* Date of Creation:		    27-JAN-2014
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

package model.portOperation.transaction.igm;

import java.io.Serializable;

public class IGMVCNViewPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String imo_number, voyage_number;
	
	public IGMVCNViewPK() {
		super();
	}

	public IGMVCNViewPK(String imo_number, String voyage_number) {
		super();
		this.imo_number = imo_number;		
		this.voyage_number = voyage_number;		
	}

	
	public int hashCode() {
        return (int) imo_number.hashCode() + voyage_number.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof IGMVCNViewPK))
        	return false;
        
        IGMVCNViewPK pk = (IGMVCNViewPK) obj;
        return pk.imo_number.equals(imo_number) && pk.voyage_number.equals(voyage_number);
    }

	public String getImo_number() {
		return imo_number;
	}

	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}

	public String getVoyage_number() {
		return voyage_number;
	}

	public void setVoyage_number(String voyage_number) {
		this.voyage_number = voyage_number;
	}
}
