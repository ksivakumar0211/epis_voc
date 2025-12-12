package model.portOperation.master.wharfageRateMaster;

import model.util.IGenericSBean;

public interface IWharfageRateMasterSBeanGeneric extends IGenericSBean
{
	public Object showForAdd(Object obj);
	public Object populateCargoLookup(Object obj);
	public Object populateUOMLookup(Object obj);
	public Object checkValidFromDtAdd(Object obj);
	public Object checkValidFromDtEdit(Object obj);
	
	Object populateZoneLookUp(Object obj);
}
