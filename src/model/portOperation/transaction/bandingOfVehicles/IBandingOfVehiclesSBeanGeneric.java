package model.portOperation.transaction.bandingOfVehicles;

import model.util.IGenericSBean;

public interface IBandingOfVehiclesSBeanGeneric  extends IGenericSBean{
	
	Object filteredShow(Object obj);

	Object showForAdd(Object obj);
	
}
