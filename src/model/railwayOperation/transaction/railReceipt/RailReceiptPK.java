package model.railwayOperation.transaction.railReceipt;

import java.io.Serializable;


public class RailReceiptPK implements Serializable 
{
private static final long serialVersionUID = 1L;
	
	private String rr_no; 
	private String srl_no; 
	
	
	public RailReceiptPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public RailReceiptPK(String rr_no,String srl_no) {
		super();
		this.rr_no = rr_no;
		this.srl_no = srl_no;
	}
	
	public int hashCode() {
        return (int) rr_no.hashCode() + srl_no.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof RailReceiptPK)) return false;
        RailReceiptPK pk = (RailReceiptPK) obj;
        
        return pk.rr_no.equals(rr_no) && pk.srl_no.equals(srl_no);
    }

	public String getRr_no() {
		return rr_no;
	}

	public void setRr_no(String rr_no) {
		this.rr_no = rr_no;
	}

	public String getSrl_no() {
		return srl_no;
	}

	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}

	
}

