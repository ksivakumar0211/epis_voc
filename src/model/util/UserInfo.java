package model.util;

public class UserInfo {
	String userName;
	String userID;
	int numberOfMessage=0;
	
	
	public String getUserName() {
		return userName;
	}
	public int getNumberOfMessage() {
		return numberOfMessage;
	}
	public void setNumberOfMessage(int numberOfMessage) {
		this.numberOfMessage = numberOfMessage;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserID() {
		return userID;
	}
	public void setUserID(String userID) {
		this.userID = userID;
	}

}
