/*********************************************************************
*
* File Name:				SelectionOfCargoForBillingLogSheetViewPK.java
* Date of Creation:		    10-JUL-2012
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



package model.portOperation.transaction.selectionOfCargoForBilling;

import java.io.Serializable;

public class SelectionOfCargoForBillingLogSheetViewPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String log_sheet_no, cargo_log_srlno;
	
	public SelectionOfCargoForBillingLogSheetViewPK() {
		super();
	}
	
	public SelectionOfCargoForBillingLogSheetViewPK(String log_sheet_no, String cargo_log_srlno) {
		super();
		this.log_sheet_no = log_sheet_no;		
		this.cargo_log_srlno = cargo_log_srlno;		
	}

	public String getLog_sheet_no() {
		return log_sheet_no;
	}

	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

	public String getCargo_log_srlno() {
		return cargo_log_srlno;
	}

	public void setCargo_log_srlno(String cargo_log_srlno) {
		this.cargo_log_srlno = cargo_log_srlno;
	}

	public int hashCode() {
        return (int) log_sheet_no.hashCode() + cargo_log_srlno.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof SelectionOfCargoForBillingLogSheetViewPK))
        	return false;
        
        SelectionOfCargoForBillingLogSheetViewPK pk = (SelectionOfCargoForBillingLogSheetViewPK) obj;
        return pk.log_sheet_no.equals(log_sheet_no) && pk.cargo_log_srlno.equals(cargo_log_srlno);
    }
	
}
