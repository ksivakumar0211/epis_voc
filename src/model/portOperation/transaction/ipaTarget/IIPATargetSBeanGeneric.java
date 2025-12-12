package model.portOperation.transaction.ipaTarget;

import model.util.IGenericSBean;

public interface IIPATargetSBeanGeneric  extends IGenericSBean{

	Object showForAdd(Object obj);

	Object filteredShow(Object obj);
	
	public Object lookupCargoType(Object obj) ;
	
	public Boolean checkForDuplicateCompositePK(Object obj);
	
	
}
