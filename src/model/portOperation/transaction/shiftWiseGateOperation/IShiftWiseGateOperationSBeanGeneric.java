package model.portOperation.transaction.shiftWiseGateOperation;

import model.util.IGenericSBean;

public interface IShiftWiseGateOperationSBeanGeneric extends IGenericSBean {
	
	Object filteredShow(Object obj);
	
	Object delete(Object obj);

	Object showForAdd(Object obj);

	Object populateGateID(Object obj);

	Object populateShift(Object obj);

}
