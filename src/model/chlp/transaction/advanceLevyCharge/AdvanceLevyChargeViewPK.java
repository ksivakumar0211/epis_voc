/*********************************************************************
*
* File Name:				AdvanceLevyChargeViewPK.java
* Date of Creation:		    25-SEP-2012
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

package model.chlp.transaction.advanceLevyCharge;

import java.io.Serializable;

public class AdvanceLevyChargeViewPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String op_flag, cargo_cd, neture_of_cargo;
	
	public AdvanceLevyChargeViewPK() {
		super();
	}
	
	public AdvanceLevyChargeViewPK(String op_flag, String cargo_cd, String neture_of_cargo) {
		super();
		this.op_flag = op_flag;		
		this.cargo_cd = cargo_cd;
		this.neture_of_cargo = neture_of_cargo;
	}

	public String getOp_flag() {
		return op_flag;
	}

	public void setOp_flag(String op_flag) {
		this.op_flag = op_flag;
	}

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getNeture_of_cargo() {
		return neture_of_cargo;
	}

	public void setNeture_of_cargo(String neture_of_cargo) {
		this.neture_of_cargo = neture_of_cargo;
	}

	public int hashCode() {
        return (int) op_flag.hashCode() + cargo_cd.hashCode() + neture_of_cargo.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof AdvanceLevyChargeViewPK))
        	return false;
        
        AdvanceLevyChargeViewPK pk = (AdvanceLevyChargeViewPK) obj;
        return pk.op_flag.equals(op_flag) && pk.cargo_cd.equals(cargo_cd) && pk.neture_of_cargo.equals(neture_of_cargo);
    }
}
