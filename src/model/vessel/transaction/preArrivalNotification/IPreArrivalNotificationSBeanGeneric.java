package model.vessel.transaction.preArrivalNotification;

import model.util.IGenericSBean;

public interface IPreArrivalNotificationSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object obj);

	public Object lookupVslNo(Object obj);

	public Object filteredShow(Object obj);
	public Object lookupVslClassification(Object obj);
	public Object lookupPIDoc(Object obj);
	public Object getValue(Object obj);
}
