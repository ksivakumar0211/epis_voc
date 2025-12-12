package model.railwayOperation.transaction.endorsement;

import java.io.Serializable;


public class EndorsementDtlPK implements Serializable 
{
private static final long serialVersionUID = 1L;
	
	private String endr_bill_no; 
	private String asst_bill_no; 
		
	public EndorsementDtlPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public EndorsementDtlPK(String endr_bill_no,String asst_bill_no) {
		super();
		this.endr_bill_no = endr_bill_no;
		this.asst_bill_no = asst_bill_no;
		
	}
	
	public int hashCode() {
        return (int) endr_bill_no.hashCode() + asst_bill_no.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof EndorsementDtlPK)) return false;
        EndorsementDtlPK pk = (EndorsementDtlPK) obj;
        
        return pk.endr_bill_no.equals(endr_bill_no) && pk.asst_bill_no.equals(asst_bill_no);
    }

	public String getEndr_bill_no() {
		return endr_bill_no;
	}

	public void setEndr_bill_no(String endr_bill_no) {
		this.endr_bill_no = endr_bill_no;
	}

	public String getAsst_bill_no() {
		return asst_bill_no;
	}

	public void setAsst_bill_no(String asst_bill_no) {
		this.asst_bill_no = asst_bill_no;
	}
	
}