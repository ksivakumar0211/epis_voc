package model.portOperation.transaction.calinv;

import java.util.ArrayList;

import com.thoughtworks.xstream.annotations.XStreamImplicit;


public class CALINVDocumentExchangeDetailsPojo {
	public CALINVDocumentExchangeDetailsPojo() {
		super();
		// TODO Auto-generated constructor stub
	}
//	private CALINVRecPartyDetailsPojo ReceivingPartyDetails;
//    private CALINVNotPartyDetailsPojo NotifyPartyDetails;
//    
//	public CALINVRecPartyDetailsPojo getReceivingPartyDetails() {
//		if(ReceivingPartyDetails == null)
//			ReceivingPartyDetails = new CALINVRecPartyDetailsPojo();
//		return ReceivingPartyDetails;
//	}
//	public void setReceivingPartyDetails(
//			CALINVRecPartyDetailsPojo receivingPartyDetails) {
//		ReceivingPartyDetails = receivingPartyDetails;
//	}
//	public CALINVNotPartyDetailsPojo getNotifyPartyDetails() {
//		if(NotifyPartyDetails == null)
//			NotifyPartyDetails = new CALINVNotPartyDetailsPojo();
//		return NotifyPartyDetails;
//	}
//	public void setNotifyPartyDetails(CALINVNotPartyDetailsPojo notifyPartyDetails) {
//		NotifyPartyDetails = notifyPartyDetails;
//	}
	@XStreamImplicit(itemFieldName = "Receiving")
	private ArrayList ReceivingPartyDetails;
	
	@XStreamImplicit(itemFieldName = "Notify")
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
