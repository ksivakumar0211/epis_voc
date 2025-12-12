package model.vessel.transaction.preBerthingDetention;

import model.util.IGenericSBean;

public interface PreBerthingDetentionSBeanGeneric  extends IGenericSBean{
	
	public Object lookupVslNo(Object obj);
	public Object filteredShow(Object obj);
	public Object lookupDetention(Object obj);
	public Object lookupService(Object obj);
	public Object deleteDetentionDetail(Object obj);
	
}
