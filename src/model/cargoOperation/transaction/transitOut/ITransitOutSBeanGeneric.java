package model.cargoOperation.transaction.transitOut;

import model.util.IGenericSBean;

public interface ITransitOutSBeanGeneric extends IGenericSBean{

	public Object showForAdd(Object obj);
	
	public Object filteredShow(Object obj);
	
	public Object lookUpIaEaNo(Object obj);
	
	public Object lookUpFromLocation(Object obj);
	
	public Object lookUpToLocation(Object obj);
	
	public String vehicleNoCheck(Object obj);

	public String lookUpAutoIaEaNo(String[] params);

	public String lookUpAutoFromLocation(String[] params);

	public String lookUpAutoToLocation(String[] params);
}
