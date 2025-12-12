package model.containerOperations.transaction.coprar;

import java.io.Serializable;

public class CoprarSTPK implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CoprarSTPK(String coprar_document_number,
			String coprar_amendment_number) {
		super();
		
		this.coprar_document_number = coprar_document_number;
		this.coprar_amendment_number = coprar_amendment_number;
	}



	public CoprarSTPK() {
		super();
		// TODO Auto-generated constructor stub
	}

	private String coprar_document_number,coprar_amendment_number;

	public int hashCode() {
		  return (int) coprar_document_number.hashCode() + coprar_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj) {
		if (obj == null)
		return false;
	  if (obj == this)
	  	return true;
	  if (!(obj instanceof CoprarSTPK))
	  	return false;
	  
	  CoprarSTPK pk = (CoprarSTPK) obj;
	  return pk.coprar_document_number.equals(coprar_document_number) && pk.coprar_amendment_number.equals(coprar_amendment_number);
	}

	
	
}
