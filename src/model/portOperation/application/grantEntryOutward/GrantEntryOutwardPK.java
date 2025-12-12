package model.portOperation.application.grantEntryOutward;

import java.io.Serializable;



public class GrantEntryOutwardPK implements Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String chpoe11_document_number,chpoe11_amendment_number;
	
	public GrantEntryOutwardPK(String chpoe11_document_number,
			String chpoe11_amendment_number) {
		super();
		this.chpoe11_document_number = chpoe11_document_number;
		this.chpoe11_amendment_number = chpoe11_amendment_number;
	}

	public GrantEntryOutwardPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int hashCode() {
		  return (int) chpoe11_document_number.hashCode() + chpoe11_amendment_number.hashCode();
	}
	public boolean equals(Object obj) {
		if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof GrantEntryOutwardPK))
        	return false;
        
        GrantEntryOutwardPK pk = (GrantEntryOutwardPK) obj;
        return pk.chpoe11_document_number.equals(chpoe11_document_number) && pk.chpoe11_amendment_number.equals(chpoe11_amendment_number);
	}

	public String getChpoe11_amendment_number() {
		return chpoe11_amendment_number;
	}

	public void setChpoe11_amendment_number(String chpoe11_amendment_number) {
		this.chpoe11_amendment_number = chpoe11_amendment_number;
	}

	

}
