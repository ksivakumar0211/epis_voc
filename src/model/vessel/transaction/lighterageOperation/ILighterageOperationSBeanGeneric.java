package model.vessel.transaction.lighterageOperation;

import model.util.IGenericSBean;

public interface ILighterageOperationSBeanGeneric extends IGenericSBean{
	
	
public Object 	getAllActiveVesselNumber(Object ob);
public Object 	getAllActiveBargeNumber(Object ob);
public Object 	lookupCargo();
public Object filteredShow(Object obj);
public Object getHeaderByPk(String pk);
public Object getDetailByPk(String vesselNo,String slNo);
public Object deleteByPk(String vesselNo,String slNo);
public int getMaxSerialNoByVesselNumber(String vesselNo);

	

}
