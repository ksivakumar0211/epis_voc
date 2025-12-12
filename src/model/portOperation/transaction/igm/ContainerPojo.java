package model.portOperation.transaction.igm;

import java.io.Serializable;

public class ContainerPojo implements Serializable{

	public ContainerPojo() {
    }
	
	private String MessageType;
	private String CustomsHouseCode;
	private String IMOCodeofVessel;
	private String VesselCode;
	private String VoyageNo;
	private String IGMDate;
	private String LineNumber;
	private String SublineNumber;
	private String ContainerNo;
	private String ContainerSealNo;
	private String ContainerStatus;
	private String TotalNoofPackagesinContainer;
	private String Containerweight;
	private String ISOCode;
	private String SOCFlag;
	
	public String getMessageType() {
		return MessageType;
	}
	public void setMessageType(String messageType) {
		MessageType = messageType;
	}
	public String getCustomsHouseCode() {
		return CustomsHouseCode;
	}
	public void setCustomsHouseCode(String customsHouseCode) {
		CustomsHouseCode = customsHouseCode;
	}
	public String getIMOCodeofVessel() {
		return IMOCodeofVessel;
	}
	public void setIMOCodeofVessel(String iMOCodeofVessel) {
		IMOCodeofVessel = iMOCodeofVessel;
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
	public String getIGMDate() {
		return IGMDate;
	}
	public void setIGMDate(String iGMDate) {
		IGMDate = iGMDate;
	}
	public String getLineNumber() {
		return LineNumber;
	}
	public void setLineNumber(String lineNumber) {
		LineNumber = lineNumber;
	}
	public String getSublineNumber() {
		return SublineNumber;
	}
	public void setSublineNumber(String sublineNumber) {
		SublineNumber = sublineNumber;
	}
	public String getContainerNo() {
		return ContainerNo;
	}
	public void setContainerNo(String containerNo) {
		ContainerNo = containerNo;
	}
	public String getContainerSealNo() {
		return ContainerSealNo;
	}
	public void setContainerSealNo(String containerSealNo) {
		ContainerSealNo = containerSealNo;
	}
	public String getContainerStatus() {
		return ContainerStatus;
	}
	public void setContainerStatus(String containerStatus) {
		ContainerStatus = containerStatus;
	}
	public String getTotalNoofPackagesinContainer() {
		return TotalNoofPackagesinContainer;
	}
	public void setTotalNoofPackagesinContainer(String totalNoofPackagesinContainer) {
		TotalNoofPackagesinContainer = totalNoofPackagesinContainer;
	}
	public String getContainerweight() {
		return Containerweight;
	}
	public void setContainerweight(String containerweight) {
		Containerweight = containerweight;
	}
	public String getISOCode() {
		return ISOCode;
	}
	public void setISOCode(String iSOCode) {
		ISOCode = iSOCode;
	}
	public String getSOCFlag() {
		return SOCFlag;
	}
	public void setSOCFlag(String sOCFlag) {
		SOCFlag = sOCFlag;
	}
	
	
	
}
