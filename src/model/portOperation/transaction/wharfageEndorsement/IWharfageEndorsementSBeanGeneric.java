package model.portOperation.transaction.wharfageEndorsement;

import model.util.IGenericSBean;

public interface IWharfageEndorsementSBeanGeneric extends IGenericSBean 
{
	public Object filteredShow(Object obj);
	
	public Object lookUpLocationType(Object ob);
	public Object lookUpCargoContainerType(Object ob);
	public Object lookUpPaymentMode(Object ob);
	public Object lookUpBillToParty(Object ob);
	public Object deleteAssessmentDetail(Object ob);
	//public Object confirm(Object ob);
	public Object lookUpVessel(Object ob);
	
	public Object lookUpApplicationNo(String params);
	
	// Added by Soumita on 02.05.2013 as per new spec sent by Subhabrata da
	public Object populateDetail(Object ob);

	public String lookUpAutoVessel(String[] params);

	public String lookUpAutoApplicationNo(String[] params);
}
