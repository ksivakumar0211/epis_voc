package model.equipment.application.equipmentRentApplication;

import model.util.IGenericSBean;

public interface IEquipmentRentApplicationSBeanGeneric extends IGenericSBean{
	
	public Object showForAdd(Object obj);
	public Object populateAgentLookup();
	public Object populateEquipmentTypeLookup();
	public Object filteredShow(Object obj);
	public Object filteredShowAplApproval(Object obj);

}
