/*********************************************************************
*
* File Name:				RentRequisitionPK.java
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


package model.portOperation.transaction.rentRequisition;

import java.io.Serializable;


public class RentRequisitionPK implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String rent_req_document_no;//PK
	private String rent_req_amend_no;//PK
	
	

	public RentRequisitionPK() //No argument constructor 
	{
		super();			  //invokes the constructor of the parent class.
	}
	
	public RentRequisitionPK(String rent_req_document_no, String rent_req_amend_no) //Two argument constructor
	{
		super();
		this.rent_req_document_no = rent_req_document_no;
		this.rent_req_amend_no = rent_req_amend_no;
	}
	
	public int hashCode()
	{
		return (int) rent_req_document_no.hashCode() +  rent_req_amend_no.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof RentRequisitionPK)) return false;
		
		RentRequisitionPK pk = (RentRequisitionPK) obj;
        return pk.rent_req_document_no.equals(rent_req_document_no) && pk.rent_req_amend_no.equals(rent_req_amend_no);
	}
	
	/*Getters And Setters*/
	public String getRent_req_document_no() {
		return rent_req_document_no;
	}

	public void setRent_req_document_no(String rent_req_document_no) {
		this.rent_req_document_no = rent_req_document_no;
	}

	public String getRent_req_amend_no() {
		return rent_req_amend_no;
	}

	public void setRent_req_amend_no(String rent_req_amend_no) {
		this.rent_req_amend_no = rent_req_amend_no;
	}

	

}
