/*********************************************************************
*
* File Name:				UserNamePOJO.java
* Date of Creation:		    22-NOV-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent POJO class for temporary data storage.  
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

package model.systemAdministration.master.user;

import java.io.Serializable;

public class UserNamePOJO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String userName;
	private String employeeRollOrAgentCd,designation_id,designation_name;
	
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getEmployeeRollOrAgentCd() {
		return employeeRollOrAgentCd;
	}
	public void setEmployeeRollOrAgentCd(String employeeRollOrAgentCd) {
		this.employeeRollOrAgentCd = employeeRollOrAgentCd;
	}
	public String getDesignation_id() {
		return designation_id;
	}
	public void setDesignation_id(String designation_id) {
		this.designation_id = designation_id;
	}
	public String getDesignation_name() {
		return designation_name;
	}
	public void setDesignation_name(String designation_name) {
		this.designation_name = designation_name;
	}
	
}
