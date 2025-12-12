/*********************************************************************
*
* File Name:				ConsolidatePostingToFinanceDetailPK.java
* Date of Creation:		    26-OCT-2012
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


package model.portOperation.transaction.consolidatePostingToFinance;

import java.io.Serializable;

public class ConsolidatePostingToFinanceDetailPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String reference_no, reference_dtl_serial;

	public ConsolidatePostingToFinanceDetailPK() {
		super();
	}
	
	public ConsolidatePostingToFinanceDetailPK(String reference_no, String reference_dtl_serial) {
		super();
		this.reference_no = reference_no;		
		this.reference_dtl_serial = reference_dtl_serial;		
	}
	
	public String getReference_no() {
		return reference_no;
	}

	public void setReference_no(String reference_no) {
		this.reference_no = reference_no;
	}

	public String getReference_dtl_serial() {
		return reference_dtl_serial;
	}

	public void setReference_dtl_serial(String reference_dtl_serial) {
		this.reference_dtl_serial = reference_dtl_serial;
	}
	
	public int hashCode() {
        return (int) reference_no.hashCode() + reference_dtl_serial.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof ConsolidatePostingToFinanceDetailPK))
        	return false;
        
        ConsolidatePostingToFinanceDetailPK pk = (ConsolidatePostingToFinanceDetailPK) obj;
        return pk.reference_no.equals(reference_no) && pk.reference_dtl_serial.equals(reference_dtl_serial);
    }
}
