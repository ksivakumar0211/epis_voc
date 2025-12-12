/*********************************************************************
*
* File Name:				LogSheetReconciliationLogSheetViewPK.java
* Date of Creation:		    11-JUN-2012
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


package model.portOperation.transaction.logSheetReconciliation;

import java.io.Serializable;

public class LogSheetReconciliationLogSheetViewPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String logsheet_no, cargo_description;
	
	public LogSheetReconciliationLogSheetViewPK() {
		super();
	}
	
	public LogSheetReconciliationLogSheetViewPK(String logsheet_no, String cargo_description) {
		super();
		this.logsheet_no = logsheet_no;		
		this.cargo_description = cargo_description;		
	}

	public String getLogsheet_no() {
		return logsheet_no;
	}

	public void setLogsheet_no(String logsheet_no) {
		this.logsheet_no = logsheet_no;
	}

	public String getCargo_description() {
		return cargo_description;
	}

	public void setCargo_description(String cargo_description) {
		this.cargo_description = cargo_description;
	}
	
	public int hashCode() {
        return (int) logsheet_no.hashCode() + cargo_description.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof LogSheetReconciliationLogSheetViewPK))
        	return false;
        
        LogSheetReconciliationLogSheetViewPK pk = (LogSheetReconciliationLogSheetViewPK) obj;
        return pk.logsheet_no.equals(logsheet_no) && pk.cargo_description.equals(cargo_description);
    }
}
