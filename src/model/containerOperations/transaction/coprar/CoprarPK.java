package model.containerOperations.transaction.coprar;

import java.io.Serializable;

import javax.persistence.Id;



public class CoprarPK implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CoprarPK() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CoprarPK(String coprar_document_number,
			String coprar_amendment_number) {
		super();
		this.coprar_document_number = coprar_document_number;
		this.coprar_amendment_number = coprar_amendment_number;
	}

	private String  coprar_document_number,coprar_amendment_number;

	
	
	public String getCoprar_document_number() {
		return coprar_document_number;
	}

	public void setCoprar_document_number(String coprar_document_number) {
		this.coprar_document_number = coprar_document_number;
	}

	public String getCoprar_amendment_number() {
		return coprar_amendment_number;
	}

	public void setCoprar_amendment_number(String coprar_amendment_number) {
		this.coprar_amendment_number = coprar_amendment_number;
	}

	public int hashCode() {
		  return (int) coprar_document_number.hashCode() + coprar_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj) {
		if (obj == null)
  		return false;
      if (obj == this)
      	return true;
      if (!(obj instanceof CoprarPK))
      	return false;
      
      CoprarPK pk = (CoprarPK) obj;
      return pk.coprar_document_number.equals(coprar_document_number) && pk.coprar_amendment_number.equals(coprar_amendment_number);
	}

}
