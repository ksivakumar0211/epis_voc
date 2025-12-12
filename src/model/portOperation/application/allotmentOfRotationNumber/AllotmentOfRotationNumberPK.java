/*********************************************************************
*
* File Name:				AllotmentOfRotationNumberPK.java
* Date of Creation:		    21-MAY-2012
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
package model.portOperation.application.allotmentOfRotationNumber;

import java.io.Serializable;

import model.portOperation.application.stowagePlan.StowagePlanHdrPK;

public class AllotmentOfRotationNumberPK implements Serializable
{
private static final long serialVersionUID = 1L;
 
	private String chsae02_document_number;  //Pk
	private String chsae02_amendment_number;  //Pk
	
	public AllotmentOfRotationNumberPK()       //Default Constructor
	{
		super();					//invokes the constructor of the parent class.
	}
	
	
	
	public AllotmentOfRotationNumberPK(String doc_no, String amd_no)    //Parameterized Constructor
	{
		super();
		this.chsae02_document_number = doc_no;
		this.chsae02_amendment_number = amd_no;
	
	}
	
	public int hashCode()
	{
		return (int) chsae02_document_number.hashCode() +  chsae02_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof AllotmentOfRotationNumberPK)) return false;
		
		AllotmentOfRotationNumberPK pk = (AllotmentOfRotationNumberPK) obj;
        return pk.chsae02_document_number.equals(chsae02_document_number) && pk.chsae02_amendment_number.equals(chsae02_amendment_number);
	}



	public String getStopln_document_number() {
		return chsae02_document_number;
	}



	public void setStopln_document_number(String chsae02_document_number) {
		this.chsae02_document_number = chsae02_document_number;
	}



	public String getStopln_amendment_number() {
		return chsae02_amendment_number;
	}



	public void setStopln_amendment_number(String chsae02_amendment_number) {
		this.chsae02_amendment_number = chsae02_amendment_number;
	}
	
}
