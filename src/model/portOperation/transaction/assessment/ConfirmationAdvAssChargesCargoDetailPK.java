package model.portOperation.transaction.assessment;

import java.io.Serializable;

public class ConfirmationAdvAssChargesCargoDetailPK implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String cnfasc_cargo_number; 
	private String cnfasc_document_number; 
	private String cnfasc_amendment_number;
	public ConfirmationAdvAssChargesCargoDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ConfirmationAdvAssChargesCargoDetailPK(String cnfasc_cargo_number,
			String cnfasc_document_number, String cnfasc_amendment_number) {
		super();
		this.cnfasc_cargo_number = cnfasc_cargo_number;
		this.cnfasc_document_number = cnfasc_document_number;
		this.cnfasc_amendment_number = cnfasc_amendment_number;
	}
	
	@Override
	public int hashCode() {
		 return (int) cnfasc_cargo_number.hashCode() + cnfasc_document_number.hashCode() + cnfasc_amendment_number.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ConfirmationAdvAssChargesCargoDetailPK)) return false;
        ConfirmationAdvAssChargesCargoDetailPK pk = (ConfirmationAdvAssChargesCargoDetailPK) obj;
        
        return pk.cnfasc_cargo_number.equals(cnfasc_cargo_number) && 
        		pk.cnfasc_document_number.equals(cnfasc_document_number) && 
        		pk.cnfasc_amendment_number.equals(cnfasc_amendment_number);
	}
	
	public String getCnfasc_cargo_number() {
		return cnfasc_cargo_number;
	}
	public void setCnfasc_cargo_number(String cnfasc_cargo_number) {
		this.cnfasc_cargo_number = cnfasc_cargo_number;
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
