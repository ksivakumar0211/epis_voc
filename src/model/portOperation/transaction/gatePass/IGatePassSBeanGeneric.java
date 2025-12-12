package model.portOperation.transaction.gatePass;

import model.util.IGenericSBean;

public interface IGatePassSBeanGeneric extends IGenericSBean{
	
	
	public Object showForAdd(Object obj);
	public Object filteredShow(Object obj);
	public Object populateVehicleTypeLookup(Object obj);
	public Object populateGatePassCategoryLookup(Object obj);
	
	/* Following code has been modified by Prosenjit. */
	
	//public Object populateOperationCodeLookup(Object obj);	
	//public Object populatePartyCodeLookup(Object obj);
	//public Object populateGatePassAreaIdLookup(Object obj);
		
	Object populateValidityPassLookup(Object obj);
	Object populateCheckpostLookup(Object obj);

}
