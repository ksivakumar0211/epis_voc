package model.vessel.transaction.vesselMiscellaneousAssessment;




import model.util.IGenericSBean;

public interface IVesselMiscellaneousAssessmentSBeanGeneric  extends IGenericSBean {

	public Object filteredShow(Object obj);

	public Object lookUpVesselNumber(Object ob);

	public Object lookUpAgent(Object obj);

	public Object lookUpGlCd(Object obj);

	public Object getVesselNameAndMTMVFlagAgent(Object obj);

	public Object getserviceTax(Object obj);

	public Object showForAdd(Object obj);

	public Object getPenaltyAmt(Object obj);
	
	public Boolean checkForDuplicateVno(Object obj);

}
