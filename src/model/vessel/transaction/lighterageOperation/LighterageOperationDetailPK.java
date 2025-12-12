package model.vessel.transaction.lighterageOperation;

import java.io.Serializable;

public class LighterageOperationDetailPK implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String vessel_no;
	private String sl_no;
	
	public LighterageOperationDetailPK() {super();}

	public LighterageOperationDetailPK(String vessel_no, String sl_no) {
		super();
		this.vessel_no = vessel_no;
		this.sl_no = sl_no;
	}
	
	public int hashCode() {
        return (int) vessel_no.hashCode() + sl_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof LighterageOperationDetailPK)) return false;
        LighterageOperationDetailPK pk = (LighterageOperationDetailPK) obj;
        return pk.vessel_no.equals(vessel_no) && pk.sl_no.equals(sl_no);
    }

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getSl_no() {
		return sl_no;
	}

	public void setSl_no(String sl_no) {
		this.sl_no = sl_no;
	}
	
		
	
}
