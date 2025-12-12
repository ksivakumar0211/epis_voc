package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;

import model.portOperation.application.cargoChargeAssesment.DocHdr;
import model.portOperation.application.cargoChargeAssesment.DocDtl;
import model.portOperation.application.cargoChargeAssesment.DocSummary;

public class ReqAsstOfCargoCharges implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ReqAsstOfCargoCharges() {
    }
	private DocHdr DocumentHeader;
    private DocDtl DocumentDetails;
    private DocSummary DocumentSummary;
    
	public DocHdr getDocumentHeader() {
		if(DocumentHeader==null) DocumentHeader = new DocHdr(); 
		return DocumentHeader;
	}
	public void setDocumentHeader(DocHdr documentHeader) {
		DocumentHeader = documentHeader;
	}
	public DocDtl getDocumentDetails() {
		if(DocumentDetails==null) DocumentDetails = new DocDtl(); 
		return DocumentDetails;
	}
	public void setDocumentDetails(DocDtl documentDetails) {
		DocumentDetails = documentDetails;
	}
	public DocSummary getDocumentSummary() {
		if(DocumentSummary==null) DocumentSummary = new DocSummary(); 
		return DocumentSummary;
	}
	public void setDocumentSummary(DocSummary documentSummary) {
		DocumentSummary = documentSummary;
	}
    
    
    
}
