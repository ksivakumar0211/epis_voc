package model.portOperation.transaction.logSheetReconciliation;

import model.util.IGenericSBean;

public interface ILogSheetReconciliationSBeanGeneric extends IGenericSBean {

	public Object populateIGMLookup(Object obj);

	public Object populateLogSheetMultiLookup(Object obj);

	public Object filteredShow(Object obj);

	public Object populateIAEALookup(Object obj);
}
