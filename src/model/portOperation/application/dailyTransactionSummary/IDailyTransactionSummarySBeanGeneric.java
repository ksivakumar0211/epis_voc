package model.portOperation.application.dailyTransactionSummary;

import model.util.IGenericSBean;

public interface IDailyTransactionSummarySBeanGeneric extends IGenericSBean  {

	public Object lookUpPortCode(Object ob);
	public Object lookUpVcn(Object ob);
	public Object lookUpPartyCode(Object ob);
	public Object upload(Object ob);
	public Object filteredShow(Object ob);
	
}
