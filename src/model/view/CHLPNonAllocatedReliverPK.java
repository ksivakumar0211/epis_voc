package model.view;

import java.io.Serializable;




public class CHLPNonAllocatedReliverPK implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String berth_gang_allot_id; 
	private String designation_id;
	
	public CHLPNonAllocatedReliverPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public CHLPNonAllocatedReliverPK(String berth_gang_allot_id,
			String designation_id) {
		super();
		this.berth_gang_allot_id = berth_gang_allot_id;
		this.designation_id = designation_id;
	}
	
	public int hashCode() {
        return (int) berth_gang_allot_id.hashCode() + designation_id.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) 
        	return true;
        if (!(obj instanceof CHLPNonAllocatedReliverPK)) 
        	return false;
        if (obj == null) 
        	return false;
        CHLPNonAllocatedReliverPK pk = (CHLPNonAllocatedReliverPK) obj;
        return pk.berth_gang_allot_id.equals(berth_gang_allot_id) && pk.designation_id.equals(designation_id);
    }
	
	public String getBerth_gang_allot_id() {
		return berth_gang_allot_id;
	}
	public void setBerth_gang_allot_id(String berth_gang_allot_id) {
		this.berth_gang_allot_id = berth_gang_allot_id;
	}
	public String getDesignation_id() {
		return designation_id;
	}
	public void setDesignation_id(String designation_id) {
		this.designation_id = designation_id;
	} 

}
