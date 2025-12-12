package model.portOperation.application.grantOfEntryInward;

import java.io.Serializable;

import javax.persistence.Id;



public class GrantOfEntryInwardPK implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	
	private String chsai02_document_number;		
	private String chsai02_amendment_number;
	
	public GrantOfEntryInwardPK(String chsai02_document_number, String chsai02_amendment_number) {
		super();
		this.chsai02_document_number = chsai02_document_number;
		this.chsai02_amendment_number = chsai02_amendment_number;		
	}
	
	public GrantOfEntryInwardPK() {super();}
	
	public String getChsai02_document_number() {
		return chsai02_document_number;
	}
	public void setChsai02_document_number(String chsai02_document_number) {
		this.chsai02_document_number = chsai02_document_number;
	}
	public String getChsai02_amendment_number() {
		return chsai02_amendment_number;
	}
	public void setChsai02_amendment_number(String chsai02_amendment_number) {
		this.chsai02_amendment_number = chsai02_amendment_number;
	}
	
	public int hashCode() {
        return (int) chsai02_document_number.hashCode() + chsai02_amendment_number.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof GrantOfEntryInwardPK)) return false;
        GrantOfEntryInwardPK pk = (GrantOfEntryInwardPK) obj;
        return pk.chsai02_document_number.equals(chsai02_document_number) && pk.chsai02_amendment_number.equals(chsai02_amendment_number);
    }

}
