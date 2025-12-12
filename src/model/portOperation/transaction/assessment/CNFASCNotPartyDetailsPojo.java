package model.portOperation.transaction.assessment;

import java.util.ArrayList;



public class CNFASCNotPartyDetailsPojo {

	public CNFASCNotPartyDetailsPojo() {
		super();
		// TODO Auto-generated constructor stub
	}
	@SuppressWarnings("rawtypes")
	private ArrayList NotifyParty;
	
	@SuppressWarnings("rawtypes")
	public ArrayList getNotifyParty() {
		if(this.NotifyParty != null)
			NotifyParty = new ArrayList();
		return NotifyParty;
	}
	@SuppressWarnings("rawtypes")
	public void setNotifyParty(ArrayList notifyParty) {
		NotifyParty = notifyParty;
	}
}
