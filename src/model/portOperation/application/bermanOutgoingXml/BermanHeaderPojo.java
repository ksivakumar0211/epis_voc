package model.portOperation.application.bermanOutgoingXml;

public class BermanHeaderPojo {
	
	public BermanHeaderPojo() {
		super();
		// TODO Auto-generated constructor stub
	}
	 private BermanDocumentReferencePojo DocumentReference;
	 private BermanDocumentExchangeDetailsPojo DocumentExchangeDetails;
	
	 public BermanDocumentReferencePojo getDocumentReference() {
		return DocumentReference;
	}
	public void setDocumentReference(BermanDocumentReferencePojo documentReference) {
		DocumentReference = documentReference;
	}
	public BermanDocumentExchangeDetailsPojo getDocumentExchangeDetails() {
		return DocumentExchangeDetails;
	}
	public void setDocumentExchangeDetails(
			BermanDocumentExchangeDetailsPojo documentExchangeDetails) {
		DocumentExchangeDetails = documentExchangeDetails;
	}
	 
	 
}
