package model.finance.transaction.vesselBillGeneration;

import java.util.ArrayList;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;

public interface IVesselBillGenSBeanGeneric  {

	public String getPaymentStatus(String endorsementNo);
	
	public String getBillCheckStatus(String endorsementNo);
	
	public Object getEndorsementWithGL(String id,String vslno,String chargesType,String endorsementNo);
	
	public Object processAllBill(Object obj);
	
	public Object generationOfEDIMsg(Object obj);
	
	public Object createTableWithEndorseData(String id,String vslno,String chargesType);
	
	public Object getEndorseData(String endorsementNo,String glCode);
	
	public Object lookUpVessel(Object obj);
	
	public String lookUPVessel(String[] params) ;
	
	public Object lookUpAgent();
	
	public Object seperateEndorsementsWithStatus(String params);
	
	public Object processAllBillForDCases(ArrayList l,String user);
	
	public Object processAllBillForCCases(ArrayList l,String user);
	
	public String getMessage(String vslNo);
	public Object generateEDIFileForCTypeRec(CounterPaymentEBean counterPaymentEBean);
	public Object getRecordsForEdi(String refundNo);
}
