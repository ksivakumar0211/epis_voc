package model.containerOperations.transaction.jobord;

import java.io.Serializable;



public class JobOrderPK implements Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String jobord_document_number,jobord_amendment_number;
	
	public JobOrderPK(String jobord_document_number,
			String jobord_amendment_number) {
		super();
		this.jobord_document_number = jobord_document_number;
		this.jobord_amendment_number = jobord_amendment_number;
	}

	public JobOrderPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int hashCode() {
		  return (int) jobord_document_number.hashCode() + jobord_amendment_number.hashCode();
	}
	public boolean equals(Object obj) {
		if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof JobOrderPK))
        	return false;
        
        JobOrderPK pk = (JobOrderPK) obj;
        return pk.jobord_document_number.equals(jobord_document_number) && pk.jobord_amendment_number.equals(jobord_amendment_number);
	}

	public String getjobord_amendment_number() {
		return jobord_amendment_number;
	}

	public void setjobord_amendment_number(String jobord_amendment_number) {
		this.jobord_amendment_number = jobord_amendment_number;
	}

	

}
