package model.portOperation.transaction.cargoAllocation;

import model.util.IGenericSBean;

public interface ICargoAllocationSBeanGeneric  extends IGenericSBean {

	Object filteredShow(Object obj);
	Object[] getCargoDetail(String vessel_no, String cargo_cd, String purpose);
	String getStoreDetails(String vessel_no,  String cargo_cd, String from_date, String to_date);
	String insertPlan(String ia_ea_no, String item_no, String cargo_cd, String fromDate, String toDate, String data);
	
}
