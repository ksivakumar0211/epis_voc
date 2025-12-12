package model.vessel.transaction.pilotageCertificateForShifting;

import java.io.Serializable;

public class PilotageCertificateForShiftingDtlPK implements Serializable {


	private static final long serialVersionUID = 1L;

	private String shift_pilotage_certf_no;
	private String tug_cd;
	
	
	public PilotageCertificateForShiftingDtlPK() {super();}

	public PilotageCertificateForShiftingDtlPK(String shift_pilotage_certf_no, String tug_cd) {
		super();
		this.shift_pilotage_certf_no = shift_pilotage_certf_no;
		this.tug_cd = tug_cd;
	}

    public String getShift_pilotage_certf_no() {
		return shift_pilotage_certf_no;
	}

	public void setShift_pilotage_certf_no(String shift_pilotage_certf_no) {
		this.shift_pilotage_certf_no = shift_pilotage_certf_no;
	}

	public String getTug_cd() {
		return tug_cd;
	}

	public void setTug_cd(String tug_cd) {
		this.tug_cd = tug_cd;
	}

	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof PilotageCertificateForShiftingDtlPK)) return false;
        PilotageCertificateForShiftingDtlPK pk = (PilotageCertificateForShiftingDtlPK) obj;
        return pk.shift_pilotage_certf_no.equals(shift_pilotage_certf_no) && pk.tug_cd.equals(tug_cd);
    }

}

