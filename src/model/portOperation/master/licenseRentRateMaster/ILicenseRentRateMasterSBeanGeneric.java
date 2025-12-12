package model.portOperation.master.licenseRentRateMaster;

import model.util.IGenericSBean;

public interface ILicenseRentRateMasterSBeanGeneric extends IGenericSBean
{
	public Object showForAdd(Object obj);
	public Object populateLocationLookup(Object obj);
	public Object populateUOMLookup(Object obj);
	public Object populateUOMTimeLookup(Object obj);
	public Object checkValidFromDtAdd(Object obj);
	public Object checkValidFromDtEdit(Object obj);
	public Object populateZoneLookup(Object obj);
}
