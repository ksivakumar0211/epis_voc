package model.portOperation.transaction.igmManifestation;

import java.util.ArrayList;

public interface IIGMManifestationSBeanGeneric {
	public Object show(Object obj);
	public Object getByPK(Object obj);
	Object edit(Object obj);
	Object lookUpCargoNature(Object ob);
	Object lookUpDestPort(Object ob);
	Object lookUpLoadPort(Object ob);
	Object lookUpVesselType(Object ob);
	Object lookUpPcpllpc(Object ob);
	Object lookUpPcpl(Object ob);
	Object lookUpLastPortCalled(Object ob);
	Object lookUpPortOfArrival(Object ob);
	Object lookUpShippingAgent(Object ob);
	Object populatePortOfArrivalLookup(Object obj);
	Object lookUpCargo(Object ob);
	Object filteredShow(Object ob);
	Object  populateVCNLookup(Object ob);
}
