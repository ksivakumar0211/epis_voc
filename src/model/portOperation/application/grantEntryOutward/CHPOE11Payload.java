package model.portOperation.application.grantEntryOutward;

import java.io.Serializable;

import model.portOperation.application.grantEntryOutward.DocHdr;
import model.portOperation.application.grantEntryOutward.Eogrant;


public class CHPOE11Payload implements Serializable {

	public CHPOE11Payload() {
		
	}
	
	 private DocHdr DocumentHeader;
	 private Eogrant eogrant;
	 
	 
	public DocHdr getDocumentHeader() {
		return DocumentHeader;
	}
	public void setDocumentHeader(DocHdr documentHeader) {
		DocumentHeader = documentHeader;
	}
	public Eogrant getEogrant() {
		return eogrant;
	}
	public void setEogrant(Eogrant eogrant) {
		this.eogrant = eogrant;
	}
	

}
