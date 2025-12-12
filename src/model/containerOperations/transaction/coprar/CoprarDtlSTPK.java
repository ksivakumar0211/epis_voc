package model.containerOperations.transaction.coprar;

import java.io.Serializable;

public class CoprarDtlSTPK implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CoprarDtlSTPK(String coprar_dtl_srlno,
			String coprar_document_number, String coprar_amendment_number) {
		super();
		this.coprar_dtl_srlno = coprar_dtl_srlno;
		this.coprar_document_number = coprar_document_number;
		this.coprar_amendment_number = coprar_amendment_number;
	}

	

	public CoprarDtlSTPK() {
		super();
		// TODO Auto-generated constructor stub
	}

	private String coprar_dtl_srlno,coprar_document_number,coprar_amendment_number;
	
	public int hashCode() {
		  return (int) coprar_dtl_srlno.hashCode() + coprar_document_number.hashCode() + coprar_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj) {
		if (obj == null)
		return false;
    if (obj == this)
    	return true;
    if (!(obj instanceof CoprarDtlSTPK))
    	return false;
    
    CoprarDtlSTPK pk = (CoprarDtlSTPK) obj;
    return pk.coprar_dtl_srlno.equals(coprar_dtl_srlno) && pk.coprar_document_number.equals(coprar_document_number) && pk.coprar_amendment_number.equals(coprar_amendment_number);
	}

}
