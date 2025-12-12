package model.vessel.transaction.vesselVacating;

import model.util.IGenericSBean;

public interface IVesselVacatingSBeanGeneric  extends IGenericSBean {
	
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
	public Object readOnlyDtl(Object ob); // Endorsed vessel no should be readonly : Priyanka Added as per instruction of Suvashis da @ 19.04.2013 //
}