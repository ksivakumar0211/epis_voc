package model.portOperation.transaction.igm;

import java.io.Serializable;

import model.student.ClassPK;

public class IGMHeaderPK implements Serializable{
	
	private String chpoi03_document_number;
	private String chpoi03_amendment_number;
	
	public IGMHeaderPK() {super();}
	
	public IGMHeaderPK(String chpoi03_document_number, String chpoi03_amendment_number) {
		super();
		this.chpoi03_amendment_number = chpoi03_amendment_number;
		this.chpoi03_document_number = chpoi03_document_number;
	}
	
	public int hashCode() {
        return (int) chpoi03_document_number.hashCode() + chpoi03_amendment_number.hashCode();
    }
	
	 public boolean equals(Object obj) {
	        
	    	if (obj == null) return false;
	        if (obj == this) return true;
	        if (!(obj instanceof IGMHeaderPK)) return false;
	        IGMHeaderPK pk = (IGMHeaderPK) obj;
	        return pk.chpoi03_amendment_number.equals(chpoi03_amendment_number) && pk.chpoi03_document_number.equals(chpoi03_document_number);
	    }
	
	public String getChpoi03_document_number() {
		return chpoi03_document_number;
	}
	public void setChpoi03_document_number(String chpoi03_document_number) {
		this.chpoi03_document_number = chpoi03_document_number;
	}
	public String getChpoi03_amendment_number() {
		return chpoi03_amendment_number;
	}
	public void setChpoi03_amendment_number(String chpoi03_amendment_number) {
		this.chpoi03_amendment_number = chpoi03_amendment_number;
	}

}
