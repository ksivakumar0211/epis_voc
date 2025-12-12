package model.vessel.transaction.pilotageIncentives;

import model.util.IGenericSBean;

public interface IPilotageIncentivesSBeanGeneric extends IGenericSBean{

	public Object filteredShow(Object obj);
	public Object procedure(Object obj);
	public Object lookupPilot(Object obj);
}
