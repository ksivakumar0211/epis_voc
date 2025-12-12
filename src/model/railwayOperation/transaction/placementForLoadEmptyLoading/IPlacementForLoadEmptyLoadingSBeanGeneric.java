package model.railwayOperation.transaction.placementForLoadEmptyLoading;

import model.util.IGenericSBean;

public interface IPlacementForLoadEmptyLoadingSBeanGeneric extends IGenericSBean{

//	Object deleteDetail(Object ob);
	
	Object lookUpRakeNo(Object ob);
	
	Object lookUpSideCode(Object ob);
	
	Object lookUpAgent(Object ob);
	
	Object lookUpLineCode(Object ob);
	
	Object lookUpWagon(Object ob);
	
	Object lookUpCargoCode(Object ob);
	
	Object lookUpCargoType(Object ob);
	
	Object lookUpUOM(Object ob);
	
	public Object filteredShow(Object obj);
}
