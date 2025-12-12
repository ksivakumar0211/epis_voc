package model.portOperation.transaction.deliveryOrderInBatchMode;

import model.util.IGenericSBean;

public interface IDeliveryOrderInBatchModeSBeanGeneric extends IGenericSBean {
	
	//extends IGenericSBean 
	
	public Object populatePartyCodeLookup(Object obj);
	public Object populateCargoRelEaseLookup(Object obj);
	public Object populatePackageCodeLookup(Object obj);
	public Object filteredShow(Object obj);
	public Object populatelookupGatePassDocNumberLookup(Object obj);
//	Object add(DeliveryOrderEBean obj);
//	public Object delete(String[] pkValArry);
//	public DeliveryOrderEBean getByPK(String[] strings);
//	public Object edit(DeliveryOrderEBean bean);
	

}
