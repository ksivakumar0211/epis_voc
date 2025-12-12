package model.vessel.transaction.changeETD;

import model.util.IGenericSBean;

public interface IChangeETDSBeanGeneric extends IGenericSBean{
	
	
	public Object getAllActiveVesselNumber(Object ob);
	public Object getEditRecordByPK(String vesselNumber);
	public Object getPreviousRecordByVcnAndAmendment(String vcn,String amn);
	public Object getPreviousRecordByVcnForShowGrid(String vcn);
	public Object updateETD(Object obj);
	public Object getRecordByCalInvAndMaxAmandmentNumber(String calinv);
//	public Object populateAgentCodeLookUp(Object obj);
	public Object filteredShow(Object obj);

	

}
