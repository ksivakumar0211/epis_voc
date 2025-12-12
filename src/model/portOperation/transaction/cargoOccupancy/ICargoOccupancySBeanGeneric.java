package model.portOperation.transaction.cargoOccupancy;

import java.util.ArrayList;
import java.util.Hashtable;

import model.util.IGenericSBean;

public interface ICargoOccupancySBeanGeneric  extends IGenericSBean {
	
	public Object lookupStorageOrderHeader(Object ob);
	public Object lookupWareHouseTypeHeader(Object ob);
	public Object lookupUomHeader(Object ob);
	public Object lookupPackageTypeHeader(Object ob);
	public Object lookupCurrentStorePositionDetail(Object ob);
	public Object lookupPreviousStorePositionDetail(Object ob);
	public Object lookupUomDetail(Object ob);
	public Object lookupEquipmentType(Object ob);
	public Object lookupReason(Object ob);
	public Object lookupUomEquipmentDetail(Object ob);
	public Object deletePositionDetail(Object ob);
	public Object deleteEquipmentDetail(Object ob);
	public Object filteredShow(Object ob);
	public Object lookupAreaUom(Object ob);
	public Object lookupLengthUom(Object ob);
	public Object lookupOperator(Object ob);
	public Object lookupResourceIndent(Object ob);
	public Object lookUpLicence(Object ob);
	public Object lookUpReason(Object ob);
}
