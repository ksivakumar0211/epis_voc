/*********************************************************************
*
* File Name:				LogSheetReconciliationImportExportApplicationViewPK.java
* Date of Creation:		    08-AUG-2012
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

public class LogSheetReconciliationImportExportApplicationViewPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String ia_ea_no, item_no;
	
	public LogSheetReconciliationImportExportApplicationViewPK() {
		super();
	}
	
	public LogSheetReconciliationImportExportApplicationViewPK(String ia_ea_no, String item_no) {
		super();
		this.ia_ea_no = ia_ea_no;		
		this.item_no = item_no;		
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getItem_no() {
		return item_no;
	}

	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

	public int hashCode() {
        return (int) ia_ea_no.hashCode() + item_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof LogSheetReconciliationImportExportApplicationViewPK))
        	return false;
        
        LogSheetReconciliationImportExportApplicationViewPK pk = (LogSheetReconciliationImportExportApplicationViewPK) obj;
        return pk.ia_ea_no.equals(ia_ea_no) && pk.item_no.equals(item_no);
    }
}
