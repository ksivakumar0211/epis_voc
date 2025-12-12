package model.portOperation.transaction.rentalEndorsement;

import model.util.IGenericSBean;

public interface IRentalEndorsementSBeanGeneric extends IGenericSBean{

	Object deleteAssessmentDetail(Object ob);

	Object lookUpApplicationNo(Object ob);

	Object lookUpBillToParty(Object ob);

	Object lookUpLocationType(Object ob);

	Object lookUpCargoContainerType(Object ob);

	Object lookUpPaymentMode(Object ob);

	Object filteredShow(Object ob);

	String getBillNo();
	
	//Object confirm(Object ob);
	
	Object populateDetail(Object ob);
	
	Object lookUpAllotmentOrderNo(Object ob);
	
	public String lookUpAutoAllotmentOrderNo(String[] params);

}
