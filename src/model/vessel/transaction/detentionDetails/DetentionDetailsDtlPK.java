package model.vessel.transaction.detentionDetails;

import java.io.Serializable;


public class DetentionDetailsDtlPK  implements Serializable {


	private static final long serialVersionUID = 1L;

	private String dtn_id;

    private String sl_no;
    



	public DetentionDetailsDtlPK() {super();}

	public DetentionDetailsDtlPK(String dtn_id, String sl_no) {
		super();
		this.dtn_id = dtn_id;
		this.sl_no = sl_no;
	}

	public String getDtn_id() {
		return dtn_id;
	}

	public void setDtn_id(String dtn_id) {
		this.dtn_id = dtn_id;
	}

	public String getSl_no() {
		return sl_no;
	}

	public void setSl_no(String sl_no) {
		this.sl_no = sl_no;
	}
	public int hashCode() {
        return (int) dtn_id.hashCode() + sl_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof DetentionDetailsDtlPK)) return false;
        DetentionDetailsDtlPK pk = (DetentionDetailsDtlPK) obj;
        return pk.dtn_id.equals(dtn_id) && pk.sl_no.equals(sl_no);
    }


}
