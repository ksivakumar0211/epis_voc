package model.portOperation.transaction.loadListGeneration;

import model.util.IGenericSBean;

public interface ILoadListGenerationSBeanGeneric extends IGenericSBean {

	public Object populateIAEALookup(Object obj);

	public Object populateLogSheetLookup(Object obj);

	public Object populateVCNLookup(Object obj);

	public Object populateSBLookup(Object obj);

	public Object populateCargoLookup(Object obj);

	public Object populateUOMLookup(Object obj);

	public Object filteredShow(Object obj);
}
