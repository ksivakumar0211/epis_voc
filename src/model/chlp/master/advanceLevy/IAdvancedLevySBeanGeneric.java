package model.chlp.master.advanceLevy;

import model.util.IGenericSBean;

public interface IAdvancedLevySBeanGeneric extends IGenericSBean {
	public Object lookUpCargo(Object ob);
	public Object lookUpUom(Object ob);
	public Object showForAdd(Object ob);
	public Object lookupCargoOperationType(Object ob);
}
