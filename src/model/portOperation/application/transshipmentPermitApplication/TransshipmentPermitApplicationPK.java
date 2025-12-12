package model.portOperation.application.transshipmentPermitApplication;

import java.io.Serializable;

import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderPK;

public class TransshipmentPermitApplicationPK implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String chpoi13_document_number;
	private String chpoi13_amendment_number;
	
	public TransshipmentPermitApplicationPK()		//No argument constructor 
	{
		super();						//invokes the constructor of the parent class.
	}
	
	
	public TransshipmentPermitApplicationPK(String adn, String aan) //Two argument constructor
	{
		 super();
		this.chpoi13_document_number = adn;
		this.chpoi13_amendment_number = aan;
	}
	
	public int hashCode()
	{
		return (int) chpoi13_document_number.hashCode() +  chpoi13_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof TransshipmentPermitApplicationPK)) return false;
		
		TransshipmentPermitApplicationPK pk = (TransshipmentPermitApplicationPK) obj;
        return pk.chpoi13_document_number.equals(chpoi13_document_number) && pk.chpoi13_amendment_number.equals(chpoi13_amendment_number);
	}

	public String getChpoi13_document_number() {
		return chpoi13_document_number;
	}

	public void setChpoi13_document_number(String chpoi13_document_number) {
		this.chpoi13_document_number = chpoi13_document_number;
	}

	public String getChpoi13_amendment_no() {
		return chpoi13_amendment_number;
	}

	public void setAgdord_amendment_no(String chpoi13_amendment_number) {
		this.chpoi13_amendment_number = chpoi13_amendment_number;
	}

}
