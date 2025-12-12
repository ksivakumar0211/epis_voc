/*********************************************************************
*
* File Name:				LicenseRentDemandNoteGenerationPK.java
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

package model.portOperation.transaction.licenseRentDemandNoteGeneration;


import java.io.Serializable;


public class LicenseRentDemandNoteGenerationPK implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String process_id;//PK
	private String party_code;//PK
	private String allotment_order_no;
	
	
	public LicenseRentDemandNoteGenerationPK() //No argument constructor 
	{
		super();			  //invokes the constructor of the parent class.
	}
	
	public LicenseRentDemandNoteGenerationPK(String process_id, String party_code, String allotment_order_no) //Two argument constructor
	{
		super();
		this.process_id = process_id;
		this.party_code = party_code;
		this.allotment_order_no = allotment_order_no;
	}
	
	public int hashCode()
	{
		return (int) process_id.hashCode() +  party_code.hashCode() + allotment_order_no.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof LicenseRentDemandNoteGenerationPK)) return false;
		
		LicenseRentDemandNoteGenerationPK pk = (LicenseRentDemandNoteGenerationPK) obj;
        return pk.process_id.equals(process_id) && pk.party_code.equals(party_code) && pk.allotment_order_no.equals(allotment_order_no);
	}
	
	/*Getters And Setters*/
	
	public String getProcess_id() {
		return process_id;
	}

	public void setProcess_id(String process_id) {
		this.process_id = process_id;
	}

	public String getParty_code() {
		return party_code;
	}

	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}

	public String getAllotment_order_no() {
		return allotment_order_no;
	}

	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}
	

}
