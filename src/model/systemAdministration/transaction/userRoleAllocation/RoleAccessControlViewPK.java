/*********************************************************************
*
* File Name:				RoleAccessControlViewPK.java
* Date of Creation:		    22-MAR-2013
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


package model.systemAdministration.transaction.userRoleAllocation;

import java.io.Serializable;

public class RoleAccessControlViewPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String userid,access_key;


	public RoleAccessControlViewPK() {
		super();
	}

	public RoleAccessControlViewPK(String userid, String access_key) {
		super();
		this.userid = userid;		
		this.access_key = access_key;
	}
	
	public String getUserid() {
		return userid;
	}

	public void setUserid(String userid) {
		this.userid = userid;
	}

	public String getAccess_key() {
		return access_key;
	}

	public void setAccess_key(String access_key) {
		this.access_key = access_key;
	}
}
