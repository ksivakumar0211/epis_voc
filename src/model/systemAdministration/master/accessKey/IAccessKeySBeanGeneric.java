package model.systemAdministration.master.accessKey;

import model.util.IGenericSBean;

public interface IAccessKeySBeanGeneric extends IGenericSBean {

	public Object populateModuleLookup(Object object);

	public Object populateParentPageLookup(Object object);

	public Object populatePageLookup(Object object);
}
