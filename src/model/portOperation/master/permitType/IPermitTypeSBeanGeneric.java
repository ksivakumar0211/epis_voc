package model.portOperation.master.permitType;

import model.util.IGenericSBean;

public interface IPermitTypeSBeanGeneric extends IGenericSBean  {
	public Object showForAdd(Object obj);
	//Object delete(Object obj);
	Object filteredShow(Object obj);
	Boolean duplicatePermitDescription(Object ob);
}
