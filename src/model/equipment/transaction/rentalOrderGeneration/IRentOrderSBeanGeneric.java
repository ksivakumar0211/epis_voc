package model.equipment.transaction.rentalOrderGeneration;

import model.util.IGenericSBean;

public interface IRentOrderSBeanGeneric extends IGenericSBean {	
	//public Object populateEquipmentTypeLookup();
    public Object populateEquipmentDetailsLookup(String equipId);
	public Object populateRentApplIdLookup();	
	public Object filteredShow(Object obj);
}
