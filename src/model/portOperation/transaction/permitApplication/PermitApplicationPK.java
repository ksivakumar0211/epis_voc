/*********************************************************************
*
* File Name:				PermitApplicationPK.java
* Date of Creation:		    02-JULY-2012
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

package model.portOperation.transaction.permitApplication;

import java.io.Serializable;


public class PermitApplicationPK implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String permit_document_number;
	private String permit_amendment_number;
	
	public PermitApplicationPK()	//No argument constructor 
	{
		super();					//invokes the constructor of the parent class.
	}
	
	public PermitApplicationPK(String adn, String aan) //Two argument constructor
	{
		super();
		this.permit_document_number = adn;
		this.permit_amendment_number = aan;
	}
	
	public int hashCode()
	{
		return (int) permit_document_number.hashCode() +  permit_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof PermitApplicationPK)) return false;
		
		PermitApplicationPK pk = (PermitApplicationPK) obj;
        return pk.permit_document_number.equals(permit_document_number) && pk.permit_amendment_number.equals(permit_amendment_number);
	}

	public String getPermit_document_number() {
		return permit_document_number;
	}

	public void setPermit_document_number(String permit_document_number) {
		this.permit_document_number = permit_document_number;
	}

	public String getPermit_amendment_number() {
		return permit_amendment_number;
	}

	public void setPermit_amendment_number(String permit_amendment_number) {
		this.permit_amendment_number = permit_amendment_number;
	}
}
