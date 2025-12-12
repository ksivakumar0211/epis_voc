package model.portOperation.master.pcsPackageType;

import model.util.IGenericSBean;

public interface IPCSPackageTypeSBeanGeneric extends IGenericSBean
{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
}
