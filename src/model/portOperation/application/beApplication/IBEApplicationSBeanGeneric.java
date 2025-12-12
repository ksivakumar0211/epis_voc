package model.portOperation.application.beApplication;

import java.util.ArrayList;
import java.util.Hashtable;
import model.util.IGenericSBean;

public interface IBEApplicationSBeanGeneric extends IGenericSBean{
	
	public Object populateCountryOfOriginLookup(Object obj);
	public Object populateUnitOfQuantityLookup(Object obj);
	public Object populateCHACodeLookup(Object obj);
	public Object populateIECodeLookup(Object obj);
	public Object deleteBEApplicationContainerDtl(Object obj);
	public Object deleteBEApplicationDtl(Object obj);
	public Boolean checkBLNo(Object obj);
	public Object upload(Object ob);
	public Object filteredShow(Object ob);
	

	
}
