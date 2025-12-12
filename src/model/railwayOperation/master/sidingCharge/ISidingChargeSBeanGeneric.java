package model.railwayOperation.master.sidingCharge;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface ISidingChargeSBeanGeneric extends IGenericSBean{

	Object filteredShow(Object obj);

	Object showForAdd(Object obj);

	Object lookUpCargoType(Object ob);

	Object lookUpCargo(Object ob);

	Object lookUpUOM(Object ob);

	Object lookUpAgent(Object ob);

	

}
