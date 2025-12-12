package model.chlp.transaction.ediGeneration;

import model.util.IGenericSBean;

public interface ICHDEdiGenSBeanGeneric extends IGenericSBean {
	
	public Object filteredShow(Object obj);
	
	public Object getByCFSNo(String cfsNo);
	
	public Object getByRefundNo(String refundNo);
	
	public Object getObjectForEDI(String cfs_or_refund_no);

}
