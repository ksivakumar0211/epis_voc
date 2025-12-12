package model.vessel.transaction.outwardPilotageCertificate;

import java.io.Serializable;


public class OutwardPilotageCertificateDtlPK implements Serializable {


	private static final long serialVersionUID = 1L;

	private String ow_pilotage_certf_no;
	private String tug_cd;
	
	
	public OutwardPilotageCertificateDtlPK() {super();}

	public OutwardPilotageCertificateDtlPK(String ow_pilotage_certf_no, String tug_cd) {
		super();
		this.ow_pilotage_certf_no = ow_pilotage_certf_no;
		this.tug_cd = tug_cd;
	}

	public String getOw_pilotage_certf_no() {
		return ow_pilotage_certf_no;
	}

	public void setOw_pilotage_certf_no(String ow_pilotage_certf_no) {
		this.ow_pilotage_certf_no = ow_pilotage_certf_no;
	}

	public String getTug_cd() {
		return tug_cd;
	}

	public void setTug_cd(String tug_cd) {
		this.tug_cd = tug_cd;
	}

	public int hashCode() {
        return (int) ow_pilotage_certf_no.hashCode() + tug_cd.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof OutwardPilotageCertificateDtlPK)) return false;
        OutwardPilotageCertificateDtlPK pk = (OutwardPilotageCertificateDtlPK) obj;
        return pk.ow_pilotage_certf_no.equals(ow_pilotage_certf_no) && pk.tug_cd.equals(tug_cd);
    }

}
