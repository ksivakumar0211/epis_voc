package model.cargoOperation.transaction.cargoOccupancyRentalArea;

import model.util.IGenericSBean;

public interface ICargoOccupancyRentalAreaSBeanGeneric extends IGenericSBean{
	
	public Object lookupStorageOrderHeader(Object ob);
	
	public Object lookupUomHeader(Object ob);
	
	public Object lookupPackageTypeHeader(Object ob);
	
	public Object lookupCurrentStorePositionDetail(Object ob);
	
	public Object lookupPreviousStorePositionDetail(Object ob);
	
	public Object deletePositionDetail(Object ob);
	
	public Object filteredShow(Object ob);
	
	public Object lookupAreaUom(Object ob);
	
	public Object lookupLengthUom(Object ob);

}
