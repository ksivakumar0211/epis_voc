package model.portOperation.transaction.cargoRelease;

import model.util.IGenericSBean;

public interface ICargoReleaseSBeanGeneric extends IGenericSBean {

	public Object lookupSb(Object obj);

	public Object lookupStoreOrder(Object obj);
	
	public Object lookupIgm(Object obj);
	
	public Object lookupUom(Object obj);
	
	public Object showForAdd(Object obj);
	
	public Object filteredShow(Object obj);

}
