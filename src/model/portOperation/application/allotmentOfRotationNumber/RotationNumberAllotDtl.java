package model.portOperation.application.allotmentOfRotationNumber;

import java.io.Serializable;

public class RotationNumberAllotDtl  implements Serializable
{
	private static final long serialVersionUID = 1L;
	private String MessageType;
	private String SiteID;
	private String IMOCode;
	private String VesselCode;
	private String VoyageNo;
	private String IGMNumber;
	private String IGMDate;
	private String ShippingLineCode;
	private String ShipingAgentCode;
	private String RotationNumber;
	private String RotationDate;
	private String AmendmentStatus;
	
	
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
	public String getIMOCode() {
		return IMOCode;
	}
	public void setIMOCode(String iMOCode) {
		IMOCode = iMOCode;
	}
	public String getVesselCode() {
		return VesselCode;
	}
	public void setVesselCode(String vesselCode) {
		VesselCode = vesselCode;
	}
	public String getVoyageNo() {
		return VoyageNo;
	}
	public void setVoyageNo(String voyageNo) {
		VoyageNo = voyageNo;
	}
	public String getIGMNumber() {
		return IGMNumber;
	}
	public void setIGMNumber(String iGMNumber) {
		IGMNumber = iGMNumber;
	}
	public String getIGMDate() {
		return IGMDate;
	}
	public void setIGMDate(String iGMDate) {
		IGMDate = iGMDate;
	}
	
	public String getShippingLineCode() {
		return ShippingLineCode;
	}
	public void setShippingLineCode(String shippingLineCode) {
		ShippingLineCode = shippingLineCode;
	}
	public String getShipingAgentCode() {
		return ShipingAgentCode;
	}
	public void setShipingAgentCode(String shipingAgentCode) {
		ShipingAgentCode = shipingAgentCode;
	}
	public String getRotationNumber() {
		return RotationNumber;
	}
	public void setRotationNumber(String rotationNumber) {
		RotationNumber = rotationNumber;
	}
	public String getRotationDate() {
		return RotationDate;
	}
	public void setRotationDate(String rotationDate) {
		RotationDate = rotationDate;
	}
	public String getAmendmentStatus() {
		return AmendmentStatus;
	}
	public void setAmendmentStatus(String amendmentStatus) {
		AmendmentStatus = amendmentStatus;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
	
}
        