package model.portOperation.application.paymentStatus;

import model.util.IGenericSBean;

public interface IPaymentStatusSBeanGeneric extends IGenericSBean{

	public Object showForAdd(Object obj);
	public Object upload(Object ob);
	public Object filteredShow(Object obj);

}
