/*********************************************************************
*
* File Name:				ShippingBillHdrPK.java
* Date of Creation:		    16-JUL-2012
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


package model.portOperation.application.shippingBill;

import java.io.Serializable;

public class ShippingBillHdrPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String chpoe05_document_number, chpoe05_ammend_number;
	
	public ShippingBillHdrPK() {
		super();
	}
	
	public ShippingBillHdrPK(String chpoe05_document_number, String chpoe05_ammend_number) {
		super();
		this.chpoe05_document_number = chpoe05_document_number;		
		this.chpoe05_ammend_number = chpoe05_ammend_number;
	}

	public String getChpoe05_document_number() {
		return chpoe05_document_number;
	}

	public void setChpoe05_document_number(String chpoe05_document_number) {
		this.chpoe05_document_number = chpoe05_document_number;
	}

	public String getChpoe05_ammend_number() {
		return chpoe05_ammend_number;
	}

	public void setChpoe05_ammend_number(String chpoe05_ammend_number) {
		this.chpoe05_ammend_number = chpoe05_ammend_number;
	}

	
	public int hashCode() {
        return (int) chpoe05_document_number.hashCode() + chpoe05_ammend_number.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof ShippingBillHdrPK))
        	return false;
        
        ShippingBillHdrPK pk = (ShippingBillHdrPK) obj;
        return pk.chpoe05_document_number.equals(chpoe05_document_number) && pk.chpoe05_ammend_number.equals(chpoe05_ammend_number);
    }
}
