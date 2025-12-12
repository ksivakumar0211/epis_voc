/*********************************************************************
*
* File Name:				RentVacationApplicationPK.java
* Date of Creation:		    10-MAY-2012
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

package model.portOperation.transaction.rentVacationApplication;

import java.io.Serializable;


public class RentVacationApplicationPK implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String rent_vac_document_no;//PK
	private String rent_vac_amend_no;//PK
	
	public RentVacationApplicationPK() //No argument constructor 
	{
		super();			  //invokes the constructor of the parent class.
	}
	
	public RentVacationApplicationPK(String rent_vac_document_no, String rent_vac_amend_no) //Two argument constructor
	{
		super();
		this.rent_vac_document_no = rent_vac_document_no;
		this.rent_vac_amend_no = rent_vac_amend_no;
	}
	
	public int hashCode()
	{
		return (int) rent_vac_document_no.hashCode() +  rent_vac_amend_no.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof RentVacationApplicationPK)) return false;
		
		RentVacationApplicationPK pk = (RentVacationApplicationPK) obj;
        return pk.rent_vac_document_no.equals(rent_vac_document_no) && pk.rent_vac_amend_no.equals(rent_vac_amend_no);
	}
	
	/*Getters And Setters*/
	
	public String getRent_vac_document_no() {
		return rent_vac_document_no;
	}

	public void setRent_vac_document_no(String rent_vac_document_no) {
		this.rent_vac_document_no = rent_vac_document_no;
	}

	public String getRent_vac_amend_no() {
		return rent_vac_amend_no;
	}

	public void setRent_vac_amend_no(String rent_vac_amend_no) {
		this.rent_vac_amend_no = rent_vac_amend_no;
	}


}
