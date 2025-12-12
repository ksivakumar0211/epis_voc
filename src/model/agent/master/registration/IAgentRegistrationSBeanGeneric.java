package model.agent.master.registration;

import model.util.IGenericSBean;

public interface IAgentRegistrationSBeanGeneric extends IGenericSBean{
		
	//public Object showForAdd(Object obj);
	public Object filteredShow(Object obj);
	
	public Object getAgentCategory();
}
