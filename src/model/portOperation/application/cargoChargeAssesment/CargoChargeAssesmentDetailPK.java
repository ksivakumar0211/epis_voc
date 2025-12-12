package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;

public class CargoChargeAssesmentDetailPK implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private String reqcoc_cargo_number;
	private String reqcoc_document_number;
	private String reqcoc_amendment_number;
	
	public CargoChargeAssesmentDetailPK()	 
	{
		super();					
	}
	
	public CargoChargeAssesmentDetailPK(String adn, String aan, String recno) //Three argument constructor
	{
		super();
		this.reqcoc_cargo_number = adn;
		this.reqcoc_document_number = aan;
		this.reqcoc_amendment_number = recno;
	}
	
	public int hashCode()
	{
		return (int) reqcoc_cargo_number.hashCode() +  reqcoc_document_number.hashCode() + reqcoc_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof CargoChargeAssesmentDetailPK)) return false;
		
		CargoChargeAssesmentDetailPK pk = (CargoChargeAssesmentDetailPK) obj;
        return pk.reqcoc_cargo_number.equals(reqcoc_cargo_number) && pk.reqcoc_document_number.equals(reqcoc_document_number) && pk.reqcoc_amendment_number.equals(reqcoc_amendment_number);
	}

	public String getReqcoc_cargo_number() {
		return reqcoc_cargo_number;
	}

	public void setReqcoc_cargo_number(String reqcoc_cargo_number) {
		this.reqcoc_cargo_number = reqcoc_cargo_number;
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
