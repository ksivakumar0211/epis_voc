/*********************************************************************
*
* File Name:				CHLPDaywiseBerthPriorityPK.java
* Date of Creation:		    23-AUG-2012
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
package model.chlp.master.cargooperation;

import java.io.Serializable;



public class CHLPCargoOperationPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8646386935357970660L;
	
	private String cargo_cd, operation_cd;

	
	public CHLPCargoOperationPK() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param cargo_cd
	 * @param operation_cd
	 */
	public CHLPCargoOperationPK(String cargo_cd, String operation_cd) {
		super();
		this.cargo_cd = cargo_cd;
		this.operation_cd = operation_cd;
	}

	/**
	 * @return the cargo_cd
	 */
	public String getCargo_cd() {
		return cargo_cd;
	}

	/**
	 * @param cargo_cd the cargo_cd to set
	 */
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	/**
	 * @return the operation_cd
	 */
	public String getOperation_cd() {
		return operation_cd;
	}

	/**
	 * @param operation_cd the operation_cd to set
	 */
	public void setOperation_cd(String operation_cd) {
		this.operation_cd = operation_cd;
	}
	
	public int hashCode() {
        return (int) cargo_cd.hashCode() + operation_cd.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof CHLPCargoOperationPK))
        	return false;
        
        CHLPCargoOperationPK pk = (CHLPCargoOperationPK) obj;
        return pk.cargo_cd.equals(cargo_cd) && pk.operation_cd.equals(operation_cd);
    }
	

}
