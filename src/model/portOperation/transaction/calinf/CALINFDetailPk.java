/*********************************************************************
*
* File Name:				CALINFDetailPk.java
* Date of Creation:		    09-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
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

package model.portOperation.transaction.calinf;

import java.io.Serializable;



public class CALINFDetailPk implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String calinf_dtl_srl_no,calinf_document_number, calinf_amendment_number;
	
	public CALINFDetailPk() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CALINFDetailPk(String calinf_dtl_srl_no, String calinf_document_number, String calinf_amendment_number) 
	{
		super();
		this.calinf_dtl_srl_no = calinf_dtl_srl_no;		
		this.calinf_document_number = calinf_document_number;		
		this.calinf_amendment_number = calinf_amendment_number;
	}
	
	public int hashCode() {
        return (int) calinf_dtl_srl_no.hashCode() + calinf_document_number.hashCode() +  calinf_amendment_number.hashCode() ;
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CALINFDetailPk)) return false;
        CALINFDetailPk pk = (CALINFDetailPk) obj;
        return pk.calinf_dtl_srl_no.equals(calinf_dtl_srl_no) && pk.calinf_document_number.equals(calinf_document_number) && pk.calinf_amendment_number.equals(calinf_amendment_number) ; 
        		
    }
	public String getCalinf_document_number() {
		return calinf_document_number;
	}
	public void setCalinf_document_number(String calinf_document_number) {
		this.calinf_document_number = calinf_document_number;
	}
	public String getCalinf_dtl_srl_no() {
		return calinf_dtl_srl_no;
	}
	public void setCalinf_dtl_srl_no(String calinf_dtl_srl_no) {
		this.calinf_dtl_srl_no = calinf_dtl_srl_no;
	}
	public String getCalinf_amendment_number() {
		return calinf_amendment_number;
	}
	public void setCalinf_amendment_number(String calinf_amendment_number) {
		this.calinf_amendment_number = calinf_amendment_number;
	}

	
}
