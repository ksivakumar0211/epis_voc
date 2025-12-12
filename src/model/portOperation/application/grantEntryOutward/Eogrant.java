package model.portOperation.application.grantEntryOutward;

import java.io.Serializable;

public class Eogrant implements Serializable {

	public Eogrant() {
		
	}
	private String MessageType;
	private String SiteID;
	private String RotationNo;
	private String RotationDate;
	private String ShippingAgentCode;
	private String ExpectedDateofCommencementofLoading;
	private String DateofgrantofEntryOutward;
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
	public String getShippingAgentCode() {
		return ShippingAgentCode;
	}
	public void setShippingAgentCode(String shippingAgentCode) {
		ShippingAgentCode = shippingAgentCode;
	}
	public String getExpectedDateofCommencementofLoading() {
		return ExpectedDateofCommencementofLoading;
	}
	public void setExpectedDateofCommencementofLoading(
			String expectedDateofCommencementofLoading) {
		ExpectedDateofCommencementofLoading = expectedDateofCommencementofLoading;
	}
	public String getDateofgrantofEntryOutward() {
		return DateofgrantofEntryOutward;
	}
	public void setDateofgrantofEntryOutward(String dateofgrantofEntryOutward) {
		DateofgrantofEntryOutward = dateofgrantofEntryOutward;
	}
	public String getAmendmentStatus() {
		return AmendmentStatus;
	}
	public void setAmendmentStatus(String amendmentStatus) {
		AmendmentStatus = amendmentStatus;
	}
	

}
