package model.vessel.transaction.vesselAssessment;

import model.util.IGenericSBean;

public interface IVesselAssessmentSBeanGeneric extends IGenericSBean {
	
	public Object lookUpTermAndCondition(Object obj);
	public Object lookUpVesselNumber(Object obj);
	public Object filteredShow(Object obj);
	public Object populateVesselAssessmentDtl(Object obj);
	public Object getRate(Object obj1,Object obj2,Object obj3,Object obj4);
	public Object getRateLevyServiceDetailAndTermCondnAndServiceKey(Object obj,int flag);
	public Object getVesselNameAndMTMVFlagAgent(Object obj) ;
	public Object populateVesselReAssessmentDtl(Object obj);
	public Object readd(Object obj);
	public Object getHeadervalue(Object obj);
	public Object forCargoList(Object ob);
	public Object[] checkMandatorySaveMssg(Object ob);
	public Object getRelatedInfo(Object obj);
	public Object ForExemptionQueryResultset(Object ob);
	public Object populateTradeNoticeExemptionAmountCalc(Object ob);
	public Object lookUpTradeNoticeExemptionAmount(Object ob);
	public Object getGRT(Object obj,int i) ;
	public Object checkFlag(Object obj) ;
	public Object covertedAgentDatePrevAnchDtStatus(Object obj, String param);
	public Object getHourBasicTankarCranageAddlForEdit(Object ob);
	public Object getAgent(Object obj);
	public Object[] getServiceTax(Object obj);
	public Object agentLockingValidationMethod(Object obj);
	
	
}
