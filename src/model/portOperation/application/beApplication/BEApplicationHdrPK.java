/*********************************************************************
*
* File Name:				BEApplicationHdrPK.java
* Date of Creation:		    03-MAY-2012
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


package model.portOperation.application.beApplication;

import java.io.Serializable;


public class BEApplicationHdrPK implements Serializable{
	
	
private static final long serialVersionUID = 1L;
	
	private String chpoi09_document_number;
	private String chpoi09_amendment_number;
	
	public BEApplicationHdrPK()		//No argument constructor 
	{
		super();						//invokes the constructor of the parent class.
	}
	
	public BEApplicationHdrPK(String cdn, String can) //Two argument constructor
	{
		super();
		this.chpoi09_document_number = cdn;
		this.chpoi09_amendment_number = can;
	}
	
	public int hashCode()
	{
		return (int) chpoi09_document_number.hashCode() +  chpoi09_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof BEApplicationHdrPK)) return false;
		
		BEApplicationHdrPK pk = (BEApplicationHdrPK) obj;
        return pk.chpoi09_document_number.equals(chpoi09_document_number) && pk.chpoi09_amendment_number.equals(chpoi09_amendment_number);
	}

}
