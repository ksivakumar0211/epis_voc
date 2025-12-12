package model.portOperation.transaction.weighmentAssessment;

import model.util.IGenericSBean;

public interface IWeighmentAssessmentSBeanGeneric  extends IGenericSBean
{
     public Object showForAdd(Object obj);
	 public Object filteredShow(Object obj);
	 public Object lookUpPaymentMode(Object ob);
	 public Object lookUpBillToParty(Object ob);
	 public Object lookUpApplicationNo(Object ob);
	 Object confirm(Object obj);
}
