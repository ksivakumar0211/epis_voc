package controller.vessel.transaction.berthManagement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.systemAdministration.master.user.UserEBean;
import model.util.ModelUtil;
import model.vessel.transaction.berthManagement.IVesselBerthManagementSBeanGeneric;
import model.vessel.transaction.berthManagement.VSBerthVesselEBean;
import model.vessel.transaction.berthManagement.VesselBerthManagementHdrEBean;
import model.vessel.transaction.berthPlanning.BerthPlanningDtlEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselBerthManagementAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	private static final String[] locCodes = 
	//{"FJ","SBI","BNOI","BNOII","BNOIII","BNOIV","BNOV","BNOVI","BNOVIIA","BNOVIII","BNOIX","CJI","OJ","CJII","OTP"};
	{"FJ","SBI","I","II","III","IV","V","VI","VII","VIII","IX","CJI","OJ","CJII","OR"};
	
	IVesselBerthManagementSBeanGeneric objLocalRemote = null;
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Berthing Programme.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Berthing Programme.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Berthing Programme.Show";
	private static final String DB_PAGE_NAME="Planned Dashboard";
	
	private ArrayList<CntCombo> movementPurposeFlagDesc;
	private ArrayList<CntCombo> berthTypeFlagDesc;
	
	private VesselBerthManagementHdrEBean bean;
	
	public VesselBerthManagementAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		movementPurposeFlagDesc = new ArrayList<CntCombo>();
		movementPurposeFlagDesc.add(new CntCombo("A", "Agent"));
		movementPurposeFlagDesc.add(new CntCombo("P", "Port"));
		movementPurposeFlagDesc.add(new CntCombo("O", "Outsting"));
		
		berthTypeFlagDesc = new ArrayList<CntCombo>();
		berthTypeFlagDesc.add(new CntCombo("N", "Normal"));
		berthTypeFlagDesc.add(new CntCombo("P", "Priority"));
		berthTypeFlagDesc.add(new CntCombo("O", "Outsting"));
		berthTypeFlagDesc.add(new CntCombo("C", "Cold Move"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselBerthManagementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselBerthManagementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselBerthManagementSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn)
	{
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("result")) {
			return validateAddEdit(request, response, actn, "result");
			}
		
/*		if (vTask != null && vTask.length() > 0 && vTask.equals("update")) {
			return validateAddEdit(request, response, actn, "update");
			}*/
			
		
		/* ****************************
		 * ADD PAGE VALIDATION Starts *
		 * ****************************/

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
		return validateAddEdit(request, response, actn, "add");
		}
		
	
		
		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		
		/*if (vTask != null && vTask.equals("onOkClickForBerthPlanningDtlOnAddPage"))
		{
		return validateBerthPlanningDtlForAddEdit(request, response, actn, "add");
		}*/
	
		/* ADD PAGE :: DETAIL VALIDATION ENDS */
		
				/* *****************************
				 * EDIT PAGE VALIDATION Starts *
				 * *****************************/
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
		return validateAddEdit(request, response, actn, "edit");
		}
		
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
		/*if (vTask != null && vTask.equals("onOkClickForBerthPlanningDtlOnEditPage"))
		{
		return validateBerthPlanningDtlForAddEdit(request, response, actn, "edit");
		}*/
		
		/* EDIT PAGE :: DETAIL VALIDATION ENDS */
		
		return null;
		}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		28-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		boolean found = false;
		if (actn != null)
		{
			bean = ((VesselBerthManagementAction) actn).getBean();
			System.out.println(bean);
		}
		
     if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Voyage Number' Field validation Starts */
    	 if (bean.getVessel_no1() == null || bean.getVessel_no1().length() <= 0) {
				addFieldError("bean.vessel_no","Vessel No is Required.");
				found = true;
			}
    	 
			
		if (bean.getExpected_departure_date_s() == null || bean.getExpected_departure_date_s().length() <= 0) {
				addFieldError("bean.expected_departure_date_s","Expected Departure Date is Required.");
				found = true;
			}
			
		if (bean.getExpected_arrival_date_s() == null || bean.getExpected_arrival_date_s().length() <= 0) {
				addFieldError("bean.expected_arrival_date_s","Expected Arrival Date is Required.");
				found = true;
			}
			
		/*if (bean.getExpected_arrival_date_s().compareTo( bean.getExpected_departure_date_s())>0) {
			addFieldError("bean.expected_arrival_date_s","Departure date time will be grater than Arrival ");
			found = true;
		}*/
		
		System.out.println(bean.getExpected_arrival_date_s());
		System.out.println(bean.getExpected_departure_date_s());
		Date arrivalDt=ModelUtil.stringToDateTime(bean.getExpected_arrival_date_s());
		Date departureDt=ModelUtil.stringToDateTime(bean.getExpected_departure_date_s());
		Long arrival=arrivalDt.getTime();
		Long departure=departureDt.getTime();
		System.out.println(arrival);
		System.out.println(departure);
		if (arrival.longValue()>=(departure.longValue())) {
			addFieldError("bean.expected_arrival_date_s","Departure date time will be grater than Arrival ");
			found = true;
		}
		
		/*if (bean.getExpected_date_of_arrival().compareTo( bean.getExpected_date_of_departure())>0) {
				addFieldError("bean.expected_arrival_date_s","Departure date time will be grater than Arrival ");
				found = true;
			}
		if (bean.getExpected_date_of_arrival().after(bean.getExpected_date_of_departure())) {
				addFieldError("bean.expected_arrival_date_s","Departure date time will be grater than Arrival ");
				found = true;
			}*/
     }
		if (found)
			{		
							
				try {
					//showForAdd(request,response);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}			
				
				return (Object) new Object[] { pageName, getFieldErrors() };
			} 
			else
			{
				return null;
			}
		
	}
	/*********************************************************************
	*
	* Method Name:			validateBerthPlanningDtlForAddEdit
	* Date of Creation:		09-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Service Booking Tab of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateBerthPlanningDtlForAddEdit(HttpServletRequest request,HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean nan = false;
		
		if (actn != null)
		{
			berthPlanningDtlBean = ((VesselBerthManagementAction) actn).getBerthPlanningDtlBean();
		}

		if (berthPlanningDtlBean != null)
		{
			
			if (berthPlanningDtlBean.getLoc_cd_from() == null || berthPlanningDtlBean.getLoc_cd_from().equals("") || berthPlanningDtlBean.getLoc_cd_from().length() <= 0) {
				addFieldError("berthPlanningDtlBean.loc_cd_from","Location From is required.");
				found = true;
			}
			
			nan = false;
			if(berthPlanningDtlBean.getBollard_from().length() > 0)
			{
				try
				{					
					Integer.parseInt(berthPlanningDtlBean.getBollard_from());
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("berthPlanningDtlBean.bollard_from","Location From should be positive integer.");
					found = true;			
				}
			}
			
			nan = false;
			if(berthPlanningDtlBean.getBollard_to().length() > 0)
			{
				try
				{					
					Integer.parseInt(berthPlanningDtlBean.getBollard_to());
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("berthPlanningDtlBean.bollard_to","Location To should be positive integer.");
					found = true;			
				}
			}
		
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"berthPlanningDtl_grid_id"};
			String[] ebeanClassName={BerthPlanningDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = {
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID() 
						};
		ArrayList ret = (ArrayList) objLocalRemote.show(user);
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,VesselBerthManagementHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);*/
		return "show"; // Forward name

	}
		
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

