package model.vessel.transaction.berthManagement;

import java.util.ArrayList;

import model.systemAdministration.master.user.UserEBean;
import model.util.IGenericSBean;

public interface IVesselBerthManagementSBeanGeneric extends IGenericSBean {
	
	//public Object showForAdd(Object obj);
	//public Object upload(Object ob);
	public Object lookUpVesselNo(Object obj);
	public Object getBerth(Object ob);
	
	ArrayList<?> getLocations();
	ArrayList<?> getBerthPositions(String fromDate, String toDate);
	ArrayList<?> getShipPositionsForPlanning(String trans_no,UserEBean user);
	String updateShipPositionStagePlan(String vessel_no,String berth_code,String mark_from, String mark_to);
	String updateShipPositionPlan(String data);
	String updateShiftingPlan(String fromDate, String toDate, String data, UserEBean userInfo);
	
	
	
	String getLOV(String lovName, String param);
	String saveBerthProgram(String json, UserEBean user);
	
}
