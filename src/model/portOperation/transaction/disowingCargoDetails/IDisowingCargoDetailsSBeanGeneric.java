package model.portOperation.transaction.disowingCargoDetails;

import model.util.IGenericSBean;

public interface IDisowingCargoDetailsSBeanGeneric extends IGenericSBean{

	Object filteredShow(Object obArry);

	Object lookupAllotOrder(Object ob);

	Object lookupVessel(Object ob);

	Object lookupConsignee(Object ob);

	Object lookupWareHouseType(Object ob);

	Object lookupLocation(Object ob);

	Object calculateAmount(Object ob);

}
