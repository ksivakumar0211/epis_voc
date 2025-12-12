package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

public class DocRef implements Serializable{
    public DocRef() {
    }
    private String DocumentType,DocumentName,DocumentNumber,CommonRefNumber,MessageType,SenderID;

    public void setDocumentType(String documentType) {
        this.DocumentType = documentType;
    }

    public String getDocumentType() {
        return DocumentType;
    }

    public void setDocumentName(String documentName) {
        this.DocumentName = documentName;
    }

    public String getDocumentName() {
        return DocumentName;
    }

    public void setDocumentNumber(String documentNumber) {
        this.DocumentNumber = documentNumber;
    }

    public String getDocumentNumber() {
        return DocumentNumber;
    }

    public void setCommonRefNumber(String commonRefNumber) {
        this.CommonRefNumber = commonRefNumber;
    }

    public String getCommonRefNumber() {
        return CommonRefNumber;
    }

    public void setMessageType(String messageType) {
        this.MessageType = messageType;
    }

    public String getMessageType() {
        return MessageType;
    }

    public void setSenderID(String senderID) {
        this.SenderID = senderID;
    }

    public String getSenderID() {
        return SenderID;
    }
}
