/*********************************************************************
*
* File  Name:				UnclaimedCargoAuctionDetailsAction.java
* Date of Creation:		    12-FEB-2012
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

package controller.cargoOperation.transaction.unclaimedCargoAuctionDetails;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.transaction.unclaimedCargoAuctionDetails.AuctionUnclaimVwEBean;
import model.cargoOperation.transaction.unclaimedCargoAuctionDetails.IUnclaimedCargoAuctionDetailsSBeanGeneric;
import model.cargoOperation.transaction.unclaimedCargoAuctionDetails.UnclaimedCargoAuctionDetailsEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class UnclaimedCargoAuctionDetailsAction extends CommonActionHandler{
	private static final String ADD_PAGE_NAME ="Cargo Operation.Transaction.Unclaimed Cargo Auction Details.Add";
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Transaction.Unclaimed Cargo Auction Details.Edit";	
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Transaction.Unclaimed Cargo Auction Details.Show";
	private static final long serialVersionUID = 1L;
	
	IUnclaimedCargoAuctionDetailsSBeanGeneric objLocalRemote = null;
	
	private UnclaimedCargoAuctionDetailsEBean bean;

	public UnclaimedCargoAuctionDetailsEBean getBean() {
		return bean;
	}

	public void setBean(UnclaimedCargoAuctionDetailsEBean bean) {
		this.bean = bean;
	}
	
	public UnclaimedCargoAuctionDetailsAction() {
		super();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		12-FEB-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IUnclaimedCargoAuctionDetailsSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("UnclaimedCargoAuctionDetailsSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IUnclaimedCargoAuctionDetailsSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		12-FEB-2013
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
			ControllerUtil.setShowPageGridData(request,null,ret,UnclaimedCargoAuctionDetailsEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		12-FEB-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		this.getSession(zone);
		
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		12-FEB-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((UnclaimedCargoAuctionDetailsAction) actn).getBean();
			
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
				
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Unclaimed Cargo Auction Details Added Successfully - "+((String[])ret)[1]);
		} else {

			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		
		((UnclaimedCargoAuctionDetailsAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		12-FEB-2013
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
			ControllerUtil.setShowPageGridData(request,null,ret,UnclaimedCargoAuctionDetailsEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		12-FEB-2013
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
	* Date of Creation:		12-FEB-2013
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
	* Date of Creation:		12-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName)
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((UnclaimedCargoAuctionDetailsAction) actn).getBean();
		}

		if (bean != null) 
		{
//			/* ***************************************
//			 * Mandatory Field Validation Starts 
//			 * *************************************** */
//			
//			/* 'Vessel No.' Field Validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel No.","M"); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("bean.vessel_no",chkFldErrMsg);
//				found = true;
//			}
//			/* 'Vessel No.' Field Validation Ends */
//			
//			/* 'IA/EA NO.' Field Validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getIa_ea_no(),"IA/EA NO.","M"); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("bean.ia_ea_no",chkFldErrMsg);
//				found = true;
//			}
//			/* 'IA/EA NO.' Field Validation Ends */
//			
//			/* 'From Location' Field Validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getFrom_location(),"From Location","M"); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("bean.from_location",chkFldErrMsg);
//				found = true;
//			}
//			/* 'From Location' Field Validation Ends */
//			
//			/* 'To Location' Field Validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getTo_location(),"To Location","M"); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("bean.to_location",chkFldErrMsg);
//				found = true;
//			}
//			/* 'To Location' Field Validation Ends */
//			
//			/* 'Cargo' Field Validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo(),"Cargo","M"); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("bean.cargo",chkFldErrMsg);
//				found = true;
//			}
//			/* 'Cargo' Field Validation Ends */
//			
//			/* 'Quantity' Field Validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getQty(),"Quantity","M"); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("bean.qty",chkFldErrMsg);
//				found = true;
//			}
//			/* 'Quantity' Field Validation Ends */
//			
//			/* 'UOM' Field Validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getUom(),"UOM","M"); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("bean.uom",chkFldErrMsg);
//				found = true;
//			}
//			/* 'UOM' Field Validation Ends */
//			
//			/* 'Movement Date' Field Validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getMovement_date(),"Movement Date","MD",null,null); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("bean.movement_date_s",chkFldErrMsg);
//				found = true;
//			}
//			/* 'Movement Date' Field Validation Ends */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getUnclaim_no(),"Unclaim No","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.unclaim_no",chkFldErrMsg);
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
	* Date of Creation:		12-FEB-2013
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
		
		String unclaim_no =  ControllerUtil.getFieldValueFrmFilteredSearch("unclaim_no",request);
		String allotment_no =  ControllerUtil.getFieldValueFrmFilteredSearch("allotment_no",request);
		String cargo_code =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo_code",request);
		String auction_date =  ControllerUtil.getFieldValueFrmFilteredSearch("auction_date_s",request);		

		String[] obArry = {
				unclaim_no,
				allotment_no,
				cargo_code,
				auction_date,
				sesInfo.getUserInfo().getUser_id(),
//				sesInfo.getUserInfo().getSelectedZoneID()
				zone
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,UnclaimedCargoAuctionDetailsEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		19-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		this.getSession(zone);
		
		String strPK = (String) request.getParameter("pk");
		
		UnclaimedCargoAuctionDetailsEBean ret = (UnclaimedCargoAuctionDetailsEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
			((UnclaimedCargoAuctionDetailsAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
			
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		19-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ })
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
				
		if (actn != null) {
			bean = ((UnclaimedCargoAuctionDetailsAction) actn).getBean();
		}
		UnclaimedCargoAuctionDetailsEBean oldBean = (UnclaimedCargoAuctionDetailsEBean) objLocalRemote.getByPK(bean.getUnclaim_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupUnclaimNo
	* Date of Creation:		19-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupUnclaimNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupUnclaimNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AuctionUnclaimVwEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	private void enableDetailViewMode(HttpServletRequest request) {
		request.setAttribute("_PAGE_DETAIL_VIEW_MODE_ENABLED", "true");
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
}
