package model.equipment.application.equipmentAllocation;

import model.util.IGenericSBean;

public interface IResourceEquipmentAllocationSBeanGeneric extends IGenericSBean {
	
	public Object populateEquipmentDetailsLookup();
	public Object filteredShow(Object obj);
	public Object populateLocationDetailsLookup();
	
	public Object populateEquipmentTypeMultiLookup(Object obj,Object Obj1);
}
