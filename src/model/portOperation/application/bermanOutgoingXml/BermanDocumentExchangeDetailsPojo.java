package model.portOperation.application.bermanOutgoingXml;

import java.util.ArrayList;

import com.thoughtworks.xstream.annotations.XStreamImplicit;

public class BermanDocumentExchangeDetailsPojo {
	private String NotifyParty;
	public BermanDocumentExchangeDetailsPojo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public BermanDocumentExchangeDetailsPojo(String s) {
		NotifyParty = s;
		// TODO Auto-generated constructor stub
	}
	
	@SuppressWarnings("rawtypes")
	@XStreamImplicit(itemFieldName = "Receiving")
	private ArrayList ReceivingPartyDetails;
	
	@SuppressWarnings("rawtypes")
	@XStreamImplicit(itemFieldName = "Notify")
	private ArrayList NotifyPartyDetails;

	
	@SuppressWarnings("rawtypes")
	public ArrayList getReceivingPartyDetails() {
		return ReceivingPartyDetails;
	}

	@SuppressWarnings("rawtypes")
	public void setReceivingPartyDetails(ArrayList receivingPartyDetails) {
		ReceivingPartyDetails = receivingPartyDetails;
	}
	
	@SuppressWarnings("rawtypes")
	public ArrayList getNotifyPartyDetails() {
		return NotifyPartyDetails;
	}

	@SuppressWarnings("rawtypes")
	public void setNotifyPartyDetails(ArrayList notifyPartyDetails) {
		NotifyPartyDetails = notifyPartyDetails;
	}
	
}
