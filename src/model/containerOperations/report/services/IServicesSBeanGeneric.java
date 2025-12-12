package model.containerOperations.report.services;

import model.util.IGenericSBean;


public interface IServicesSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object filteredShow(String[] columnsName, String[] columnsValue);
	public Object multiLookupEmailIds(Object obj);
}
