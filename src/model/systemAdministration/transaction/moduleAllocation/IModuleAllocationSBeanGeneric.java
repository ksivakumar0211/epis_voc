package model.systemAdministration.transaction.moduleAllocation;

import model.util.IGenericSBean;

public interface IModuleAllocationSBeanGeneric extends IGenericSBean {

	public Object populateUserLookup(Object obj);

	public Object populateModuleLookup(Object obj);

	public Object showForAdd(Object obj);

	public Object filteredShow(Object obj);
}
