package model.portOperation.transaction.assessment;

import model.util.IGenericSBean;

public interface IPortAssessmentSBeanGeneric extends IGenericSBean {

	public Object deleteAssessmentDetail(Object ob);
	public Object lookUpApplicationNo(Object ob);
	public Object lookUpLocationType(Object ob);
	public Object lookUpCargoContainerType(Object ob);
	public Object lookUpPaymentMode(Object ob);
	public Object lookUpBillToParty(Object ob);
	public Object filteredShow(Object ob);
	
}
