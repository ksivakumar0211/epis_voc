package model.rsm.transaction.dgNotification;

import model.util.IGenericSBean;

public interface IDGNotificationSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object getByValues(Object obj);
	public Object getAllLocationMaster();
	public Object filteredShow(String[] columnsName, String[] columnsValue);
}
