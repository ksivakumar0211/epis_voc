package model.chlp.transaction.endorsement;

import java.io.Serializable;

public class EndorsementDetailPK implements Serializable{

	private static final long serialVersionUID = 1L;
	private String tran_no, gl_code;
	
	public EndorsementDetailPK() {
		super();
	}
	
	public EndorsementDetailPK(String tran_no, String gl_code) {
		super();
		this.tran_no = tran_no;		
		this.gl_code = gl_code;
		
	}

	public int hashCode() {
        return (int) tran_no.hashCode() + gl_code.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof EndorsementDetailPK))
        	return false;
        
        EndorsementDetailPK pk = (EndorsementDetailPK) obj;
        return pk.tran_no.equals(tran_no) && pk.gl_code.equals(gl_code);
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
 	
}
