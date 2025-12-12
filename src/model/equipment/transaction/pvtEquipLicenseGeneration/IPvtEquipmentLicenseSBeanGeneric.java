package model.equipment.transaction.pvtEquipLicenseGeneration;

import model.util.IGenericSBean;

public interface IPvtEquipmentLicenseSBeanGeneric extends IGenericSBean{
	
	public Object showForAdd(Object obj);
	public Object populateAgentLookup();
	public Object populateEquipmentTypeLookup();	
	public Object filteredShow(Object obj);
	public Object populatePvtEquipLicenseAssmInfoLookup();

}
