package model.rsm.transaction.dgNonApproval;

import model.util.IGenericSBean;

public interface IDGNonApprovalSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object getByValuesDGNonApprovalEBean(Object obj);
	public Object getByValuesDGShiftingEBean(Object obj);
	public Object addOrUpdate(Object obj);
	public Object filteredShow(String[] columnsName, String[] columnsValue);
}
