package model.cargoOperation.transaction.wharfageChargesCargo;

import java.util.Map;

import model.util.IGenericSBean;

public interface IWharfageChargesCargoSBeanGeneric extends IGenericSBean 
{

	public Object filteredShow(Object ob);
	public Object lookUpREQCAC(Object ob);
	public Object lookUpVesselNumber(Object ob);
	public Object lookUpCargoHandlingAgent(Object ob);
	public Object lookUpLocationType(Object ob);
	public Object lookUpConsignee(Object ob);
	public Object calculateAmount(Object ob);
	public Object lookUpPort(Object ob);
	public Object lookUpExemption(Object ob);
	public Object lookUpPayingParty(Object ob);
	public String lookupPortNm(Object ob);
	public String lookupAutoPort(String[] params);//AUTO LOV
	public String lookupAutoREQCAC(String[] params);//AUTO LOV
	public String lookupAutoConsignee(String[] params);//AUTO LOV
	public Object lookupDocReq(String params);
	public Object calculatePenaltyAmount(Object ob);
	public String lookUpRequestNo(Map<?,?> params);
}
