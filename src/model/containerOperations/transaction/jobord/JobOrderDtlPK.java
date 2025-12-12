package model.containerOperations.transaction.jobord;

import java.io.Serializable;

public class JobOrderDtlPK implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public JobOrderDtlPK(String jobord_dtl_srlno,
			String jobord_document_number, String jobord_amendment_number) {
		super();
		this.jobord_dtl_srlno = jobord_dtl_srlno;
		this.jobord_document_number = jobord_document_number;
		this.jobord_amendment_number = jobord_amendment_number;
	}

	

	public JobOrderDtlPK() {
		super();
		// TODO Auto-generated constructor stub
	}

	private String jobord_dtl_srlno,jobord_document_number,jobord_amendment_number;
	
	public int hashCode() {
		  return (int) jobord_dtl_srlno.hashCode() + jobord_document_number.hashCode() + jobord_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj) {
		if (obj == null)
		return false;
    if (obj == this)
    	return true;
    if (!(obj instanceof JobOrderDtlPK))
    	return false;
    
    JobOrderDtlPK pk = (JobOrderDtlPK) obj;
    return pk.jobord_dtl_srlno.equals(jobord_dtl_srlno) && pk.jobord_document_number.equals(jobord_document_number) && pk.jobord_amendment_number.equals(jobord_amendment_number);
	}

}
