package model.cargoOperation.transaction.gateInBackDated;

import model.util.IGenericSBean;

public interface IGateInBackDatedSBeanGeneric extends IGenericSBean{
	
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
}
