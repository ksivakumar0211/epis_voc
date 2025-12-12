package model.railwayOperation.transaction.mapRakeWithRR;

import model.util.IGenericSBean;

public interface IRRwagonRecvSBeanGeneric  extends IGenericSBean{

	public Object filteredShow(Object obj);
	public Object lookUpRR(Object obj);
	public Object lookUpRake(Object obj);
	public Object lookUpAgent(Object obj);
	public Object showForAdd(Object obj);
	
	

}
