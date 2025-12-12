package model.containerOperations.transaction.containerGateIn;

import model.util.IGenericSBean;

public interface IContainerGateInSBeanGeneric  extends IGenericSBean {

	Object showForAdd(Object obj);

	Object filteredShow(Object obj);
	
	public Boolean duplicateContainerNo(Object ob);

	Object validateContainer(Object ob);

	Object lookupVslNo(Object ob);

	Object lookupAgent(Object ob);

	Object lookupPort(Object ob);

	Object lookupCargo(Object ob);

	Object lookupFromLocation(Object ob);
	
	Object lookupToLocation(Object ob);

	Object lookupLine(Object ob);
	
	Object generateChitNo(Object obj);
	public Object lookupShipper(Object obj) ;
	public String vehicleNoCheck(Object obj);
	
	String lookUpVslNo(String[] params);

	String lookUpAgent(String[] params);

	String lookUpPort(String[] params);

	String lookUpCargo(String[] params);

	String lookUpFromLocation(String[] params);
	
	String lookUpToLocation(String[] params);

	String lookUpLine(String[] params);
	public String lookUpShipper(String[] params) ;

}
