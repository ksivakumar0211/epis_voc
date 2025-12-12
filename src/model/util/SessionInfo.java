package model.util;

import java.io.Serializable;
import java.util.ArrayList;

import model.systemAdministration.master.user.UserEBean;
import model.systemAdministration.transaction.userRoleAllocation.RoleAccessControlViewEBean;

/**
 * @author Anjan this class is to store in session.this class will hold other
 *         classes. Must have getter/setter method
 * 
 */
public class SessionInfo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private UserEBean userInfo; // to hold user information
	private ArrayList<Object> accessList = null;


	public UserEBean getUserInfo() {
		return userInfo;
	}

	public void setUserInfo(UserEBean userInfo) {
		this.userInfo = userInfo;
	}

	public ArrayList<Object> getAccessList() {
		return accessList;
	}

	
	public void setAccessList(ArrayList<Object> accessList) {
		this.accessList = accessList;
	}

	public void setAccess(String access) {
		if (accessList == null)
			accessList = new ArrayList<Object>();
		accessList.add(access);
	}

	public boolean haveAccess(String accessKey) {

//		if(userInfo!=null && userInfo.getLogin_id()!=null && userInfo.getLogin_id().equals("superuser"))
//			return true;
		
		/* Achintya Start - 29032013 
		 * Reason: To implement Role Based Access Control 
		 * Note: Following code block is blocked only when Role Based Access Control is required ... */
		
//		for (int i = 0; accessList != null && i < accessList.size(); i++) {
//			UserAccessEBean userAccessEBean=(UserAccessEBean)accessList.get(i);
//			
//			if (userAccessEBean.getAccess_key().equals(accessKey))
//				return true;
//		}
		
		/* The following block of code is only required for Role Based Access Control 
		 * Code - Block Start */
		for (int i = 0; accessList != null && i < accessList.size(); i++) {
			RoleAccessControlViewEBean roleAccessControlViewEBean=(RoleAccessControlViewEBean)accessList.get(i);
			
			if (roleAccessControlViewEBean.getAccess_key().equals(accessKey))
				return true;
		}
		/* Code - Block End */
		/* Achintya End - 29032013 */
		
		return false;
	}

}
