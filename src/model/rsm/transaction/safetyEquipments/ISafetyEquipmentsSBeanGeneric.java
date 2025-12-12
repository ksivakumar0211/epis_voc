package model.rsm.transaction.safetyEquipments;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface ISafetyEquipmentsSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object getByValues(Object obj);
	public ArrayList<Object> getEquipmentRequiredByValues(Object obj);
	public Object filteredShow(String[] columnsName, String[] columnsValue);
	
	// Added By Ayan
	public Object lookUpLocation(Object obj);
	public Object lookUpVcn(Object obj);
	public Object lookUpUnNo(Object obj);
	public Object lookUpEquipmentType(Object obj);
	// Added By Ayan
	
}
