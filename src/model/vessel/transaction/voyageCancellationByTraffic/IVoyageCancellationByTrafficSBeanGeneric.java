package model.vessel.transaction.voyageCancellationByTraffic;

import model.util.IGenericSBean;

public interface IVoyageCancellationByTrafficSBeanGeneric  extends IGenericSBean {
	
	public Object lookupVslNo(Object obj);
	public Object filteredShow(Object obj);
	public Object populateCargoDtl(Object ob);
}
