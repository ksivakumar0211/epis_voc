package model.portOperation.transaction.igm;

import java.io.Serializable;

import model.portOperation.application.shutOutCargo.BackToTown;
import model.portOperation.application.shutOutCargo.DocHdr;

public class CHPOI03Payload implements Serializable{
	public CHPOI03Payload() {
    }
	private DocHdr DocumentHeader;
    private DocDtl DocumentDetails;
    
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
    
    
}
