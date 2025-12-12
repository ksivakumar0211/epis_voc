package model.portOperation.application.grantOfEntryInward;

import java.io.Serializable;

public class EntryinDetail implements Serializable {
	public EntryinDetail(){}
	private String MessageType;
	private String CustomHouseCode;
	private String IGMNO;
	private String IGMDate;
	private String DateofEntryinward;
	
	
	public String getIGMNO() {
		return IGMNO;
	}
	public void setIGMNO(String iGMNO) {
		IGMNO = iGMNO;
	}
	public String getIGMDate() {
		return IGMDate;
	}
	public void setIGMDate(String iGMDate) {
		IGMDate = iGMDate;
	}
	public String getMessageType() {
		return MessageType;
	}
	public void setMessageType(String messageType) {
		MessageType = messageType;
	}
	public String getCustomHouseCode() {
		return CustomHouseCode;
	}
	public void setCustomHouseCode(String customHouseCode) {
		CustomHouseCode = customHouseCode;
	}
	public String getDateofEntryinward() {
		return DateofEntryinward;
	}
	public void setDateofEntryinward(String dateofEntryinward) {
		DateofEntryinward = dateofEntryinward;
	}
	
	

}
