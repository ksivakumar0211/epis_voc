/*********************************************************************
*
* File Name:				AgentDeliveryOrderDetailPK.java
* Date of Creation:		    04-MAY-2012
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

package model.portOperation.application.agentDeliveryOrder;

import java.io.Serializable;

public class AgentDeliveryOrderDetailPK implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String agdord_document_number;
	private String agdord_ammendment_no;
	private String record_number;
	
	public AgentDeliveryOrderDetailPK()		//No argument constructor 
	{
		super();						//invokes the constructor of the parent class.
	}
	
	public AgentDeliveryOrderDetailPK(String adn, String aan, String recno) //Three argument constructor
	{
		super();
		this.agdord_document_number = adn;
		this.agdord_ammendment_no = aan;
		this.record_number = recno;
	}
	
	public int hashCode()
	{
		return (int) agdord_document_number.hashCode() +  agdord_ammendment_no.hashCode() + record_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof AgentDeliveryOrderDetailPK)) return false;
		
		AgentDeliveryOrderDetailPK pk = (AgentDeliveryOrderDetailPK) obj;
        return pk.agdord_document_number.equals(agdord_document_number) && pk.agdord_ammendment_no.equals(agdord_ammendment_no) && pk.record_number.equals(record_number);
	}

	public String getAgdord_document_number() {
		return agdord_document_number;
	}

	public void setAgdord_document_number(String agdord_document_number) {
		this.agdord_document_number = agdord_document_number;
	}

	public String getAgdord_ammendment_no() {
		return agdord_ammendment_no;
	}

	public void setAgdord_ammendment_no(String agdord_ammendment_no) {
		this.agdord_ammendment_no = agdord_ammendment_no;
	}

	public String getRecord_number() {
		return record_number;
	}

	public void setRecord_number(String record_number) {
		this.record_number = record_number;
	}
}
