package model.vessel.transaction.outPilotageCrt;


import model.util.IGenericSBean;

public interface IOutPilotageCertificateSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Object getAllVesselNumber();
	public Object getAllLocation();
	public Object filteredShow(Object obj);
	public Object getAllToLocation(Object obj);
	public Object lookupPilot(Object obj); //Priyanka Added
	public Object populateTugDtl(Object obj);
	public Object getBerthPlanByVesselNumber(String vesselNumber);
	public Object editDelete(Object obj);
	public Object lookupDetentionTime(Object obj); //Priyanka Added
	public Object lookupTug(Object obj);
	public Object deleteTug(Object obj);
	public Object lookupConvent(Object obj);
	public Object lookupHarbour(Object obj);
	public Object lookupAddlPilot(Object obj);
	public Object getAllVesselNumber(Object Ob); //Priyanka added as per instruction of suvashish da @ 03.04.2013
	public Object readOnlyDtl(Object ob); // Endorsed vessel no should be readonly : Priyanka Added as per instruction of Suvashis da @ 19.04.2013 //
}
