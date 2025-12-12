package model.railwayOperation.transaction.endorsement;

import model.util.IGenericSBean;

public interface IEndorsementRailSBeanGeneric extends IGenericSBean {
	
	Object deleteDtl(Object ob);
	
	Object lookUpAsstBillNo(Object ob);;

	Object filteredShow(Object obj);

	Object populateAssesmentDtl(Object ob);

	Object lookUpAgent(Object ob);
	
	Object lookUpVslNo(Object ob);
	
	public String lookUPAgent(String[] params);

}
