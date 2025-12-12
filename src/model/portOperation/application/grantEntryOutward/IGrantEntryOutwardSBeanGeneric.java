package model.portOperation.application.grantEntryOutward;

import java.util.ArrayList;
import java.util.Hashtable;

import model.util.IGenericSBean;

public interface IGrantEntryOutwardSBeanGeneric  extends IGenericSBean{
	
	public Object showForAdd(Object obj);
	public Object upload(Object ob);
	public Object filteredShow(Object ob);
	Object populateShippingAgentLookUp(Object obj);

}
