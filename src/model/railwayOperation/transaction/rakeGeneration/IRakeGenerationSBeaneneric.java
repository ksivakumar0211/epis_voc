package model.railwayOperation.transaction.rakeGeneration;


import model.util.IGenericSBean;

public interface IRakeGenerationSBeaneneric extends IGenericSBean {

	Object deleteWagon(Object ob);
	
	Object deleteVessel(Object ob);
	
	Object lookUpConsignee(Object ob);;

	Object lookUpConsignor(Object ob);

	Object lookUpCargo(Object ob);

	Object lookUpCargoType(Object ob);

	Object lookUpOwingRailway(Object ob);

	Object lookUpWagonType(Object ob);

	Object lookUpLocoIndentNo(Object ob);

	Object lookUpSourceStation(Object ob);

	Object lookUpAgent(Object ob);

	Object filteredShow(Object obj);

	Object lookUpForVslDtl(Object ob);
	
	Object lookUpAsstBillNo(Object ob);
	
	String lookUPAgent(String[] params);
	
	String lookUPSourceStation(String[] params);
	
	 String lookUPConsignee(String[] params);

	

}
