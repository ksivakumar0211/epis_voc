/*********************************************************************
*
* File Name:				SelectionOfCargoForBillingDCViewEBean.java
* Date of Creation:		    10-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent a view in a database..  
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

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="DC_VIEW_86")
public class SelectionOfCargoForBillingDCViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String dc_doc_number; // PK
	
	private String cargo_code;
	private String dc_qty;
	private String uom;
	private String party;
	
	public String getDc_doc_number() {
		return dc_doc_number;
	}
	public void setDc_doc_number(String dc_doc_number) {
		this.dc_doc_number = dc_doc_number;
	}
	public String getCargo_code() {
		return cargo_code;
	}
	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}
	public String getDc_qty() {
		return dc_qty;
	}
	public void setDc_qty(String dc_qty) {
		this.dc_qty = dc_qty;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getParty() {
		return party;
	}
	public void setParty(String party) {
		this.party = party;
	}
}
