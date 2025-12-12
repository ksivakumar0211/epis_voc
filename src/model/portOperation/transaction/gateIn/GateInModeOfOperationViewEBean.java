/*********************************************************************
*
* File Name:				GateInModeOfOperationViewEBean.java
* Date of Creation:		    04-JUL-2012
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


package model.portOperation.transaction.gateIn;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="MODE_OF_OPERATION_VW")
public class GateInModeOfOperationViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String mode_of_operation_id; // PK.
	
	private String mode_of_operation;

	public String getMode_of_operation_id() {
		return mode_of_operation_id;
	}

	public void setMode_of_operation_id(String mode_of_operation_id) {
		this.mode_of_operation_id = mode_of_operation_id;
	}

	public String getMode_of_operation() {
		return mode_of_operation;
	}

	public void setMode_of_operation(String mode_of_operation) {
		this.mode_of_operation = mode_of_operation;
	}
}
