package model.cargoOperation.transaction.gatepassLicense;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface IGatepassLicenseSBeanGeneric extends IGenericSBean  {

	public Object showForAdd(Object obj);
	public Object delete(Object obj);
	public Object filteredShow(Object obj);
	//public Object lookUpVesselNo(Object obj);
	public Object lookUpAgentCd(Object obj);
	public Object lookUpRateCd(Object obj);
	public Object serviceTaxAmount(String amount);
	String vehicleNoCheck(Object obj);
	String lookupRate(String[] params);
	String lookupAgent(String[] params);


}
