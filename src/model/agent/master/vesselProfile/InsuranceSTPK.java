package model.agent.master.vesselProfile;

import java.io.Serializable;

public class InsuranceSTPK implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String insurance_number;
	private String vespro_document_number;
	private String vespro_amendment_number;

	public InsuranceSTPK()
	{
		super();
	}
	public InsuranceSTPK(String insurance_number,String vespro_document_number,String vespro_amendment_number)
	{
		this.insurance_number=insurance_number;
		this.vespro_amendment_number=vespro_amendment_number;
		this.vespro_document_number=vespro_document_number;
	}
	
	public int hashCode() {
        return (int) insurance_number.hashCode() + vespro_document_number.hashCode() + vespro_amendment_number.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) 
        	return true;
        if (!(obj instanceof InsuranceSTPK)) 
        	return false;
        if (obj == null) 
        	return false;
        InsuranceSTPK pk = (InsuranceSTPK) obj;
        return pk.insurance_number.equals(insurance_number) && pk.vespro_document_number.equals(vespro_document_number) && pk.vespro_amendment_number.equals(vespro_amendment_number);
    }
	
	public String getInsurance_number() {
		return insurance_number;
	}
	public void setInsurance_number(String insurance_number) {
		this.insurance_number = insurance_number;
	}
	public String getVespro_document_number() {
		return vespro_document_number;
	}
	public void setVespro_document_number(String vespro_document_number) {
		this.vespro_document_number = vespro_document_number;
	}
	public String getVespro_amendment_number() {
		return vespro_amendment_number;
	}
	public void setVespro_amendment_number(String vespro_amendment_number) {
		this.vespro_amendment_number = vespro_amendment_number;
	}
}
