package model.vessel.transaction.actualBerthing;

import java.io.Serializable;

public class ActualBerthingDtlPK  implements Serializable {


	private static final long serialVersionUID = 1L;

	private String vessel_no;
	private String shifting_sl_no;
	
	
	public ActualBerthingDtlPK() {super();}

	public ActualBerthingDtlPK(String vessel_no, String shifting_sl_no) {
		super();
		this.vessel_no = vessel_no;
		this.shifting_sl_no = shifting_sl_no;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getShifting_sl_no() {
		return shifting_sl_no;
	}

	public void setShifting_sl_no(String shifting_sl_no) {
		this.shifting_sl_no = shifting_sl_no;
	}
	
	
	public int hashCode() {
        return (int) vessel_no.hashCode() + shifting_sl_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ActualBerthingDtlPK)) return false;
        ActualBerthingDtlPK pk = (ActualBerthingDtlPK) obj;
        return pk.vessel_no.equals(vessel_no) && pk.shifting_sl_no.equals(shifting_sl_no);
    }

}


