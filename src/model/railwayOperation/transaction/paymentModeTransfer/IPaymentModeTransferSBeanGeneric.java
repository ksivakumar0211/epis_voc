package model.railwayOperation.transaction.paymentModeTransfer;

public interface IPaymentModeTransferSBeanGeneric {
	public Object show(Object obj);
	public Object getByPK(Object obj);
	public Object edit(Object obj);
	public Object filteredShow(Object obj);
	public Object getByCFSNo(String cfsNo);
	public Object editPCStoCHDD(Object obj);
}
