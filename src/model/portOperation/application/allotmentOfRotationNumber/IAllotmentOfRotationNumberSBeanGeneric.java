package model.portOperation.application.allotmentOfRotationNumber;

import model.util.IGenericSBean;

public interface IAllotmentOfRotationNumberSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Object upload(Object obj);
	public Object lookupShippingAgentCode(Object obj);
	public Object lookUpImoCode(Object obj);
	public Object filteredShow(Object obj);


}
