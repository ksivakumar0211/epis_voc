package model.portOperation.transaction.rentRequisitionApproval;

import model.util.IGenericSBean;

//public interface IRentRequisitionApprovalSBeanGeneric extends IGenericSBean {
public interface IRentRequisitionApprovalSBeanGeneric {
	
	//Look Up Methods Start
	public Object lookUpParty(Object ob);
	public Object lookUpService(Object ob);
	public Object lookUpCargoType(Object ob);
	public Object lookUpCargo(Object ob);
	public Object lookUpLocMaster(Object ob);
	public Object lookUpUom(Object ob);
	public Object lookUpRoute(Object ob);
	//Look Up Methods End
	
	public Object show(Object ob);
	public Object filteredShow(Object ob);
	public Object getByPK(Object obj);
	Object edit(Object obj);
	//public Object showForAdd(Object obj);
}
