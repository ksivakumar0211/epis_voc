package model.containerOperations.transaction.sicalIn;

import model.util.IGenericSBean;

public interface ISicalInSBeanGeneric  extends IGenericSBean{

	public Object upload(Object ob);
	public Object filteredShow(Object obj);
	
	/* Achintya Start - 15012013 */
	public Object getMaxDate(Object obj);
	/* Achintya End - 15012013 */
}
