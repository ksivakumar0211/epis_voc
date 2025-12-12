package model.portOperation.transaction.gateOut;

import model.util.IGenericSBean;

public interface IGateOutSBeanGeneric extends IGenericSBean{

	public Object showForAdd(Object obj);
	public Object filteredShow(Object obj);
	public Object populateOperationCodeLookup(Object obj);
	public Object populateVehicleTypeLookup(Object obj);
	public Object populatePartyCodeLookup(Object obj);


}
