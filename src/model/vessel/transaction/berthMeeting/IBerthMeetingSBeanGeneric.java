package model.vessel.transaction.berthMeeting;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Map;

import model.util.IGenericSBean;

public interface IBerthMeetingSBeanGeneric  extends IGenericSBean {
	
	//public Object lookupVslNo(Object obj);
	public Object filteredShow(Object obj);
	public Object defaultFilteredShow(Object obj);
	public Object deleteBerthPlanningDtl(Object obj);
	public Object fromLocation(Object obj);
	public Object toLocation(Object obj);
	public Object populateBerthPlanDtl(Object obj);
	public Object lookupEmployee(Object obj);
	//public Object populateCargoDtl(Object ob);
	//public Object getBerthPlanData(Object ob);
	public Object lookuprefVslNo(Object obj);
	//Added by Soumita on 31-01-2018
	String lookupVesselNo(Object ob);
	public boolean validateVRTInput(String vrtDt);
	public Object getAgentDetails(String agent_cd);
	

}
