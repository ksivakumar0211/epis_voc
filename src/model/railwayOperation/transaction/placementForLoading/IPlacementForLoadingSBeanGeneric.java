package model.railwayOperation.transaction.placementForLoading;

import model.util.IGenericSBean;

public interface IPlacementForLoadingSBeanGeneric extends IGenericSBean{

	Object filteredShow(Object obj);

	Object lookUpRakeNumber(Object ob);

	Object lookUpSide(Object ob);

	Object lookUpAgent(Object ob);

	Object lookUpLine(Object ob);

	Object lookUpWagonNo(Object ob);

	Object lookUpCargoType(Object ob);

	Object lookUpCargo(Object ob);

	Object lookUpUOM(Object ob);

	Object deleteDetail(Object obj);
	
	Object lookUpWagonType(Object ob);
	
	Object lookUpOwingRailway(Object ob);

}
