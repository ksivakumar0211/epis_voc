package model.portOperation.transaction.tollChargeEntryScreen;

import model.util.IGenericSBean;

public interface ITollChargeSBeanGeneric extends IGenericSBean{
	
	public Object populateTollCategoryLookup(Object obj);
	public Object populateTollTypeIdLookup(Object obj);
	public Object populateOperationCodeLookup(Object obj);
	public Object populateVehicleTypeLookup(Object obj);
	public Object populatePartyCodeLookup(Object obj);
	public Object populateTollAreaLookup(Object obj);
	
	public Object filteredShow(Object obj);
	
	public Object populatePermitNoLookup(Object obj);
	
	
	
	
}
