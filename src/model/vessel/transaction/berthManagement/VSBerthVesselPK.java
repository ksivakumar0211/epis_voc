/*********************************************************************
*
* File Name:				VSBerthVesselPK.java
* Date of Creation:		    08-NOV-2012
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

package model.vessel.transaction.berthManagement;

import java.io.Serializable;
import java.util.Date;

public class VSBerthVesselPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String  vessel_no,location_cd;
	private Date expected_arrival_date;

	public VSBerthVesselPK() {
		super();
	}
	
	public VSBerthVesselPK(String vessel_no, String location_cd, Date expected_arrival_date) {
		super();
		this.vessel_no = vessel_no;		
		this.location_cd = location_cd;		
		this.expected_arrival_date = expected_arrival_date;
	}
	
	public int hashCode() {
        return (int) vessel_no.hashCode() + location_cd.hashCode() + expected_arrival_date.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof VSBerthVesselPK))
        	return false;
        
        VSBerthVesselPK pk = (VSBerthVesselPK) obj;
        return pk.vessel_no.equals(vessel_no) && pk.location_cd.equals(location_cd)  && pk.expected_arrival_date.equals(expected_arrival_date);
    }

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getLocation_cd() {
		return location_cd;
	}

	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}

	public Date getExpected_arrival_date() {
		return expected_arrival_date;
	}

	public void setExpected_arrival_date(Date expected_arrival_date) {
		this.expected_arrival_date = expected_arrival_date;
	}
}
