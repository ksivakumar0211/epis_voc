package model.portOperation.transaction.wharfageEndorsement;

import java.io.Serializable;

public class WharfageEndorsementActualPK implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String ref_endorsement_no;
	private String ref_endorsement_dtl_no;
	
	public WharfageEndorsementActualPK() //No argument constructor 
	{
		super();					  //invokes the constructor of the parent class.
	}
	
	public WharfageEndorsementActualPK(String edn, String edno) //Four argument constructor
	{
		super();
		this.ref_endorsement_no = edn;
		this.ref_endorsement_dtl_no = edno;
	}
	
	public int hashCode()
	{
		return (int) ref_endorsement_no.hashCode() +  ref_endorsement_dtl_no.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof WharfageEndorsementActualPK)) return false;
		
		WharfageEndorsementActualPK pk = (WharfageEndorsementActualPK) obj;
        return pk.ref_endorsement_no.equals(ref_endorsement_no) && pk.ref_endorsement_dtl_no.equals(ref_endorsement_dtl_no);
	}

	public String getRef_endorsement_no() {
		return ref_endorsement_no;
	}

	public void setRef_endorsement_no(String ref_endorsement_no) {
		this.ref_endorsement_no = ref_endorsement_no;
	}

	public String getRef_endorsement_dtl_no() {
		return ref_endorsement_dtl_no;
	}

	public void setRef_endorsement_dtl_no(String ref_endorsement_dtl_no) {
		this.ref_endorsement_dtl_no = ref_endorsement_dtl_no;
	}
}
