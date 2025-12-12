package model.portOperation.transaction.trafficIncentiveGeneration;

import model.util.IGenericSBean;

public interface ITrafficIncentiveGenerationSBeanGeneric extends IGenericSBean {
	
	//public Object generateIncentive(Object obj);//Commented by Ananya as per new procedure two parameters are required to pass
	
	//public Object generateIncentive(Object ob,Object ob1); //Ananya Commented
	public Object confirm(Object obj);
	public Object processIncentive(Object ob,Object ob1);
}
