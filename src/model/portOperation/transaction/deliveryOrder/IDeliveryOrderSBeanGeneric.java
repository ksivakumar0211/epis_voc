package model.portOperation.transaction.deliveryOrder;

import model.util.IGenericSBean;

public interface IDeliveryOrderSBeanGeneric extends IGenericSBean{
	
	public Object populatePartyCodeLookup(Object obj);
	public Object populateCargoRelEaseLookup(Object obj);
	public Object populatePackageCodeLookup(Object obj);
	public Object filteredShow(Object obj);
	public Object populatelookupGatePassDocNumberLookup(Object obj);
	
	
}
