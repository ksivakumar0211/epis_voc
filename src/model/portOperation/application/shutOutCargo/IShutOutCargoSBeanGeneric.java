package model.portOperation.application.shutOutCargo;

import model.util.IGenericSBean;

public interface IShutOutCargoSBeanGeneric  extends IGenericSBean {
	public Object deleteDetail(Object ob);
	public Object upload(Object ob);
	public Object filteredShow(Object ob);
	Object populateUomLookup(Object obj);
}
