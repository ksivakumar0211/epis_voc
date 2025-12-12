package model.portOperation.application.grantOfEntryInward;

import java.io.Serializable;

import model.portOperation.application.shutOutCargo.DocHdr;

public class CHSAI02Payload implements Serializable{
	public CHSAI02Payload() {
    }
	private DocHdr DocumentHeader;
	private EntryinDetail entryin;
	
	public DocHdr getDocumentHeader() {
		if(DocumentHeader==null) DocumentHeader = new DocHdr();
		return DocumentHeader;
	}
	public void setDocumentHeader(DocHdr documentHeader) {
		DocumentHeader = documentHeader;
	}
	public EntryinDetail getEntryin() {
		if(entryin==null) entryin = new EntryinDetail();
		return entryin;
	}
	public void setEntryin(EntryinDetail entryin) {
		this.entryin = entryin;
	}

}
