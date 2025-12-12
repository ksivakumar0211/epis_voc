package model.portOperation.transaction.wharfageEndorsement;

import java.io.Serializable;

public class WharfageEndorsementAssPK implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String ref_endorsement_no;
	private String ref_assessment_no;
	private String ref_assessment_dtl_no;
	private String ref_cfs_no;
	
	public WharfageEndorsementAssPK() //No argument constructor 
	{
		super();					  //invokes the constructor of the parent class.
	}
	
	public WharfageEndorsementAssPK(String edn, String ano, String adno, String cno) //Four argument constructor
	{
		super();
		this.ref_endorsement_no = edn;
		this.ref_assessment_no = ano;
		this.ref_assessment_dtl_no = adno;
		this.ref_cfs_no = cno;
	}
	
	public int hashCode()
	{
		return (int) ref_endorsement_no.hashCode() +  ref_assessment_no.hashCode() + ref_assessment_dtl_no.hashCode() + ref_cfs_no.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof WharfageEndorsementAssPK)) return false;
		
		WharfageEndorsementAssPK pk = (WharfageEndorsementAssPK) obj;
        return pk.ref_endorsement_no.equals(ref_endorsement_no) && pk.ref_assessment_no.equals(ref_assessment_no) && pk.ref_assessment_dtl_no.equals(ref_assessment_dtl_no) && pk.ref_cfs_no.equals(ref_cfs_no);
	}

	public String getRef_endorsement_no() {
		return ref_endorsement_no;
	}

	public void setRef_endorsement_no(String ref_endorsement_no) {
		this.ref_endorsement_no = ref_endorsement_no;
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
