package controller.portOperation.application.letExportOrderApplication;


/*********************************************************************
*
* File Name:LetExportOrderApplicationAction.java 
* Date of Creation:		    12-MAY-2012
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
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.letExportOrderApplication.ILetExportOrderApplicationSBeanGeneric;
import model.portOperation.application.letExportOrderApplication.LetExportOrderApplicationEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class LetExportOrderApplicationAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	ILetExportOrderApplicationSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc;
	
	private LetExportOrderApplicationEBean bean;
	
	private static final String ADD_PAGE_NAME = "Port Operation.Application.Let Export Order Application.Add";
	private static final String EDIT_PAGE_NAME = "Port Operation.Application.Let Export Order Application.Edit";	
	private static final String SHOW_PAGE_NAME = "Port Operation.Application.Let Export Order Application.Show";
	private static final String VIEW_PAGE_NAME = "Port Operation.Application.Let Export Order Application.View";
	private static final String UPLOAD_PAGE_NAME = "Port Operation.Application.Let Export Order Application.Upload";
	
	public LetExportOrderApplicationAction()  // No Argument Constructor of The Class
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
	
	
	public LetExportOrderApplicationEBean getBean() {
		return bean;
	}
	public void setBean(LetExportOrderApplicationEBean bean) {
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
			
		statusFlagDesc.add(new CntCombo("S", "Yes"));
		statusFlagDesc.add(new CntCombo("D", "No"));	//status flag changed on 10.12.2013 as per Tender Line Item
		
		
		/*Detail Tab Drop Down Ends Here*/
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ILetExportOrderApplicationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LetExportOrderApplicationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILetExportOrderApplicationSBeanGeneric) obj;

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		12-MAY-2012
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
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((LetExportOrderApplicationAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);		
		//String portID = sesInfo.getUserInfo().getSelectedZoneID();		
		
		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */
		//bean.setCreated_by("A0001");
		bean.setCreated_on(new Date());
		/* Hard Code End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Let Export Order Application Added Successfully "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);
			return "add";
		}
		
		((LetExportOrderApplicationAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		//showForAdd(request, response);		
		return show( request, response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		12-MAY-2012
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
		
		LetExportOrderApplicationEBean ret = (LetExportOrderApplicationEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		
		
		if (actn != null)
		{
			((LetExportOrderApplicationAction) actn).setBean(ret);			
		}

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		if (ret.getStatus_flag().equals("S")|| ret.getLeo_activity().equals("Y")) {
			ret.setStatus_flag("S");
			
			ControllerUtil.setPageName(request,VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);
		}
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		12-MAY-2012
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
			bean = ((LetExportOrderApplicationAction) actn).getBean();
		}
		
		LetExportOrderApplicationEBean oldBean = (LetExportOrderApplicationEBean) objLocalRemote.getByPK(new String[] {bean.getChpoe07_document_number(),bean.getChpoe07_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Let Export Order Application
				
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Let Export Order Application Modified Successfully");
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
				al.add("Let Export Order Application Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Can't Delete Let Export Order Application...");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			ArrayList al = new ArrayList();
			al.add("Can't Delete Let Export Order Application...");
			al.add("Let Export Order Application is already Verified");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);
	}
	
	/*******************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,
	* 						Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page 
	* 						Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String siteId= request.getParameter("site_id_rs");
		String sbNo= request.getParameter("sb_no_rs");
		String sbDate= request.getParameter("sb_date_s_rs");
		String rotationNo= request.getParameter("rotation_no_rs");
		String rotationDt= request.getParameter("rotation_dt_s_rs");
		String natureOfCargo= request.getParameter("nature_of_cargo_rs");
		String statusFlag= request.getParameter("statusFlagDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(siteId == null)
		{
			siteId = "";
		}
		if(sbNo == null)
		{
			sbNo = "";
		}
		
		if(sbDate == null)
		{
			sbDate = "";
		}
		
		if(rotationNo == null)
		{
			rotationNo = "";
		}
		
		if(rotationDt == null)
		{
			rotationDt = "";
		}
		
		if(natureOfCargo == null)
		{
			natureOfCargo = "";
		}
		if(statusFlag == null)
		{
			statusFlag = "";
		}
		
		String[] obArry = {
				siteId,
				sbNo,
				sbDate,
				rotationNo,
				rotationDt,
				natureOfCargo,
				statusFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LetExportOrderApplicationEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		12-MAY-2012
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
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { //sesInfo.getUserInfo().getUser_id(),
				/* Hard Code Start */
				"A0001",
				/* Hard Code Start */
				
				sesInfo.getUserInfo().getLastLoginDate() };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,LetExportOrderApplicationAction.class.getName());
		
		return "add"; // Forward name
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
			ControllerUtil.setShowPageGridData(request,null,ret,LetExportOrderApplicationEBean.class.getName());
		}*/
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		12-MAY-2012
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
			return validateAddEdit(request, response, atn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, atn, "edit");
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Agent Delivery Order.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false,nan=false,notInRange=false,emptyDateField = false, inValidDate = false;
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, "Port Operation.Application.Let Export Order Application.Add");
		else
			ControllerUtil.setPageName(request, "Port Operation.Application.Let Export Order Application.Edit");
		
		
		if (actn != null)
		{
			bean = ((LetExportOrderApplicationAction) actn).getBean();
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
			
			/* 'SB No' Field validation Starts */
			if (bean.getSb_no() == null || bean.getSb_no().length() <= 0) {
				addFieldError("bean.sb_no","SB No is required.");
				found = true;
			}
			/* 'SB No' Field validation Ends */

			/* 'SB Date' Field validation Starts */
			if (bean.getSb_date_s() == null || bean.getSb_date_s().length() <= 0) {
				addFieldError("bean.sb_date_s","SB Date is required.");
				found = true;
			}
			
			
			/* 'SB Date' Field validation Ends */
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
			 //Iff 'Rotation No' is not an empty Field... 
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
		
		/* 'SB No' Field validation Starts */
		if( bean.getSb_no().isEmpty() == false || bean.getSb_no().length() > 0)
		{
			 //Iff 'Rotation No' is not an empty Field... 
			try
			{					
				
				if(Integer.parseInt(bean.getSb_no()) > 9999999 || Integer.parseInt(bean.getSb_no()) < 0)
				{
					notInRange = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if (nan || notInRange) {
				addFieldError("bean.sb_no","Rotation No should be between 0 to 9999999");
				found = true;
			}
		}nan = false;notInRange=false;// End Of If Block.
		/* 'Rotation No' Field validation Ends */
							
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		/* Validation Logic:: 
		 * SB Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getSb_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getSb_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'SB Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.sb_date_s","SB Date should be less than or equal to Current Date.");
			found = true;
		}
		/* SB Date Validation Ends*/
		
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
		/* Rotation Date Validation Ends*/
		
		/* Validation Logic:: 
		 * LEO Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getLeo_dt_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getLeo_dt().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'LEO Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.leo_dt_s","LEO Date should be less than or equal to Current Date.");
			found = true;
		}
		/* LEO Date Validation Ends*/
		
		
		
		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		
		/** numeric validation added on 10.12.2013 **/
		String chkFldErrMsg = null;
		chkFldErrMsg = ValidateUtil.chkFld(bean.getQuantity(),"Quantity","PF#15,3");
		if (chkFldErrMsg != null) {
			addFieldError("bean.quantity",chkFldErrMsg);
			found = true;
		}
		
		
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
	* Method Name:			upload
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To upload an xml in DataBase.
	* Called:				Upload link clicked on menu
	*
	**********************************************************************/
	
	public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
	}	
	
	/***********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,Object
	* Outputs:				view as String
	* Purpose:				print various error messages on the screen.
	*
	************************************************************************/

	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((LetExportOrderApplicationAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {

			/*Procedure Call*/
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****Procedure Called Successfully****");
				ControllerUtil.setPageSuccessMessage(request,"Uploaded Successfully Successfully ");
			}
			
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "upload";
		}
		
		((LetExportOrderApplicationAction) actn).setBean(null);
		return show(request,response,actn);
	}
	
	/***************************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Procedure Call To Insert data from ST to LT table.
	*
	****************************************************************************/
	
	public Object procCall() {
		// TODO Auto-generated method stub
		try {
			
			try {
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('CHPOE07')}");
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
	* Method Name:			generateReport
	* Date of Creation:		31-JAN-2014
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report from Show Page.
	*
	********************************************************************/
	
	public String generateReport(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String pkArry[] = request.getParameter("pk").split(",");
		bean = new LetExportOrderApplicationEBean();
		bean.setChpoe07_document_number(pkArry[0]);
		bean.setChpoe07_amendment_number(pkArry[1]);
		return "reportFrmShowPage";
	}
}
