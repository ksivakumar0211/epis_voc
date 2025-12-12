package model.vessel.master.berthingPriority;

import model.util.IGenericSBean;

public interface IBerthingPrioritySBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object obj);
	
	public Object lookUpVesselType(Object obj);
	
	public Object lookUpLocationName(Object obj);
}
