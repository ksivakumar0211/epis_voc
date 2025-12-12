/*********************************************************************
*
* File Name:				SalvationReportViewPK.java
* Date of Creation:		    06-JUN-2012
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

package model.portOperation.transaction.salvationReport;

import java.io.Serializable;


public class SalvationReportViewPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String salvation_document_no, salvation_amend_no;
	
	public SalvationReportViewPK() {
		super();
	}

	public SalvationReportViewPK(String salvation_document_no, String salvation_amend_no) {
		super();
		this.salvation_document_no = salvation_document_no;		
		this.salvation_amend_no = salvation_amend_no;		
	}

	public String getSalvation_document_no() {
		return salvation_document_no;
	}

	public void setSalvation_document_no(String salvation_document_no) {
		this.salvation_document_no = salvation_document_no;
	}

	public String getSalvation_amend_no() {
		return salvation_amend_no;
	}

	public void setSalvation_amend_no(String salvation_amend_no) {
		this.salvation_amend_no = salvation_amend_no;
	}
	
	public int hashCode() {
        return (int) salvation_document_no.hashCode() + salvation_amend_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof SalvationReportViewPK))
        	return false;
        
        SalvationReportViewPK pk = (SalvationReportViewPK) obj;
        return pk.salvation_document_no.equals(salvation_document_no) && pk.salvation_amend_no.equals(salvation_amend_no);
    }
}
