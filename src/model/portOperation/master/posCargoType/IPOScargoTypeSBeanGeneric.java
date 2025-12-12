package model.portOperation.master.posCargoType;

import model.util.IGenericSBean;

public interface IPOScargoTypeSBeanGeneric extends IGenericSBean 
{
	public Object showForAdd(Object obj);
	public Object lookUpConfig(Object obj);
	public Object checkDuplicateDescription(Object obj);
}
