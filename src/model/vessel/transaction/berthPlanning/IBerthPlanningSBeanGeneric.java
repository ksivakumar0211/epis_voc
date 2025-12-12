package model.vessel.transaction.berthPlanning;



import model.util.IGenericSBean;

public interface IBerthPlanningSBeanGeneric  extends IGenericSBean {
	
	public Object lookupVslNo(Object obj);
	public Object filteredShow(Object obj);
	public Object deleteBerthPlanningDtl(Object obj);
	public Object fromLocation(Object obj);
	public Object toLocation(Object obj);
	public Object populateCargoDtl(Object ob);
	public Object lookuprefVslNo(Object obj);
	public int getMaxBerthPlanningSrlNo(String vesselNo);
	public int getMaxShiftSrlNo(String vesselNo);
	
	

}
