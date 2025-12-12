/*********************************************************************
*
* File Name:				CancellationOfRotationNoPK.java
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

package model.portOperation.application.cancellationOfRotationNo;

import java.io.Serializable;

public class CancellationOfRotationNoPK implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String chsae04_document_number;//PK chsae04_document_number
	private String chsae04_amendment_number;//PK chsae04_amendment_number
	
	

	public CancellationOfRotationNoPK()		//No argument constructor 
	{
		super();						//invokes the constructor of the parent class.
	}
	
	public CancellationOfRotationNoPK(String chsae04_document_number, String chsae04_amendment_number) //Two argument constructor
	{
		super();
		this.chsae04_document_number = chsae04_document_number;
		this.chsae04_amendment_number = chsae04_amendment_number;
	}
	
	public int hashCode()
	{
		return (int) chsae04_document_number.hashCode() +  chsae04_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof CancellationOfRotationNoPK)) return false;
		
		CancellationOfRotationNoPK pk = (CancellationOfRotationNoPK) obj;
        return pk.chsae04_document_number.equals(chsae04_document_number) && pk.chsae04_amendment_number.equals(chsae04_amendment_number);
	}

	
	/*Getters And Setters*/
	
	public String getchsae04_document_number() {
		return chsae04_document_number;
	}

	public void setchsae04_document_number(String chsae04_document_number) {
		this.chsae04_document_number = chsae04_document_number;
	}

	public String getchsae04_amendment_number() {
		return chsae04_amendment_number;
	}

	public void setchsae04_amendment_number(String chsae04_amendment_number) {
		this.chsae04_amendment_number = chsae04_amendment_number;
	}

	/*public static long getSerialversionuid() {
		return serialVersionUID;
	}*/

}
