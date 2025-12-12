/*********************************************************************
*
* File Name:				ModuleAllocationToRolePK.java
* Date of Creation:		    23-MAR-2013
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

package model.systemAdministration.transaction.moduleAllocationToRole;

import java.io.Serializable;


public class ModuleAllocationToRolePK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String role_id,module_id,parentpageid;
	
	public ModuleAllocationToRolePK() {
		super();
	}

	public ModuleAllocationToRolePK(String role_id, String module_id, String parentpageid) {
		super();
		this.role_id = role_id;		
		this.module_id = module_id;		
		this.parentpageid = parentpageid;
	}
	
	public int hashCode() {
        return (int) role_id.hashCode() + module_id.hashCode() + parentpageid.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof ModuleAllocationToRolePK))
        	return false;
        
        ModuleAllocationToRolePK pk = (ModuleAllocationToRolePK) obj;
        return pk.role_id.equals(role_id) && pk.module_id.equals(module_id) && pk.parentpageid.equals(parentpageid);
    }

	public String getRole_id() {
		return role_id;
	}

	public void setRole_id(String role_id) {
		this.role_id = role_id;
	}

	public String getModule_id() {
		return module_id;
	}

	public void setModule_id(String module_id) {
		this.module_id = module_id;
	}

	public String getParentpageid() {
		return parentpageid;
	}

	public void setParentpageid(String parentpageid) {
		this.parentpageid = parentpageid;
	}
}
