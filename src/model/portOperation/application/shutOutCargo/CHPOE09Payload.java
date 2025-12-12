package model.portOperation.application.shutOutCargo;

import java.io.Serializable;

public class CHPOE09Payload implements Serializable {
    public CHPOE09Payload() {
    }
    
    private DocHdr DocumentHeader;
    private BackToTown back_to_town;

    public void setDocumentHeader(DocHdr documentHeader) {
        this.DocumentHeader = documentHeader;
    }

    public DocHdr getDocumentHeader() {
        if(DocumentHeader==null) DocumentHeader = new DocHdr();  
        return DocumentHeader;
    }

    public void setBack_to_town(BackToTown back_to_town) {
        this.back_to_town = back_to_town;
    }

    public BackToTown getBack_to_town() {
        if(back_to_town==null) back_to_town = new BackToTown();  
        return back_to_town;
    }
}
