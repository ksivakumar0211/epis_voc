package model.chlp.transaction.advanceLevyCharge;

import java.io.Serializable;

public class CHLPAdvanceLevyChargeDetailPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2270421087834346449L;
    private String tran_no;
    private String gl_code;	

	public CHLPAdvanceLevyChargeDetailPK() {
		// TODO Auto-generated constructor stub
		super();
	}

	public CHLPAdvanceLevyChargeDetailPK(String tran_no, String gl_code) {
		super();
		this.tran_no = tran_no;
		this.gl_code = gl_code;
	}

	public String getTran_no() {
		return tran_no;
	}

	public void setTran_no(String tran_no) {
		this.tran_no = tran_no;
	}

	public String getGl_code() {
		return gl_code;
	}

	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}
	
	public int hashCode() {
        return (int) tran_no.hashCode() + gl_code.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) 
        	return true;
        if (!(obj instanceof CHLPAdvanceLevyChargeDetailPK)) 
        	return false;
        if (obj == null) 
        	return false;
        CHLPAdvanceLevyChargeDetailPK pk = (CHLPAdvanceLevyChargeDetailPK) obj;
        return pk.tran_no.equals(tran_no) && pk.gl_code.equals(gl_code);
    }
	
	

}
