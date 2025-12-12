package model.vessel.master.servUomMap;

import model.util.IGenericSBean;

public interface IServiceUomMapSBeanGeneric extends IGenericSBean{
	
	public Object showForAdd(Object obj);
	public Object getAllUMOList();
	public Object getAllUMOListByServiceCd(String serviceCd);
	public Object getAllActiveServiceType();
	
}
