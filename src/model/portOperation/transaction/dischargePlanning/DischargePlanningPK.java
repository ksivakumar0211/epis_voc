/*********************************************************************
*
* File Name:				DischargePlanningPK.java
* Date of Creation:		    21-AUGUST-2012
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

package model.portOperation.transaction.dischargePlanning;

import java.io.Serializable;


public class DischargePlanningPK implements Serializable
{
	private static final long serialVersionUID = 1L;
		
	private String dtl_sl_number;
	private String stopln_document_number;
	private String stopln_amendment_number;
	
	public DischargePlanningPK()	//No argument constructor 
	{
		super();					//invokes the constructor of the parent class.
	}
	
	public DischargePlanningPK(String srln, String stdn, String stan) //Two argument constructor
	{
		super();
		this.dtl_sl_number = srln;
		this.stopln_document_number = stdn;
		this.stopln_amendment_number = stan;
	}
	
	public int hashCode()
	{
		return (int) dtl_sl_number.hashCode() + stopln_document_number.hashCode() +  stopln_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof DischargePlanningPK)) return false;
		
		DischargePlanningPK pk = (DischargePlanningPK) obj;
        return pk.dtl_sl_number.equals(dtl_sl_number) && pk.stopln_document_number.equals(stopln_document_number) 
        		&& pk.stopln_amendment_number.equals(stopln_amendment_number);
	}
	
	public String getDtl_sl_number() {
		return dtl_sl_number;
	}

	public void setDtl_sl_number(String dtl_sl_number) {
		this.dtl_sl_number = dtl_sl_number;
	}

	public String getStopln_document_number() {
		return stopln_document_number;
	}

	public void setStopln_document_number(String stopln_document_number) {
		this.stopln_document_number = stopln_document_number;
	}

	public String getStopln_amendment_number() {
		return stopln_amendment_number;
	}

	public void setStopln_amendment_number(String stopln_amendment_number) {
		this.stopln_amendment_number = stopln_amendment_number;
	}

}
