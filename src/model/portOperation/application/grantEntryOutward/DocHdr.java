package model.portOperation.application.grantEntryOutward;

import java.io.Serializable;

public class DocHdr implements Serializable {
    public DocHdr() {
    }
    
    private String SenderIdQualifier ;
    private String SenderId ;
    private String ReceiverIdQualifier ;
    private String ReceiverId ;
    private String VersionNumber ;
    private String TestProductionFlag ;
    private String MessageId ;
    private String ControlNumber ;
    private String SentDate ;
    private String SentTime ;
    private String PCSCommonRefNumber ;

    public void setSenderIdQualifier(String senderIdQualifier) {
        this.SenderIdQualifier = senderIdQualifier;
    }

    public String getSenderIdQualifier() {
        return SenderIdQualifier;
    }

    public void setSenderId(String senderId) {
        this.SenderId = senderId;
    }

    public String getSenderId() {
        return SenderId;
    }

    public void setReceiverIdQualifier(String receiverIdQualifier) {
        this.ReceiverIdQualifier = receiverIdQualifier;
    }

    public String getReceiverIdQualifier() {
        return ReceiverIdQualifier;
    }

    public void setReceiverId(String receiverId) {
        this.ReceiverId = receiverId;
    }

    public String getReceiverId() {
        return ReceiverId;
    }

    public void setVersionNumber(String versionNumber) {
        this.VersionNumber = versionNumber;
    }

    public String getVersionNumber() {
        return VersionNumber;
    }

    public void setTestProductionFlag(String testProductionFlag) {
        this.TestProductionFlag = testProductionFlag;
    }

    public String getTestProductionFlag() {
        return TestProductionFlag;
    }

    public void setMessageId(String messageId) {
        this.MessageId = messageId;
    }

    public String getMessageId() {
        return MessageId;
    }

    public void setControlNumber(String controlNumber) {
        this.ControlNumber = controlNumber;
    }

    public String getControlNumber() {
        return ControlNumber;
    }

    public void setSentDate(String sentDate) {
        this.SentDate = sentDate;
    }

    public String getSentDate() {
        return SentDate;
    }

    public void setSentTime(String sentTime) {
        this.SentTime = sentTime;
    }

    public String getSentTime() {
        return SentTime;
    }

    public void setPCSCommonRefNumber(String pCSCommonRefNumber) {
        this.PCSCommonRefNumber = pCSCommonRefNumber;
    }

    public String getPCSCommonRefNumber() {
        return PCSCommonRefNumber;
    }
}
