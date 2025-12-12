package model.portOperation.transaction.gateInOutBD;

import model.util.IGenericSBean;

public interface IGateInOutBDSBeanGeneric extends IGenericSBean {

	Object filteredShow(Object obj);
	
	Object delete(Object obj);

	Object showForAdd(Object obj);

	Object populateVehicleTypeLookup(Object obj);

	Object populatePartyCodeLookup(Object obj);

	Object populateGateID(Object obj);

	Object populatePermitNumberLookup(Object obj);
	
	public Object lookupDockChlan(Object obj);
	
	public Object lookupDeliveryOrder(Object obj);
	

}
