/*********************************************************************
*
* File Name:				ModuleAllocationPK.java
* Date of Creation:		    17-MAY-2012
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


package model.systemAdministration.transaction.moduleAllocation;

import java.io.Serializable;

public class ModuleAllocationPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String user_id, module_id, parentpageid;
	
	public ModuleAllocationPK() {
		super();
	}

	public ModuleAllocationPK(String user_id, String module_id, String parentpageid) {
		super();
		this.user_id = user_id;		
		this.module_id = module_id;		
		this.parentpageid = parentpageid;
	}
	
	public int hashCode() {
        return (int) user_id.hashCode() + module_id.hashCode() + parentpageid.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof ModuleAllocationPK))
        	return false;
        
        ModuleAllocationPK pk = (ModuleAllocationPK) obj;
        return pk.user_id.equals(user_id) && pk.module_id.equals(module_id) && pk.parentpageid.equals(parentpageid);
    }

	public String getUser_id() {
		return user_id;
	}

	public void setUser_id(String user_id) {
		this.user_id = user_id;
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
