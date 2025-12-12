/*********************************************************************
*
* File Name:				OutOfChargeContainerDtlPK.java
* Date of Creation:		    11-MAY-2012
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

package model.portOperation.application.outOfCharge;

import java.io.Serializable;



public class OutOfChargeContainerDtlPK implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String chpoi10_document_number;
	private String chpoi10_amendment_number;
	private String chpoi10_cont_srl_no;
	
	public OutOfChargeContainerDtlPK()		//No argument constructor 
	{
		super();						//invokes the constructor of the parent class.
	}
	
	public OutOfChargeContainerDtlPK(String cdn, String can, String recno) //Three argument constructor
	{
		super();
		this.chpoi10_document_number = cdn;
		this.chpoi10_amendment_number = can;
		this.chpoi10_cont_srl_no = recno;
	}
	
	public int hashCode()
	{
		return (int) chpoi10_document_number.hashCode() +  chpoi10_amendment_number.hashCode() + chpoi10_cont_srl_no.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof OutOfChargeContainerDtlPK)) return false;
		
		OutOfChargeContainerDtlPK pk = (OutOfChargeContainerDtlPK) obj;
        return pk.chpoi10_document_number.equals(chpoi10_document_number) && pk.chpoi10_amendment_number.equals(chpoi10_amendment_number) && pk.chpoi10_cont_srl_no.equals(chpoi10_cont_srl_no);
	}

	public String getChpoi10_document_number() {
		return chpoi10_document_number;
	}

	public void setChpoi10_document_number(String chpoi10_document_number) {
		this.chpoi10_document_number = chpoi10_document_number;
	}

	public String getChpoi10_amendment_number() {
		return chpoi10_amendment_number;
	}

	public void setChpoi10_amendment_number(String chpoi10_amendment_number) {
		this.chpoi10_amendment_number = chpoi10_amendment_number;
	}

	public String getChpoi10_cont_srl_no() {
		return chpoi10_cont_srl_no;
	}

	public void setChpoi10_cont_srl_no(String chpoi10_cont_srl_no) {
		this.chpoi10_cont_srl_no = chpoi10_cont_srl_no;
	}
}
