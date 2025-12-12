/*********************************************************************
*
* File Name:				StowagePlanningHdrPK.java
* Date of Creation:		    21-AUGUST-2012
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

package model.portOperation.transaction.stowagePlanning;

import java.io.Serializable;


public class StowagePlanningHdrPK implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String stopln_document_number;
	private String stopln_amendment_number;
	
	public StowagePlanningHdrPK()	//No argument constructor 
	{
		super();					//invokes the constructor of the parent class.
	}
	
	public StowagePlanningHdrPK(String stdn, String stan) //Two argument constructor
	{
		super();
		this.stopln_document_number = stdn;
		this.stopln_amendment_number = stan;
	}
	
	public int hashCode()
	{
		return (int) stopln_document_number.hashCode() +  stopln_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof StowagePlanningHdrPK)) return false;
		
		StowagePlanningHdrPK pk = (StowagePlanningHdrPK) obj;
        return pk.stopln_document_number.equals(stopln_document_number) 
        		&& pk.stopln_amendment_number.equals(stopln_amendment_number);
	}

	public String getStopln_document_number() {
		return stopln_document_number;
	}

	public void setStopln_document_number(String stopln_document_number) {
		this.stopln_document_number = stopln_document_number;
	}

	public String getStopln_amendment_number() {
		return stopln_amendment_number;
	}

	public void setStopln_amendment_number(String stopln_amendment_number) {
		this.stopln_amendment_number = stopln_amendment_number;
	}
}
