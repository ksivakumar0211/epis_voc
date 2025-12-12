package model.portOperation.transaction.selectionOfCargoForBilling;

import model.util.IGenericSBean;

public interface ISelectionOfCargoForBillingSBeanGeneric extends IGenericSBean {

	public Object filteredShow(Object obj);

	public Object populateLogSheetLookup(Object obj);

	public Object populateDockChallanLookup(Object obj);

	public Object populateStoreOrderLookup(Object obj);

	public Object populateUOMLookup(Object obj);

	public Object populateCargoLookup(Object obj);

	public Object showForAdd(Object obj);
}
