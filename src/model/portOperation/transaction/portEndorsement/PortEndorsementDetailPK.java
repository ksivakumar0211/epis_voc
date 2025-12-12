package model.portOperation.transaction.portEndorsement;

import java.io.Serializable;
public class PortEndorsementDetailPK  implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String endorsement_no; 
	private String endorsement_dtl_serial;
	public PortEndorsementDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public PortEndorsementDetailPK(String endorsement_no,
			String endorsement_dtl_serial) {
		super();
		this.endorsement_no = endorsement_no;
		this.endorsement_dtl_serial = endorsement_dtl_serial;
	}
	
	@Override
	public int hashCode() {
		 return (int) endorsement_no.hashCode() + endorsement_dtl_serial.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof PortEndorsementDetailPK)) return false;
        PortEndorsementDetailPK pk = (PortEndorsementDetailPK) obj;
        
        return pk.endorsement_no.equals(endorsement_no) && pk.endorsement_dtl_serial.equals(endorsement_dtl_serial);
	}
	
	
	public String getEndorsement_no() {
		return endorsement_no;
	}
	public void setEndorsement_no(String endorsement_no) {
		this.endorsement_no = endorsement_no;
	}
	public String getEndorsement_dtl_serial() {
		return endorsement_dtl_serial;
	}
	public void setEndorsement_dtl_serial(String endorsement_dtl_serial) {
		this.endorsement_dtl_serial = endorsement_dtl_serial;
	}

}
