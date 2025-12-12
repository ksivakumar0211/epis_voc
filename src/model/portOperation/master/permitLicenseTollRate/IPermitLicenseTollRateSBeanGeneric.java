package model.portOperation.master.permitLicenseTollRate;

import model.util.IGenericSBean;

public interface IPermitLicenseTollRateSBeanGeneric extends IGenericSBean  {
	public Object showForAdd(Object obj);
	//Object delete(Object obj);
	Object filteredShow(Object obj);
	Object populateOperationTypeLookup(Object obj);
	Object populateFrequencyTypeLookup(Object obj);
	Object populateAreaLookup(Object obj);
	Object populateDocumentCatLookup(Object obj);
	
	Object checkFromDt(Object obj);
	public boolean duplicateEntry(Object bean);
	
}
