package model.cargoOperation.transaction.gateOut;

import model.util.IGenericSBean;

public interface IGateOutMovementSBeanGeneric extends IGenericSBean{
	
	public Object showForAdd(Object obj);
	
	public Object filteredShow(Object obj);
	
	public Object lookUpIaEaNumnber(Object ob);
	
	public Object lookUpLocation(Object ob);
	
	public Object lookUpVesselNo(Object ob);
	
	public Object lookUpGateId(Object ob);
	
	public String vehicleNoCheck(Object obj);
	
	String lookupIaEaNumnber(String[] params);

	String lookupGateId(String[] params);

	String lookupLocation(String[] params);

	public String lookUpIaEaNumnberLight(String[] arr);
}
