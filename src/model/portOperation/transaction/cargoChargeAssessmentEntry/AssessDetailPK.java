package model.portOperation.transaction.cargoChargeAssessmentEntry;

import java.io.Serializable;

public class AssessDetailPK implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String assess_dtl_serial;
	private String assess_document_number;
	private String reqcoc_document_number;
	private String reqcoc_amendment_number;
	
public AssessDetailPK() {super();}
	
	public AssessDetailPK(String assess_dtl_serial,String assess_document_number, String reqcoc_document_number, String reqcoc_amendment_number) {
		super();
		this.assess_dtl_serial = assess_dtl_serial;
		this.assess_document_number = assess_document_number;
		this.reqcoc_document_number = reqcoc_document_number;
		this.reqcoc_amendment_number = reqcoc_amendment_number;
	}
	
	public int hashCode() {
        return (int) assess_dtl_serial.hashCode() + assess_document_number.hashCode() + reqcoc_document_number.hashCode() + reqcoc_amendment_number.hashCode();
    }
	
	 public boolean equals(Object obj) {
	        
	    	if (obj == null) return false;
	        if (obj == this) return true;
	        if (!(obj instanceof AssessDetailPK)) return false;
	        AssessDetailPK pk = (AssessDetailPK) obj;
	        return pk.assess_dtl_serial.equals(assess_dtl_serial) && pk.assess_document_number.equals(assess_document_number) && pk.reqcoc_document_number.equals(reqcoc_document_number) && pk.reqcoc_amendment_number.equals(reqcoc_amendment_number);
	    }

	public String getAssess_dtl_serial() {
		return assess_dtl_serial;
	}

	public void setAssess_dtl_serial(String assess_dtl_serial) {
		this.assess_dtl_serial = assess_dtl_serial;
	}

	public String getAssess_document_number() {
		return assess_document_number;
	}

	public void setAssess_document_number(String assess_document_number) {
		this.assess_document_number = assess_document_number;
	}

	public String getReqcoc_document_number() {
		return reqcoc_document_number;
	}

	public void setReqcoc_document_number(String reqcoc_document_number) {
		this.reqcoc_document_number = reqcoc_document_number;
	}

	public String getReqcoc_amendment_number() {
		return reqcoc_amendment_number;
	}

	public void setReqcoc_amendment_number(String reqcoc_amendment_number) {
		this.reqcoc_amendment_number = reqcoc_amendment_number;
	}
	 
	 
}
