package model.vessel.transaction.vesselAllowBerthProg;

import model.util.IGenericSBean;

public interface IVesselAllowBerthProgSBeanGeneric  extends IGenericSBean {
	
	public Object lookupVslNo(Object obj);
	public Object filteredShow(Object obj);
	public Object populateCargoDtl(Object ob);
}
