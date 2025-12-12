package model.vessel.transaction.miscellaneousEndorsement;

import java.io.Serializable;


public class MiscEndorsementDtlPK  implements Serializable{
	
	private static final long serialVersionUID = 1L;

	private String endr_no;
    private String misc_cfs_no;
    

	public MiscEndorsementDtlPK() {super();}

	public MiscEndorsementDtlPK(String endr_no,String misc_cfs_no ) {
		super();
		this.misc_cfs_no = misc_cfs_no;
		this.endr_no = endr_no;
	}

	public int hashCode() {
        return (int) misc_cfs_no.hashCode() + endr_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof MiscEndorsementDtlPK)) return false;
        MiscEndorsementDtlPK pk = (MiscEndorsementDtlPK) obj;
        return pk.misc_cfs_no.equals(misc_cfs_no) && pk.endr_no.equals(endr_no) ;
    }

	public String getEndr_no() {
		return endr_no;
	}

	public void setEndr_no(String endr_no) {
		this.endr_no = endr_no;
	}

	public String getMisc_cfs_no() {
		return misc_cfs_no;
	}

	public void setMisc_cfs_no(String misc_cfs_no) {
		this.misc_cfs_no = misc_cfs_no;
	}

	
}