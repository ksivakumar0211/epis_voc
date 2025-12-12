package model.portOperation.transaction.assessment;

public class ConfirmAsstOfCharges {

	private CNFASCDocumentHeaderPojo DocumentHeader;
	private CNFASCDocumentDetailsPojo DocumentDetails;
	private CNFASCDocumentSummaryPojo DocumentSummary;
	
	public CNFASCDocumentHeaderPojo getDocumentHeader() {
		return DocumentHeader;
	}
	public void setDocumentHeader(CNFASCDocumentHeaderPojo documentHeader) {
		DocumentHeader = documentHeader;
	}
	public CNFASCDocumentDetailsPojo getDocumentDetails() {
		return DocumentDetails;
	}
	public void setDocumentDetails(CNFASCDocumentDetailsPojo documentDetails) {
		DocumentDetails = documentDetails;
	}
	public CNFASCDocumentSummaryPojo getDocumentSummary() {
		return DocumentSummary;
	}
	public void setDocumentSummary(CNFASCDocumentSummaryPojo documentSummary) {
		DocumentSummary = documentSummary;
	}
	
}
