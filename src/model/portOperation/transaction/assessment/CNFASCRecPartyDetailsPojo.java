package model.portOperation.transaction.assessment;

import java.util.ArrayList;

public class CNFASCRecPartyDetailsPojo {

	public CNFASCRecPartyDetailsPojo() {
		super();
		// TODO Auto-generated constructor stub
	}
	@SuppressWarnings("rawtypes")
	private ArrayList ReceivingParty;
	
	@SuppressWarnings("rawtypes")
	public ArrayList getReceivingParty() {
		if(ReceivingParty == null)
			ReceivingParty = new ArrayList();
		return ReceivingParty;
	}
	@SuppressWarnings("rawtypes")
	public void setReceivingParty(ArrayList receivingParty) {
		ReceivingParty = receivingParty;
	}
}
