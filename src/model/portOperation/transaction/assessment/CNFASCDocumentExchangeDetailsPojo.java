package model.portOperation.transaction.assessment;

import java.util.ArrayList;



public class CNFASCDocumentExchangeDetailsPojo {

	public CNFASCDocumentExchangeDetailsPojo() {
		super();
		// TODO Auto-generated constructor stub
	}
	private ArrayList ReceivingPartyDetails;
	private ArrayList NotifyPartyDetails;
	
	public ArrayList getReceivingPartyDetails() {
		return ReceivingPartyDetails;
	}
	public void setReceivingPartyDetails(ArrayList receivingPartyDetails) {
		ReceivingPartyDetails = receivingPartyDetails;
	}
	public ArrayList getNotifyPartyDetails() {
		return NotifyPartyDetails;
	}
	public void setNotifyPartyDetails(ArrayList notifyPartyDetails) {
		NotifyPartyDetails = notifyPartyDetails;
	}
}
