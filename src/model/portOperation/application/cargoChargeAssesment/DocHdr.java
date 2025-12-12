package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;
import model.portOperation.application.cargoChargeAssesment.DocRef;
import model.portOperation.application.cargoChargeAssesment.DocExDet;


public class DocHdr implements Serializable{
 
	public DocHdr(){
		
	}
	private DocRef DocumentReference;
    private DocExDet DocumentExchangeDetails;
    
	public DocRef getDocumentReference() {
		if(DocumentReference==null) DocumentReference = new DocRef(); 
		return DocumentReference;
	}
	public void setDocumentReference(DocRef documentReference) {
		DocumentReference = documentReference;
	}
	public DocExDet getDocumentExchangeDetails() {
		if(DocumentExchangeDetails==null) DocumentExchangeDetails = new DocExDet(); 
		return DocumentExchangeDetails;
	}
	public void setDocumentExchangeDetails(DocExDet documentExchangeDetails) {
		DocumentExchangeDetails = documentExchangeDetails;
	}
    
    
	
}
