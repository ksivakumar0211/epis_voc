package model.systemAdministration.master.page;

import model.util.IGenericSBean;

public interface IPageSBeanGeneric extends IGenericSBean {

	public Object populateModuleLookup(Object object);

	public Object populateParentPageLookup(Object object);

	public Object populateAccessKeyLookup(Object object);

	public Object showPages(Object object);
}
