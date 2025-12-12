package model.equipment.master.equipmentRentRate;

import model.util.IGenericSBean;

public interface IEquipmentRentRateSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Object populateUOMLookup();
	public Object populateRefTypeLookup(String equipVehicleFlag);
	public String populateRefTypeLookup(String equipVehicleFlag,String refTypeCd);

}
