package model.portOperation.transaction.rentVacationApproval;

import model.util.IGenericSBean;

public interface IRentVacationApprovalSBeanGeneric extends IGenericSBean {
	
	/*public Object showForAdd(Object obj);*/
	public Object lookUpAllotMentOrder(Object ob);
	public Object filteredShow(Object ob);
	public Object getByViewPK(Object ob);
	

}
