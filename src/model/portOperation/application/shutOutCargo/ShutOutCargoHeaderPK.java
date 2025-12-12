package model.portOperation.application.shutOutCargo;

import java.io.Serializable;


public class ShutOutCargoHeaderPK  implements Serializable 
{
	private static final long serialVersionUID = 1L;
	
	private String chpoe09_document_number; 
	private String chpoe09_amendment_number;
	
	
	public ShutOutCargoHeaderPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public ShutOutCargoHeaderPK(String chpoe09_document_number,
			String chpoe09_amendment_number) {
		super();
		this.chpoe09_document_number = chpoe09_document_number;
		this.chpoe09_amendment_number = chpoe09_amendment_number;
	}

	public int hashCode() {
        return (int) chpoe09_document_number.hashCode() + chpoe09_amendment_number.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ShutOutCargoHeaderPK)) return false;
        ShutOutCargoHeaderPK pk = (ShutOutCargoHeaderPK) obj;
        
        return pk.chpoe09_document_number.equals(chpoe09_document_number) && pk.chpoe09_amendment_number.equals(chpoe09_amendment_number);
    }



	public String getChpoe09_document_number() {
		return chpoe09_document_number;
	}
	public void setChpoe09_document_number(String chpoe09_document_number) {
		this.chpoe09_document_number = chpoe09_document_number;
	}
	public String getChpoe09_amendment_number() {
		return chpoe09_amendment_number;
	}
	public void setChpoe09_amendment_number(String chpoe09_amendment_number) {
		this.chpoe09_amendment_number = chpoe09_amendment_number;
	} 
}
