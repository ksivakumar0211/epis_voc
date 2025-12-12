/*********************************************************************
*
* File Name:				VesselMappingPK.java
* Date of Creation:		    18-JAN-2013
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

package model.containerOperations.master.vesselMapping;

import java.io.Serializable;

public class VesselMappingPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String terminal_operator, to_voyage_no;

	public VesselMappingPK() {
		super();
	}

	public VesselMappingPK(String terminal_operator, String to_voyage_no) {
		super();
		this.terminal_operator = terminal_operator;		
		this.to_voyage_no = to_voyage_no;
	}
	
	public int hashCode() {
        return (int) terminal_operator.hashCode() + to_voyage_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof VesselMappingPK))
        	return false;
        
        VesselMappingPK pk = (VesselMappingPK) obj;
        return pk.terminal_operator.equals(terminal_operator) && pk.to_voyage_no.equals(to_voyage_no);
    }
    
	public String getTerminal_operator() {
		return terminal_operator;
	}

	public void setTerminal_operator(String terminal_operator) {
		this.terminal_operator = terminal_operator;
	}

	public String getTo_voyage_no() {
		return to_voyage_no;
	}

	public void setTo_voyage_no(String to_voyage_no) {
		this.to_voyage_no = to_voyage_no;
	}
}
