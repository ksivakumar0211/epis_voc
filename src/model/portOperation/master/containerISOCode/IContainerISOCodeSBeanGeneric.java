package model.portOperation.master.containerISOCode;

import model.util.IGenericSBean;

public interface IContainerISOCodeSBeanGeneric extends IGenericSBean 
{
	public Object showForAdd(Object obj);
	public Object lookupContainerType(Object obj);
	public Object checkDuplicateDescription(Object obj);
}
