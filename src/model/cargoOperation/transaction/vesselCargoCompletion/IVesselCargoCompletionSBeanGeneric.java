package model.cargoOperation.transaction.vesselCargoCompletion;

import model.util.IGenericSBean;

public interface IVesselCargoCompletionSBeanGeneric  extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	public Object delete(Object obj);
	public Object filteredShow(Object obj);
	//public Object lookupService(Object obj);
	public Object lookUpVesselNo(Object obj);
	String lookUpAutoVesselNo(String[] params);

}
