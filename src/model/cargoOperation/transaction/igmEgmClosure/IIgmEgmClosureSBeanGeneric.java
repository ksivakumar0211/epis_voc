package model.cargoOperation.transaction.igmEgmClosure;

import model.util.IGenericSBean;

public interface IIgmEgmClosureSBeanGeneric  extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	public Object delete(Object obj);
	public Object filteredShow(Object obj);
	public Object lookUpVesselNo(Object obj);

}
