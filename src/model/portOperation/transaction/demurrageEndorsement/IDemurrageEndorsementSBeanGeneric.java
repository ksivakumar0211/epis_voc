package model.portOperation.transaction.demurrageEndorsement;

import model.util.IGenericSBean;

public interface IDemurrageEndorsementSBeanGeneric extends IGenericSBean{

	Object lookUpApplicationNo(Object ob);

	Object lookUpBillToParty(Object ob);

	Object lookUpLocationType(Object ob);

	Object filteredShow(Object ob);

	Object lookUpPaymentMode(Object ob);

	Object deleteAssessmentDetail(Object ob);

	Object lookUpCargoContainerType(Object ob);
	
	public String getBillNo();
	
	//Object confirm(Object ob);
	
	// Added by Soumita on 20.05.2013 as per new spec sent by Subhabrata da
		public Object populateDetail(Object ob);

		String lookUpAutoIaEaNo(String[] params);
}
