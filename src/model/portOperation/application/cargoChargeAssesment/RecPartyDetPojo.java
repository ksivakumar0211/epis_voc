package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;
import java.util.Vector;

import model.portOperation.transaction.igm.CargoPojo;

public class RecPartyDetPojo  implements Serializable{
	private String ReceivingParty;

	public String getReceivingParty() {
		return ReceivingParty;
	}

	public void setReceivingParty(String receivingParty) {
		ReceivingParty = receivingParty;
	}
	
	
}
