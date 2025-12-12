package model.vessel.master.location;

import model.util.IGenericSBean;

public interface ILocationSBeanGeneric extends IGenericSBean {
	public Object lookUpPort(Object obj);
	public Object lookUpDept(Object obj);
	
}
