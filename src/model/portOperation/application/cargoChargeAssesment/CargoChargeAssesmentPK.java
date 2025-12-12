package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;

public class CargoChargeAssesmentPK implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private String reqcoc_document_number;
	private String reqcoc_amendment_number;
	
	public CargoChargeAssesmentPK()	 
	{
		super();					
	}
	
	public CargoChargeAssesmentPK(String rdn, String ran) //Three argument constructor
	{
		super();
		this.reqcoc_document_number = rdn;
		this.reqcoc_amendment_number = ran;
	}
	
	public int hashCode()
	{
		return (int)reqcoc_document_number.hashCode() + reqcoc_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof CargoChargeAssesmentPK)) return false;
		
		CargoChargeAssesmentPK pk = (CargoChargeAssesmentPK) obj;
        return pk.reqcoc_document_number.equals(reqcoc_document_number) && pk.reqcoc_amendment_number.equals(reqcoc_amendment_number);
	}
	
	public String getReqcoc_document_number() {
		return reqcoc_document_number;
	}
	public void setReqcoc_document_number(String reqcoc_document_number) {
		this.reqcoc_document_number = reqcoc_document_number;
	}
	public String getReqcoc_amendment_number() {
		return reqcoc_amendment_number;
	}
	public void setReqcoc_amendment_number(String reqcoc_amendment_number) {
		this.reqcoc_amendment_number = reqcoc_amendment_number;
	}
}
