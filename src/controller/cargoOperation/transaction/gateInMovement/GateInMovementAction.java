/*********************************************************************
*
* File  Name:				GateInMovementAction.java
* Date of Creation:		    14-FEB-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Levy Page's request
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
**/


package controller.cargoOperation.transaction.gateInMovement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.transaction.gateInMovement.GateInMovementEBean;
import model.cargoOperation.transaction.gateInMovement.IGateInMovementSBeanGeneric;
import model.portOperation.common.PortInfoViewEBean;
import model.portOperation.transaction.cargoMovement.CargoMoveLocVwEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.GateIdVWEBean;
import model.view.ImportApplicationViewEBean;
import model.view.ImportExportApplicationViewEBean;
import controller.cargoOperation.common.checkForBannedVehicles.CheckForBannedVehiclesAction;
import controller.cargoOperation.common.checkForBannedVehicles.ValidGatePassValidationForVehicles;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class GateInMovementAction extends CommonActionHandler{
	private static final String ADD_PAGE_NAME ="Cargo Operation.Transaction.Gate In-Cargo.Add";
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Transaction.Gate In-Cargo.Edit";	
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Transaction.Gate In-Cargo.Show";
	private static final long serialVersionUID = 1L;

	IGateInMovementSBeanGeneric objLocalRemote = null;
	
	private GateInMovementEBean bean;
	
	private ArrayList<CntCombo> inOutFlagDesc;
	private ArrayList<CntCombo> vehicleStatusDesc;
	
	public GateInMovementEBean getBean() {
		return bean;
	}

	public void setBean(GateInMovementEBean bean) {
		this.bean = bean;
	}
	
	public GateInMovementAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		08-MAY-2012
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
	* Date of Creation:		14-FEB-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IGateInMovementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("GateInMovementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IGateInMovementSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		14-FEB-2013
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
			ControllerUtil.setShowPageGridData(request,null,ret,GateInMovementEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		14-FEB-2013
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
		
		this.getSession(zone);
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		14-FEB-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((GateInMovementAction) actn).getBean();
			
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
				
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Gate In Added Successfully - "+((String[])ret)[1]);
			/** calculation done when data is saved,as instructed by Subhabrata da. **/
			if(!bean.getQty().equals(""))
			{
				bean.setBalance_quantity_ia( ""+(Double.parseDouble(bean.getBalance_quantity_ia()) -   Double.parseDouble(bean.getQty()))  );
				bean.setEntered_quantity_ia( ""+(Double.parseDouble(bean.getEntered_quantity_ia()) +   Double.parseDouble(bean.getQty())) );
			}
		} else {

			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		
		//((GateInMovementAction) actn).setBean(null);
		/*if(!bean.getQty().equals(""))
		{
			bean.setBalance_quantity_ia( ""+(Double.parseDouble(bean.getBalance_quantity_ia()) -   Double.parseDouble(bean.getQty()))  );
			bean.setEntered_quantity_ia( ""+(Double.parseDouble(bean.getEntered_quantity_ia()) +   Double.parseDouble(bean.getQty())) );
		}*/
		//bean.setIa_ea_no(null);
		bean.setVehicle_no(null);bean.setQty(null);bean.setNumber_of_bags(null);
		//below line commented on 20.08.2014 as per solman id = 8000001011.
		//bean.setTo_location(null);bean.setToLocationName(null);bean.setToLocCatDesc(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		14-FEB-2013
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
		
		GateInMovementEBean ret = (GateInMovementEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((GateInMovementAction) actn).setBean(ret);			
		}		
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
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
	* Method Name:			editSave
	* Date of Creation:		14-FEB-2013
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
			bean = ((GateInMovementAction) actn).getBean();
		}
		
		GateInMovementEBean oldBean = (GateInMovementEBean) objLocalRemote.getByPK(bean.getGate_move_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Gate In Modified Successfully");
		}
		else
		{		

			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		14-FEB-2013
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
			ControllerUtil.setShowPageGridData(request,null,ret,GateInMovementEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		14-FEB-2013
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
	* Date of Creation:		14-FEB-2013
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
			return validateAdd(request, response, actn, "add");
		}
			/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateEdit(request, response, actn, "edit");
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateEdit
	* Date of Creation:		14-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName)
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		boolean nan =false;
		boolean wrongFormat =false;
		if (actn != null)
		{
			bean = ((GateInMovementAction) actn).getBean();
		}

		if (bean != null) 
		{
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'IA/EA No' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getIa_ea_no(),"IA/EA No","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.ia_ea_no",chkFldErrMsg);
				found = true;
			}
			/* 'IA/EA No' Field Validation Ends */
			
		
			/* 'From Location' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_id(),"Admitted Through","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.gate_id",chkFldErrMsg);
				found = true;
			}
			/* 'From Location' Field Validation Ends */
			
			/* 'To Location' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTo_location(),"To Location","M");
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.to_location",chkFldErrMsg);
				found = true;
			}
			/* 'To Location' Field Validation Ends */
			
			/* 'Entry Date' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEntry_datetime(),"Entry/Exit Date","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.entry_datetime",chkFldErrMsg);
				found = true;
			}
			/* 'Entry Date' Field Validation Ends */
			
			/* 'No. Of Packages' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getNumber_of_bags(),"No. Of Packages ","PI#10"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.number_of_bags",chkFldErrMsg);
				found = true;
			}
			/* 'No. Of Packages ' Field Validation Ends */
			
			/** below validation has been commented on 07.02.2014 as pagelevel validation is already done **/
			/*if(bean!=null && !bean.getQty().equals("") && !bean.getBalance_quantity_ia().equals("")){
				if(Double.parseDouble(bean.getQty())>Double.parseDouble(bean.getBalance_quantity_ia())){
					addFieldError("bean.qty","Quantity in Tons should be less than or equal to Balance Qty");
					found = true;
				}
			}*/
			
			/* 'Quantity in Tons' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getQty(),"Quantity in Tons","PF#5,3"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.qty",chkFldErrMsg);
				found = true;
			}
			/* 'Quantity in Tons' Field Validation Ends */
			
			/* 'Vehicle Number' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_no(),"Vehicle Number","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.vehicle_no",chkFldErrMsg);
				found = true;
			}
			else{
				String result= objLocalRemote.vehicleNoCheck(bean);
				int vehicle = Integer.parseInt(result);
				if(vehicle == 0)
				{
					addFieldError("bean.vehicle_no","Vehicle No. should be alpha-numeric");
					found = true;
				}
			}
			
			/* 'Vehicle Number' Field Validation Ends */
			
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
		}
		
		if(bean!=null && bean.getEntry_datetime()!=null && bean.getEntry_datetime().length()==16 && ModelUtil.stringToDateTime(bean.getEntry_datetime()).getTime() >new java.util.Date().getTime()){
			addFieldError("bean.entry_datetime","Date-Time should not be greater than current date-time");
			found = true;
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
	
	/* Added by Soumita on 17-04-2013 as instructed by Suman Da */
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		17-APR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName)
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		boolean nan =false;
		boolean wrongFormat =false;
		if (actn != null)
		{
			bean = ((GateInMovementAction) actn).getBean();
		}

		if (bean != null) 
		{
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'IA/EA No' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getIa_ea_no(),"IA/EA No","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.ia_ea_no",chkFldErrMsg);
				found = true;
			}
			/* 'IA/EA No' Field Validation Ends */
			
		
			/* 'From Location' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_id(),"Admitted Through","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.gate_id",chkFldErrMsg);
				found = true;
			}
			/* 'From Location' Field Validation Ends */
			
			/* 'To Location' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTo_location(),"To Location","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.to_location",chkFldErrMsg);
				found = true;
			}
			/* 'To Location' Field Validation Ends */
			
			/* 'Entry Date' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEntry_datetime(),"Entry/Exit Date","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.entry_datetime",chkFldErrMsg);
				found = true;
			}
			/* 'Entry Date' Field Validation Ends */
			
			/* 'No. Of Packages' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getNumber_of_bags(),"No. Of Packages ","PI#10"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.number_of_bags",chkFldErrMsg);
				found = true;
			}
			/* 'No. Of Packages ' Field Validation Ends */
			
			if(bean!=null && !bean.getQty().equals("") && !bean.getBalance_quantity_ia().equals("")){
				if(Double.parseDouble(bean.getQty())>Double.parseDouble(bean.getBalance_quantity_ia())){
					addFieldError("bean.qty","Quantity in Tons should be less than or equal to Balance Qty");
					found = true;
				}
			}
			
			/* 'Quantity in Tons' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getQty(),"Quantity in Tons","PF#5,3"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.qty",chkFldErrMsg);
				found = true;
			}
			/* 'Quantity in Tons' Field Validation Ends */
			
			/* 'Vehicle Number' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_no(),"Vehicle Number","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.vehicle_no",chkFldErrMsg);
				found = true;
			}
			else{
				String result= objLocalRemote.vehicleNoCheck(bean);
				int vehicle = Integer.parseInt(result);
				if(vehicle == 0)
				{
					addFieldError("bean.vehicle_no","Vehicle No. should be alpha-numeric");
					found = true;
				}
			}
			
			/* 'Vehicle Number' Field Validation Ends */
			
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
		}
		
		 //Commented by Soumita on 17-04-2013 as instructed by Suman Da */
		/*if(bean!=null && bean.getEntry_datetime()!=null && bean.getEntry_datetime().length()==16 && ModelUtil.stringToDateTime(bean.getEntry_datetime()).getTime() >new java.util.Date().getTime()){
			addFieldError("bean.entry_datetime","Date-Time should not be greater than current date-time");
			found = true;
		}*/
		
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
	* Date of Creation:		14-FEB-2013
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
	* Date of Creation:		14-FEB-2013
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
		
		String chit_no =  ControllerUtil.getFieldValueFrmFilteredSearch("chit_no",request);
		String entry_datetime =  ControllerUtil.getFieldValueFrmFilteredSearch("entry_datetime",request);
		String from_location =  ControllerUtil.getFieldValueFrmFilteredSearch("from_location",request);
		String to_location =  ControllerUtil.getFieldValueFrmFilteredSearch("to_location",request);		
		String ia_ea_no =  ControllerUtil.getFieldValueFrmFilteredSearch("ia_ea_no",request);
		String cargo =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo",request);
		String qty =  ControllerUtil.getFieldValueFrmFilteredSearch("qty",request);
		String vehicle_no =  ControllerUtil.getFieldValueFrmFilteredSearch("vehicle_no",request);
		String number_of_bags =  ControllerUtil.getFieldValueFrmFilteredSearch("number_of_bags",request);
		
		//SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				chit_no,
				entry_datetime,
				from_location,
				to_location,
				ia_ea_no,
				cargo,
				qty,
				vehicle_no,
				number_of_bags,
				sesInfo.getUserInfo().getUser_id(),
				//sesInfo.getUserInfo().getSelectedZoneID()
				zone
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,GateInMovementEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookUpIaEaNumnber 
	 * Date of Creation:        14-FEB-2013
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Railway Zone.
	 * 
	 ********************************************************************/

	public String lookUpIaEaNumnber(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		/** added on 06.06.2013 **/
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone =sesInfo.getUserInfo().getSelectedZoneID();
		
		String paramLists = (String) request.getParameter("paramLists");
		
		//@SuppressWarnings("rawtypes")
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpIaEaNumnber(new Object[]{paramLists,zone});
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						ImportApplicationViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		
		request.setAttribute(ControllerUtil.Lookup_Disable_Value,"12###Payment not Realized");
		return "lookup"; // Forward name NOTE : you must return that string
	}
	
	/* new Light Weight method added on 15.10.2013 */
	public String lookUpIaEaNumnberLight(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		/** added on 15.10.2013 **/
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone =sesInfo.getUserInfo().getSelectedZoneID();
		String[] arr= new String[] {zone};
		ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookUpIaEaNumnberLight(arr));
		return "ajaxReturn";
	}

	public String lookupIaEaNumnber(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone =sesInfo.getUserInfo().getSelectedZoneID();
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupIaEaNumnber(new String[]{"ia_ea_no","%"+request.getParameter("term")+"%",
																											"zoneId",zone}));
		return "ajaxReturn";

	}
	
	public String lookupLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupLocation(new String[]{"location_name",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	
	public String lookupGate(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		return ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupGateId(request.getParameterMap()));
	}
	
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookUpLocation 
	 * Date of Creation:        14-FEB-2013
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Railway Zone.
	 * 
	 ********************************************************************/

	public String lookUpLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
		
		//@SuppressWarnings("rawtypes")
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLocation(paramLists);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CargoMoveLocVwEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	

	
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookUpVesselNo 
	 * Date of Creation:        14-FEB-2013
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Railway Zone.
	 * 
	 ********************************************************************/

	public String lookUpVesselNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
		
		//@SuppressWarnings("rawtypes")
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselNo(paramLists);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						PortInfoViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

	/*********************************************************************
	 * 
	 * Method Name: 			lookUpGateId 
	 * Date of Creation:        14-FEB-2013
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Railway Zone.
	 * 
	 ********************************************************************/

	public String lookUpGateId(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
		
		//@SuppressWarnings("rawtypes")
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpGateId(paramLists);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						GateIdVWEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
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
}
