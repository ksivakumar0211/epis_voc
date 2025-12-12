package model.equipment.transaction.logsheetEquipmentUsage;

import model.util.IGenericSBean;

public interface ILogsheetEquipmentDetailSBeanGeneric extends IGenericSBean  {
	
	public Object populateallocatedEquipmentLookup();
	public Object populateReasonDescLookup(); 
	public Object populateUOMLookup(); 
	public Object filteredShow(Object obj);

}
