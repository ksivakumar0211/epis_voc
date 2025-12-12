package model.chlp.transaction.paymentModeTransfer;

public interface ICHDPaymentModeTransferSBeanGeneric {
	public Object show(Object obj);
	public Object getByPK(Object obj);
	public Object edit(Object obj);
	public Object filteredShow(Object obj);
	public Object getByCFSNo(String cfsNo);
}
