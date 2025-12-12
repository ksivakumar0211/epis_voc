/*********************************************************************
*
* File Name:				OffBatchListSTPK.java
* Date of Creation:		    23-JUL-2013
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

package model.chlp.master.offBatchList;

import java.io.Serializable;

import javax.persistence.Embeddable;

@Embeddable
public class OffBatchListSTPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String designation_id, shift_id ;
	
	public OffBatchListSTPK() {
		// TODO Auto-generated constructor stub
		super();
	}

	public OffBatchListSTPK(String designation_id, String shift_id) {
		super();
		this.designation_id = designation_id;
		this.shift_id = shift_id;
	}

	
	public int hashCode() {
        return (int) designation_id.hashCode() + shift_id.hashCode();
    }

    public boolean equals(Object obj) {
    	
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof OffBatchListSTPK))
        	return false;
        
        OffBatchListSTPK pk = (OffBatchListSTPK) obj;
        return pk.designation_id.equals(designation_id) && pk.shift_id.equals(shift_id);
    }
    
	public String getDesignation_id() {
		return designation_id;
	}

	public void setDesignation_id(String designation_id) {
		this.designation_id = designation_id;
	}

	public String getShift_id() {
		return shift_id;
	}

	public void setShift_id(String shift_id) {
		this.shift_id = shift_id;
	}
}
