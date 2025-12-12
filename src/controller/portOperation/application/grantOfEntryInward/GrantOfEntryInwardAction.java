package controller.portOperation.application.grantOfEntryInward;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.grantOfEntryInward.GrantOfEntryInwardEBean;
import model.portOperation.application.grantOfEntryInward.IGrantOfEntryInwardSBeanGeneric;

import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;


import controller.portOperation.application.shutOutCargo.ShutOutCargoAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class GrantOfEntryInwardAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;

	IGrantOfEntryInwardSBeanGeneric objLocalRemote = null;
	
	private static final String ADD_PAGE_NAME = "Port Operation.Application.Grant Of Entry Inward.Add";
	private static final String EDIT_PAGE_NAME = "Port Operation.Application.Grant Of Entry Inward.Edit";	
	private static final String SHOW_PAGE_NAME = "Port Operation.Application.Grant Of Entry Inward.Show";
	private static final String VIEW_PAGE_NAME = "Port Operation.Application.Grant Of Entry Inward.View";
	private static final String UPLOAD_PAGE_NAME = "Port Operation.Application.Grant Of Entry Inward.Upload";

	private GrantOfEntryInwardEBean bean;
	private ArrayList<CntCombo> statusFlagDesc;
	
	public GrantOfEntryInwardAction() {
		super();
		populateDropDown();
		objLocalRemote =  getSBean();
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		statusFlagDesc = new ArrayList<CntCombo>();
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));		 
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				controller.portOperation.application.grantOfEntryInward
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private IGrantOfEntryInwardSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("GrantOfEntryInwardSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IGrantOfEntryInwardSBeanGeneric) obj;
	}
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);

		return "add";
	}
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() };


		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);

		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,GrantOfEntryInwardEBean.class.getName());

		return "add"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((GrantOfEntryInwardAction) actn).getBean();
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] obArry = {
				 sesInfo.getUserInfo().getUser_id()
				   };				

		ControllerUtil.setAuditInfo(request, bean);

		bean.setCreated_by(obArry[0]);
		bean.setCreated_on(new Date());

		
		Object ret = objLocalRemote.add(bean);

		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Grant Of Entry Inward Added Successfully "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		((GrantOfEntryInwardAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);

		showForAdd(request, response);

		return "add"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		14-MAY-2012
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
		/* ************** Upload Page ************** */
		

		return null;
	}
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		14-MAY-2012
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
		ArrayList ret = (ArrayList) objLocalRemote.show(new String[]{obArry[0]});

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,GrantOfEntryInwardEBean.class.getName());
		}*/
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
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
		
		
		String customHouseCode = request.getParameter("custom_house_code_rs");
		String igmNo = request.getParameter("igm_no_rs");
		String igmDate = request.getParameter("igm_date_s_rs");
		String dateOfEntryInward = request.getParameter("date_of_entry_inward_s_rs");
		String statusFlag = request.getParameter("statusFlagDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(customHouseCode == null)
		{
			customHouseCode = "";
		}
		if(igmNo == null)
		{
			igmNo = "";
		}
		
		if(igmDate == null)
		{
			igmDate = "";
		}
		
		if(dateOfEntryInward == null)
		{
			dateOfEntryInward = "";
		}
		
		if(statusFlag == null)
		{
			statusFlag = "";
		}
		
		String[] obArry = {
				customHouseCode,
				igmNo,
				igmDate,
				dateOfEntryInward,
				statusFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,GrantOfEntryInwardEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		14-MAY-2012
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
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		GrantOfEntryInwardEBean ret = (GrantOfEntryInwardEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});				
		if (actn != null)
		{
			((GrantOfEntryInwardAction) actn).setBean(ret);
		}
		
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}				
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		14-MAY-2012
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
			bean = ((GrantOfEntryInwardAction) actn).getBean();
		}
		GrantOfEntryInwardEBean oldBean = (GrantOfEntryInwardEBean) objLocalRemote.getByPK(new String[] {bean.getChsai02_document_number(),bean.getChsai02_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Grant Of Entry Inward Application Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		31-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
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
	* Date of Creation:		26-JUL-2011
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
			bean = ((GrantOfEntryInwardAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			/*Procedure Call*/
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
			}
			/*Procedure Call*/
			ControllerUtil.setPageSuccessMessage(request,"Uploaded Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "upload";
		}
		
		((GrantOfEntryInwardAction) actn).setBean(null);
		return show(request,response,actn);
	}
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Payment Status.
	*
	********************************************************************/

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub

		boolean found = false,nan;		
		

		if (actn != null)
		{
			bean = ((GrantOfEntryInwardAction) actn).getBean();
		}

		if (bean != null) {

			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */

			
			if (bean.getCustom_house_code() == null || bean.getCustom_house_code().length() <= 0) {
				addFieldError("bean.custom_house_code","Custom House Code is required.");
				found = true;
			}	
			if (bean.getIgm_no() == null || bean.getIgm_no().length() <= 0) {
				addFieldError("bean.igm_no","IGM NO is required.");
				found = true;
			}	
			if (bean.getIgm_date() == null && bean.getIgm_date_s().length() <= 0 ) {
				addFieldError("bean.igm_date_s","IGM Date is required.");
				found = true;
			} 
			if (bean.getDate_of_entry_inward() == null && bean.getDate_of_entry_inward_s().length() <= 0) {
				addFieldError("bean.date_of_entry_inward_s","Date Of Entry Inward is required.");
				found = true;
			}
			if (bean.getStatus_flag() == null ) {
				addFieldError("bean.status_flag","Status flag is required.");
				found = true;
			}
			
			
		}	
		
		
		nan=false;
		if( bean.getIgm_no().isEmpty() == false || bean.getIgm_no().length() > 0)
		{
			/* Iff 'Igm_no' is not an empty Field... */
			try
			{					
				Integer.parseInt(bean.getIgm_no());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.igm_no","IGM Number should be numeric.");
				found = true;			
			}
		}
		if (found)
		{
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, "Port Operation.Application.Grant Of Entry Inward.Add");		
			}
			else
			{
				ControllerUtil.setPageName(request, "Port Operation.Application.Grant Of Entry Inward.Edit");
			}
			try {
				showForAdd(request, response);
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

	public GrantOfEntryInwardEBean getBean() {
		return bean;
	}

	public void setBean(GrantOfEntryInwardEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		24-MAY-2012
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
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('CHSAI02')}");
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
	* Method Name:			delete
	* Date of Creation:		03-MAY-2012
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
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		if(pkValArry[2].equals("D"))
			ret = objLocalRemote.delete(pkValArry);
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Only Draft Records can be deleted");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			return show(request,response,actn);
		}
		}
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
	

}
