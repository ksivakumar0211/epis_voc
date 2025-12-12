package model.equipment.master.equipmentUsageRate;

import model.util.IGenericSBean;

public interface IEquipmentUsageRateSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Object populateUOMLookup();
	public Object populateRefTypeLookup(String equipVehicleFlag);

}