//		String vslNo= request.getParameter("vessel_no");
//		String agCd= request.getParameter("agent_code");
//		String totalDtnTime= request.getParameter("total_dtn_time");
//		
//		String[] obArry = {
//				vslNo,
//				agCd,
//				totalDtnTime
//				  };
//	
//		
//		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,BerthPlanning.class.getName());
//		}
//		ControllerUtil.setPageName(request, "Vessel.Transaction.Detention Details.Show");
//		return "show"; // Forward name

		return null;
	}
	
	
	
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String result(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
	
		
		// Getting Berth Lengths
		String[] berthLengths = new String[locCodes.length];
		String[] berthInfos = new String[locCodes.length];
		String[] berthCodes = new String[locCodes.length];
		String[] bollardLengths = new String[locCodes.length];
		ArrayList<Object[]> locList = (ArrayList<Object[]>)objLocalRemote.getLocations();
		for(Object[] data: locList){
			for(int i=0;i<locCodes.length;i++){
				if(locCodes[i].equals(data[1])){
					berthLengths[i] = data[2].toString();
					berthCodes[i] = data[3].toString();
					bollardLengths[i] = data[4].toString();
					berthInfos[i] = data[0]+"#"+data[2]+"#"+data[5]+"#"+data[6]+"#"+data[4];
					break;
				}
			}
		}
		StringBuffer bLen = new StringBuffer("[");
		StringBuffer bCod = new StringBuffer("[");
		StringBuffer boll = new StringBuffer("[");
		StringBuffer bInf = new StringBuffer("[");
		for(int i=0;i<berthLengths.length;i++){
			bLen.append(berthLengths[i]);
			bInf.append("'"+berthInfos[i]+"'");
			bCod.append("'"+berthCodes[i]+"'");
			boll.append("["+bollardLengths[i]+"]");
			if(i<berthLengths.length-1){bLen.append(",");bInf.append(",");bCod.append(",");boll.append(",");}
			else{bLen.append("]");bInf.append("]");bCod.append("]");boll.append("]");}
		}
		request.setAttribute("BerthLengths",bLen.toString());
		request.setAttribute("BerthInfos",bInf.toString());
		request.setAttribute("BerthCodes",bCod.toString());
		request.setAttribute("BollardLengths",boll.toString());
		///////////////////////////////////////////////////////////////////////////////////////////////////////
		
		// Getting Ship Positions
		
		 UserEBean user = ControllerUtil.getSessionInfo(request).getUserInfo();
		
		ArrayList<Object[]> posList = (ArrayList<Object[]>)objLocalRemote.getShipPositionsForPlanning(request.getParameter("tr_no"), user);
		StringBuffer shipPosStr = new StringBuffer("[");
		for(int i=0;i<locCodes.length;i++){
			shipPosStr.append("[");
			ArrayList positions = new ArrayList();
			for(Object[] data: posList){
				if(locCodes[i].equals(data[0])){
					positions.add(data);
				}
			}
			for(int j=0;j<positions.size();j++){
				Object[] data = (Object[])positions.get(j);
				String status = "Planning";
				if(data[10].toString().equals("1"))status="Planned";
				if(data[10].toString().equals("2"))status="Actual";
				if(data[10].toString().equals("0"))request.setAttribute("DateRange", "From "+data[8]+" To "+data[9]);
				String desc_old = 
				"<table>"+
						"<tr><td>Vessel No :</td><td>"+data[1]+"</td></tr>"+
						"<tr><td>Name :</td><td>"+data[2]+"</td></tr>"+
						"<tr><td>VCN :</td><td>"+data[3]+"</td></tr>"+
						"<tr><td>GRT :</td><td>"+data[4]+"</td></tr>"+
						"<tr><td>Berth :</td><td>"+data[5]+"</td></tr>"+
						"<tr><td>Mark From :</td><td>"+data[6]+"</td></tr>"+
						"<tr><td>Mark To :</td><td>"+data[7]+"</td></tr>"+
						"<tr><td>Time In :</td><td>"+data[8]+"</td></tr>"+
						"<tr><td>Time Out :</td><td>"+data[9]+"</td></tr>"+
						"<tr><td>Status :</td><td>"+status+"</td></tr>"+
				"</table>";		
				String desc = data[1]+"#"+data[2]+"#"+data[3]+"#"+data[4]+"#"+data[6]+"#"+data[7]+"#"+data[8]+"#"+data[9]+"#"+status;
				//Vessel No,Name,VCN,GRT,Mark From,Mark To,Time In,Time Out,Status
				shipPosStr.append("["+data[6]+","+data[7]+","+data[10]+",'"+data[2]+"','"+desc+"','"+data[1]+"']");
				if(j<positions.size()-1)shipPosStr.append(",");
			}
			shipPosStr.append("]");
			if(i<locCodes.length-1)shipPosStr.append(",");
		}
		shipPosStr.append("]");
		request.setAttribute("ShipPositions",shipPosStr.toString());
		///////////////////////////////////////////////////////////////////////////////////////////////////////
		
		
		return "planner";
	}
	
	public String update(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		 
		request.setAttribute("AjaxData", objLocalRemote.updateShipPositionStagePlan(request.getParameter("vessel_no"), request.getParameter("berth_code"),request.getParameter("mark_from"),request.getParameter("mark_to")));
		return "ajaxReturn"; // Forward name

	}
	
	public String updatePlanned(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		 
		request.setAttribute("AjaxData", objLocalRemote.updateShipPositionPlan(request.getParameter("data")));
		return "ajaxReturn"; // Forward name

	}
	
	public String updateShiftingPlan(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		 
		request.setAttribute("AjaxData", objLocalRemote.updateShiftingPlan(request.getParameter("FromDate"),request.getParameter("ToDate"),request.getParameter("data"), ControllerUtil.getSessionInfo(request).getUserInfo()));
		return "ajaxReturn"; // Forward name

	}
	
	/*public String update(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
	
	if (actn != null) {
	bean = ((VesselBerthViewAction)actn).getBean();
	}
	return "update";
	}*/ //indra
	
	/*public String resultTravel(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
	
	if (actn != null) {
	bean = ((VesselBerthManagementAction)actn).getBean();
	}
	return "update";
	}
	public String updateTravel(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
	
	if (actn != null) {
	bean = ((VesselBerthViewAction)actn).getBean();
	}
	return "result";
	}
	*/ //indra
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}

	
	
	public String shiftingPlan(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, "Shifting Plan Dashboard");
		return ControllerUtil.multiEntrySetForward(request, "shiftingPlan"); // M.E. ************************
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String shiftingPlanDashboard(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		try{	
			Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			cs = conn.prepareCall("{call vs_ins_ber_plan_proc()}");
			cs.execute();
			cs.close();
			conn.close();
		}
		catch(Exception e){
			System.out.println("Bathch Insert Error : "+e);
		}
		 
		request.setAttribute("DateRange", "From "+request.getParameter("FromDate")+" To " +request.getParameter("ToDate"));
		
		
		// Getting Berth Lengths
		String[] berthLengths = new String[locCodes.length];
		String[] berthInfos = new String[locCodes.length];
		String[] berthCodes = new String[locCodes.length];
		String[] bollardLengths = new String[locCodes.length];
		ArrayList<Object[]> locList = (ArrayList<Object[]>)objLocalRemote.getLocations();
		for(Object[] data: locList){
			for(int i=0;i<locCodes.length;i++){
				if(locCodes[i].equals(data[1])){
					berthLengths[i] = data[2].toString();
					berthCodes[i] = data[3].toString();
					bollardLengths[i] = data[4].toString();
					berthInfos[i] = data[0]+"#"+data[2]+"#"+data[5]+"#"+data[6]+"#"+data[4];
					break;
				}
			}
		}
		StringBuffer bLen = new StringBuffer("[");
		StringBuffer bCod = new StringBuffer("[");
		StringBuffer boll = new StringBuffer("[");
		StringBuffer bInf = new StringBuffer("[");
		for(int i=0;i<berthLengths.length;i++){
			bLen.append(berthLengths[i]);
			bInf.append("'"+berthInfos[i]+"'");
			bCod.append("'"+berthCodes[i]+"'");
			boll.append("["+bollardLengths[i]+"]");
			if(i<berthLengths.length-1){bLen.append(",");bInf.append(",");bCod.append(",");boll.append(",");}
			else{bLen.append("]");bInf.append("]");bCod.append("]");boll.append("]");}
		}
		request.setAttribute("BerthLengths",bLen.toString());
		request.setAttribute("BerthInfos",bInf.toString());
		request.setAttribute("BerthCodes",bCod.toString());
		request.setAttribute("BollardLengths",boll.toString());
		///////////////////////////////////////////////////////////////////////////////////////////////////////
		
		// Getting Ship Positions
		ArrayList<Object[]> posList = (ArrayList<Object[]>)objLocalRemote.getBerthPositions(request.getParameter("FromDate"), request.getParameter("ToDate"));
		StringBuffer shipPosStr = new StringBuffer("[");
		for(int i=0;i<locCodes.length;i++){
			shipPosStr.append("[");
			ArrayList positions = new ArrayList();
			for(Object[] data: posList){
				if(locCodes[i].equals(data[0])){
					positions.add(data);
				}
			}
			for(int j=0;j<positions.size();j++){
				Object[] data = (Object[])positions.get(j);
				String status = "Planning";
				if(data[10].toString().equals("1"))status="Planned";
				if(data[10].toString().equals("2"))status="Actual";
				
				String desc_old = 
				"<table>"+
						"<tr><td>Vessel No :</td><td>"+data[1]+"</td></tr>"+
						"<tr><td>Name :</td><td>"+data[2]+"</td></tr>"+
						"<tr><td>VCN :</td><td>"+data[3]+"</td></tr>"+
						"<tr><td>GRT :</td><td>"+data[4]+"</td></tr>"+
						"<tr><td>Berth :</td><td>"+data[5]+"</td></tr>"+
						"<tr><td>Length :</td><td>"+berthLengths[i]+"</td></tr>"+
						"<tr><td>Mark From :</td><td>"+data[6]+"</td></tr>"+
						"<tr><td>Mark To :</td><td>"+data[7]+"</td></tr>"+
						"<tr><td>Time In :</td><td>"+data[8]+"</td></tr>"+
						"<tr><td>Time Out :</td><td>"+data[9]+"</td></tr>"+
						"<tr><td>Status :</td><td>"+status+"</td></tr>"+
				"</table>";		
				String desc = data[1]+"#"+data[2]+"#"+data[3]+"#"+data[4]+"#"+data[6]+"#"+data[7]+"#"+data[8]+"#"+data[9]+"#"+status+"#"+data[11]+"#"+data[12]+"#"+i;
				//Vessel No,Name,VCN,GRT,Mark From,Mark To,Time In,Time Out,Status
				
				shipPosStr.append("["+data[6]+","+data[7]+","+data[10]+",'"+data[2]+"','"+desc+"','"+data[1]+"']");
				if(j<positions.size()-1)shipPosStr.append(",");
			}
			shipPosStr.append("]");
			if(i<locCodes.length-1)shipPosStr.append(",");
		}
		shipPosStr.append("]");
		request.setAttribute("ShipPositions",shipPosStr.toString());
		///////////////////////////////////////////////////////////////////////////////////////////////////////
		
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, DB_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "shiftingPlanDashboard"); // M.E. ************************
	}

	
	public String dashboard(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, DB_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "dashboard"); // M.E. ************************
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String dashboardResult(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		request.setAttribute("DateRange", "From "+request.getParameter("FromDate")+" To " +request.getParameter("ToDate"));
		
		// Getting Berth Lengths
		String[] berthLengths = new String[locCodes.length];
		String[] berthInfos = new String[locCodes.length];
		String[] berthCodes = new String[locCodes.length];
		String[] bollardLengths = new String[locCodes.length];
		ArrayList<Object[]> locList = (ArrayList<Object[]>)objLocalRemote.getLocations();
		for(Object[] data: locList){
			for(int i=0;i<locCodes.length;i++){
				if(locCodes[i].equals(data[1])){
					berthLengths[i] = data[2].toString();
					berthCodes[i] = data[3].toString();
					bollardLengths[i] = data[4].toString();
					berthInfos[i] = data[0]+"#"+data[2]+"#"+data[5]+"#"+data[6]+"#"+data[4];
					break;
				}
			}
		}
		StringBuffer bLen = new StringBuffer("[");
		StringBuffer bCod = new StringBuffer("[");
		StringBuffer boll = new StringBuffer("[");
		StringBuffer bInf = new StringBuffer("[");
		for(int i=0;i<berthLengths.length;i++){
			bLen.append(berthLengths[i]);
			bInf.append("'"+berthInfos[i]+"'");
			bCod.append("'"+berthCodes[i]+"'");
			boll.append("["+bollardLengths[i]+"]");
			if(i<berthLengths.length-1){bLen.append(",");bInf.append(",");bCod.append(",");boll.append(",");}
			else{bLen.append("]");bInf.append("]");bCod.append("]");boll.append("]");}
		}
		request.setAttribute("BerthLengths",bLen.toString());
		request.setAttribute("BerthInfos",bInf.toString());
		request.setAttribute("BerthCodes",bCod.toString());
		request.setAttribute("BollardLengths",boll.toString());
		///////////////////////////////////////////////////////////////////////////////////////////////////////
		
		// Getting Ship Positions
		ArrayList<Object[]> posList = (ArrayList<Object[]>)objLocalRemote.getBerthPositions(request.getParameter("FromDate"), request.getParameter("ToDate"));
		StringBuffer shipPosStr = new StringBuffer("[");
		for(int i=0;i<locCodes.length;i++){
			shipPosStr.append("[");
			ArrayList positions = new ArrayList();
			for(Object[] data: posList){
				if(locCodes[i].equals(data[0])){
					positions.add(data);
				}
			}
			for(int j=0;j<positions.size();j++){
				Object[] data = (Object[])positions.get(j);
				String status = "Planning";
				if(data[10].toString().equals("1"))status="Planned";
				if(data[10].toString().equals("2"))status="Actual";
				
				String desc_old = 
				"<table>"+
						"<tr><td>Vessel No :</td><td>"+data[1]+"</td></tr>"+
						"<tr><td>Name :</td><td>"+data[2]+"</td></tr>"+
						"<tr><td>VCN :</td><td>"+data[3]+"</td></tr>"+
						"<tr><td>GRT :</td><td>"+data[4]+"</td></tr>"+
						"<tr><td>Berth :</td><td>"+data[5]+"</td></tr>"+
						"<tr><td>Length :</td><td>"+berthLengths[i]+"</td></tr>"+
						"<tr><td>Mark From :</td><td>"+data[6]+"</td></tr>"+
						"<tr><td>Mark To :</td><td>"+data[7]+"</td></tr>"+
						"<tr><td>Time In :</td><td>"+data[8]+"</td></tr>"+
						"<tr><td>Time Out :</td><td>"+data[9]+"</td></tr>"+
						"<tr><td>Status :</td><td>"+status+"</td></tr>"+
				"</table>";		
				String desc = data[1]+"#"+data[2]+"#"+data[3]+"#"+data[4]+"#"+data[6]+"#"+data[7]+"#"+data[8]+"#"+data[9]+"#"+status;
				//Vessel No,Name,VCN,GRT,Mark From,Mark To,Time In,Time Out,Status
				
				shipPosStr.append("["+data[6]+","+data[7]+","+data[10]+",'"+data[2]+"','"+desc+"','"+data[1]+"']");
				if(j<positions.size()-1)shipPosStr.append(",");
			}
			shipPosStr.append("]");
			if(i<locCodes.length-1)shipPosStr.append(",");
		}
		shipPosStr.append("]");
		request.setAttribute("ShipPositions",shipPosStr.toString());
		///////////////////////////////////////////////////////////////////////////////////////////////////////
		
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, DB_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "dashboardResult"); // M.E. ************************
	}

	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public String addSave(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {
		
		if (actn != null) {
		bean = ((VesselBerthManagementAction)actn).getBean();
		}
		
		Double DRAFT_FWD_METER=0.0,DRAFT_AFT_METER=0.0,AIR_DRAFT=0.0;
		//String PARTY_CD="",DRAFT_FWD_METER="",DRAFT_AFT_METER="",AIR_DRAFT="",LOC_CD_FROM="";
		
		Double length = Double.parseDouble(bean.getLoa_meter1());
		String vcn = bean.getVessel_no1();
		String calinv_vcn=bean.getCalinv_vcn1();
		String vessel_type=bean.getVessel_type();
		String location_cd=bean.getLocation_cd();
		Double draft = Double.parseDouble(bean.getDraft_fwd_meter1());
		String PARTY_CD=bean.getParty_cd1();
		if(bean.getDraft_fwd_meter1()!=null && bean.getDraft_fwd_meter1().trim().length()>0)
		DRAFT_FWD_METER=Double.parseDouble(bean.getDraft_fwd_meter1());
		if(bean.getDraft_aft_meter1()!=null && bean.getDraft_aft_meter1().trim().length()>0)
		DRAFT_AFT_METER=Double.parseDouble(bean.getDraft_aft_meter1());
		/*System.out.println(bean.getAir_draft1());
		System.out.println(bean.getAir_draft1().trim().equals(""));
		System.out.println(bean.getAir_draft1()!=null );*/
		if(bean.getAir_draft1()!=null && bean.getAir_draft1().trim().length()>0)
		AIR_DRAFT=Double.parseDouble(bean.getAir_draft1());
		//Date eta = ModelUtil.stringToDateTimeYYYY(bean.getExpected_arrival_date_s());
		//Date etd = ModelUtil.stringToDateTimeYYYY(bean.getExpected_departure_date_s());
		String etas = bean.getExpected_arrival_date_s();
		String etds = bean.getExpected_departure_date_s();
		//System.out.println("select PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT from VS_BERTH_PLAN_VW where VESSEL_NO='"+vcn+"'and CALINV_VCN='"+calinv_vcn+"'and VESSEL_TYPE='"+vessel_type+"' and LOCATION_CD='"+location_cd+"' and LOA_METER='"+length+"' and EXPECTED_ARRIVAL_DATE=to_date ('"+etas+"','dd/mm/rrrr HH24:MI:SS') and EXPECTED_DEPARTURE_DATE=to_date ('"+etds+"','dd/mm/rrrr HH24:MI:SS')");
		//System.out.println("select PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT from VS_BERTH_PLAN_VW where VESSEL_NO='"+vcn+"'and CALINV_VCN='"+calinv_vcn+"'and VESSEL_TYPE='"+vessel_type+"' and LOCATION_CD='"+location_cd+"' and LOA_METER='"+length+"' and EXPECTED_ARRIVAL_DATE='"+etas+"' and EXPECTED_DEPARTURE_DATE='"+etds+"'");
		System.out.println(etas);
		System.out.println(etds);
		System.out.println("draft"+draft);
		System.out.println(vessel_type);
		System.out.println(location_cd);
		int delta=0,maxiteration=0;
		String LOC_CD_FROM="";
		
		ResultSet rs1 = null,res=null; 
		Connection con = null;
		try {
			con = ModelUtil.getDSConnection();
			Statement st=null;
			st=con.createStatement();
			PreparedStatement pstmt = null; 
			
			ArrayList <String> arrayList =new ArrayList <String>();
			ArrayList <String> vtPriorityList =new ArrayList <String>();
			
			//String view="select PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT from VS_BERTH_PLAN_VW where VESSEL_NO='"+vcn+"'and CALINV_VCN='"+calinv_vcn+"'and VESSEL_TYPE='"+vessel_type+"' and LOCATION_CD='"+location_cd+"' and LOA_METER='"+length+"' and EXPECTED_ARRIVAL_DATE=to_date ('"+etas+"','dd/mm/rrrr HH24:MI:SS') and EXPECTED_DEPARTURE_DATE=to_date ('"+etds+"','dd/mm/rrrr HH24:MI:SS')";
			/*String view="select PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT from VS_BERTH_PLAN_VW where VESSEL_NO='"+vcn+"'and CALINV_VCN='"+calinv_vcn+"'and VESSEL_TYPE='"+vessel_type+"' and LOCATION_CD='"+location_cd+"' and LOA_METER='"+length+"'";
			System.out.println(view);
			res=st.executeQuery(view);
			if(res.next()){
			PARTY_CD=res.getString("PARTY_CD");
			DRAFT_FWD_METER=res.getString("DRAFT_FWD_METER");
			DRAFT_AFT_METER=res.getString("DRAFT_AFT_METER");
			AIR_DRAFT=res.getString("AIR_DRAFT");
			}
			res.close();*/
						 
			String outerPort="select PVAL from TC_GN_M_SYSTEMPARAMS where PKEY='vs.locMaster.outerPort'";
			res=st.executeQuery(outerPort); 
			if(res.next()){
				LOC_CD_FROM=res.getString("PVAL");
				}
			res.close();
			System.out.println("PARTY_CD"+PARTY_CD+"DRAFT_FWD_METER"+DRAFT_FWD_METER+"AIR_DRAFT"+AIR_DRAFT+"DRAFT_AFT_METER"+DRAFT_AFT_METER+"LOC_CD_FROM"+LOC_CD_FROM);
			
			res=st.executeQuery("select VSL_TYPE_CD from VS_M_VESSELTYPE where VSL_TYPE_CD='"+vessel_type+"' and VSL_TYPE_CD not in (select a.VSL_TYPE_CD  from VS_M_VESSELTYPE a ,TC_GN_M_SYSTEMPARAMS b where b.PVAL=a.VSL_TYPE_CD and b.PKEY  in ('vs.vesselType.oilTanker','vs.vesselType.fishingBoat'))");
			System.out.println("select VSL_TYPE_CD from VS_M_VESSELTYPE where VSL_TYPE_CD='"+vessel_type+"' and VSL_TYPE_CD not in (select a.VSL_TYPE_CD  from VS_M_VESSELTYPE a ,TC_GN_M_SYSTEMPARAMS b where b.PVAL=a.VSL_TYPE_CD and b.PKEY  in ('vs.vesselType.oilTanker','vs.vesselType.fishingBoat'))");
			if(res.next()){
				System.out.println("not oil or coal");
				String sqlrs1 = 
				"Select * from (select distinct LOCATION_CD from VS_M_BERTH_PRIORITY where\n" +
				"VSL_TYPE_CD not in (select a.VSL_TYPE_CD  from VS_M_VESSELTYPE a ,TC_GN_M_SYSTEMPARAMS b\n" + 
				"where instr(b.PVAL,a.VSL_TYPE_CD||',') > 0\n" + 
				"and b.PKEY  in ('vs.vesselType.oilTanker','vs.vesselType.fishingBoat')) )\n" + 
				"union\n" + 
				"(select A.LOCATION_CD from VS_MD_LOC_PRIORITY_CARGOTYPE A,VS_BERMAN_CARGO_TYPE_VW B,VS_MD_LOC_PROHABIT_CARGOTYPE C\n" + 
				"where A.CARGO_TYPE_CD = B.CARGO_TYPE_CD\n" + 
				"AND B.VCN = '"+calinv_vcn+"'\n" + 
				"AND C.STRICK_PROHABIT_FLAG='Y'\n" + 
				"AND C.CARGO_TYPE_CD = B.CARGO_TYPE_CD\n" + 
				"AND INSTR(A.LOCATION_CD,C.LOCATION_CD)= 0)";
				System.out.println(sqlrs1);
				rs1=st.executeQuery(sqlrs1);
				//System.out.println("Select * from (select distinct LOCATION_CD from VS_M_BERTH_PRIORITY where  VSL_TYPE_CD not in (select a.VSL_TYPE_CD  from VS_M_VESSELTYPE a ,TC_GN_M_SYSTEMPARAMS b where b.PVAL=a.VSL_TYPE_CD and b.PKEY  in ('vs.vesselType.oilTanker','vs.vesselType.fishingBoat')) ) union (select LOCATION_CD from VS_MD_LOC_PRIORITY_CARGOTYPE where CARGO_TYPE_CD in (select CARGO_TYPE_CD from VS_BERMAN_CARGO_TYPE_VW where VCN='"+calinv_vcn+"') and LOCATION_CD not in (select LOCATION_CD from VS_MD_LOC_PROHABIT_CARGOTYPE where STRICK_PROHABIT_FLAG='Y' and CARGO_TYPE_CD in (select CARGO_TYPE_CD from VS_BERMAN_CARGO_TYPE_VW where VCN='"+calinv_vcn+"'))) ");
				while(rs1.next()){
					arrayList.add(rs1.getString("LOCATION_CD"));
				}
				rs1.close();
			}
			else {
				rs1= st.executeQuery("select LOCATION_CD,PRIORITY_NO from VS_M_BERTH_PRIORITY where VSL_TYPE_CD='"+vessel_type+"' order by PRIORITY_NO");
				while(rs1.next()){
					arrayList.add(rs1.getString("LOCATION_CD"));
				}
				rs1.close();
			}
			System.out.println("vtPriorityList");
			for(int k=0;k< arrayList.size();k++){
				System.out.println(arrayList.get(k));
			}
			
			
	/*	String sql1="select LOCATION_CD from VS_MH_LOCMASTER b where b.LOCATION_NAME not in ('Oil Jetty','Coal Jetty')";
			  
			  res=st.executeQuery(sql1);
			  while(res.next()){
			  arrayList.add(res.getString(1));
			  }
			*/
			String sql2="SELECT FIELD_CODE FROM PO_M_TABDET_PCS s where DESCRIPT='DELTA'";
			 res= st.executeQuery(sql2);
			  while(res.next()){
			  delta = res.getInt(1);
			  }
		     String sql3="SELECT FIELD_CODE FROM PO_M_TABDET_PCS s where DESCRIPT='MAX ITERATION'";
			 res=st.executeQuery(sql3);
			 while(res.next()){
			 maxiteration = res.getInt(1);
			 }

			 
			String deltd="delete  from VS_TD_BERTH_PLAN where VESSEL_NO='"+vcn+"'";
			String delth="delete from VS_TH_BERTH_PLAN where VESSEL_NO='"+vcn+"'";

			st.executeUpdate(deltd);st.executeUpdate(delth);
			 
			 String sql006="delete from VS_T_BERTH_PLAN_ST ";
			 st.executeUpdate(sql006);
			 
			
			 
			// ==================================
		     int flag =0;
			 int flag1=0;
			 int i=0,k,newid=0;
			 double margin=5,x2;
			 double  startxtmp,endxtmp;
	//============================================
			 if(draft<12.8)
				 for(int it=1;it <= maxiteration ;it++){
						//for(k=0;k<arrayList.size() ;k++,flag=0){
								String berth=location_cd;
								String eta,etd;
								eta=etas;etd=etds;
						        System.out.println("berth"+ berth);
								x2=0;
								System.out.println("it="+it);
								//System.out.println("k="+k); 
								//String sql4= "SELECT * FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT) )";					
								 String sql4="(SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO and da.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or(to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS') <= da.ACTUAL_TIME_IN  and to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')>=da.ACTUAL_TIME_OUT) )) union (SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT) )) order by BOLLARD_FROM";
								 
								    ResultSet occupiedlist ;
								   occupiedlist =st.executeQuery(sql4);
								   System.out.println("hiiiiii"+sql4);
								   if(occupiedlist.next()== false){
								   startxtmp=0+margin;
								   endxtmp=startxtmp+length;
								   Statement st1;
								   st1=con.createStatement();
								   /////
								  
								   ResultSet rl= st.executeQuery("SELECT MAX_LOC_LENGTH FROM VS_MH_LOCMASTER  where LOCATION_CD='"+berth+"'");
								   rl.next();
								   double blength= rl.getDouble("MAX_LOC_LENGTH");
								   blength=blength - 5.0;
								   rl.close();
								   ///
								   String idgensql="select max(TRANSACTION_ID)+1 from VS_T_BERTH_PLAN_ST";
								   ResultSet idgen=st1.executeQuery(idgensql);
								//   System.out.println(idgen.next());
								   if(idgen.next())
		  						   {
		  						    newid=idgen.getInt(1);
		  						   }
		  						   else newid=1;
								  // String sql9="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO,AVAILABLE_START,AVAILABLE_END,VSL_TYPE_CD) values("+newid+",'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+","+startxtmp+","+blength+",'"+vessel_type+"')";
								   String sql9="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO,AVAILABLE_START,AVAILABLE_END,VSL_TYPE_CD,PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT,LOC_CD_FROM) values("+newid+",'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+","+startxtmp+","+blength+",'"+vessel_type+"','"+PARTY_CD+"',"+DRAFT_FWD_METER+","+DRAFT_AFT_METER+","+AIR_DRAFT+",'"+LOC_CD_FROM+"')";
								   System.out.println("sql9"+sql9);
								 
								   if(blength>=endxtmp)
								   		{
									   System.out.println("checking for berth length for empty loc"+blength); 
									   st.executeUpdate(sql9);
									   flag=1;
								   		}
									 idgen.close(); // Indra
								 // break;
								   }
								   
								   occupiedlist.close();  
								 occupiedlist=null;
								 Statement st1=con.createStatement(); 
								 System.out.println(sql4);
								 occupiedlist=st1.executeQuery(sql4);
								
								 while(occupiedlist.next()){
								                 double x1=occupiedlist.getDouble("BOLLARD_TO");
								                 startxtmp =x1+ margin ;
								                 endxtmp =startxtmp+ length;
								                 ResultSet listvessel=null;
								                 Statement bds=con.createStatement();
								                 ResultSet bdrs=bds.executeQuery("SELECT MAX_LOC_LENGTH FROM VS_MH_LOCMASTER  where LOCATION_CD='"+berth+"'");
								                 bdrs.next();
								                 if(endxtmp<bdrs.getDouble(1)-5.0)
								                 {
								                     System.out.println("Hello");                            
								                                                
		                                         // String sql5="SELECT * FROM VS_TH_BERTH_PLAN h,VS_TD_BERTH_PLAN d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and ((( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT)or(to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT)or(to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT))	and ((d.BOLLARD_FROM >= '"+x1+"' and d.BOLLARD_FROM<'"+(endxtmp+margin)+"') OR (d.BOLLARD_TO> '"+x1+"' and d.BOLLARD_TO <='"+(endxtmp+margin)+"')))";
								                	//String sql5=" SELECT * FROM VS_TH_BERTH_PLAN h,VS_TD_BERTH_PLAN d  where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (((( to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or   ( to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or ( to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS')<= d.PLAN_TIME_IN  and  to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT)) and ((d.BOLLARD_FROM >=  "+x1+"  and d.BOLLARD_FROM<"+(endxtmp+margin)+") OR (d.BOLLARD_TO> "+x1+" and d.BOLLARD_TO <="+(endxtmp+margin)+"))))";
								                	String sql5="select * from ((SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO and da.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or(to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS') <= da.ACTUAL_TIME_IN  and to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')>=da.ACTUAL_TIME_OUT) )) union (SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT) ))) where ((BOLLARD_FROM >=  "+x1+"  and BOLLARD_FROM<"+(endxtmp+margin)+") OR (BOLLARD_TO> "+x1+" and BOLLARD_TO <="+(endxtmp+margin)+"))";
								                	 System.out.println("SQL5"+sql5);  
								                	       listvessel=st.executeQuery(sql5);
								                                                 int test=0;
								                                                 while(listvessel.next()){
								                                                 test=1;
								                                                 }
								                                               
								                                                 if(test==1) {
								                                                     //out.println("<br/>FAILED<br/>");

								                                                 }
								                                                 else 
								                                                 {
								                                                   String idgensql="select max(TRANSACTION_ID)+1 from VS_T_BERTH_PLAN_ST";
								                          						   ResultSet idgen=st.executeQuery(idgensql);
								                          						   if(idgen.next())
								                          						   {
								                          						    newid=idgen.getInt(1);
								                          						   }
								                          						   else newid=1;
								                          					
								                          					      // String sql6="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO,VSL_TYPE_CD) values("+newid+",'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+",'"+vessel_type+"')";
								                          						 String sql6="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO,VSL_TYPE_CD,PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT,LOC_CD_FROM) values("+newid+",'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+",'"+vessel_type+"','"+PARTY_CD+"',"+DRAFT_FWD_METER+","+DRAFT_AFT_METER+","+AIR_DRAFT+",'"+LOC_CD_FROM+"')";
								                          						 System.out.println(PARTY_CD+DRAFT_FWD_METER+DRAFT_AFT_METER+AIR_DRAFT+LOC_CD_FROM);
								                                                 System.out.println("sql6"+sql6); 
								                          						 flag=1;
			                                                                       st.executeUpdate(sql6);
			                                                                       idgen.close(); // Indra
								                                                 }

								                 }
								                 bdrs.close();
								                 bds.close();
								                 

								           }    //end while of vessel list
								 
								 occupiedlist.close();        
								 occupiedlist=st1.executeQuery(sql4);
				        	if(occupiedlist.next()) {
				        		         //occupiedlist.next();
							        		 Statement bds=con.createStatement();
							                 ResultSet bdrs=bds.executeQuery("SELECT MAX_LOC_LENGTH FROM VS_MH_LOCMASTER  where LOCATION_CD='"+berth+"'");
							                 bdrs.next();
								         x2= occupiedlist.getDouble("BOLLARD_FROM");
								         endxtmp = x2 -margin;
								         startxtmp=endxtmp-length;
								         if(startxtmp >0 &&  endxtmp < bdrs.getDouble(1) ){
								                                   System.out.println("Hii");   
								                               // String sql8=" SELECT * FROM VS_TH_BERTH_PLAN h,VS_TD_BERTH_PLAN d  where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (((( to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or   ( to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or ( to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS')<= d.PLAN_TIME_IN  and  to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT)) and ((d.BOLLARD_FROM >=  "+x2+"  and d.BOLLARD_FROM<"+(endxtmp+margin)+") OR (d.BOLLARD_TO> "+x2+" and d.BOLLARD_TO <="+(endxtmp+margin)+"))))";                     
								                                String sql8="select * from ((SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO and da.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or(to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS') <= da.ACTUAL_TIME_IN  and to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')>=da.ACTUAL_TIME_OUT) )) union (SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT) ))) where ((BOLLARD_FROM >=  "+x2+"  and BOLLARD_FROM<"+(endxtmp+margin)+") OR (BOLLARD_TO> "+x2+" and BOLLARD_TO <="+(endxtmp+margin)+"))";
											                	 System.out.println("SQL8"+sql8);  
								                                ResultSet set=st.executeQuery(sql8);
								                                 int testb=0;
								                                 while(set.next()){
								                                 testb=1;
								                                 }
								                                 if(testb==1) {
								                                    // out.println("<br/>hello<br/>");
								                 //                continue;
								                                 }
								                                 else 
								                                 {
								                                     flag=1;
								                                     //String sql009="delete from mynewdatabase.berthtransaction1";
								                                    // String sql9="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO) values(1,'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+")";
								                                     String idgensql="select max(TRANSACTION_ID)+1 from VS_T_BERTH_PLAN_ST";
					                          						   ResultSet idgen=st.executeQuery(idgensql);
					                          						   if(idgen.next())
					                          						   {
					                          						    newid=idgen.getInt(1);
					                          						   }
					                          						   else newid=1;
					                          			
					                          						 // String sql9="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO,VSL_TYPE_CD) values("+newid+",'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+",'"+vessel_type+"')";
					                          						 String sql9="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO,VSL_TYPE_CD,PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT,LOC_CD_FROM) values("+newid+",'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+",'"+vessel_type+"','"+PARTY_CD+"',"+DRAFT_FWD_METER+","+DRAFT_AFT_METER+","+AIR_DRAFT+",'"+LOC_CD_FROM+"')"; 
								                                     st.executeUpdate(sql9);
								                                     //con.commit();
								                                     idgen.close(); // Indra
								                                 }
								                               }
								                          bdrs.close();
								                         }    
				        	 occupiedlist.close(); 
								 if(flag==1)
//								       break;
								 flag1=1;
								// }   //////////end of LOCATION CD
								 if(flag1 == 1) {
								   break;
								 }
							
								    Double deltaDouble = (double)delta;
									Double itDouble=(double)it;
								 double min=((deltaDouble *itDouble)/(48*deltaDouble));
								 //cl.setTimeInMillis(d);
								 //select  ( to_date ('15/06/2012 5:01:00 ','dd/mm/rrrr HH24:MI:SS')+(1/48)) FROM dual
								 String sql7="select  ( to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS')+ "+min+") FROM dual";
								 System.out.println(sql7);
								 ResultSet resultSet= st.executeQuery(sql7);
								 resultSet.next();
								 //eta= resultSet.getDate(1);
								 String dd,mm,yyyy,time;
								 eta= resultSet.getString(1);
								  String substr= eta.substring(0, 19);
								  dd=substr.substring(8,10);
								  mm=substr.substring(5,7);
								  yyyy=substr.substring(0,4);
								  time=substr.substring(11,19);
								  eta=dd+"-"+mm+"-"+yyyy+" "+time;
								 //eta = eta.substring(0, 19);
								 System.out.println("eta"+eta);
								 resultSet.close();
								 
								 String sql77="select  ( to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')+ "+min+") FROM dual";
								 ResultSet resultSet11= st.executeQuery(sql77);
								 resultSet11.next();
								 //etd= resultSet11.getDate(1);
								 //etd= resultSet11.getString(1);
								 System.out.println(sql77);
								 etd = resultSet11.getString(1);
							
								  substr= etd.substring(0, 19);
								  dd=substr.substring(8,10);
								  mm=substr.substring(5,7);
								  yyyy=substr.substring(0,4);
								  time=substr.substring(11,19);
								  etd=dd+"-"+mm+"-"+yyyy+" "+time;
								  System.out.println("etd"+etd);
								  resultSet11.close();

				}	 
				 
				 
		//=======================================		 
				 //////////////////////////////////////////
			 if(draft<12.8 && flag1==0){
				 String eta,etd;
					eta=etas;etd=etds;
			 for(int it=1;it <= maxiteration ;it++){
				for(k=0;k<arrayList.size() && (arrayList.get(k).equals(location_cd))== false ;k++,flag=0){
						String berth=(String)(arrayList.get(k));
						x2=0;
						System.out.println("it="+it);
						System.out.println("k="+k); 
						System.out.println("berth"+berth); 
						//arrayList.get(k).equals(location_cd);
					
						//String sql4= "SELECT * FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT) )";					
						 String sql4="(SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO and da.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or(to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS') <= da.ACTUAL_TIME_IN  and to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')>=da.ACTUAL_TIME_OUT) )) union (SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT) )) order by BOLLARD_FROM"; 
						 
						    ResultSet occupiedlist ;
						   occupiedlist =st.executeQuery(sql4);

						   if(occupiedlist.next()== false){
						   startxtmp=0+margin;
						   endxtmp=startxtmp+length;
						   Statement st1;
						   st1=con.createStatement();
						   /////
						  
						   ResultSet rl= st.executeQuery("SELECT MAX_LOC_LENGTH FROM VS_MH_LOCMASTER  where LOCATION_CD='"+berth+"'");
						   rl.next();
						   double blength= rl.getDouble("MAX_LOC_LENGTH");
						   blength=blength - 5.0;
						   rl.close();
						   ///
						   String idgensql="select max(TRANSACTION_ID)+1 from VS_T_BERTH_PLAN_ST";
						   ResultSet idgen=st1.executeQuery(idgensql);
						//   System.out.println(idgen.next());
						   if(idgen.next())
  						   {
  						    newid=idgen.getInt(1);
  						   }
  						   else newid=1;
						  //ss String sql9="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO,AVAILABLE_START,AVAILABLE_END,VSL_TYPE_CD) values("+newid+",'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+","+startxtmp+","+blength+",'"+vessel_type+"')";
						   String sql9="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO,AVAILABLE_START,AVAILABLE_END,VSL_TYPE_CD,PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT,LOC_CD_FROM) values("+newid+",'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+","+startxtmp+","+blength+",'"+vessel_type+"','"+PARTY_CD+"',"+DRAFT_FWD_METER+","+DRAFT_AFT_METER+","+AIR_DRAFT+",'"+LOC_CD_FROM+"')";
						   
						   System.out.println("sql9"+sql9);
						   flag=1;
						   if(blength>=endxtmp)
						   		{
							   System.out.println("checking for berth length for empty loc"+blength); 
							   st.executeUpdate(sql9);
							    
						   		}
							 idgen.close(); // Indra
						 // break;
						   }
						   
						   occupiedlist.close();  
						 occupiedlist=null;
						 Statement st1=con.createStatement(); 
						 System.out.println(sql4);
						 occupiedlist=st1.executeQuery(sql4);
						
						 while(occupiedlist.next()){
						                 double x1=occupiedlist.getDouble("BOLLARD_TO");
						                 startxtmp =x1+ margin ;
						                 endxtmp =startxtmp+ length;
						                 ResultSet listvessel=null;
						                 Statement bds=con.createStatement();
						                 ResultSet bdrs=bds.executeQuery("SELECT MAX_LOC_LENGTH FROM VS_MH_LOCMASTER  where LOCATION_CD='"+berth+"'");
						                 bdrs.next();
						                 if(endxtmp<bdrs.getDouble(1)-5.0)
						                 {
						                                                 
						                                                
                                         // String sql5="SELECT * FROM VS_TH_BERTH_PLAN h,VS_TD_BERTH_PLAN d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and ((( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT)or(to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT)or(to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT))	and ((d.BOLLARD_FROM >= '"+x1+"' and d.BOLLARD_FROM<'"+(endxtmp+margin)+"') OR (d.BOLLARD_TO> '"+x1+"' and d.BOLLARD_TO <='"+(endxtmp+margin)+"')))";
						                //	String sql5=" SELECT * FROM VS_TH_BERTH_PLAN h,VS_TD_BERTH_PLAN d  where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (((( to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or   ( to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or ( to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS')<= d.PLAN_TIME_IN  and  to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT)) and ((d.BOLLARD_FROM >=  "+x1+"  and d.BOLLARD_FROM<"+(endxtmp+margin)+") OR (d.BOLLARD_TO> "+x1+" and d.BOLLARD_TO <="+(endxtmp+margin)+"))))";
						                	String sql5="select * from ((SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO and da.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or(to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS') <= da.ACTUAL_TIME_IN  and to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')>=da.ACTUAL_TIME_OUT) )) union (SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT) ))) where ((BOLLARD_FROM >=  "+x1+"  and BOLLARD_FROM<"+(endxtmp+margin)+") OR (BOLLARD_TO> "+x1+" and BOLLARD_TO <="+(endxtmp+margin)+"))";
						                	 System.out.println("SQL5"+sql5);
						                	listvessel=st.executeQuery(sql5);
						                                                 int test=0;
						                                                 while(listvessel.next()){
						                                                 test=1;
						                                                 }
						                                               
						                                                 if(test==1) {
						                                                     //out.println("<br/>FAILED<br/>");

						                                                 }
						                                                 else 
						                                                 {
						                                                   String idgensql="select max(TRANSACTION_ID)+1 from VS_T_BERTH_PLAN_ST";
						                          						   ResultSet idgen=st.executeQuery(idgensql);
						                          						   if(idgen.next())
						                          						   {
						                          						    newid=idgen.getInt(1);
						                          						   }
						                          						   else newid=1;
						                          					
						                          					      // String sql6="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO,VSL_TYPE_CD) values("+newid+",'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+",'"+vessel_type+"')";
						                          					     String sql6="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO,VSL_TYPE_CD,PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT,LOC_CD_FROM) values("+newid+",'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+",'"+vessel_type+"','"+PARTY_CD+"',"+DRAFT_FWD_METER+","+DRAFT_AFT_METER+","+AIR_DRAFT+",'"+LOC_CD_FROM+"')";  
						                                                   flag=1;
	                                                                       st.executeUpdate(sql6);
	                                                                       idgen.close(); // Indra
						                                                 }

						                 }
						                 bdrs.close();
						                 bds.close();
						                 

						           }    //end while of vessel list
						 
						 occupiedlist.close();        
						 occupiedlist=st1.executeQuery(sql4);
		        	if(occupiedlist.next()) {
		        		         //occupiedlist.next();
				        		 Statement bds=con.createStatement();
				                 ResultSet bdrs=bds.executeQuery("SELECT MAX_LOC_LENGTH FROM VS_MH_LOCMASTER  where LOCATION_CD='"+berth+"'");
				                 bdrs.next();
						         x2= occupiedlist.getDouble("BOLLARD_FROM");
						         endxtmp = x2 -margin;
						         startxtmp=endxtmp-length;
						         if(startxtmp >0 &&  endxtmp < bdrs.getDouble(1)){
						                               // String sql8=" SELECT * FROM VS_TH_BERTH_PLAN h,VS_TD_BERTH_PLAN d  where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (((( to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or   ( to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or ( to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS')<= d.PLAN_TIME_IN  and  to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT)) and ((d.BOLLARD_FROM >=  "+x2+"  and d.BOLLARD_FROM<"+(endxtmp+margin)+") OR (d.BOLLARD_TO> "+x2+" and d.BOLLARD_TO <="+(endxtmp+margin)+"))))";                     
						        	  String sql8="select * from ((SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO and da.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or(to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS') <= da.ACTUAL_TIME_IN  and to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')>=da.ACTUAL_TIME_OUT) )) union (SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT) ))) where ((BOLLARD_FROM >=  "+x2+"  and BOLLARD_FROM<"+(endxtmp+margin)+") OR (BOLLARD_TO> "+x2+" and BOLLARD_TO <="+(endxtmp+margin)+"))";
					                	 System.out.println("SQL8"+sql8); 	
						                                ResultSet set=st.executeQuery(sql8);
						                                 int testb=0;
						                                 while(set.next()){
						                                 testb=1;
						                                 }
						                                 if(testb==1) {
						                                    // out.println("<br/>hello<br/>");
						                 //                continue;
						                                 }
						                                 else 
						                                 {
						                                     flag=1;
						                                     //String sql009="delete from mynewdatabase.berthtransaction1";
						                                    // String sql9="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO) values(1,'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+")";
						                                     String idgensql="select max(TRANSACTION_ID)+1 from VS_T_BERTH_PLAN_ST";
			                          						   ResultSet idgen=st.executeQuery(idgensql);
			                          						   if(idgen.next())
			                          						   {
			                          						    newid=idgen.getInt(1);
			                          						   }
			                          						   else newid=1;
			                          			
			                          						  //String sql9="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO,VSL_TYPE_CD) values("+newid+",'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+",'"+vessel_type+"')";
			                          						 String sql9="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO,VSL_TYPE_CD,PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT,LOC_CD_FROM) values("+newid+",'"+calinv_vcn+"','"+vcn+"','"+berth+"',to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),"+startxtmp+","+endxtmp+",'"+vessel_type+"','"+PARTY_CD+"',"+DRAFT_FWD_METER+","+DRAFT_AFT_METER+","+AIR_DRAFT+",'"+LOC_CD_FROM+"')";
			                          						  System.out.println("sql insert"+sql9);
						                                     st.executeUpdate(sql9);
						                                     //con.commit();
						                                     idgen.close(); // Indra
						                                 }
						                               }
						                         }    
		        	 occupiedlist.close(); 
						 if(flag==1)
//						       break;
						 flag1=1;
						 }
						 if(flag1 == 1) {
						   break;
						 }
					
						    Double deltaDouble = (double)delta;
							Double itDouble=(double)it;
						 double min=((deltaDouble *itDouble)/(48*deltaDouble));
						 //cl.setTimeInMillis(d);
						 //select  ( to_date ('15/06/2012 5:01:00 ','dd/mm/rrrr HH24:MI:SS')+(1/48)) FROM dual
						 String sql7="select  ( to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS')+ "+min+") FROM dual";
						 System.out.println(sql7);
						 ResultSet resultSet= st.executeQuery(sql7);
						 resultSet.next();
						 //eta= resultSet.getDate(1);
						 String dd,mm,yyyy,time;
						 eta= resultSet.getString(1);
						  String substr= eta.substring(0, 19);
						  dd=substr.substring(8,10);
						  mm=substr.substring(5,7);
						  yyyy=substr.substring(0,4);
						  time=substr.substring(11,19);
						  eta=dd+"-"+mm+"-"+yyyy+" "+time;
						 //eta = eta.substring(0, 19);
						 System.out.println("eta"+eta);
						 resultSet.close();
						 
						 String sql77="select  ( to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')+ "+min+") FROM dual";
						 ResultSet resultSet11= st.executeQuery(sql77);
						 resultSet11.next();
						 //etd= resultSet11.getDate(1);
						 //etd= resultSet11.getString(1);
						 System.out.println(sql77);
						 etd = resultSet11.getString(1);
					
						  substr= etd.substring(0, 19);
						  dd=substr.substring(8,10);
						  mm=substr.substring(5,7);
						  yyyy=substr.substring(0,4);
						  time=substr.substring(11,19);
						  etd=dd+"-"+mm+"-"+yyyy+" "+time;
						  System.out.println("etd"+etd);
						  resultSet11.close();

		}
					 
	}		 //===================================
			 
			 //occupiedlist.close();
	//}// End of draft checking 
			 
			 String sqlUpdate =
					 "UPDATE VS_T_BERTH_PLAN_ST SET\n"+ 
					 "BOLLARD_FROM = VS_SHIP_POS_FROM_MTR_FN(LOC_CD_TO,VESSEL_NO,BOLLARD_FROM,BOLLARD_TO,'FROM'),\n"+
					 "BOLLARD_TO = VS_SHIP_POS_FROM_MTR_FN(LOC_CD_TO,VESSEL_NO,BOLLARD_FROM,BOLLARD_TO,'TO')";
			 
			 con.createStatement().executeUpdate(sqlUpdate);
			 con.close();
			 res.close();
	
		} catch(Exception e) {e.printStackTrace();}
		System.out.println("ENDED!!!!!!");
		
		 // Indra
		return "show"; // Forward name
		
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		VesselBerthManagementHdrEBean ret = (VesselBerthManagementHdrEBean) objLocalRemote.getByPK(strPKs);
		
		ArrayList vesselBerthMngmntDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getVesselBerthMngmtDtl().toArray(), BerthPlanningDtlEBean.class.getName());
		
		ret.setVesselBerthMngmtDtl(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"berthPlanningDtl_grid_id",vesselBerthMngmntDtlList,BerthPlanningDtlEBean.class.getName());
			((VesselBerthManagementAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("berthPlanningDtl_grid_id", request, vesselBerthMngmntDtlList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		if (actn != null)
		{
			bean = ((VesselBerthManagementAction) actn).getBean();
		}
		VesselBerthManagementHdrEBean oldBean = (VesselBerthManagementHdrEBean) objLocalRemote.getByPK(bean.getVessel_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Berth Planning Details
		
		ArrayList vesselBerthMngmntDtlList = ControllerUtil.multiEntryCollectAll("berthPlanningDtl_grid_id",request);// M.E. ************************
		bean.setVesselBerthMngmtDtl(vesselBerthMngmntDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Berth Planning Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
	}
	
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	/***************************** Detail Starts *************************/
	private BerthPlanningDtlEBean berthPlanningDtlBean;
	
	

	public BerthPlanningDtlEBean getBerthPlanningDtlBean() {
		return berthPlanningDtlBean;
	}

	public void setBerthPlanningDtlBean(BerthPlanningDtlEBean berthPlanningDtlBean) {
		this.berthPlanningDtlBean = berthPlanningDtlBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForBerthPlanningDtlOnAddPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForBerthPlanningDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = onOkClickForBerthPlanningDtl(request,response,actn);
		return ret;
		
	}
	 
	/*********************************************************************
	*
	* Method Name:			onOkClickForBerthPlanningDtlOnEditPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForBerthPlanningDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = onOkClickForBerthPlanningDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForBerthPlanningDtl
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForShipCertificateOnAddPage() and onOkClickForShipCertificateOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForBerthPlanningDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		berthPlanningDtlBean = ((VesselBerthManagementAction) actn).getBerthPlanningDtlBean();
		bean=((VesselBerthManagementAction) actn).getBean();
		
		ControllerUtil.multiEntryAddEdit(actn,berthPlanningDtlBean,"berthPlanningDtl_grid_id",request,
				BerthPlanningDtlEBean.class.getName(),null,null,null);// M.E.
		
		((VesselBerthManagementAction) actn).setBerthPlanningDtlBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForBerthPlanningDtlOnEditPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForBerthPlanningDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return onGridClickForBerthPlanningDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForBerthPlanningDtlOnAddPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForBerthPlanningDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return onGridClickForBerthPlanningDtl(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForBerthPlanningDtl
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForBerthPlanningDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((VesselBerthManagementAction)actn).getBerthPlanningDtlBean(), "berthPlanningDtl_grid_id", "bean", "berthPlanningDtlBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String vesselNo = ((VesselBerthManagementAction)actn).getBerthPlanningDtlBean().getVessel_no();
		
		if(vesselNo != null && vesselNo.length() > 0)
		{
			VesselBerthManagementHdrEBean ret = (VesselBerthManagementHdrEBean) objLocalRemote.getByPK(vesselNo);
					
			
		}
		
		String[] gridIds={"berthPlanningDtl_grid_id"};
		String[] ebeanClassName={BerthPlanningDtlEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForBerthPlanningDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Ship Certificate Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForBerthPlanningDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, BerthPlanningDtlEBean.class, "berthPlanningDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "BerthPlanningDtlEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Berth Planning Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Berth Planning Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();			
		}		
		
		String[] pk = {pkValArry[0]};
		ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				
				ArrayList al = new ArrayList();
				al.add("Berth Planning Detail Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Berth Planning Detail");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
		
		return show(request,response,actn);
	}
	
////////////////////////////Delete For Detail : Starts ///////////////////////
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteBerthPlanningDtl
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	
	public String onGridDeleteBerthPlanningDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, BerthPlanningDtlEBean.class, "berthPlanningDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		//ret = objLocalRemote.deleteBerthPlanningDtl(pkValArry);
		}
		if(ret==null)
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) 
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		
		return ControllerUtil.multiEntryGetForward(request);

	}
	
////////////////////////////Delete For Detail : Ends ///////////////////////
	
	/*********************************************************************
	*
	* Method Name:			lookupVesselNo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpVesselNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VSBerthVesselEBean.class.getName());
			} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			fromLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
/*	public String fromLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.fromLocation(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}*/
	
	/*********************************************************************
	*
	* Method Name:			toLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	/*public String toLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.toLocation(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	*/
	public VesselBerthManagementHdrEBean getBean() {
		return bean;
	}

	public void setBean(VesselBerthManagementHdrEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getMovementPurposeFlagDesc() {
		return movementPurposeFlagDesc;
	}
	public void setMovementPurposeFlagDesc(
			ArrayList<CntCombo> movementPurposeFlagDesc) {
		this.movementPurposeFlagDesc = movementPurposeFlagDesc;
	}
	public ArrayList<CntCombo> getBerthTypeFlagDesc() {
		return berthTypeFlagDesc;
	}
	public void setBerthTypeFlagDesc(ArrayList<CntCombo> berthTypeFlagDesc) {
		this.berthTypeFlagDesc = berthTypeFlagDesc;
	}
	
	

	
	/** Berthing Program By KB - START **/
	
	public String programme(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception{
		
		return "programme";
	}
	
	
	public String getLOV(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		System.out.println("getLOV: " + request.getParameter("NAME") + ":" + request.getParameter("PARAM"));
		request.setAttribute("AjaxData", objLocalRemote.getLOV( request.getParameter("NAME"), request.getParameter("PARAM")));
		return "ajaxReturn";
	}
	

	public String saveBerthProgram(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		model.util.SessionInfo sesInfo = 
				(model.util.SessionInfo)request.getSession().getAttribute("sessionInfo");
		request.setAttribute("AjaxData", objLocalRemote.saveBerthProgram(request.getParameter("PARAM"), sesInfo.getUserInfo()));
		return "ajaxReturn";
	}

	
	/** Berthing Program By KB - END   **/
	
	
	
	
	
	
}



