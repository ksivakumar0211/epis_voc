/*********************************************************************
*
* File Name:				ShippingBillDetailSTPK.java
* Date of Creation:		    30-AUG-2012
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

public class ShippingBillDetailSTPK  implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String chpoe05_document_number, chpoe05_ammend_number, chpoe05_item_srlno;
	
	public ShippingBillDetailSTPK() {
		super();
	}
	
	public ShippingBillDetailSTPK(String chpoe05_document_number, String chpoe05_ammend_number, String chpoe05_item_srlno) {
		super();
		this.chpoe05_document_number = chpoe05_document_number;		
		this.chpoe05_ammend_number = chpoe05_ammend_number;
		this.chpoe05_item_srlno = chpoe05_item_srlno;	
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

	public String getChpoe05_item_srlno() {
		return chpoe05_item_srlno;
	}

	public void setChpoe05_item_srlno(String chpoe05_item_srlno) {
		this.chpoe05_item_srlno = chpoe05_item_srlno;
	}
	
	public int hashCode() {
        return (int) chpoe05_document_number.hashCode() + chpoe05_ammend_number.hashCode() + chpoe05_item_srlno.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof ShippingBillDetailSTPK))
        	return false;
        
        ShippingBillDetailSTPK pk = (ShippingBillDetailSTPK) obj;
        return pk.chpoe05_document_number.equals(chpoe05_document_number) && pk.chpoe05_ammend_number.equals(chpoe05_ammend_number) && pk.chpoe05_item_srlno.equals(chpoe05_item_srlno);
    }
}
