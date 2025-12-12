/*********************************************************************
*
* File Name:				StowagePlan.java
* Date of Creation:		    16-MAY-2012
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

package model.portOperation.application.stowagePlan;

import java.io.Serializable;

import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderDetailPK;

public class StowagePlanDtlPK implements Serializable
{
private static final long serialVersionUID = 1L;
	
	private String stopln_document_number;
	private String stopln_amendment_number;
	private String dtl_sl_number;
	
	public StowagePlanDtlPK()					//Default Constructor
	{
		super();								//invokes the constructor of the parent class.
	}
	
	public StowagePlanDtlPK(String doc_no, String amd_no, String dtl_sl_no)
	{
		super();
		this.stopln_document_number = doc_no;
		this.stopln_amendment_number = amd_no;
		this.dtl_sl_number = dtl_sl_no;
	}
	
	public int hashCode()
	{
		return (int) stopln_document_number.hashCode() +  stopln_amendment_number.hashCode() + dtl_sl_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof StowagePlanDtlPK)) return false;
		
		StowagePlanDtlPK pk = (StowagePlanDtlPK) obj;
        return pk.stopln_document_number.equals(stopln_document_number) && pk.stopln_amendment_number.equals(stopln_amendment_number) && pk.dtl_sl_number.equals(dtl_sl_number);
	}

}
