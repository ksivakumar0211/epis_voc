/*********************************************************************
*
* File Name:				AllotmentOrderGenerationPK.java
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

package model.portOperation.transaction.allotmentOrderGeneration;

import java.io.Serializable;

public class AllotmentOrderGenerationPK implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String rent_req_document_no;//PK
	private String rent_req_amend_no;//PK
	private String allot_order_dtl_no;//PK
	
	

	public AllotmentOrderGenerationPK() //No argument constructor 
	{
		super();			  //invokes the constructor of the parent class.
	}
	
	public AllotmentOrderGenerationPK(String rent_req_document_no, String rent_req_amend_no, String allot_order_dtl_no) //Two argument constructor
	{
		super();
		this.rent_req_document_no = rent_req_document_no;
		this.rent_req_amend_no = rent_req_amend_no;
		this.allot_order_dtl_no = allot_order_dtl_no;
	}
	
	public int hashCode()
	{
		return (int) rent_req_document_no.hashCode() +  rent_req_amend_no.hashCode() + allot_order_dtl_no.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof AllotmentOrderGenerationPK)) return false;
		
		AllotmentOrderGenerationPK pk = (AllotmentOrderGenerationPK) obj;
        return pk.rent_req_document_no.equals(rent_req_document_no) && pk.rent_req_amend_no.equals(rent_req_amend_no) && pk.allot_order_dtl_no.equals(allot_order_dtl_no);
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

	public String getAllot_order_dtl_no() {
		return allot_order_dtl_no;
	}

	public void setAllot_order_dtl_no(String allot_order_dtl_no) {
		this.allot_order_dtl_no = allot_order_dtl_no;
	}

	
}
