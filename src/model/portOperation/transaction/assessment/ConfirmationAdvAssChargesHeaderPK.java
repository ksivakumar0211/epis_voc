package model.portOperation.transaction.assessment;

import java.io.Serializable;

public class ConfirmationAdvAssChargesHeaderPK implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String cnfasc_document_number;
	private String cnfasc_amendment_number;
	public ConfirmationAdvAssChargesHeaderPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ConfirmationAdvAssChargesHeaderPK(String cnfasc_document_number,
			String cnfasc_amendment_number) {
		super();
		this.cnfasc_document_number = cnfasc_document_number;
		this.cnfasc_amendment_number = cnfasc_amendment_number;
	}
	
	@Override
	public int hashCode() {
		 return (int) cnfasc_document_number.hashCode() + cnfasc_amendment_number.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ConfirmationAdvAssChargesHeaderPK)) return false;
        ConfirmationAdvAssChargesHeaderPK pk = (ConfirmationAdvAssChargesHeaderPK) obj;
        
        return pk.cnfasc_document_number.equals(cnfasc_document_number) && pk.cnfasc_amendment_number.equals(cnfasc_amendment_number);
	}
	
	
	public String getCnfasc_document_number() {
		return cnfasc_document_number;
	}
	public void setCnfasc_document_number(String cnfasc_document_number) {
		this.cnfasc_document_number = cnfasc_document_number;
	}
	public String getCnfasc_amendment_number() {
		return cnfasc_amendment_number;
	}
	public void setCnfasc_amendment_number(String cnfasc_amendment_number) {
		this.cnfasc_amendment_number = cnfasc_amendment_number;
	}

}
