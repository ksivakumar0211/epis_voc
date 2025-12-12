package model.vessel.transaction.vslClrCrt;

import model.util.IGenericSBean;

public interface IVesselClearanceCertificateSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Object getAllVesselNumber();
	public Object filteredShow(Object obj);
	Object populateBerthHire(Object obj);
	Object populateCargoList(Object obj);
	
	public Object getAllVesselNumber(Object Obj); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
	
	String lookupAutoNextPortOfCall(String[] strings); // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 //
	
	public Object lookupNextPortOfCall(Object obj); // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 //
	public Object validateAssessment(Object obj); 
	
	
}
