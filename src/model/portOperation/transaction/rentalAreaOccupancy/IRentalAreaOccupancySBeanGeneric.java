package model.portOperation.transaction.rentalAreaOccupancy;

import model.util.IGenericSBean;

public interface IRentalAreaOccupancySBeanGeneric extends IGenericSBean {
	
	public Object filteredShow(Object ob);

	Object lookUpParty(Object obj);

	Object lookUpService(Object obj);

	Object lookUpCargoType(Object obj);

	Object lookUpCargo(Object obj);

	Object lookUpLocMaster(Object obj);

	Object lookUpUom(Object obj);

	Object lookUpPosition(Object obj);

	Object lookUpUomDetail(Object obj);

}
