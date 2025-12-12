package model.railwayOperation.transaction.refund;

import model.util.IGenericSBean;

public interface IRailRefundSBeanGeneric  extends IGenericSBean {
	
	Object deleteDtl(Object ob);
	
	Object filteredShow(Object obj);

	Object lookUpForVslDtl(Object ob);
	
	Object lookupEndorsment(Object ob);

	Object populateEndorsementDtl(Object ob);

}
