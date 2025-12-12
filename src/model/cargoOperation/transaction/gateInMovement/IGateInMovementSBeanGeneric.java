package model.cargoOperation.transaction.gateInMovement;

import java.util.Map;

import model.util.IGenericSBean;

public interface IGateInMovementSBeanGeneric extends IGenericSBean{
public Object showForAdd(Object obj);
	
	public Object filteredShow(Object obj);
	
	public Object lookUpIaEaNumnber(Object ob);
	
	public Object lookUpLocation(Object ob);
	
	public Object lookUpVesselNo(Object ob);
	
	public Object lookUpGateId(Object ob);
	
	public String vehicleNoCheck(Object obj);
	
	String lookupIaEaNumnber(String[] params);

	String lookupLocation(String[] params);

	String lookupGateId(Map<?,?> params);

	String lookUpIaEaNumnberLight(String[] param);
}
