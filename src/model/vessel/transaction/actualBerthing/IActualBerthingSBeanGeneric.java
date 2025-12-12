package model.vessel.transaction.actualBerthing;

import model.util.IGenericSBean;

public interface IActualBerthingSBeanGeneric  extends IGenericSBean {
	
	public Object lookupVslNo(Object obj);
	public Object filteredShow(Object obj);
	public Object deleteActualBerthingDtl(Object obj);
	public Object fromLocation(Object obj);
	public Object toLocation(Object obj);
    public Object populateCargoDtl(Object ob);
	public Object populateMovementPlanandCargoDtl(Object ob);
	public Object lookuprefVslNo(Object obj);
	public int getMaxShiftingSrlNo(String vesselNo);
	public Object readOnlyDtl(Object ob); // Endorsed vessel no should be readonly : Priyanka Added as per instruction of Suvashis da @ 19.04.2013 //
	
}

