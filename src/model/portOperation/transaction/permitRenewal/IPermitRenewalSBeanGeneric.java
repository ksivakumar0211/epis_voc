package model.portOperation.transaction.permitRenewal;

import model.util.IGenericSBean;

public interface IPermitRenewalSBeanGeneric extends IGenericSBean 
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
	public Object checkValidFromDt();
}
