package model.cargoOperation.transaction.depositAccount;

import model.util.IGenericSBean;

public interface IDepositAccountSBeanGeneric extends IGenericSBean{
	
	public Object showForAdd(Object obj);
	public Object filteredShow(Object obj);
	public Boolean checkForDuplicatePK(Object obj);
	public Object lookUpAgent(Object ob);
	public Object lookUpVesselName(Object ob);
	
	String lookupAutoAgent(String[] params);
	
	String lookupAutoVesselName(String[] params);
}
