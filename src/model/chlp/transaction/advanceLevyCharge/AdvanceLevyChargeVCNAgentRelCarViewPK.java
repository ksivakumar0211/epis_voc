/*********************************************************************
*
* File Name:				AdvanceLevyChargeVCNAgentRelCarViewPK.java
* Date of Creation:		    06-SEP-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To define composite primary keys.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.chlp.transaction.advanceLevyCharge;

import java.io.Serializable;

public class AdvanceLevyChargeVCNAgentRelCarViewPK implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String calinv_vcn, party_cd, cargo_cd;
	
	public AdvanceLevyChargeVCNAgentRelCarViewPK() {
		super();
	}
	
	public AdvanceLevyChargeVCNAgentRelCarViewPK(String calinv_vcn, String party_cd, String cargo_cd) {
		super();
		this.calinv_vcn = calinv_vcn;		
		this.party_cd = party_cd;		
		this.cargo_cd = cargo_cd;
	}

	public String getCalinv_vcn() {
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}

	public String getParty_cd() {
		return party_cd;
	}

	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	
	
	public int hashCode() {
        return (int) calinv_vcn.hashCode() + party_cd.hashCode() + cargo_cd.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof AdvanceLevyChargeVCNAgentRelCarViewPK))
        	return false;
        
        AdvanceLevyChargeVCNAgentRelCarViewPK pk = (AdvanceLevyChargeVCNAgentRelCarViewPK) obj;
        return pk.calinv_vcn.equals(calinv_vcn) && pk.party_cd.equals(party_cd) && pk.cargo_cd.equals(cargo_cd);
    }
}
