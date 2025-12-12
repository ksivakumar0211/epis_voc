package model.railwayOperation.transaction.railReceipt;

import model.util.IGenericSBean;

public interface IRailReceiptSBeanGeneric extends IGenericSBean{
	public Object lookupOwingRailway(Object obj);
	public Object filteredShow(Object ob);
	public Object lookupAgent(Object obj);
	public Object lookupWagonType(Object obj);
	public Object lookupStation(Object obj);
	public Object lookUpConsignor(Object obj);
	public Object lookUpConsignee(Object obj);
	public Object lookUpCargoCode(Object obj);
	public Object lookUpCargoType(Object obj);
	Object deleteWagon(Object ob);
	String getLOV(String lovName, String param);
	Object lookUpRakeNo(Object ob);
	public String lookUPAgent(String[] params);
	public String lookUPFromStation(String[] params);
	public String lookUPToStation(String[] params);
}
