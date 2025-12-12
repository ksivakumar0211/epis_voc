/*********************************************************************
*
* File Name:				VesselAssesmentOfChargeDtlPK.java
* Date of Creation:		    15-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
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

package model.portOperation.application.vesselAssesmentOfCharge;

import java.io.Serializable;



public class VesselAssesmentOfChargeDtlPK implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String reqvac_vessel_number,reqvac_document_number, reqvac_amendment_number;
	
	public VesselAssesmentOfChargeDtlPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public VesselAssesmentOfChargeDtlPK(String reqvac_vessel_number, String reqvac_document_number, String reqvac_amendment_number) 
	{
		super();
		this.reqvac_vessel_number = reqvac_vessel_number;	
		this.reqvac_document_number = reqvac_document_number;	
		this.reqvac_amendment_number = reqvac_amendment_number;
	}
	
	public int hashCode() {
        return (int) reqvac_vessel_number.hashCode() + reqvac_document_number.hashCode() + reqvac_amendment_number.hashCode() ;
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        
        if (!(obj instanceof VesselAssesmentOfChargeDtlPK)) return false;
        VesselAssesmentOfChargeDtlPK pk = (VesselAssesmentOfChargeDtlPK) obj;
        return pk.reqvac_vessel_number.equals(reqvac_vessel_number) && pk.reqvac_document_number.equals(reqvac_document_number) && pk.reqvac_amendment_number.equals(reqvac_amendment_number) ; 
        		
    }
    
	public String getReqvac_vessel_number() {
		return reqvac_vessel_number;
	}
	public void setReqvac_vessel_number(String reqvac_vessel_number) {
		this.reqvac_vessel_number = reqvac_vessel_number;
	}
	public String getReqvac_document_number() {
		return reqvac_document_number;
	}
	public void setReqvac_document_number(String reqvac_document_number) {
		this.reqvac_document_number = reqvac_document_number;
	}
	
	public String getReqvac_amendment_number() {
		return reqvac_amendment_number;
	}
	public void setReqvac_amendment_number(String reqvac_amendment_number) {
		this.reqvac_amendment_number = reqvac_amendment_number;
	}

	
}