package model.vessel.transaction.vesselConversion;

import model.util.IGenericSBean;

public interface IVesselConversionSBeanGeneric extends IGenericSBean {
	

	public Object getAllActiveVesselNumber();
	public Object getEditRecordByPK(String vesselNumber);
	public Object getPreviousRecordByVcnAndAmendment(String vcn,String amn);
	public Object getPreviousRecordByVcnForShowGrid(String vcn);
	public Object updateVesselConversion(Object obj);
	public Object getRecordByCalInvAndMaxAmandmentNumber(String calinv);
	public Object populateAgentCodeLookUp(Object obj);
	public Object filteredShow(Object obj);
	
	public Object getAllActiveVesselNumber(Object obj); //Priyanka added as per instruction of suvashish da @ 03.04.2013//

}
