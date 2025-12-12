package model.railwayOperation.transaction.paymentClearance;

public interface IPaymentClearanceSBeanGeneric {
	public Object show(Object obj);
	public Object getByPK(Object obj);
	public Object edit(Object obj);
	public Object filteredShow(Object obj);
	public Object getByCFSNo(String cfsNo);
	public Object getByRefundNo(String refundNo) ;
	public Object editRefund(Object obj);
	public Boolean checkpaymentClearTimeLimit(Object obj);
	
}
