package model.containerOperations.transaction.containerGateOut;



import java.util.ArrayList;
import java.util.Hashtable;

import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.util.IGenericSBean;

public interface IContainerGateOutSBeanGeneric  extends IGenericSBean {

	Object showForAdd(Object obj);

	Object filteredShow(Object obj);

	Object lookupToLocation(Object obj);

	Object lookupFromLocation(Object obj);

	Object lookupVslNo(Object obj);

	Object lookupAgent(Object obj);

	Object lookupPort(Object obj);

	Object lookupCargo(Object obj);

	public Boolean chkForExsistingContainerNo(Object ob);

	Object getByContainerNo(Object obj);

	Object lookupLine(Object obj);
	
	Object validateContainer(Object ob);
	
	Object generateChitNo(Object obj);
	
	Object lookupContainer(Object obj);
	public String vehicleNoCheck(Object obj);
	
	String lookUpVslNo(String[] params);

	String lookUpAgent(String[] params);

	String lookUpPort(String[] params);

	String lookUpCargo(String[] params);

	String lookUpFromLocation(String[] params);
	
	String lookUpToLocation(String[] params);

	String lookUpLine(String[] params);

	public Boolean duplicateContainerNo(Object ob);

	public Object lookupShipper(Object obj) ;
	
	public String lookUpShipper(String[] params) ;
	
}
