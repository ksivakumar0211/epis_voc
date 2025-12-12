package controller.cargoOperation.transaction.transitOut;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.transaction.transitIn.TransitMovementEBean;
import model.cargoOperation.transaction.transitOut.ITransitOutSBeanGeneric;
import model.portOperation.transaction.cargoMovement.CargoMoveLocVwEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.TransitLocationsVwEBean;
import model.view.TransitOutIaEaNoVwEBean;
import controller.cargoOperation.common.checkForBannedVehicles.CheckForBannedVehiclesAction;
import controller.cargoOperation.common.checkForBannedVehicles.ValidGatePassValidationForVehicles;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class TransitOutAction extends CommonActionHandler{
	private static final String ADD_PAGE_NAME ="Cargo Operation.Transaction.Transit Out.Add";
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Transaction.Transit Out.Edit";	
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Transaction.Transit Out.Show";
	private static final long serialVersionUID = 1L;
	
	ITransitOutSBeanGeneric objLocalRemote = null;
	
	private TransitMovementEBean bean;
	
	private ArrayList<CntCombo> inOutFlagDesc;
	private ArrayList<CntCombo> vehicleStatusDesc;
	public TransitMovementEBean getBean() {
		return bean;
	}
	public void setBean(TransitMovementEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getInOutFlagDesc() {
		return inOutFlagDesc;
	}
	public void setInOutFlagDesc(ArrayList<CntCombo> inOutFlagDesc) {
		this.inOutFlagDesc = inOutFlagDesc;
	}
	public ArrayList<CntCombo> getVehicleStatusDesc() {
		return vehicleStatusDesc;
	}
	public void setVehicleStatusDesc(ArrayList<CntCombo> vehicleStatusDesc) {
		this.vehicleStatusDesc = vehicleStatusDesc;
	}
	
	public TransitOutAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		05-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		inOutFlagDesc = new ArrayList<CntCombo>();
		vehicleStatusDesc = new ArrayList<CntCombo>();
				
		inOutFlagDesc.add(new CntCombo("I", "In"));
		inOutFlagDesc.add(new CntCombo("O", "Out"));
		
		vehicleStatusDesc.add(new CntCombo("L", "Loaded")); 
		vehicleStatusDesc.add(new CntCombo("E", "Empty"));
		
		return null;
	} 	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		05-MAR-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ITransitOutSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("TransitOutSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ITransitOutSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		05-MAR-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String userID = sesInfo.getUserInfo().getUser_id();					  
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(userID);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,TransitMovementEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		05-MAR-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean=new TransitMovementEBean();
		bean.setEntry_datetime(ModelUtil.dateTimeYYYYToString(new Date()));
		
		this.getSession(zone);
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		05-MAR-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((TransitOutAction) actn).getBean();
			
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
				
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Transit Out Added Successfully - "+((String[])ret)[1]);
		} else {

			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		
	//	((TransitOutAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		05-MAR-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		this.getSession(zone);
		
		String strPK = (String) request.getParameter("pk");
		
		TransitMovementEBean ret = (TransitMovementEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((TransitOutAction) actn).setBean(ret);			
		}		
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		05-MAR-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((TransitOutAction) actn).getBean();
		}
		
		TransitMovementEBean oldBean = (TransitMovementEBean) objLocalRemote.getByPK(bean.getTransit_move_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Transit Out Modified Successfully");
		}
		else
		{		

			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	public void getSession(String zone_id) {
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" DELETE FROM GN_ACTIVE_SESSION ";
		
		try 
		{
			pstmt = conn.prepareStatement(sql1);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql1);
					
			rs1.close();
			stmt1.close();
			
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		Connection conn1 = ModelUtil.getDSConnection();
		PreparedStatement pstmt2 = null;
		Statement stmt2 = null;
		ResultSet rs2 = null;
		
		String sql=" INSERT INTO GN_ACTIVE_SESSION VALUES ('"+zone_id+"')";
		
		try 
		{
			pstmt2 = conn1.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt2 = conn1.createStatement();
			rs2 = pstmt2.executeQuery(sql);
		
			rs2.close();
			stmt2.close();
			
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		05-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = {
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() 
						};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,TransitMovementEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		05-MAR-2013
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
	* Date of Creation:		05-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
				/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
			/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		05-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName)
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((TransitOutAction) actn).getBean();
		}

		if (bean != null) 
		{
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
		
			/* 'From Location' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getFrom_location(),"From Location","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.from_location",chkFldErrMsg);
				found = true;
			}
			/* 'From Location' Field Validation Ends */
			
			/* 'To Location' Field Validation Starts */
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getTo_location(),"To Location","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.to_location",chkFldErrMsg);
				found = true;
			}*///blocked by Nivedita as instructed by Subhabrata da 1rst July 2013
			/* 'To Location' Field Validation Ends */
			
			/* 'Entry Date' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEntry_datetime(),"Entry Date","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.entry_datetime",chkFldErrMsg);
				found = true;
			}
			/* 'Entry Date' Field Validation Ends */
			
			/* Vehicle No. Validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_no(),"Vehicle Number","M"); 
//			if (chkFldErrMsg == null) 
//			{ 
//				String result= objLocalRemote.vehicleNoCheck(bean);
//				int vehicle = Integer.parseInt(result);
//				if(vehicle == 0)
//				{
//					addFieldError("bean.vehicle_no","Vehicle No. should be alpha-numeric");
//					found = true;
//				}
//			}
			/* Vehicle No. Validation Ends */
						
			/* Banned Vehicle Validation starts */
			if(!bean.getVehicle_no().equals("") && !bean.getEntry_datetime().equals("")){
				String entryDate = bean.getEntry_datetime().substring(0,10);
				String count=CheckForBannedVehiclesAction.bannedVehicleCount(entryDate,bean.getVehicle_no());
				int c=Integer.parseInt(count);
				if(c>0)
				{
					found = true;
					@SuppressWarnings("rawtypes")
					ArrayList al = new ArrayList();
					al.add("Vehicle is Banned");
					try {
						ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		
		/* Banned Vehicle Validation ends */
			
			// Commented as instructed by Subhabrata Da on 02.05.2013
			
		/* Vehicle with valid Gate Pass License Validation starts 
		if(!bean.getVehicle_no().equals("") && !bean.getEntry_datetime().equals("")){
			String entryDate = bean.getEntry_datetime().substring(0,10);
			String count=ValidGatePassValidationForVehicles.countOfVehiclesWithValidGatePass(entryDate,bean.getVehicle_no());
			int c=Integer.parseInt(count);
			if(c<=0)
			{
				found = true;
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Vehicle does not have Valid Gate Pass License");
				try {
					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}*/
	
		/* Vehicle with valid Gate Pass License Validation ends */
		
		if(bean!=null && bean.getEntry_datetime()!=null && bean.getEntry_datetime().length()==16 && ModelUtil.stringToDateTime(bean.getEntry_datetime()).getTime() >new java.util.Date().getTime()){
			addFieldError("bean.entry_datetime","Date-Time should not be greater than current date-time");
			found = true;
		}
		
		}
		
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);		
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
	* Method Name:			delete
	* Date of Creation:		05-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		String strPKs = (String) request.getParameter("pk");
		Object ret =null;
		ret = objLocalRemote.delete(strPKs);
		if(ret==null){
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		05-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		this.getSession(zone);
		
		String transit_move_id =  ControllerUtil.getFieldValueFrmFilteredSearch("transit_move_id",request);
		String entry_datetime =  ControllerUtil.getFieldValueFrmFilteredSearch("entry_datetime",request);
		String from_location =  ControllerUtil.getFieldValueFrmFilteredSearch("from_location",request);
		String to_location =  ControllerUtil.getFieldValueFrmFilteredSearch("to_location",request);		
		String ia_ea_no =  ControllerUtil.getFieldValueFrmFilteredSearch("ia_ea_no",request);
		String cargo =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo",request);
		String qty =  ControllerUtil.getFieldValueFrmFilteredSearch("qty",request);
		String vehicle_no =  ControllerUtil.getFieldValueFrmFilteredSearch("vehicle_no",request);
		
		
		//SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				transit_move_id,
				entry_datetime,
				from_location,
				to_location,
				ia_ea_no,
				cargo,
				qty,
				vehicle_no,
				sesInfo.getUserInfo().getUser_id(),
				//sesInfo.getUserInfo().getSelectedZoneID()
				zone
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,TransitMovementEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookUpIaEaNo
	 * Date of Creation:        05-MAR-2013
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Railway Zone.
	 * 
	 ********************************************************************/

	public String lookUpIaEaNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		//@SuppressWarnings("rawtypes")
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpIaEaNo(zoneId);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						TransitOutIaEaNoVwEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	
	public String lookUpAutoIaEaNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoIaEaNo(new String[]{"iaEa","%"+request.getParameter("term")+"%","zoneId",zoneId}));
		return "ajaxReturn";
	}
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookUpToLocation 
	 * Date of Creation:        05-MAR-2013
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Railway Zone.
	 * 
	 ********************************************************************/

	public String lookUpToLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
		
		//@SuppressWarnings("rawtypes")
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpToLocation(paramLists);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CargoMoveLocVwEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	
	public String lookUpAutoToLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoToLocation(new String[]{"loc","%"+request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookUpFromLocation 
	 * Date of Creation:        05-MAR-2013
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Railway Zone.
	 * 
	 ********************************************************************/

	public String lookUpFromLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
		
		//@SuppressWarnings("rawtypes")
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpFromLocation(paramLists);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						TransitLocationsVwEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	
	public String lookUpAutoFromLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoFromLocation(new String[]{"loc","%"+request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
}
