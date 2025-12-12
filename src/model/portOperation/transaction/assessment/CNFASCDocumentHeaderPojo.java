package model.portOperation.transaction.assessment;

public class CNFASCDocumentHeaderPojo {

	public CNFASCDocumentHeaderPojo() {
		super();
		// TODO Auto-generated constructor stub
	}
	 private CNFASCDocumentReferencePojo DocumentReference;
	 private CNFASCDocumentExchangeDetailsPojo DocumentExchangeDetails;
	 
	public CNFASCDocumentReferencePojo getDocumentReference() {
		if(DocumentReference == null)
			DocumentReference = new CNFASCDocumentReferencePojo();
		return DocumentReference;
	}
	public void setDocumentReference(CNFASCDocumentReferencePojo documentReference) {
		DocumentReference = documentReference;
	}
	public CNFASCDocumentExchangeDetailsPojo getDocumentExchangeDetails() {
		if(DocumentExchangeDetails == null)
			DocumentExchangeDetails = new CNFASCDocumentExchangeDetailsPojo();
		return DocumentExchangeDetails;
	}
	public void setDocumentExchangeDetails(
			CNFASCDocumentExchangeDetailsPojo documentExchangeDetails) {
		DocumentExchangeDetails = documentExchangeDetails;
	}
}
