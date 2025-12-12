package model.containerOperations.transaction.containerMovement;



import model.util.IGenericSBean;

public interface IContainerMovementSBeanGeneric  extends IGenericSBean {

	Object showForAdd(Object obj);

	Object filteredShow(Object obj);

	Object lookupToLocation(Object obj);

	Object lookupFromLocation(Object obj);

	Object lookupVslNo(Object obj);

	Object lookupAgent(Object obj);

	Object lookupPort(Object obj);

	Object lookupCargo(Object obj);

	public Boolean chkForExsistingContainerNo(Object ob);

//	Object getByContainerNo(Object obj);

	Object lookupLine(Object obj);
	
	Object validateContainer(Object ob);
	Object lookupContainer(Object obj);
}
