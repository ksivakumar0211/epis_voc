package model.portOperation.transaction.igm;

import java.io.Serializable;

public class AddressPojo implements Serializable{

	public AddressPojo() {
    }
	
	private String Address1;
	private String Address2;
	private String Address3;
	
	public String getAddress1() {
		return Address1;
	}
	public void setAddress1(String address1) {
		Address1 = address1;
	}
	public String getAddress2() {
		return Address2;
	}
	public void setAddress2(String address2) {
		Address2 = address2;
	}
	public String getAddress3() {
		return Address3;
	}
	public void setAddress3(String address3) {
		Address3 = address3;
	}
	
	
}
