package model.containerOperations.transaction.assessment;

import java.util.ArrayList;
import java.util.Hashtable;

import model.util.IGenericSBean;


public interface IAssessmentSBeanGeneric extends IGenericSBean{
	//public Object showForAdd(Object obj);
	//public Boolean duplicatePK(Object obj);
	//public Object getAllEms();
	//	public Object filteredShow(String[] columnsName, String[] columnsValue);
	
	public Object getAgent();
	public Object getVCN(String agentCode);
	//public Object multiLookupContainerIds(String agentCode,String vcn);
	
	public Object getContainer(String agentCode,String vcn);
	
	public Object getRental(String containerLength);
	public Object lookupHandling(String containerLength);
	public Object lookupHandlingForToOrigin(String containerLength);
	public Object lookupWharfage(String containerLength);
	public Object lookupElectricty(String containerLength);
	
	public Object filteredShow(Object obj);
	public Object getAssessmentDetailByAssessmentNumber(String assessmentNumber);
	public Object getAdvancedContainers(Object obj);
	
	public Object getLocation();
	public Object getHazardousCharges();
	
	public String  getServiceTax();
	
	public Object getEndorsement(Object obj);
	public Object getExchangeRate(String date_s);
	
	// Added by Ayan
	public Object lookUpPaymentMode(Object obj);
}
