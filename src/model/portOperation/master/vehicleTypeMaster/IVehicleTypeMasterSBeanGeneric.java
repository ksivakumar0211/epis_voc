package model.portOperation.master.vehicleTypeMaster;

import model.util.IGenericSBean;

public interface IVehicleTypeMasterSBeanGeneric extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	public Object lookUpUomCd(Object obj);
	//public Object upload(Object ob);
	public Boolean checkUnique(Object ob);

}
