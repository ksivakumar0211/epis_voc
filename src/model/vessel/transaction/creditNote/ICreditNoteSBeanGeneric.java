package model.vessel.transaction.creditNote;

import model.util.IGenericSBean;

public interface ICreditNoteSBeanGeneric extends IGenericSBean{

	public Object filteredShow(Object obj);
	public Object lookUpAgent(Object ob);
	public Object lookUpglcode(Object ob);
	public Object lookUpVesselNumber(Object ob);
	public Object getserviceTax(Object obj);
	public Object getVesselInfo(Object ob);
	public Object getAgentName(Object ob);
	public Object getGlDescription(Object ob);
	
}
