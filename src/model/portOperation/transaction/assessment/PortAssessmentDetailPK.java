package model.portOperation.transaction.assessment;

import java.io.Serializable;

public class PortAssessmentDetailPK implements Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String ref_assessment_no; 
	private String ref_assessment_dtl_no;
	private String ref_cfs_no;
	
	public PortAssessmentDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public PortAssessmentDetailPK(String ref_assessment_no,
			String ref_assessment_dtl_no,String ref_cfs_no) {
		super();
		this.ref_assessment_no = ref_assessment_no;
		this.ref_assessment_dtl_no = ref_assessment_dtl_no;
		this.ref_cfs_no = ref_cfs_no;
	}
	
	@Override
	public int hashCode() {
		 return (int) ref_assessment_no.hashCode() + ref_assessment_dtl_no.hashCode() + ref_cfs_no.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof PortAssessmentDetailPK)) return false;
        PortAssessmentDetailPK pk = (PortAssessmentDetailPK) obj;
        
        return pk.ref_assessment_no.equals(ref_assessment_no) 
        		&& pk.ref_assessment_dtl_no.equals(ref_assessment_dtl_no) 
        		&& pk.ref_cfs_no.equals(ref_cfs_no);
	}
	
	public String getRef_assessment_no() {
		return ref_assessment_no;
	}
	public void setRef_assessment_no(String ref_assessment_no) {
		this.ref_assessment_no = ref_assessment_no;
	}
	public String getRef_assessment_dtl_no() {
		return ref_assessment_dtl_no;
	}
	public void setRef_assessment_dtl_no(String ref_assessment_dtl_no) {
		this.ref_assessment_dtl_no = ref_assessment_dtl_no;
	}
	public String getRef_cfs_no() {
		return ref_cfs_no;
	}
	public void setRef_cfs_no(String ref_cfs_no) {
		this.ref_cfs_no = ref_cfs_no;
	}
}
