package model.chlp.transaction.paymentClearance;

public interface ICHDPaymentClearanceSBeanGeneric {
	public Object show(Object obj);
	public Object getByPK(Object obj);
	public Object edit(Object obj);
	public Object filteredShow(Object obj);
	public Object getByCFSNo(String cfsNo);
	public Object getByRefundNo(String refundNo) ;
	public Object editRefund(Object obj);
}
