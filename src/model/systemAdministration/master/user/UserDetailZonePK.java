/*********************************************************************
*
* File Name:				UserDetailZonePK.java
* Date of Creation:		    07-MAY-2012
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

package model.systemAdministration.master.user;

import java.io.Serializable;

public class UserDetailZonePK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String user_id, zone_id;
	
	public UserDetailZonePK() {
		super();
	}

	public UserDetailZonePK(String user_id, String zone_id) {
		super();
		this.user_id = user_id;		
		this.zone_id = zone_id;		
	}

	public String getUser_id() {
		return user_id;
	}

	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	
	public int hashCode() {
        return (int) user_id.hashCode() + zone_id.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof UserDetailZonePK))
        	return false;
        
        UserDetailZonePK pk = (UserDetailZonePK) obj;
        return pk.user_id.equals(user_id) && pk.zone_id.equals(zone_id);
    }
	
}
