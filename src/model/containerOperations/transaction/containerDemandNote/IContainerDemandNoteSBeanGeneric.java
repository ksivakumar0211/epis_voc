package model.containerOperations.transaction.containerDemandNote;



import model.util.IGenericSBean;

public interface IContainerDemandNoteSBeanGeneric  extends IGenericSBean {

	Object process(Object obj);

	Object dtlShow(Object obj);

	Object filteredShow(Object obj);

	Object confirm(Object obj);
	
	Object rollback(Object obj);
	
	Object validate(Object obj);
	
	Object getLatestProcessedFirtNight(Object obj);

}
