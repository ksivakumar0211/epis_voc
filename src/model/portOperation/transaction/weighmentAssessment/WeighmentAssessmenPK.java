package model.portOperation.transaction.weighmentAssessment;

import java.io.Serializable;


public class WeighmentAssessmenPK implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String ref_assessment_no, ref_cfs_no;
	
	public WeighmentAssessmenPK() {
		super();
	}
	
	public WeighmentAssessmenPK(String ref_assessment_no, String ref_cfs_no) {
		super();
		this.ref_assessment_no = ref_assessment_no;		
		this.ref_cfs_no = ref_cfs_no;		
	}

	public String getRef_assessment_no() {
		return ref_assessment_no;
	}

	public void setRef_assessment_no(String ref_assessment_no) {
		this.ref_assessment_no = ref_assessment_no;
	}

	public String getRef_cfs_no() {
		return ref_cfs_no;
	}

	public void setRef_cfs_no(String ref_cfs_no) {
		this.ref_cfs_no = ref_cfs_no;
	}
	
	public int hashCode() {
        return (int) ref_assessment_no.hashCode() + ref_cfs_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof WeighmentAssessmenPK))
        	return false;
        
        WeighmentAssessmenPK pk = (WeighmentAssessmenPK) obj;
        return pk.ref_assessment_no.equals(ref_assessment_no) && pk.ref_cfs_no.equals(ref_cfs_no);
    }

}
