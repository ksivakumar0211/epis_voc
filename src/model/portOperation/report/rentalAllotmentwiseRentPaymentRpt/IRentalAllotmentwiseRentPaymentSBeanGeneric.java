package model.portOperation.report.rentalAllotmentwiseRentPaymentRpt;

import model.util.IGenericSBean;

public interface IRentalAllotmentwiseRentPaymentSBeanGeneric extends IGenericSBean{
		
	Object lookupAllotmentNoForGroundRent (Object obj);
	Object lookupAllotmentNoForMarshaling (Object obj);
	//Object add(Object obj);
	public Object populateLocationLookup();
	
}
