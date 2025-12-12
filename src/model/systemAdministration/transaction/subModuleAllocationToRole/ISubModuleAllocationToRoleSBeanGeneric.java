package model.systemAdministration.transaction.subModuleAllocationToRole;

import model.util.IGenericSBean;

public interface ISubModuleAllocationToRoleSBeanGeneric extends IGenericSBean {

	public Object  populateRoleLookup(Object object);

	public Object populateModuleLookup(Object object);

	public Object populateSubModuleLookup(Object object);

	public Object showForAdd(Object object);

	public Object filteredShow(Object object);
}
