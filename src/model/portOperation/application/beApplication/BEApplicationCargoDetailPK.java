/*********************************************************************
*
* File Name:				BEApplicationHdrPK.java
* Date of Creation:		    14-MAY-2012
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

public class BEApplicationCargoDetailPK implements Serializable{

private static final long serialVersionUID = 1L;
	
	private String chpoi09_document_number;
	private String chpoi09_amendment_number;
	private String chpoi09_item_srl_no;
	
	
	public BEApplicationCargoDetailPK()		//No argument constructor 
	{
		super();						//invokes the constructor of the parent class.
	}
	
	public BEApplicationCargoDetailPK(String cdn, String can, String cisn) //Two argument constructor
	{
		super();
		this.chpoi09_document_number = cdn;
		this.chpoi09_amendment_number = can;
		this.chpoi09_item_srl_no = cisn;
	}
	
	public int hashCode()
	{
		return (int) chpoi09_document_number.hashCode() +  chpoi09_amendment_number.hashCode() + chpoi09_item_srl_no.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof BEApplicationCargoDetailPK)) return false;
		
		BEApplicationCargoDetailPK pk = (BEApplicationCargoDetailPK) obj;
        return pk.chpoi09_document_number.equals(chpoi09_document_number) && pk.chpoi09_amendment_number.equals(chpoi09_amendment_number) && pk.chpoi09_item_srl_no.equals(chpoi09_item_srl_no);
	}

	
	
}
