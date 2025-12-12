package model.containerOperations.transaction.cfsGeneration;



import model.util.IGenericSBean;

public interface ICFSGenerationSBeanGeneric extends IGenericSBean 
{
	public Object lookUpDemandNote(Object ob);
	public Object filteredShow(Object ob);
	public Object getPenaltyAmount(Object ob);
	// Added by Soumita on 20.06.2013 as instructed by Subhabrata Da 
	public Object getPenaltyPercent();
	public String lookUpAutoDemandNote(String[] params);
}
