package model.portOperation.transaction.calinv;



public class VesselCallNumber {
	private CALINVHeaderPojo DocumentHeader;
	private CALINVDocumentDetailsPojo DocumentDetails;
	private CALINVCDocumentSummaryPojo DocumentSummary;
	
	public CALINVHeaderPojo getDocumentHeader() {
		return DocumentHeader;
	}
	public void setDocumentHeader(CALINVHeaderPojo documentHeader) {
		DocumentHeader = documentHeader;
	}
	public CALINVDocumentDetailsPojo getDocumentDetails() {
		return DocumentDetails;
	}
	public void setDocumentDetails(CALINVDocumentDetailsPojo documentDetails) {
		DocumentDetails = documentDetails;
	}
	public CALINVCDocumentSummaryPojo getDocumentSummary() {
		return DocumentSummary;
	}
	public void setDocumentSummary(CALINVCDocumentSummaryPojo documentSummary) {
		DocumentSummary = documentSummary;
	}
}
