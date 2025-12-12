package model.equipment.transaction.equipmentUsage;

import model.util.IGenericSBean;

public interface IEquipmentUsageSBeanGeneric  extends IGenericSBean {
	
	public Object populateEquipmentDetailsLookup(String eqType);
	public Object filteredShow(Object obj);
	public Object populateLocationDetailsLookup();

}
