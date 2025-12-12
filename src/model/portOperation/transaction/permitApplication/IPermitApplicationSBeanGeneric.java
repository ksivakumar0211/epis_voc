package model.portOperation.transaction.permitApplication;

import model.util.IGenericSBean;

public interface IPermitApplicationSBeanGeneric extends IGenericSBean 
{
	public Object filteredShow(Object obj);
	public Object populatePermitCategoryLookup(Object obj);
	public Object populatePermitTypeIDLookup(Object obj);
	public Object populateOperationCodeLookup(Object obj);
	public Object populateVehicleTypeLookup(Object obj);
	public Object populateIDProofTypeLookup(Object obj);
	public Object populatePartyCodeLookup(Object obj);
	public Object populatePermitAreaLookup(Object obj);
	public Boolean checkApplNoForAdd(Object obj);
}
