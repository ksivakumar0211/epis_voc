package model.agent.master.vesselProfile;

import java.io.Serializable;

public class VesselProfileSTPK implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String vespro_document_number;
	private String vespro_amendment_number;
	
	public VesselProfileSTPK()
	{
		super();
	}
	public VesselProfileSTPK(String vespro_document_number,String vespro_amendment_number)
	{
		this.vespro_amendment_number=vespro_amendment_number;
		this.vespro_document_number=vespro_document_number;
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
	
	public int hashCode() {
        return (int) vespro_document_number.hashCode() + vespro_amendment_number.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) 
        	return true;
        if (!(obj instanceof VesselProfilePK)) 
        	return false;
        if (obj == null) 
        	return false;
        VesselProfileSTPK pk = (VesselProfileSTPK) obj;
        return pk.vespro_document_number.equals(vespro_document_number) && pk.vespro_amendment_number.equals(vespro_amendment_number);
    }

}
