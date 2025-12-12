package model.vessel.transaction.vesselEndorsement;

import java.io.Serializable;

public class VesselEndoresmentDetailDetentionDODPK implements Serializable{
	
	private static final long serialVersionUID = 1L;
	private String bill_endr_no,endr_sl_no,deten_sl_no,rec_deten_sl_no; 
	
	public VesselEndoresmentDetailDetentionDODPK() {super();}

	public VesselEndoresmentDetailDetentionDODPK(String bill_endr_no, String endr_sl_no, String deten_sl_no, String rec_deten_sl_no) {
		super();
	
		this.bill_endr_no = bill_endr_no;
		this.endr_sl_no = endr_sl_no;
		this.deten_sl_no = deten_sl_no;
		this.rec_deten_sl_no=rec_deten_sl_no;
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

	public String getDeten_sl_no() {
		return deten_sl_no;
	}

	public void setDeten_sl_no(String deten_sl_no) {
		this.deten_sl_no = deten_sl_no;
	}

	public String getRec_deten_sl_no() {
		return rec_deten_sl_no;
	}

	public void setRec_deten_sl_no(String rec_deten_sl_no) {
		this.rec_deten_sl_no = rec_deten_sl_no;
	}

	public int hashCode() {
        return (int) bill_endr_no.hashCode()+ endr_sl_no.hashCode() + deten_sl_no.hashCode() + rec_deten_sl_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof VesselEndoresmentDetailDetentionDODPK)) return false;
        VesselEndoresmentDetailDetentionDODPK pk = (VesselEndoresmentDetailDetentionDODPK) obj;
        return pk.bill_endr_no.equals(bill_endr_no) && pk.endr_sl_no.equals(endr_sl_no) && pk.deten_sl_no.equals(deten_sl_no)&& pk.rec_deten_sl_no.equals(rec_deten_sl_no);
    }
}
