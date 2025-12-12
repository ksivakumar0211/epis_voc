package model.finance.transaction.billGeneration;

import java.util.ArrayList;

public interface IBillGenSBeanGeneric {
	
public Object show(Object obj);
	
	public Object filteredShow(Object obj);
	
	public Object getByCFSNo(String cfsNo);
	
	public Object getByPK(Object obj);
	
	public Object edit(Object obj) ;
	
	public Object lookUpAgent();
	
	public String lookUPAgent(String[] params);
	
	public Object lookUpVessel();
	
	public String lookUPVessel(String[] params);
	
	public Object createTableWithEndorseData(String id,String vslno,String chargesType);

	public Object getEndorseData(String endorsementNo,String glCode);
	
	public Object processAllBill(Object obj);
	
	public Object generationOfEDIMsg(Object obj);
	
	public Object getByRefundNo(String refundNo);
	
	Object getEndorsementWithGL(String id,String vslno,String chargesType,String endorsementNo);
	
	
	String getPaymentStatus(String endorsementNo) ;
	
	public String getPaymentStatusWRE(String vslNo,String agentNo);
	
	public String getEndorsementWithGLForWRE(String vslNo,String agentNo);

	public Object generateEndorsements(Object ob);

	public Object confirm(Object ob);
	
	

}
