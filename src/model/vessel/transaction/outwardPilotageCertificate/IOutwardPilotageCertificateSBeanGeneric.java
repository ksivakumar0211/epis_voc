package model.vessel.transaction.outwardPilotageCertificate;



import model.util.IGenericSBean;


public interface IOutwardPilotageCertificateSBeanGeneric  extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Object lookupVslNo(Object obj);
	public Object fromLocation(Object obj);
	public Object toLocation(Object obj);
	public Object filteredShow(Object obj);
	public Object lookupCaptNm(Object obj);
	public Object populateDtl(Object ob);
	public Object lookupPilot(Object obj);
	public Object editDelete(Object obj);
	public Object populateTugDtl(Object obj);
	public Object lookupDetentionTime(Object obj);
	public Object deleteTug(Object obj);
	public Object lookupConvent(Object obj);
	public Object lookupHarbour(Object obj);
	public Object lookupAddlPilot(Object obj);
	public Object lookupTug(Object obj);
	public Object readOnlyDtl(Object ob); // Endorsed vessel no should be readonly : Priyanka Added as per instruction of Suvashis da @ 19.04.2013 //
	public Object checkBerthVacate(Object ob); //  SOLMAN NO is : 8000001502

	
	
	
}
