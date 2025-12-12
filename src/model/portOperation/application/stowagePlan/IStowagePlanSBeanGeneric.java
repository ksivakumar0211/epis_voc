package model.portOperation.application.stowagePlan;

import model.util.IGenericSBean;

public interface IStowagePlanSBeanGeneric extends IGenericSBean{
	//public Object populatePackageCodeLookup(Object obj);
	//public Object populateContainerISOCodeLookup(Object obj);
	//public Boolean checkBLNo(Object obj);
	public Object lookUpVcn(Object obj);
	public Object filteredShow(Object obj);
}
