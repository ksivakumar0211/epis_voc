package model.portOperation.master.payment;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface IPaymentSBeanGeneric extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	Object delete(Object obj);
	Object populateServiceLookUp(Object obj);
	Object filteredShow(Object obj);
	

}
