package model.portOperation.master.store;

import model.util.IGenericSBean;

public interface IStoreSBeanGeneric extends IGenericSBean
{
	public Object populateTypeLookup(Object obj);
	public Object populateUOMLookup(Object obj);
	public Object addDetail(Object obj);
	
}
