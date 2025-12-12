package model.containerOperations.transaction.jobord;

import model.util.IGenericSBean;

public interface IJobOrderSBeanGeneric  extends IGenericSBean{
	
	//public Object showForAdd(Object obj);
	public Object upload(Object ob);
	public Object filteredShow(Object ob);
	public Object populateVcnDetails(Object obj);

}
