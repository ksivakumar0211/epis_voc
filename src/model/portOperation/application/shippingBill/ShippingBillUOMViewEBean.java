/*********************************************************************
*
* File Name:				ShippingBillUOMViewEBean.java
* Date of Creation:		    16-JUL-2012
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


package model.portOperation.application.shippingBill;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="VS_M_UOM_VW_SB")
public class ShippingBillUOMViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String uom_cd; // PK.
	
	private String uom_desc;
	private String pcs_uom_cd;
	private String active_flag;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private ShippingBillHdrEBean shippingBillHdrEBean;
		
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private ShippingBillDetailEBean shippingBillDetailEBean;
	
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}
	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public String getPcs_uom_cd() {
		return pcs_uom_cd;
	}
	public void setPcs_uom_cd(String pcs_uom_cd) {
		this.pcs_uom_cd = pcs_uom_cd;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public ShippingBillHdrEBean getShippingBillHdrEBean() {
		return shippingBillHdrEBean;
	}
	public void setShippingBillHdrEBean(ShippingBillHdrEBean shippingBillHdrEBean) {
		this.shippingBillHdrEBean = shippingBillHdrEBean;
	}
	public ShippingBillDetailEBean getShippingBillDetailEBean() {
		return shippingBillDetailEBean;
	}
	public void setShippingBillDetailEBean(
			ShippingBillDetailEBean shippingBillDetailEBean) {
		this.shippingBillDetailEBean = shippingBillDetailEBean;
	}
}
