package model.cargoOperation.transaction.agentGatepassCollection;

import model.util.IGenericSBean;

public interface IAgentGatepassLicenseSBeanGeneric extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	public Object delete(Object obj);
	public Object filteredShow(Object obj);
	
	public float getDepositBalanceAmount(String str);
}
