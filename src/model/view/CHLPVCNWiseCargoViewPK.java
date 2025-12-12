/**
 * 
 */
package model.view;

import java.io.Serializable;

public class CHLPVCNWiseCargoViewPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8135129898804637574L;

	/**
	 * 
	 */
	private String vcn, manning_scale_id;
	
	
	public CHLPVCNWiseCargoViewPK() {
		// TODO Auto-generated constructor stub
		super();
	}


	public CHLPVCNWiseCargoViewPK(String vcn, String manning_scale_id) {
		super();
		this.vcn = vcn;
		this.manning_scale_id = manning_scale_id;
	}


	/**
	 * @return the vcn
	 */
	public String getVcn() {
		return vcn;
	}


	/**
	 * @param vcn the vcn to set
	 */
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}


	/**
	 * @return the manning_scale_id
	 */
	public String getManning_scale_id() {
		return manning_scale_id;
	}


	/**
	 * @param manning_scale_id the manning_scale_id to set
	 */
	public void setManning_scale_id(String manning_scale_id) {
		this.manning_scale_id = manning_scale_id;
	}
	
	public int hashCode() {
        return (int) vcn.hashCode() + manning_scale_id.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) 
        	return true;
        if (!(obj instanceof CHLPVCNWiseCargoViewPK)) 
        	return false;
        if (obj == null) 
        	return false;
        CHLPVCNWiseCargoViewPK pk = (CHLPVCNWiseCargoViewPK) obj;
        return pk.vcn.equals(vcn) && pk.manning_scale_id.equals(manning_scale_id);
    }
	

}
