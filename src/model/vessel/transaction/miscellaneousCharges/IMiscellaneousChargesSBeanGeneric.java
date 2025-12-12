package model.vessel.transaction.miscellaneousCharges;

import model.util.IGenericSBean;

public interface IMiscellaneousChargesSBeanGeneric extends IGenericSBean {
	
	public Object filteredShow(Object obj);
	public Object lookUpVesselNumber(Object obj);
	public Object getServiceDescription(Object obj);
	public Object lookUpService(Object obj);
	public Object getVesselNameAndMTMVFlagAgent(Object obj) ;
	public Object getserviceTax(Object obj);
	public Object lookUpAgent(Object obj);
	public Object lookUpIncomeCd(Object obj);

}
