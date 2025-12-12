package model.portOperation.transaction.miscellaneousAssessment;

import model.util.IGenericSBean;

public interface IMiscellaneousAssessmentSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object obj);

	public Object filteredShow(Object obj);

	public Object populateBillToPartyLookup(Object obj);

	public Object populatePaymentModeLookup(Object obj);

	public Object populateGLCodeLookup(Object obj);
}
