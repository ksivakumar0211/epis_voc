package model.portOperation.transaction.unclaimedCargo;

import model.util.IGenericSBean;

public interface IUnclaimedCargoSBeanGeneric extends IGenericSBean {
	
	public Object lookupIaEaNo(Object obj);

	public Object lookupLogSheet(Object obj);
	
	public Object lookupCargoAdmission(Object obj);
	
	public Object lookupAgent(Object obj);
	
	public Object showForAdd(Object obj);
	
	public Object filteredShow(Object obj);
	
	public Object lookupVesselNo(Object obj);

}
