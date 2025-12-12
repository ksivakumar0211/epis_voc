package model.containerOperations.transaction.advancedContainers;

import model.util.IGenericSBean;


public interface IAdvancedContainersSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object getAllEms();
	public Object filteredShow(String[] columnsName, String[] columnsValue);
	public Object lookupAgent(Object obj);
	public Object getAllLocationMaster();
}
