package model.systemAdministration.transaction.userRightsAllocation;

import model.util.IGenericSBean;

public interface IUserRightsAllocationSBeanGeneric extends IGenericSBean {

	public Object populateUserLookup(Object obj);

	public Object populateModuleLookup(Object obj);

	public Object populatePageLookup(Object obj);

	public Object showAccessKeys(Object obj);

	public Object getAccessKeyEBeanByPK(Object obj);

	public Object populateSubModuleLookup(Object obj);
}
