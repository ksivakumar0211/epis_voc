package model.equipment.transaction.pvtEquipUsageDetails;

import model.util.IGenericSBean;

public interface IEquipmentInOutActivitySBeanGeneric extends IGenericSBean{
	
	public Object filteredShow(Object obj);	
	public Object populateLocationLookup();

}
