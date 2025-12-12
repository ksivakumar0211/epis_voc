package model.portOperation.application.bermanOutgoingXml;

public class BermanDocumentReferencePojo {
	
	public BermanDocumentReferencePojo() {
		super();
		// TODO Auto-generated constructor stub
	}
	private String DocumentType; 
	 private String DocumentName; 
	 private String DocumentNumber;
	 private String CommonRefNumber;
	 private String MessageType;
	 private String SenderID;
	 
	public String getDocumentType() {
		return DocumentType;
	}
	public void setDocumentType(String documentType) {
		DocumentType = documentType;
	}
	public String getDocumentName() {
		return DocumentName;
	}
	public void setDocumentName(String documentName) {
		DocumentName = documentName;
	}
	public String getDocumentNumber() {
		return DocumentNumber;
	}
	public void setDocumentNumber(String documentNumber) {
		DocumentNumber = documentNumber;
	}
	public String getCommonRefNumber() {
		return CommonRefNumber;
	}
	public void setCommonRefNumber(String commonRefNumber) {
		CommonRefNumber = commonRefNumber;
	}
	public String getMessageType() {
		return MessageType;
	}
	public void setMessageType(String messageType) {
		MessageType = messageType;
	}
	public String getSenderID() {
		return SenderID;
	}
	public void setSenderID(String senderID) {
		SenderID = senderID;
	}
	
}
