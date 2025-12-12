package model.chlp.transaction.chdDataSheet;

import model.util.IGenericSBean;

public interface ICHDDataSheetSBeanGeneric extends IGenericSBean {

	public Object populateLocationLookup(Object obj);

	public Object populateVCNLookup(Object obj);

	public Object populateDetailGrid(Object obj);
}
