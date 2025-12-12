package model.vessel.transaction.vesselEntryCertificate;



import model.util.IGenericSBean;

public interface IVesselEntryCertificateSBeanGeneric  extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Object lookupVslNo(Object obj);
	public Object lookupFromPort(Object obj);
	public Object filteredShow(Object obj);
	Object populateCaptNm(Object obj);
	Object populatePreArrivalDtl(Object obj);
	
	String lookupAutoFromPort(String[] params); //Priyanka Starts as per instruction of suvashis da @ 09.04.2013//
	
	Object populateCargoList(Object obj);

}
