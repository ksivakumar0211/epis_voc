package model.cargoOperation.transaction.depositAccountPassCollection;

import model.util.IGenericSBean;

public interface IDepositAccountPassCollectionSBeanGeneric extends IGenericSBean{
	
	public Object showForAdd(Object obj);
	public Object filteredShow(Object obj);
	public Boolean checkForDuplicatePK(Object obj);
	public Object lookUpAgent(Object ob);
	public Object lookUpVesselName(Object ob);
	String lookUpAutoVesselName(String[] params);
	String lookupAutoAgent(String[] params);

}
