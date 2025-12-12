package model.vessel.transaction.backLoading;

import java.util.Map;

import model.util.IGenericSBean;

public interface IBackLoadingSBeanGeneric extends IGenericSBean {
	
	public Object lookUpVesselNumber(Object obj);
	public Object filteredShow(Object obj);
	public Object lookUpAgent(Object obj);
	public Object lookUpCargo(Object obj);
	public Object lookUpSVAgent(Object obj);
	public Object lookUpCargoOriginCountry(Object obj);
	public String lookUpTranshipment(Map<?,?> param);
	public String lookUpCargoDestination(Map<?,?> param);
	public Object allTransientfieldValue(Object obj);
	public String LookUpTranshipment(String[] params);
	public String LookUpCargoDestination(String[] params);
	
}
