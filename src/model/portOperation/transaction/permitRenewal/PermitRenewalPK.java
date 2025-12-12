/*********************************************************************
*
* File Name:				PermitRenewalPK.java
* Date of Creation:		    09-JULY-2012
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
package model.portOperation.transaction.permitRenewal;

import java.io.Serializable;

public class PermitRenewalPK implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String permit_renewal_number; 
	private String permit_document_number;
	private String permit_amendment_number;
	
	public PermitRenewalPK()	//No argument constructor 
	{
		super();					//invokes the constructor of the parent class.
	}
	
	public PermitRenewalPK(String ren, String adn, String aan) //Three argument constructor
	{
		super();
		this.permit_renewal_number = ren;
		this.permit_document_number = adn;
		this.permit_amendment_number = aan;
	}
	
	public int hashCode()
	{
		return (int) permit_renewal_number.hashCode() + permit_document_number.hashCode() +  permit_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof PermitRenewalPK)) return false;
		
		PermitRenewalPK pk = (PermitRenewalPK) obj;
        return pk.permit_renewal_number.equals(permit_renewal_number) && pk.permit_document_number.equals(permit_document_number) && pk.permit_amendment_number.equals(permit_amendment_number);
	}

	public String getPermit_renewal_number() {
		return permit_renewal_number;
	}

	public void setPermit_renewal_number(String permit_renewal_number) {
		this.permit_renewal_number = permit_renewal_number;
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
