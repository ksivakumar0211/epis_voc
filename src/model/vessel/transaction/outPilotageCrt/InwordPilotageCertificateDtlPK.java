package model.vessel.transaction.outPilotageCrt;

import java.io.Serializable;


public class InwordPilotageCertificateDtlPK implements Serializable {


	private static final long serialVersionUID = 1L;

	private String iw_pilotage_certf_no;
	private String tug_cd;
	
	
	public InwordPilotageCertificateDtlPK() {super();}

	public InwordPilotageCertificateDtlPK(String iw_pilotage_certf_no, String tug_cd) {
		super();
		this.iw_pilotage_certf_no = iw_pilotage_certf_no;
		this.tug_cd = tug_cd;
	}



	public String getTug_cd() {
		return tug_cd;
	}

	public void setTug_cd(String tug_cd) {
		this.tug_cd = tug_cd;
	}

	public int hashCode() {
        return (int) iw_pilotage_certf_no.hashCode() + tug_cd.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof InwordPilotageCertificateDtlPK)) return false;
        InwordPilotageCertificateDtlPK pk = (InwordPilotageCertificateDtlPK) obj;
        return pk.iw_pilotage_certf_no.equals(iw_pilotage_certf_no) && pk.tug_cd.equals(tug_cd);
    }

	public String getIw_pilotage_certf_no() {
		return iw_pilotage_certf_no;
	}

	public void setIw_pilotage_certf_no(String iw_pilotage_certf_no) {
		this.iw_pilotage_certf_no = iw_pilotage_certf_no;
	}

    
}
