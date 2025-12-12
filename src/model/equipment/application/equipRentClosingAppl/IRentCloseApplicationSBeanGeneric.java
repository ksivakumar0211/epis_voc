package model.equipment.application.equipRentClosingAppl;

import model.util.IGenericSBean;

public interface IRentCloseApplicationSBeanGeneric extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	public Object populateAgentLookup();
	public Object populateRentOrderNoLookup(String userId);
	public Object filteredShow(Object obj);
	public Object filteredShowAplApproval(Object obj);
	public Object filteredShowRentClose(Object obj);

}
