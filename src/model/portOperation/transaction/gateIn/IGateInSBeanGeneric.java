package model.portOperation.transaction.gateIn;

import model.util.IGenericSBean;

public interface IGateInSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object obj);

	public Object populateOperationCodeLookup(Object obj);

	public Object populateVehicleTypeLookup(Object obj);

	public Object populatePartyCodeLookup(Object obj);

	public Object filteredShow(Object obj);
}
