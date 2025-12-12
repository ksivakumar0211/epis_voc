package model.chlp.application.agentIndent;

import java.util.ArrayList;
import java.util.Hashtable;

import model.util.IGenericSBean;

public interface ICHLPAgentIndentSBeanGeneric extends IGenericSBean {
	
	public Object populateVCNLookup(Object ob);
	public Object populateAgentLookup(Object ob);
	public Object populatePositionLookup(Object ob);
	public Object populateCargoManningScaleLookup(Object[] ob);
	public Object populateWorkingZoneLookup(Object ob);
	public Object getPositionName(Object obj);
	public Object populateShiftAskedLookup(Object ob);
	public Object populateBerthLookup(Object ob);
	public Object deleteDetail(Object ob);
	public Object filteredShow(Object ob);
	public Object populateModOfOperationLookup(Object ob);
	public Object populateSpecialLookup(Object ob);
	public Object processForIndentDetail(Object ob);
	public Object populateCommodityLookup(Object ob);
	public Object checkLevy(Object ob);
	public Object lookUpVCNForIndent(Object ob);
	
	public String isLicenseOrBGDateAvailable(String stevedor_agent);
	
}
