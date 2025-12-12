package model.agent.master.vesselProfile;

import java.io.Serializable;

public class GearSTPK implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String gear_number;
	private String vespro_document_number;
	private String vespro_amendment_number;

	public GearSTPK()
	{
		super();
	}
	public GearSTPK(String insurance_number,String vespro_document_number,String vespro_amendment_number)
	{
		this.gear_number=insurance_number;
		this.vespro_amendment_number=vespro_amendment_number;
		this.vespro_document_number=vespro_document_number;
	}
	
	public int hashCode() {
        return (int) gear_number.hashCode() + vespro_document_number.hashCode() + vespro_amendment_number.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) 
        	return true;
        if (!(obj instanceof GearSTPK)) 
        	return false;
        if (obj == null) 
        	return false;
        GearSTPK pk = (GearSTPK) obj;
        return pk.gear_number.equals(gear_number) && pk.vespro_document_number.equals(vespro_document_number) && pk.vespro_amendment_number.equals(vespro_amendment_number);
    }
	
	public String getGear_number() {
		return gear_number;
	}
	public void setGear_number(String gear_number) {
		this.gear_number = gear_number;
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
