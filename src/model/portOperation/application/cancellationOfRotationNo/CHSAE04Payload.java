package model.portOperation.application.cancellationOfRotationNo;

import java.io.Serializable;


public class CHSAE04Payload implements Serializable{
	
	public CHSAE04Payload() {
		
	}
	
	private static final long serialVersionUID = 1L;
	
	private DocHdr DocumentHeader;
	private CanRtnNo can_rtn_no;
	
	
	public DocHdr getDocumentHeader() {
		if(DocumentHeader==null) DocumentHeader = new DocHdr();
		return DocumentHeader;
	}
	public void setDocumentHeader(DocHdr documentHeader) {
		DocumentHeader = documentHeader;
	}
	public CanRtnNo getCan_rtn_no() {
		if(can_rtn_no==null) can_rtn_no = new CanRtnNo();
		return can_rtn_no;
	}
	public void setCan_rtn_no(CanRtnNo can_rtn_no) {
		this.can_rtn_no = can_rtn_no;
	}
	

}
