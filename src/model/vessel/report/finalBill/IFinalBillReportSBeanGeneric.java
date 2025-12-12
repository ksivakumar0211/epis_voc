package model.vessel.report.finalBill;

public interface IFinalBillReportSBeanGeneric {
	public Object lookupVesselNo(String agentCd,String extIntFlg);
	public Object lookupAgent(Object obj);
	public Object lookupVesselNoFwdingAncHours(Object obj);
}
