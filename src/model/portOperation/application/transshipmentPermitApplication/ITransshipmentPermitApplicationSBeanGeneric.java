package model.portOperation.application.transshipmentPermitApplication;

import model.util.IGenericSBean;

public interface ITransshipmentPermitApplicationSBeanGeneric extends IGenericSBean{
	
	
	//public Object showForAdd(Object obj);
	
	public Object lookUpContainerType(Object obj);
	
	public Object lookUpUnitOfPackage(Object obj);
	
	public Object lookUpUnitOfQty(Object obj);
	
	public Object lookUpTerminalOperatorCode(Object obj);
	
	public Object upload(Object obj);
	
	public Object lookupDestinationCode(Object obj);

	Object filteredShow(Object obj);
	
	
}
