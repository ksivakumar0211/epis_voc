package model.containerOperations.transaction.containerModification;

import model.util.IGenericSBean;

public interface IContainerModificationSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object obj);
	public Object filteredShow(Object obj);
	public Boolean duplicateContainerNo(Object ob);
	public Object validateContainer(Object ob);
	public Object lookupVslNo(Object obj);
	public Object lookupAgent(Object obj);
	public Object lookupPort(Object obj);
	public Object lookupCargo(Object obj);
	public Object lookupFromLocation(Object obj);
	public Object lookupToLocation(Object obj);
	public Object lookupLine(Object obj);
	public Object generateChitNo(Object obj);

}
