package model.finance.transaction;

public interface IEdiGenSBeanGeneric {

	public Object show(Object obj);
	
	public Object filteredShow(Object obj);
	
	public Object getByCFSNo(String cfsNo);
	
	public Object getByRefundNo(String refundNo);
	
	public Object getObjectForEDI(String cfs_or_refund_no);
	
	public Object getObjectForManualEDI(String cfs_or_refund_no);
	
	/*********************************************************************
	   Added by Sumoy for Ticket no 8000001293 : Starts
	********************************************************************/
	
	public Object editManualEDIGen(Object obj);
	
	/*********************************************************************
	   Added by Sumoy for Ticket no 8000001293 : Ends
	********************************************************************/
	
	public Object getByPK(Object obj);
	
	public Object edit(Object obj) ;
}
