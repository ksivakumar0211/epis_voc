package model.portOperation.application.cancellationOfRotationNo;

import java.io.Serializable;

public class CanRtnNo implements Serializable {
	
	public CanRtnNo() {
    }
	private static final long serialVersionUID = 1L;
	
	
	public String MessageType;
	public String SiteID;
	public String RotationNo;
	public String RotationDate;
	public String CancellationStatus;
	public String CancellationStatusDate;
	
		
	public String getMessageType() {
		return MessageType;
	}
	public void setMessageType(String messageType) {
		MessageType = messageType;
	}
	public String getSiteID() {
		return SiteID;
	}
	public void setSiteID(String siteID) {
		SiteID = siteID;
	}
	public String getRotationNo() {
		return RotationNo;
	}
	public void setRotationNo(String rotationNo) {
		RotationNo = rotationNo;
	}
	public String getRotationDate() {
		return RotationDate;
	}
	public void setRotationDate(String rotationDate) {
		RotationDate = rotationDate;
	}
	public String getCancellationStatus() {
		return CancellationStatus;
	}
	public void setCancellationStatus(String cancellationStatus) {
		CancellationStatus = cancellationStatus;
	}
	public String getCancellationStatusDate() {
		return CancellationStatusDate;
	}
	public void setCancellationStatusDate(String cancellationStatusDate) {
		CancellationStatusDate = cancellationStatusDate;
	}
	
	

}
