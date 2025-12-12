package model.railwayOperation.transaction.pcsPdAccount;

public interface IPcsPdAccountSBeanGeneric {
	public Object show(Object obj);
	public Object getByPK(Object obj);
	public Object getByCFSNo(String obj);
	Object edit(Object obj);
	public Object filteredShow(Object obj);
}
