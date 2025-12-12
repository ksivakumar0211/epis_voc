package model.vessel.transaction.vesselEndorsement;

import model.util.IGenericSBean;

public interface IVesselEndorsementSBeanGeneric extends IGenericSBean{

	public Object filteredShow(Object obj);
	public Object lookUpTermAndCondition(Object obj);
	public Object lookUpVesselNumber(Object obj);
	public Object populateVesselEndorsementDtl(Object obj);
	public Object getRateLevyServiceDetailAndTermCondnAndServiceKey(Object obj,int flag);
	public Object getVesselNameAndMTMVFlagAgent(Object obj) ;
	public Object getHeadervalue(Object obj);
	public Object forCargoList(Object ob);
	public Object checkMandatorySaveMssg(Object ob);
	public Object getRelatedInfo(Object obj);
	public Object ForExemptionQueryResultset(Object ob);
	public Object populateTradeNoticeExemptionAmountCalc(Object ob);
	public Object lookUpTradeNoticeExemptionAmount(Object ob);
	public Object getRate(Object obj1,Object obj2,Object obj3);
	public Object exchangeRateCheck(Object obj1);
	public Object getGRT(Object obj,int i);
	public Object lookUpAgent(Object obj);
	public Object forassessedDetailList(Object obj);
	public Object forassessedDetailListView(Object obj);
	public Object covertedAgentDatePrevAnchDtStatus(Object obj);
	public Object getHourBasicTankarCranageAddlForEdit(Object ob);
	public Object getAgent(Object obj) ;
	public Object getValidCertificate(Object obj) ;
	public void resetTotalAssessedAmtandRefundAmt(VesselEndorsementEBean ret);
}
