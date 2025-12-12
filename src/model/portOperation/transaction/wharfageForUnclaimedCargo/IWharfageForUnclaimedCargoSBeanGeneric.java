package model.portOperation.transaction.wharfageForUnclaimedCargo;

import model.util.IGenericSBean;

public interface IWharfageForUnclaimedCargoSBeanGeneric extends IGenericSBean{
	public Object filteredShow(Object obj);
	public Object lookUpApplicationNo();
	public Object lookUpLocationType(Object ob);
	public Object lookUpCargoContainerType(Object ob);
	public Object lookUpPaymentMode(Object ob);
	public Object lookUpBillToParty(Object ob);
	public Object deleteAssessmentDetail(Object ob);
}
