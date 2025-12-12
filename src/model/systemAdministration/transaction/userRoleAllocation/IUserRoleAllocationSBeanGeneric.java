package model.systemAdministration.transaction.userRoleAllocation;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface IUserRoleAllocationSBeanGeneric  extends IGenericSBean {

	public Object populateUserMultiLookup(Object object);

	public Object populateRoleLookup(Object object);

	ArrayList<Object> populateUser(String role_id);
}
