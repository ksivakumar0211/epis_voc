/*********************************************************************
*
* File Name:				AdvanceLevyChargeVCNAgentRelCarViewEBean.java
* Date of Creation:		    06-SEP-2012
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

package model.chlp.transaction.advanceLevyCharge;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@IdClass(AdvanceLevyChargeVCNAgentRelCarViewPK.class)
@Table(name="CHLP_VCN_FOR_LEVY_VW")
public class AdvanceLevyChargeVCNAgentRelCarViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

//	@Id private String calinv_vcn,party_cd,cargo_cd; /* Composite PK. */
	@Id
	private String calinv_vcn;

	@Id
	private String party_cd;

	@Id
	private String cargo_cd;

	@Id
	private String ia_ea_no;
    
	private String vessel_no;
	private String vessel_name;
	private String agent_nm;
	private String cargo_cd_desc;
	private String quantity_weight;
	@Transient private String qty_of_cargo;
	@Transient private String qtyOfCargo;
	private String ref_cfs_no;
	private java.util.Date application_date;
	
		
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getAgent_nm() {
		return agent_nm;
	}
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}
	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}	
	
	public String getIa_ea_no() {
	    return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
	    this.ia_ea_no = ia_ea_no;
	}

	public String getQuantity_weight() {
	    return quantity_weight;
	}

	public void setQuantity_weight(String quantity_weight) {
	    this.quantity_weight = quantity_weight;
	    this.qty_of_cargo = quantity_weight; // set same value
	}

	public String getQty_of_cargo() {
		if (this.qty_of_cargo == null) {
	        this.qty_of_cargo = this.quantity_weight; // copy from DB field
	    }
	    return this.qty_of_cargo;
	}

	public void setQty_of_cargo(String qty_of_cargo) {
	    this.qty_of_cargo = qty_of_cargo;
	}
	public String getQtyOfCargo() {
	    return qtyOfCargo;
	}

	public void setQtyOfCargo(String qtyOfCargo) {
	    this.qtyOfCargo = qtyOfCargo;
	}
	public String getRef_cfs_no() {
	    return ref_cfs_no;
	}

	public void setRef_cfs_no(String ref_cfs_no) {
	    this.ref_cfs_no = ref_cfs_no;
	}

	public Date getApplication_date() {
	    return application_date;
	}

	public void setApplication_date(Date application_date) {
	    this.application_date = application_date;
	}
}
