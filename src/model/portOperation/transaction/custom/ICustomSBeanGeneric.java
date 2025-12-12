package model.portOperation.transaction.custom;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface ICustomSBeanGeneric extends IGenericSBean{

	Object filteredShow(Object obj);

	Object lookUpPortOfArrival(Object ob);

	Object lookUpLastPortCalled(Object ob);

	Object lookUpPcpl(Object ob);

	Object lookUpVCN(Object ob);

	Object lookUpLoadPort(Object ob);

	Object lookUpDestPort(Object ob);

	Object lookUpUOMWt(Object ob);

	Object lookUpUOMVol(Object ob);

	Object lookUpCargo(Object ob);

	Object lookUpCarrierAgencyCd(Object ob);

	Object lookUpMLO(Object ob);

	Object lookUpContainerAgent(Object ob);

}
