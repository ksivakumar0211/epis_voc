package model.railwayOperation.transaction.rakeDeparture;


import model.util.IGenericSBean;

public interface IRakeDepartureSBeanGeneric extends IGenericSBean {

	public Object filteredShow(Object obj);
	public Object deleteVessel(Object obj);
	public Object lookupRakeNo(Object obj);
	public Object lookupWagonNo(Object obj);
	public Object lookupAgent(Object obj);
	public Object lokupConsignor(Object obj);
	public Object lookupConsignee(Object obj);
	public Object lookupCargoType(Object obj);
	public Object lookupCargo(Object obj);
	public Object lookupVesselNo(Object obj);
	public Object deleteRakeDeparture(Object obj);
	public Object lookUpGatePassNo(Object obj);
}
