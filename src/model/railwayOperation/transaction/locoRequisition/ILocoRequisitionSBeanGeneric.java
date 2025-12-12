package model.railwayOperation.transaction.locoRequisition;

import model.util.IGenericSBean;

public interface ILocoRequisitionSBeanGeneric extends IGenericSBean{
	
	public Object showForAdd(Object obj);
	public Object lookupStationCode(Object obj);
	public Object lookupAgent(Object obj);
	public Object filteredShow(Object obj);
	public Object lookUpForVslDtl(Object ob);
	public Object lookUpCargo() ;
	Object lookUpIaEaNumnber(Object ob);
}
