package model.systemAdministration.transaction.userRoleAllocation;

import java.io.Serializable;

public class UserRoleAllocationPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String userid, role_id;
	

	public UserRoleAllocationPK() {
		super();
	}

	public UserRoleAllocationPK(String userid, String role_id) {
		super();
		this.userid = userid;		
		this.role_id = role_id;
	}	

	public int hashCode() {
        return (int) userid.hashCode() + role_id.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof UserRoleAllocationPK))
        	return false;
        
        UserRoleAllocationPK pk = (UserRoleAllocationPK) obj;
        return pk.userid.equals(userid) && pk.role_id.equals(role_id);
    }
	
	public String getUserid() {
		return userid;
	}

	public void setUserid(String userid) {
		this.userid = userid;
	}

	public String getRole_id() {
		return role_id;
	}

	public void setRole_id(String role_id) {
		this.role_id = role_id;
	} 
}
