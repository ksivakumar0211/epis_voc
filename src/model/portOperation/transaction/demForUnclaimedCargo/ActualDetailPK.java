package model.portOperation.transaction.demForUnclaimedCargo;

import java.io.Serializable;
public class ActualDetailPK implements Serializable{

	
	private static final long serialVersionUID = 1L;
	
	String ref_endorsement_no,ref_endorsement_dtl_no,allotment_order_no,party_code;
	
	public ActualDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ActualDetailPK(String ref_endorsement_no, String ref_endorsement_dtl_no, String allotment_order_no, String party_code) 
	{
		super();
		this.ref_endorsement_no = ref_endorsement_no;	
		this.ref_endorsement_dtl_no = ref_endorsement_dtl_no;
		this.allotment_order_no = allotment_order_no;
		this.party_code = party_code;
	}
	
	public int hashCode() {
        return (int) ref_endorsement_no.hashCode() + ref_endorsement_dtl_no.hashCode() 
        		+ allotment_order_no.hashCode() + party_code.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        
        if (!(obj instanceof ActualDetailPK)) return false;
        ActualDetailPK pk = (ActualDetailPK) obj;
        
        return pk.ref_endorsement_no.equals(ref_endorsement_no) && pk.ref_endorsement_dtl_no.equals(ref_endorsement_dtl_no) 
        		&& pk.allotment_order_no.equals(allotment_order_no) && pk.party_code.equals(party_code);        		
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
	public String getAllotment_order_no() {
		return allotment_order_no;
	}
	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
    
    


}
