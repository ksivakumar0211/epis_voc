/*********************************************************************
*
* File Name:				StowagePlanHdrPK.java
* Date of Creation:		    16-MAY-2012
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
package model.portOperation.application.stowagePlan;

import java.io.Serializable;

import model.portOperation.application.stowagePlan.StowagePlanHdrPK;

public class StowagePlanHdrPK implements Serializable
{
private static final long serialVersionUID = 1L;
	
	private String stopln_document_number;  //Pk
	private String stopln_amendment_number;  //Pk
	
	public StowagePlanHdrPK()       //Default Constructor
	{
		super();					//invokes the constructor of the parent class.
	}
	
	
	
	public StowagePlanHdrPK(String doc_no, String amd_no)    //Parameterized Constructor
	{
		super();
		this.stopln_document_number = doc_no;
		this.stopln_amendment_number = amd_no;
	
	}
	
	public int hashCode()
	{
		return (int) stopln_document_number.hashCode() +  stopln_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof StowagePlanHdrPK)) return false;
		
		StowagePlanHdrPK pk = (StowagePlanHdrPK) obj;
        return pk.stopln_document_number.equals(stopln_document_number) && pk.stopln_amendment_number.equals(stopln_amendment_number);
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
