package model.cargoOperation.transaction.rentalOccupancy;

import java.util.ArrayList;
import java.util.Hashtable;

import model.util.IGenericSBean;

public interface IRentalOccupancySBeanGeneric extends IGenericSBean{

	Object filteredShow(Object obj);

	Object deleteDetail(Object ob);

	Object calculateArea(RentalOccupancyDetEBean detailBean);

	Object lookupAllotmentNo(Object ob);

	Object lookupWareHouse(Object ob);

	String lookupAutoAllotmentNo(String[] params);
	
	Object checkBayFrom(Object ob);
	Object checkBayTo(Object ob);

	Object lookupAllotmentNoForReport(Object ob);
	Object lookupAllotmentNoForReportTransitBasis(Object ob);
	
	
}
