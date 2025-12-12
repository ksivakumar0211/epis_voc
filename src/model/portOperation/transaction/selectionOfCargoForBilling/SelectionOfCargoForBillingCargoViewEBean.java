/*********************************************************************
*
* File Name:				SelectionOfCargoForBillingCargoViewEBean.java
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

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="PO_T_CARGO_VW90")
public class SelectionOfCargoForBillingCargoViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String cargo_cd; // PK.
	
	private String cargo_cd_desc;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private SelectionOfCargoForBillingEBean selectionOfCargoForBillingEBean;
	
	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}

	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}

	public SelectionOfCargoForBillingEBean getSelectionOfCargoForBillingEBean() {
		return selectionOfCargoForBillingEBean;
	}

	public void setSelectionOfCargoForBillingEBean(
			SelectionOfCargoForBillingEBean selectionOfCargoForBillingEBean) {
		this.selectionOfCargoForBillingEBean = selectionOfCargoForBillingEBean;
	}
}
