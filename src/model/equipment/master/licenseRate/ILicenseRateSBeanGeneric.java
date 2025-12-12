package model.equipment.master.licenseRate;

import model.util.IGenericSBean;

public interface ILicenseRateSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
//	public Object getEquipmentType();
//	public Object getVehicleType();
	public Object populateUOMLookup();
	public Object populateRefTypeLookup(String equipVehicleFlag);
	public String populateRefTypeLookup(String equipVehicleFlag,String refTypeCd);
	

}
