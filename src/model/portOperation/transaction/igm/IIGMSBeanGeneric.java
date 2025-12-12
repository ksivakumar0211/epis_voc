package model.portOperation.transaction.igm;

import java.util.ArrayList;
import java.util.Hashtable;

import model.util.IGenericSBean;

public interface IIGMSBeanGeneric extends IGenericSBean {
	public Object populatePortOfArrivalLookup(Object obj);

	Object lookUpShippingAgent(Object ob);

	Object lookUpPortOfArrival(Object ob);

	Object lookUpLastPortCalled(Object ob);

	Object lookUpPcpl(Object ob);

	Object lookUpPcpllpc(Object ob);

	Object lookUpVesselType(Object ob);

	Object lookUpLoadPort(Object ob);

	Object lookUpDestPort(Object ob);

	Object lookUpCargoNature(Object ob);

	Object upload(Object ob);

	Object lookUpIMOCallSign(Object ob);

	Object lookUpVoyageNo(Object ob);

	Object lookUpTerminalOperator(Object ob);

	Object lookUpMLO(Object ob);

	Object lookUpCarrierAgencyCd(Object ob);

	Object lookUpDischargePort(Object ob);

	Object lookUpUOMWt(Object ob);

	Object lookUpUOMVol(Object ob);

	Object filteredShow(Object ob);

	public Object checkAlphaNumeric(Object ob);

	

}
