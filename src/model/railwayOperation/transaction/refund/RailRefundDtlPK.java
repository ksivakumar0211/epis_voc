package model.railwayOperation.transaction.refund;

import java.io.Serializable;

public class RailRefundDtlPK implements Serializable 
{
private static final long serialVersionUID = 1L;
	
	private String refund_bill_no; 
	private String asst_bill_no; 
	
	
	public RailRefundDtlPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public RailRefundDtlPK(String refund_bill_no,String asst_bill_no) {
		super();
		this.refund_bill_no = refund_bill_no;
		this.asst_bill_no = asst_bill_no;
	}
	
	public int hashCode() {
        return (int) refund_bill_no.hashCode() + asst_bill_no.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof RailRefundDtlPK)) return false;
        RailRefundDtlPK pk = (RailRefundDtlPK) obj;
        
        return pk.refund_bill_no.equals(refund_bill_no) && pk.asst_bill_no.equals(asst_bill_no);
    }

	public String getRefund_bill_no() {
		return refund_bill_no;
	}

	public void setRefund_bill_no(String refund_bill_no) {
		this.refund_bill_no = refund_bill_no;
	}

	public String getAsst_bill_no() {
		return asst_bill_no;
	}

	public void setAsst_bill_no(String asst_bill_no) {
		this.asst_bill_no = asst_bill_no;
	}

}
