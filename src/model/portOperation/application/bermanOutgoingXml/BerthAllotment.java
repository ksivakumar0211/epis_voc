package model.portOperation.application.bermanOutgoingXml;


public class BerthAllotment {
	private BermanHeaderPojo DocumentHeader;
	private BermanDocumentDetailsPojo DocumentDetails;
	private BermanDocumentSummaryPojo DocumentSummary;
	
	public BermanHeaderPojo getDocumentHeader() {
		return DocumentHeader;
	}
	public void setDocumentHeader(BermanHeaderPojo documentHeader) {
		DocumentHeader = documentHeader;
	}
	public BermanDocumentDetailsPojo getDocumentDetails() {
		return DocumentDetails;
	}
	public void setDocumentDetails(BermanDocumentDetailsPojo documentDetails) {
		DocumentDetails = documentDetails;
	}
	public BermanDocumentSummaryPojo getDocumentSummary() {
		return DocumentSummary;
	}
	public void setDocumentSummary(BermanDocumentSummaryPojo documentSummary) {
		DocumentSummary = documentSummary;
	}

}
