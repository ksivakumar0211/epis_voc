package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

public class VesselProfile implements Serializable{
    public VesselProfile() {
    }
    private DocHead DocumentHeader;
    private DocDetail DocumentDetails;
    private DocSummary DocumentSummary;
    public void setDocumentHeader(DocHead documentHeader) {
        this.DocumentHeader = documentHeader;
    }

    public DocHead getDocumentHeader() {
        if(DocumentHeader==null) DocumentHeader = new DocHead();  
        return DocumentHeader;
    }
   
   /////-------------------------------------------
   
    public void setDocumentDetails(DocDetail DocumentDetails) {
        this.DocumentDetails = DocumentDetails;
    }

    public DocDetail getDocumentDetails() {
        if(DocumentDetails==null) DocumentDetails = new DocDetail();  
        return DocumentDetails;
    }
    /////-----------------------DocumentSummary-------------
    
     public void setDocumentSummary(DocSummary DocumentSummary) {
         this.DocumentSummary = DocumentSummary;
     }

     public DocSummary getDocumentSummary() {
         if(DocumentSummary==null) DocumentSummary = new DocSummary();  
         return DocumentSummary;
     }
    
}
