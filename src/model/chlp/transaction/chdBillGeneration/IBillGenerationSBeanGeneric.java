package model.chlp.transaction.chdBillGeneration;

import java.util.ArrayList;

public interface IBillGenerationSBeanGeneric {

	public Object filteredShow(Object obj);
	
	public Object getByCFSNo(String cfsNo);
	
	public Object getByPK(Object obj);
	
	public Object edit(Object obj) ;
	
	public Object lookUpAgent();
	
	public Object lookUpVessel();
	
	public Object createTableWithEndorseData(String id,String vslno,String chargesType);
	
	public Object getEndorseData(String endorsementNo,String glCode);
	
	public Object processAllBill(Object obj);
	
	public Object generationOfEDIMsg(Object obj);
	
	public Object getByRefundNo(String refundNo); 
	
	public String getPaymentStatus(String endorsementNo);
	
	public Object seperateEndorsementsWithStatus(String params);
	
	public Object processAllBillForDCases(ArrayList l,String user);
	
	public Object processAllBillForCCases(ArrayList l,String user);
	
	public String getMessage(String vslNo);

	public Object processAllBillForXCases(ArrayList l,String user);
}
