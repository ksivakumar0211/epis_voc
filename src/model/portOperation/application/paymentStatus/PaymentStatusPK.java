package model.portOperation.application.paymentStatus;

import java.io.Serializable;

import model.agent.master.registration.AgentBankDetailsPK;

public class PaymentStatusPK implements Serializable{
	
	private String paysts_document_number, paysts_amendment_number;
	public PaymentStatusPK(String paysts_document_number,
			String paysts_amendment_number) {
		super();
		this.paysts_document_number = paysts_document_number;
		this.paysts_amendment_number = paysts_amendment_number;
	}
	
	public PaymentStatusPK() {
		// TODO Auto-generated constructor stub
	}
	public int hashCode() {
		  return (int) paysts_document_number.hashCode() + paysts_amendment_number.hashCode();
	}
	public String getPaysts_document_number() {
		return paysts_document_number;
	}

	public void setPaysts_document_number(String paysts_document_number) {
		this.paysts_document_number = paysts_document_number;
	}

	public String getPaysts_amendment_number() {
		return paysts_amendment_number;
	}

	public void setPaysts_amendment_number(String paysts_amendment_number) {
		this.paysts_amendment_number = paysts_amendment_number;
	}
	public boolean equals(Object obj) {
		if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof PaymentStatusPK))
        	return false;
        
        PaymentStatusPK pk = (PaymentStatusPK) obj;
        return pk.paysts_document_number.equals(paysts_document_number) && pk.paysts_amendment_number.equals(paysts_amendment_number);
	}



}
