package model.systemAdministration.transaction.subModuleAllocation;

import model.util.IGenericSBean;

public interface ISubModuleAllocationSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object obj);

	public Object populateUserLookup(Object obj);

	public Object populateModuleLookup(Object obj);

	public Object populateSubModuleLookup(Object obj);

	public Object filteredShow(Object obj);
}
