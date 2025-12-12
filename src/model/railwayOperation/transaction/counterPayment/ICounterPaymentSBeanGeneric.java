package model.railwayOperation.transaction.counterPayment;

import model.util.IGenericSBean;

public interface ICounterPaymentSBeanGeneric{
	public Object show(Object obj);
	public Object getByPK(Object obj);
	public Object getByCFSNo(String obj);
	Object edit(Object obj);
	public Object filteredShow(Object obj);
	
}
