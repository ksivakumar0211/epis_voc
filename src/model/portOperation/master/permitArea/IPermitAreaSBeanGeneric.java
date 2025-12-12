package model.portOperation.master.permitArea;

import model.util.IGenericSBean;

public interface IPermitAreaSBeanGeneric extends IGenericSBean {

	public Object populateZoneLookup(Object obj);

	public Object populateLocationLookup(Object obj);

	public Object showForAdd(Object obj);
}
