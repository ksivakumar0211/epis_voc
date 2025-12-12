package model.cargoOperation.transaction.iaEaClosure;

import model.util.IGenericSBean;

public interface IIaEaClosureSBeanGeneric  extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	public Object delete(Object obj);
	public Object filteredShow(Object obj);
	public Object lookUpVesselNo(Object obj);
	public Object populateAddDtl(Object ob);
	public Object readOnlyDtl(Object ob);
	public Object deleteDtl(Object ob);
	
	String lookUpAutoVesselNo(String[] params); //Priyanka Starts as per instruction of Suman da @ 17.05.2013//
	public Object getConvertedQuantity(Object ob);
	
	Object batchEndorse(Object ob);
	public Object populateEditDtl(Object ob);
	
	public Object getGridDetail(Object ob);
	
}
