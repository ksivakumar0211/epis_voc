package model.portOperation.transaction.calinv;



public class CALINVHeaderPojo {
	
	public CALINVHeaderPojo() {
		super();
		// TODO Auto-generated constructor stub
	}
	 private CALINVDocumentReferencePojo DocumentReference;
	 private CALINVDocumentExchangeDetailsPojo DocumentExchangeDetails;
	 
	public CALINVDocumentReferencePojo getDocumentReference() {
		if(DocumentReference == null)
			DocumentReference = new CALINVDocumentReferencePojo();
		return DocumentReference;
	}
	public void setDocumentReference(CALINVDocumentReferencePojo documentReference) {
		DocumentReference = documentReference;
	}
	public CALINVDocumentExchangeDetailsPojo getDocumentExchangeDetails() {
		if(DocumentExchangeDetails == null)
			DocumentExchangeDetails = new CALINVDocumentExchangeDetailsPojo();
		return DocumentExchangeDetails;
	}
	public void setDocumentExchangeDetails(
			CALINVDocumentExchangeDetailsPojo documentExchangeDetails) {
		DocumentExchangeDetails = documentExchangeDetails;
	}
}
