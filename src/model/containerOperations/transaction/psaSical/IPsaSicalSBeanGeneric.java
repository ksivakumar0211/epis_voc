package model.containerOperations.transaction.psaSical;

import model.util.IGenericSBean;


public interface IPsaSicalSBeanGeneric extends IGenericSBean{
	
	public Object getVCN(String agentCode);
	public Object filteredShow(Object obj);
	
}
