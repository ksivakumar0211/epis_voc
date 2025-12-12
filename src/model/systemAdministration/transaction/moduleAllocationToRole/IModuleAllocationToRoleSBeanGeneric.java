package model.systemAdministration.transaction.moduleAllocationToRole;

import model.util.IGenericSBean;

public interface IModuleAllocationToRoleSBeanGeneric  extends IGenericSBean {

	public Object filteredShow(Object object);

	public Object populateModuleLookup(Object object);

	public Object showForAdd(Object object);

	public Object populateRoleLookup(Object object);
}
