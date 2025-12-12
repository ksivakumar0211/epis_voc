package controller.portOperation.application.cancellationOfRotationNo;


/*********************************************************************
*
* File Name:CancellationOfRotationNoAction.java 
* Date of Creation:		    21-May-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Agent Delivery Order Application Page's request 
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
*********************************************************************/

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
//import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.cancellationOfRotationNo.CancellationOfRotationNoEBean;
import model.portOperation.application.cancellationOfRotationNo.ICancellationOfRotationNoSBeanGeneric;

import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class CancellationOfRotationNoAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	ICancellationOfRotationNoSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc;
	
	private CancellationOfRotationNoEBean bean;
		
	private static final String ADD_PAGE_NAME = "Port Operation.Application.Cancellation Of Rotation No.Add";
	private static final String EDIT_PAGE_NAME = "Port Operation.Application.Cancellation Of Rotation No.Edit";	
	private static final String SHOW_PAGE_NAME = "Port Operation.Application.Cancellation Of Rotation No.Show";
	private static final String VIEW_PAGE_NAME = "Port Operation.Application.Cancellation Of Rotation No.View";
	private static final String UPLOAD_PAGE_NAME = "Port Operation.Application.Cancellation Of Rotation No.Upload";
	
	public CancellationOfRotationNoAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/* Getter and Setter Methods of all Description Variables */
	
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	
	public CancellationOfRotationNoEBean getBean() {
		return bean;
	}
	public void setBean(CancellationOfRotationNoEBean bean) {
		this.bean = bean;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
						
		/*Detail Tab Drop Down Starts Here*/
		statusFlagDesc = new ArrayList<CntCombo>();
			
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		/*Detail Tab Drop Down Ends Here*/
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICancellationOfRotationNoSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CancellationOfRotationNoSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICancellationOfRotationNoSBeanGeneric) obj;

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		21-May-2012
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
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((CancellationOfRotationNoAction) actn).getBean();
		}
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);
		
		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */
		/*bean.setCreated_by("A0001");*/
		bean.setCreated_on(new Date());
		/* Hard Code End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Cancellation Of Rotation No Added Successfully "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);
			return "add";
		}
		
		((CancellationOfRotationNoAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		//showForAdd(request, response);		
		return show( request, response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		CancellationOfRotationNoEBean ret = (CancellationOfRotationNoEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		
		
		if (actn != null)
		{
			((CancellationOfRotationNoAction) actn).setBean(ret);			
		}

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (ret.getStatus_flag().equals("S") || ret.getChsae04_activity().equals("Y")) {
			ret.setStatus_flag("S");
			ControllerUtil.setPageName(request,VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);
		}
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null)
		{
			bean = ((CancellationOfRotationNoAction) actn).getBean();
		}
		
		CancellationOfRotationNoEBean oldBean = (CancellationOfRotationNoEBean) objLocalRemote.getByPK(new String[] {bean.getChsae04_document_number(),bean.getChsae04_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Cancellation Of Rotation No
				
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Cancellation Of Rotation No Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		21-May-2012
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
		
		String[] pk = {pkValArry[0],pkValArry[1]};
		
		if(pkValArry[2].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				ArrayList al = new ArrayList();
				al.add("Cancellation Of Rotation No Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Can't Delete Cancellation Of Rotation No...");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			ArrayList al = new ArrayList();
			al.add("Can't Delete Cancellation Of Rotation No...");
			al.add("Cancellation Of Rotation No is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		//ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
		
		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CancellationOfRotationNoEBean.class.getName());
		}*/
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To upload an xml in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
	
	public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				view as String
	* Purpose:				print various error messages on the screen.
	*
	********************************************************************/

	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((CancellationOfRotationNoAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {

			//Procedure Call
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
				ControllerUtil.setPageSuccessMessage(request,"Uploaded Successfully Successfully ");
			}
			//Procedure Call
			
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "upload";
		}
		
		((CancellationOfRotationNoAction) actn).setBean(null);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Procedure Call To Insert data from ST to LT table.
	*
	********************************************************************/
	
	public Object procCall() {
		// TODO Auto-generated method stub
		try {
			
			try {
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('CHSAE04')}");
				cs.execute();
				conn.close();
				
					
				return new String[] { "success",""};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
				return new String[] { "err", e.getMessage() };
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}// End of Method.
	//XML Upload ends
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		21-May-2012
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
	* Method Name:			showForAdd
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { sesInfo.getUserInfo().getUser_id(),sesInfo.getUserInfo().getLastLoginDate() };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,CancellationOfRotationNoAction.class.getName());
		
		return "add"; // Forward name
	}
	
	/********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page
	* 						Filtered Parameters.  
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String siteId= request.getParameter("site_id_rs");
		String rotationNo= request.getParameter("rotation_no_rs");
		String rotationDt= request.getParameter("rotation_dt_s_rs");
		String cancelStatus= request.getParameter("cancel_status_rs");
		String cancelStatusDate= request.getParameter("cancel_status_date_s_rs");
		String statusFlag= request.getParameter("statusFlagDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(siteId == null)
		{
			siteId = "";
		}
		if(rotationNo == null)
		{
			rotationNo = "";
		}
		
		if(rotationDt == null)
		{
			rotationDt = "";
		}
		
		if(cancelStatus == null)
		{
			cancelStatus = "";
		}
		
		if(cancelStatusDate == null)
		{
			cancelStatusDate = "";
		}
		if(statusFlag == null)
		{
			statusFlag = "";
		}
		
		String[] obArry = {
				siteId,
				rotationNo,
				rotationDt,
				cancelStatus,
				cancelStatusDate,
				statusFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CancellationOfRotationNoEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
		/* ****************************
		 * ADD PAGE VALIDATION Starts *
		 * ****************************/

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAdd(request, response, atn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateEdit(request, response, atn, "edit");
		}
		
		return null;
	}

	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Agent Delivery Order.  
	*
	********************************************************************/
	
	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, "Port Operation.Application.Cancellation Of Rotation No.Add");
		else
			ControllerUtil.setPageName(request, "Port Operation.Application.Cancellation Of Rotation No.Edit");
		
		
		boolean found = false,nan=false,notInRange=false,emptyDateField = false, inValidDate = false;
		
		if (actn != null)
		{
			bean = ((CancellationOfRotationNoAction) actn).getBean();
		}

		if (bean != null) 
		{
		/* ***************************************
		 * Mandatory & Duplicate Field Validation Starts 
		 * *************************************** */
			
			/* 'Site Id' Field validation Starts */
			if (bean.getSite_id() == null || bean.getSite_id().length() <= 0) {
				addFieldError("bean.site_id","Site Id is required.");
				found = true;
			}
			/* 'Site Id' Field validation Ends */
			
			/* 'Rotation No' Field validation Starts */
			if (bean.getRotation_no() == null || bean.getRotation_no().length() <= 0) {
				addFieldError("bean.rotation_no","Rotation No is required.");
				found = true;
			}
			/* 'Rotation No' Field validation Ends */

			/* 'Rotation Date' Field validation Starts */
			if (bean.getRotation_dt_s() == null || bean.getRotation_dt_s().length() <= 0) {
				addFieldError("bean.rotation_dt_s","Rotation Date is required.");
				found = true;
			}
			
			/* 'Rotation Date' Field validation Ends */
			
			/* 'Cancellation Status' Field validation Starts */
			if (bean.getCancel_status() == null || bean.getCancel_status().length() <= 0) {
				addFieldError("bean.cancel_status","Cacelellation Status is required.");
				found = true;
			}
			/* 'Cancellation Status' Field validation Ends */
			
			
			/* 'Cancellation Status Date' Field validation Starts */
			if (bean.getCancel_status_date_s() == null || bean.getCancel_status_date_s().length() <= 0) {
				addFieldError("bean.cancel_status_date_s","Cancellation Status Date is required.");
				found = true;
			}
			
			/* 'Cancellation Status Date' Field validation Ends */
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		
		nan = false; // Re-initialized flag variables to false.
		
				
		/* 'Rotation No' Field validation Starts */
		if( bean.getRotation_no().isEmpty() == false || bean.getRotation_no().length() > 0)
		{
			 //Iff 'Total Amount' is not an empty Field... 
			try
			{					
				
				if(Integer.parseInt(bean.getRotation_no()) > 9999999 || Integer.parseInt(bean.getRotation_no()) < 0)
				{
					notInRange = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if (nan || notInRange) {
				addFieldError("bean.rotation_no","Rotation No should be between 0 to 9999999");
				found = true;
			}
		}nan = false;notInRange=false;//End of If Block
		/* 'Rotation No' Field validation Ends */
							
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		
		/* Validation Logic:: 
		 * Rotation Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getRotation_dt_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getRotation_dt().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Rotation Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.rotation_dt_s","Rotation Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Cancellation Status Date Validation Ends*/
		
		/* Validation Logic:: 
		 * Cancellation Status Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getCancel_status_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getCancel_status_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Cancellation Status Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.cancel_status_date_s","Cancellation Status Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Rotation Date Validation Ends*/
		
		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		
		
		if (found)
		{		
						
			try {
				showForAdd(request,response);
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
	* Method Name:			validateEdit
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Agent Delivery Order.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, "Port Operation.Application.Cancellation Of Rotation No.add");
		else
			ControllerUtil.setPageName(request, "Port Operation.Application.Cancellation Of Rotation No.edit");
		
		boolean found = false, nan;
		
		if (actn != null)
		{
			bean = ((CancellationOfRotationNoAction) actn).getBean();
		}

		if (bean != null) 
		{
		/* ***************************************
		 * Mandatory & Duplicate Field Validation Starts 
		 * *************************************** */
			
			/* 'Site Id' Field validation Starts */
			if (bean.getSite_id() == null || bean.getSite_id().length() <= 0) {
				addFieldError("bean.site_id","Site Id is required.");
				found = true;
			}
			/* 'Site Id' Field validation Ends */
			
			/* 'Rotation No' Field validation Starts */
			if (bean.getRotation_no() == null || bean.getRotation_no().length() <= 0) {
				addFieldError("bean.rotation_no","Rotation No is required.");
				found = true;
			}
			/* 'Rotation No' Field validation Ends */

			/* 'Rotation Date' Field validation Starts */
			if (bean.getRotation_dt_s() == null || bean.getRotation_dt_s().length() <= 0) {
				addFieldError("bean.rotation_dt_s","Rotation Date is required.");
				found = true;
			}
			
			/* 'Rotation Date' Field validation Ends */
			
			/* 'Cancellation Status' Field validation Starts */
			if (bean.getCancel_status() == null || bean.getCancel_status().length() <= 0) {
				addFieldError("bean.cancel_status","Cacelellation Status is required.");
				found = true;
			}
			/* 'Cancellation Status' Field validation Ends */
			
			
			/* 'Cancellation Status Date' Field validation Starts */
			if (bean.getCancel_status_date_s() == null || bean.getCancel_status_date_s().length() <= 0) {
				addFieldError("bean.cancel_status_date_s","Cancellation Status Date is required.");
				found = true;
			}
			
			/* 'Cancellation Status Date' Field validation Ends */
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		
		nan = false; // Re-initialized flag variables to false.
		
				
		/* 'Rotation No' Field validation Starts */
		if( bean.getRotation_no().isEmpty() == false || bean.getRotation_no().length() > 0)
		{
			/* Iff 'Rotation No' is not an empty Field... */
			try
			{					
				Integer.parseInt(bean.getRotation_no());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.rotation_no","Rotation No should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'Rotation No' Field validation Ends */
							
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		if (found)
		{		
						
			try {
				showForAdd(request,response);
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
	
	
	
}
