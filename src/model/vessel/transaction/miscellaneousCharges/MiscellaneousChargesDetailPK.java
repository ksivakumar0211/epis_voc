package model.vessel.transaction.miscellaneousCharges;

import java.io.Serializable;

public class MiscellaneousChargesDetailPK implements Serializable{
	
	private static final long serialVersionUID = 1L;

	private String bill_misc_no;
    private String srl_no;
    

	public MiscellaneousChargesDetailPK() {super();}

	public MiscellaneousChargesDetailPK(String bill_misc_no,String srl_no ) {
		super();
		this.bill_misc_no = bill_misc_no;
		
		this.srl_no = srl_no;
	}


	

	public String getBill_misc_no() {
		return bill_misc_no;
	}

	public void setBill_misc_no(String bill_misc_no) {
		this.bill_misc_no = bill_misc_no;
	}

	public String getSrl_no() {
		return srl_no;
	}

	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}

	public int hashCode() {
        return (int) bill_misc_no.hashCode() + srl_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof MiscellaneousChargesDetailPK)) return false;
        MiscellaneousChargesDetailPK pk = (MiscellaneousChargesDetailPK) obj;
        return pk.bill_misc_no.equals(bill_misc_no) && pk.srl_no.equals(srl_no) ;
    }

}
