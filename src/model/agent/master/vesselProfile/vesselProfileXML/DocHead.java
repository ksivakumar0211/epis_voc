package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

public class DocHead implements Serializable{
    public DocHead() {
    }
    private DocRef DocumentReference;
    private DocExDet DocumentExchangeDetails;

    public void setDocumentReference(DocRef documentReference) {
        this.DocumentReference = documentReference;
    }

    public DocRef getDocumentReference() {
        if(DocumentReference==null) DocumentReference = new DocRef();  
        return DocumentReference;
    }

    public void setDocumentExchangeDetails(DocExDet documentExchangeDetails) {
        this.DocumentExchangeDetails = documentExchangeDetails;
    }

    public DocExDet getDocumentExchangeDetails() {
        if(DocumentExchangeDetails==null) DocumentExchangeDetails = new DocExDet();  
        return DocumentExchangeDetails;
    }
}
