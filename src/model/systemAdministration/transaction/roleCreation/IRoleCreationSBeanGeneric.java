package model.systemAdministration.transaction.roleCreation;

import model.util.IGenericSBean;

public interface IRoleCreationSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object object);

	public Object filteredShow(Object object);

	public Object duplicateRoleChk(Object object);
}
