package model.vessel.transaction.actualShifting;

import model.util.IGenericSBean;

public interface IActualShiftingSBeanGeneric  extends IGenericSBean {
	
	public Object lookupVslNo(Object obj);
	public Object filteredShow(Object obj);
	public Object deleteActualShiftingDtl(Object obj);
	public Object fromLocation(Object obj);
	public Object toLocation(Object obj);
	public Object lookuprefVslNo(Object obj);
	public int getMaxShiftingSrlNo(String vesselNo);
	public Object shiftingDtl(Object obj);
	public Object populateCargoDtl(Object ob);
	public Object getLastLocation(Object ob);
	public Object readOnlyDtl(Object ob);
}