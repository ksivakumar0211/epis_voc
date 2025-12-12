package model.vessel.transaction.vesselEndorsement;

import java.io.Serializable;

public class VesselEndoresmentDetailLevyPK implements Serializable{
	
	private static final long serialVersionUID = 1L;
	private String bill_endr_no,endr_sl_no,levy_sl_no; 
	
	public VesselEndoresmentDetailLevyPK() {super();}

	public VesselEndoresmentDetailLevyPK(String bill_endr_no, String endr_sl_no, String levy_sl_no) {
		super();
	
		this.bill_endr_no = bill_endr_no;
		this.endr_sl_no = endr_sl_no;
		this.levy_sl_no = levy_sl_no;
	}

	public String getBill_endr_no() {
		return bill_endr_no;
	}

	public void setBill_endr_no(String bill_endr_no) {
		this.bill_endr_no = bill_endr_no;
	}

	public String getEndr_sl_no() {
		return endr_sl_no;
	}

	public void setEndr_sl_no(String endr_sl_no) {
		this.endr_sl_no = endr_sl_no;
	}

	public String getLevy_sl_no() {
		return levy_sl_no;
	}

	public void setLevy_sl_no(String levy_sl_no) {
		this.levy_sl_no = levy_sl_no;
	}
	
	public int hashCode() {
        return (int) bill_endr_no.hashCode()+ endr_sl_no.hashCode() + levy_sl_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof VesselEndoresmentDetailLevyPK)) return false;
        VesselEndoresmentDetailLevyPK pk = (VesselEndoresmentDetailLevyPK) obj;
        return pk.bill_endr_no.equals(bill_endr_no) && pk.endr_sl_no.equals(endr_sl_no) && pk.levy_sl_no.equals(levy_sl_no);
    }

}
