/*********************************************************************
*
* File Name:				ModeOfOperation1VWEBean.java
* Date of Creation:		    03-July-2012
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

package model.portOperation.transaction.permitApplication;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "MODE_OF_OPERATION_vw52")

public class ModeOfOperation1VWEBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String mode_of_operation_id;  //PK
	private String mode_of_operation;
	private String active_flag;
	@Transient private String actDactDesc;//Added By Ayan
	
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
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public String getActDactDesc() {
		if(this.active_flag != null)
		{
			if(this.active_flag.equals("Y"))
				return "Yes";
			if(this.active_flag.equals("N"))
				return "No";
		}
		return actDactDesc;
	}
	public void setActDactDesc(String actDactDesc) {
		this.actDactDesc = actDactDesc;
	}
}
