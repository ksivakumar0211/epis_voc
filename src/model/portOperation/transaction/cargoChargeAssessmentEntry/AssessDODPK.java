package model.portOperation.transaction.cargoChargeAssessmentEntry;

import java.io.Serializable;

import javax.persistence.Id;

public class AssessDODPK implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String chrge_serial_no;
	@Id private String assess_dtl_serial;
	@Id private String assess_document_number;
	@Id private String reqcoc_document_number;
	@Id private String reqcoc_amendment_number;
	
public AssessDODPK() {super();}
	
	public AssessDODPK(String chrge_serial_no, String assess_dtl_serial,String assess_document_number,String reqcoc_document_number, String reqcoc_amendment_number) {
		super();
		this.chrge_serial_no = chrge_serial_no;
		this.assess_dtl_serial = assess_dtl_serial;
		this.assess_document_number = assess_document_number;
		this.reqcoc_document_number = reqcoc_document_number;
		this.reqcoc_amendment_number = reqcoc_amendment_number;
	}
	
	public int hashCode() {
        return (int) chrge_serial_no.hashCode() + assess_dtl_serial.hashCode() + assess_document_number.hashCode() + reqcoc_document_number.hashCode() + reqcoc_amendment_number.hashCode();
    }
	
	 public boolean equals(Object obj) {
	        
	    	if (obj == null) return false;
	        if (obj == this) return true;
	        if (!(obj instanceof AssessDODPK)) return false;
	        AssessDODPK pk = (AssessDODPK) obj;
	        return pk.chrge_serial_no.equals(chrge_serial_no) && pk.assess_dtl_serial.equals(assess_dtl_serial) && pk.assess_document_number.equals(assess_document_number) && pk.reqcoc_document_number.equals(reqcoc_document_number) && pk.reqcoc_amendment_number.equals(reqcoc_amendment_number);
	    }

	public String getChrge_serial_no() {
		return chrge_serial_no;
	}

	public void setChrge_serial_no(String chrge_serial_no) {
		this.chrge_serial_no = chrge_serial_no;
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
