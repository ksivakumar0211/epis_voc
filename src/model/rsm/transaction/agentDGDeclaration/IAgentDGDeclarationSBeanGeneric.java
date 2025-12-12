package model.rsm.transaction.agentDGDeclaration;

import model.util.IGenericSBean;


public interface IAgentDGDeclarationSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object filteredShow(String[] columnsName, String[] columnsValue);
	public Object populateVCNLookup();
}
