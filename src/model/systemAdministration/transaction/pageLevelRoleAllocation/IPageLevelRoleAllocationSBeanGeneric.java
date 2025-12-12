package model.systemAdministration.transaction.pageLevelRoleAllocation;

import model.util.IGenericSBean;

public interface IPageLevelRoleAllocationSBeanGeneric extends IGenericSBean {

	public Object populateRoleLookup(Object object);

	public Object populateModuleLookup(Object object);

	public Object populateSubModuleLookup(Object object);

	public Object populatePageLookup(Object object);

	public Object showAccessKeys(Object object);

	public Object getAccessKeyEBeanByPK(Object object);
}
