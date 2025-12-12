package model.portOperation.application.shippingBill;

import model.util.IGenericSBean;

public interface IShippingBillSBeanGeneric extends IGenericSBean {

	public Object populateUOMLookup(Object obj);

	public Object populatePortLookup(Object obj);

	public Object populateIECLookup(Object obj);

	public Object filteredShow(Object obj);

	public Object upload(Object obj);
}
