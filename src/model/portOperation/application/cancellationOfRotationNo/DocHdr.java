package model.portOperation.application.cancellationOfRotationNo;

import java.io.Serializable;

public class DocHdr implements Serializable {
    
	private static final long serialVersionUID = 1L;

	public DocHdr() {
    }
    
	private String SenderIdQualifier;
	private String SenderId;
	private String ReceiverIdQualifier;
	private String ReceiverId;
	private String VersionNumber;
	private String TestProductionFlag;
	private String MessageId;
	private String ControlNumber;
	private String SentDate;
	private String SentTime;
	private String PCSCommonRefNumber;

	
	public String getSenderIdQualifier() {
		return SenderIdQualifier;
	}
	public void setSenderIdQualifier(String senderIdQualifier) {
		SenderIdQualifier = senderIdQualifier;
	}
	public String getSenderId() {
		return SenderId;
	}
	public void setSenderId(String senderId) {
		SenderId = senderId;
	}
	public String getReceiverIdQualifier() {
		return ReceiverIdQualifier;
	}
	public void setReceiverIdQualifier(String receiverIdQualifier) {
		ReceiverIdQualifier = receiverIdQualifier;
	}
	public String getReceiverId() {
		return ReceiverId;
	}
	public void setReceiverId(String receiverId) {
		ReceiverId = receiverId;
	}
	public String getVersionNumber() {
		return VersionNumber;
	}
	public void setVersionNumber(String versionNumber) {
		VersionNumber = versionNumber;
	}
	public String getTestProductionFlag() {
		return TestProductionFlag;
	}
	public void setTestProductionFlag(String testProductionFlag) {
		TestProductionFlag = testProductionFlag;
	}
	public String getMessageId() {
		return MessageId;
	}
	public void setMessageId(String messageId) {
		MessageId = messageId;
	}
	public String getControlNumber() {
		return ControlNumber;
	}
	public void setControlNumber(String controlNumber) {
		ControlNumber = controlNumber;
	}
	public String getSentDate() {
		return SentDate;
	}
	public void setSentDate(String sentDate) {
		SentDate = sentDate;
	}
	public String getSentTime() {
		return SentTime;
	}
	public void setSentTime(String sentTime) {
		SentTime = sentTime;
	}
	
	public String getPCSCommonRefNumber() {
		return PCSCommonRefNumber;
	}
	public void setPCSCommonRefNumber(String pCSCommonRefNumber) {
		PCSCommonRefNumber = pCSCommonRefNumber;
	}
    
}
