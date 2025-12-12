/*********************************************************************
*
* File Name:				VesselAssesmentOfChargeHdrPK.java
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



public class VesselAssesmentOfChargeHdrPK implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String reqvac_document_number, reqvac_amendment_number;
	
	public VesselAssesmentOfChargeHdrPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public VesselAssesmentOfChargeHdrPK(String reqvac_document_number, String reqvac_amendment_number) 
	{
		super();
		this.reqvac_document_number = reqvac_document_number;		
		this.reqvac_amendment_number = reqvac_amendment_number;
	}
	
	public int hashCode() {
        return (int) reqvac_document_number.hashCode() + reqvac_amendment_number.hashCode() ;
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        
        if (!(obj instanceof VesselAssesmentOfChargeHdrPK)) return false;
        VesselAssesmentOfChargeHdrPK pk = (VesselAssesmentOfChargeHdrPK) obj;
        return pk.reqvac_document_number.equals(reqvac_document_number) && pk.reqvac_amendment_number.equals(reqvac_amendment_number) ; 
        		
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