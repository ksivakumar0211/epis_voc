package model.portOperation.master.demurrageRate;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface IDemurrageRateSBeanGeneric extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	
	Object filteredShow(Object obj);

	Object populateUOMLookUp(Object obj);

	Object populateZoneLookUp(Object obj);

	Object populateLocationLookUp(Object obj);

	Object checkFromDt(Object obj);

}
