/*********************************************************************
*
* File Name:DailyTransactionSummaryDtlPK.java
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

package model.portOperation.application.dailyTransactionSummary;

import java.io.Serializable;

public class DailyTransactionSummaryDtlPK implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String dlysum_document_number;
	private String dlysum_amendment_number;
	private String dts_number;
	
	public DailyTransactionSummaryDtlPK()		//No argument constructor 
	{
		super();						//invokes the constructor of the parent class.
	}
	
	public DailyTransactionSummaryDtlPK(String dlysum_document_number, String dlysum_amendment_number, String dts_number) //Three argument constructor
	{
		super();
		this.dlysum_document_number = dlysum_document_number;
		this.dlysum_amendment_number = dlysum_amendment_number;
		this.dts_number = dts_number;
	}
	
	public int hashCode()
	{
		return (int) dlysum_document_number.hashCode() +  dlysum_amendment_number.hashCode() + dts_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof DailyTransactionSummaryDtlPK)) return false;
		
		DailyTransactionSummaryDtlPK pk = (DailyTransactionSummaryDtlPK) obj;
        return pk.dlysum_document_number.equals(dlysum_document_number) && pk.dlysum_amendment_number.equals(dlysum_amendment_number) && pk.dts_number.equals(dts_number);
	}

	public String getdlysum_document_number() {
		return dlysum_document_number;
	}

	public void setdlysum_document_number(String dlysum_document_number) {
		this.dlysum_document_number = dlysum_document_number;
	}

	public String getdlysum_amendment_number() {
		return dlysum_amendment_number;
	}

	public void setdlysum_amendment_number(String dlysum_amendment_number) {
		this.dlysum_amendment_number = dlysum_amendment_number;
	}

	public String getdts_number() {
		return dts_number;
	}

	public void setdts_number(String dts_number) {
		this.dts_number = dts_number;
	}
}

