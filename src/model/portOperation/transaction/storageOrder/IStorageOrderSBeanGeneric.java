package model.portOperation.transaction.storageOrder;

import java.util.ArrayList;
import java.util.Hashtable;

import model.util.IGenericSBean;

public interface IStorageOrderSBeanGeneric extends IGenericSBean {
	
	public Object lookupVCN(Object obj);

	public Object lookupParty(Object obj);
	
	public Object lookupIaEaNo(Object obj);

	public Object lookupLogSheet(Object obj);
	
	public Object lookupGatePass(Object obj);
	
	public Object lookupUom(Object obj);
	
	public Object lookupDemurrageInvoiceReference(Object obj);
	
	public Object lookupForUnclaimed(Object obj);
	
	public Object showForAdd(Object obj);
	
	public Object filteredShow(Object obj);

	public Object lookupAllotmentOrder(Object obj);
	
}
