package model.portOperation.transaction.cargoMovement;

import model.util.IGenericSBean;

public interface ICargoMovementSBeanGeneric extends IGenericSBean{
	
	public Object showForAdd(Object obj);
	
	public Object filteredShow(Object obj);
	
	public Object lookUpIaEaNumnber(Object ob);
	
	public Object lookUpLocation(Object ob);
	
	public Object lookUpUOM(Object ob);
	
	public Object lookUpVesselNo(Object ob);
	
	public String vehicleNoCheck(Object obj);
	
//	public Object lookUpGateId(Object ob);
	
	String lookupIaEaNumnber(String[] params);

	String lookupLocation(String[] params);

	String lookUpIaEaNumnberLight(String[] param);
}
