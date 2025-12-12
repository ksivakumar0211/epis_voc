package model.portOperation.master.exemption;

import model.util.IGenericSBean;

public interface IExemptionSBeanGeneric extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	public Object delete(Object obj);
	public Object filteredShow(Object obj);
	public Object lookupService(Object obj);

}
