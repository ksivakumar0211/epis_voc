package model.portOperation.application.outOfCharge;

import model.util.IGenericSBean;

public interface IOutOfChargeSBeanGeneric extends IGenericSBean 
{
	public Boolean checkOOCNoForAdd(Object obj);
	public Boolean checkOOCNoForEdit(Object obj);
	public Object populateCHACodeLookup(Object obj);
	public Object populateIECodeLookup(Object obj);
	public Object populateHSSIECodeLookup(Object obj);
	public Object populateUOMLookup(Object obj);
	public Object filteredShow(Object obj);
	public Object upload(Object obj);
}
