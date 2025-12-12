/*********************************************************************
*
* File  Name:				UserAction.java 
* Date of Creation:		    07-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process User Page's request 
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


package controller.systemAdministration.master.user;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.systemAdministration.master.user.IUserSBeanGeneric;
import model.systemAdministration.master.user.UserDetailZoneEBean;
import model.systemAdministration.master.user.UserEBean;
import model.systemAdministration.master.user.UserNamePOJO;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.ModelUtil;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class UserAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	IUserSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> activeFlagDesc,themeDesc,defaultZoneDesc,extIntFlagDesc;
	
	
	private UserEBean bean;
	private UserDetailZoneEBean selectedUserDetailZoneEBean;
	
	public UserAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
			
		activeFlagDesc = new ArrayList<CntCombo>();
		themeDesc = new ArrayList<CntCombo>();
		defaultZoneDesc = new ArrayList<CntCombo>();
		extIntFlagDesc =  new ArrayList<CntCombo>();
		
		activeFlagDesc.add(new CntCombo("Y", "Yes"));		
		activeFlagDesc.add(new CntCombo("N", "No"));
		
		themeDesc.add(new CntCombo("them_1", "Blue"));		
		themeDesc.add(new CntCombo("them_2", "Green"));
		themeDesc.add(new CntCombo("them_4", "Black"));
		
		defaultZoneDesc.add(new CntCombo("Y", "Yes"));		
		defaultZoneDesc.add(new CntCombo("N", "No"));
		
		extIntFlagDesc.add(new CntCombo("I", "Internal"));		
		extIntFlagDesc.add(new CntCombo("E", "External"));
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************

		ControllerUtil.setPageName(request, "System Administration.Master.User.Add");		

		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((UserAction) actn).getBean();			
		}		
		
		ControllerUtil.setAuditInfo(request, bean);
		
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		
		// Zone List
		@SuppressWarnings("rawtypes")
		ArrayList userDetailZoneList = ControllerUtil.multiEntryCollectAll("zone_grid_id",request);// M.E. ************************
		bean.setUserDetailZones(userDetailZoneList);
		
		/********************************
		 * MULTI ENTRY END
		 ********************************/
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"User Added Successfully");
			return show(request,response,actn);			

		} else {			
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, "System Administration.Master.User.Add");
			return "add"; // Forward name
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList<UserEBean> ret = (ArrayList<UserEBean>) objLocalRemote.show(null);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,UserEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "System Administration.Master.User.Show");
		return "show"; // Forward name

	}
	
	public ArrayList<CntCombo> getActiveFlagDesc() {
		return activeFlagDesc;
	}


	public void setActiveFlagDesc(ArrayList<CntCombo> activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}


	public ArrayList<CntCombo> getThemeDesc() {
		return themeDesc;
	}


	public void setThemeDesc(ArrayList<CntCombo> themeDesc) {
		this.themeDesc = themeDesc;
	}


	public UserEBean getBean() {
		return bean;
	}


	public void setBean(UserEBean bean) {
		this.bean = bean;
	}


	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IUserSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IUserSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("UserSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IUserSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		07-MAY-2012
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
	* Date of Creation:		07-MAY-2012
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
			return (validateAddEdit(request, response, atn, "add"));
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForZoneOnAddPage")) {
			return (validateZoneDetailsForAddEdit(request, response, atn, "add"));
		}		
						/* ****************************
						 * ADD PAGE VALIDATION Ends *
						 * ****************************/
		/* ********************************************************************************************* */
						/* ****************************
						 * EDIT PAGE VALIDATION Starts *
						 * ****************************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			return (validateAddEdit(request, response, atn, "edit"));
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForZoneOnEditPage")) {
			return (validateZoneDetailsForAddEdit(request, response, atn, "edit"));
		}		
						/* ****************************
						 * EDIT PAGE VALIDATION Starts *
						 * ****************************/
		
		return null;		
	}


	public UserDetailZoneEBean getSelectedUserDetailZoneEBean() {
		return selectedUserDetailZoneEBean;
	}


	public void setSelectedUserDetailZoneEBean(
			UserDetailZoneEBean selectedUserDetailZoneEBean) {
		this.selectedUserDetailZoneEBean = selectedUserDetailZoneEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupZones
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Zone lookup table.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupZones(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		UserEBean userEBean = new UserEBean();
		
		@SuppressWarnings("rawtypes")
		ArrayList zoneList = ControllerUtil.multiEntryCollectAll("zone_grid_id",request);// M.E. ************************
		userEBean.setUserDetailZones(zoneList);
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateZonesLookup(userEBean);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, ZoneEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForZoneOnAddPage
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Last Port Of Calls Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForZoneOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "System Administration.Master.User.Add");
		String ret = onOkClickForZone(request,response,actn);
		return ret;
		
	}

	/*********************************************************************
	*
	* Method Name:			onOkClickForZoneOnEditPage
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Last Port Of Calls Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForZoneOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "System Administration.Master.User.Edit");
		String ret = onOkClickForZone(request,response,actn);
		return ret;
		
	}

	/*********************************************************************
	*
	* Method Name:			onOkClickForZone
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForZoneOnAddPage() and onOkClickForZoneOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
		
	private String onOkClickForZone(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		selectedUserDetailZoneEBean = ((UserAction) actn).getSelectedUserDetailZoneEBean();
		
		ControllerUtil.multiEntryAddEdit(actn,selectedUserDetailZoneEBean,"zone_grid_id",request,
				UserDetailZoneEBean.class.getName(),null,null,null);// M.E.
						
		((UserAction) actn).setSelectedUserDetailZoneEBean(null);
		
		ControllerUtil.setActiveTag(request, "1");
		
		//Newly Added Code on 08-12-2012
		if (actn != null)
		{
			bean = ((UserAction) actn).getBean();
		}

		if (bean != null) {
			request.setAttribute("USER_NM_LOV_VISIBLE","Y");
			if(bean.getExt_int_flag().equals("I"))
			{
				request.setAttribute("USER_NM_LOV_VISIBLE","N");
			}
		}		
				
		return ControllerUtil.multiEntryGetForward(request);//M.E.			
	}


	public ArrayList<CntCombo> getDefaultZoneDesc() {
		return defaultZoneDesc;
	}


	public void setDefaultZoneDesc(ArrayList<CntCombo> defaultZoneDesc) {
		this.defaultZoneDesc = defaultZoneDesc;
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		UserEBean ret = (UserEBean) objLocalRemote.getByPK(strPK);
		
		@SuppressWarnings("rawtypes")
		ArrayList userDetailZoneList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getUserDetailZones().toArray(), UserDetailZoneEBean.class.getName());
		
		
		ret.setUserDetailZones(null);
		
		if (ret != null) 
		{			
			ControllerUtil.setShowPageGridData(request,"zone_grid_id",userDetailZoneList,UserDetailZoneEBean.class.getName());			
			
		}
		ControllerUtil.multiEntryArrangeAll("zone_grid_id", request, userDetailZoneList,actn);// M.E. ************************
						
		if (actn != null)
		{
			((UserAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "System Administration.Master.User.Edit");
		
		//Newly Added Code on 08-12-2012
		request.setAttribute("USER_NM_LOV_VISIBLE","Y");
		if(ret.getExt_int_flag().equals("I"))
		{
			request.setAttribute("USER_NM_LOV_VISIBLE","N");
		}
		
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		09-MAY-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((UserAction) actn).getBean();			
		}

		UserEBean oldBean = (UserEBean) objLocalRemote.getByPK(bean.getUser_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
				
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		
		// Zone List
		@SuppressWarnings("rawtypes")
		ArrayList userDetailZoneList = ControllerUtil.multiEntryCollectAll("zone_grid_id",request);// M.E. ************************
		bean.setUserDetailZones(userDetailZoneList);
		
		/********************************
		 * MULTI ENTRY END
		 ********************************/
				
		Object ret = objLocalRemote.edit(bean);
		
				
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"User Modified Successfully");		
		} 
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
			ControllerUtil.setPageName(request, "System Administration.Master.User.Edit");
			
			return "edit"; // Forward name
		}
				
		ControllerUtil.multiEntryClean(request);
		((UserAction) actn).setBean(null);
		
		return show(request,response,actn);
	}


	public ArrayList<CntCombo> getExtIntFlagDesc() {
		return extIntFlagDesc;
	}


	public void setExtIntFlagDesc(ArrayList<CntCombo> extIntFlagDesc) {
		this.extIntFlagDesc = extIntFlagDesc;
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForZoneOnAddPage
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForZoneOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "System Administration.Master.User.Add");
		
		return onGridClickForZoneOn(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForZoneOnEditPage
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForZoneOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "System Administration.Master.User.Edit");
		
		
		
		return onGridClickForZoneOn(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForLastPortCall
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForZoneOn(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((UserAction)actn).getSelectedUserDetailZoneEBean(), "zone_grid_id", "bean", "selectedUserDetailZoneEBean", request);
		ControllerUtil.setActiveTag(request, "1");		
		
		String[] gridIds={"zone_grid_id"};
		String[] ebeanClassName={UserDetailZoneEBean.class.getName()};
				
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//Newly Added Code on 08-12-2012
		if (actn != null)
		{
			bean = ((UserAction) actn).getBean();
		}

		if (bean != null) {
			request.setAttribute("USER_NM_LOV_VISIBLE","Y");
			if(bean.getExt_int_flag().equals("I"))
			{
				request.setAttribute("USER_NM_LOV_VISIBLE","N");
			}
		}		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
//	/*********************************************************************
//	*
//	* Method Name:			lookupEmployee
//	* Date of Creation:		14-MAY-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
//	* Outputs:				java.lang.String
//	* Purpose:				To display the Employee lookup table.
//	*
//	********************************************************************/
//	
//	public String lookupEmployee(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.populateEmployeeLookup(null);
//
//		if (ret != null)
//			try {
//				ControllerUtil.setLookupResult(request, response, ret, CHLPEmployeeEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name
//	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Agent.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
	
		boolean found = false, defaultZoneFlag = false;
		
		int noOfDefaultZone = 0;
		
		if (actn != null)
		{
			bean = ((UserAction) actn).getBean();
		}

		if (bean != null) {
			
			//Newly Added Code on 08-12-2012
			request.setAttribute("USER_NM_LOV_VISIBLE","Y");
			if(bean.getExt_int_flag().equals("I"))
			{
				request.setAttribute("USER_NM_LOV_VISIBLE","N");
			}
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'User Name' Field validation Starts */
			if (bean.getUser_name() == null || bean.getUser_name().length() <= 0) {
				addFieldError("bean.user_name","User Name is required.");
//				addFieldError("bean.employee_roll","");
				found = true;
			}
			/* 'User Name' Field validation Ends */
			
			
			/* 'Login ID' Field validation Starts */
			if (bean.getLogin_id() == null || bean.getLogin_id().length() <= 0) {
				addFieldError("bean.login_id","Login ID is required.");
				found = true;
			}
			else
			{
				if(pageName.equals("add"))
				{
					String result = (String)objLocalRemote.checkLoginIdExists(bean.getLogin_id());
				    
					if(result.equals("Exsists"))
				    {
						addFieldError("bean.login_id","Login ID is already taken by another User");
						found = true;
				    }					
				}
				else
				{
					String result = (String)objLocalRemote.chkLoginIdExistsForOtherUsrs(new Object[]{bean.getLogin_id(),bean.getUser_id()});
				    
					if(result.equals("Exsists"))
				    {
						addFieldError("bean.login_id","Login ID is already taken by another User");
						found = true;
				    }	
					
				}
			}
			/* 'Login ID' Field validation Ends */
			
			if(pageName.equals("add"))
			{
				/* 'Password' Field validation Starts */
				if (bean.getLogin_password() == null || bean.getLogin_password().length() <= 0) {
					addFieldError("bean.login_password","Password is required.");
					found = true;
				}
				else
				{
					if (bean.getLogin_password().length() < 6) {
						addFieldError("bean.login_password","Password must be 6 charcters long.");
						found = true;
					}
					else
					{
						if(!this.isAlphaNumeric(bean.getLogin_password()))
						{
							addFieldError("bean.login_password","Password must contains alphanumeric charcters.");
							found = true;
						}
						
						/* 'Re-Enter Password' Field validation Starts */
						if (bean.getReEnterLoginPassword() == null || bean.getReEnterLoginPassword().length() <= 0) {
							addFieldError("bean.reEnterLoginPassword","Re-enter Password is required.");
							found = true;
						}
						else
						{
							if (!(bean.getLogin_password().equals(bean.getReEnterLoginPassword()))) {
								addFieldError("bean.reEnterLoginPassword", "Password and Re-enter Password is not same");
								found = true;
							}
						}
						/* 'Re-Enter Password' Field validation Ends */				
					}
				}
				/* 'Password' Field validation Ends */
			}// End of Outer most if block.
			
			
			//************************************************			
			
			/* 'Email ID' Field validation Starts */
		/*	if (bean.getEmail_id() == null || bean.getEmail_id().length() <= 0) {
				addFieldError("bean.email_id","Email ID is required.");
				found = true;
			}
			else
			{ */
			/*	boolean isValidEmail = isEmailValid(bean.getEmail_id());
				if(!isValidEmail)
				{
					addFieldError("bean.email_id","Invalid Email ID");
					found = true;				
				}
				else
				{
					Object objArry[] = {
							bean.getEmail_id(),
							bean.getUser_id(),
							pageName
					};
					
					String result = (String)objLocalRemote.checkEmailIdExists(objArry);
				    
					if(result.equals("Exsists"))
				    {
						addFieldError("bean.email_id","Email ID already Exists");
						found = true;
				    }
				}*/
		//	}
			/* 'Email ID' Field validation Ends */
			
		}// End of If-Block.
		
		/* ~~~~~~~~~~~~~~~~~~~~~
		 * Detail Validations :: 
		 * ~~~~~~~~~~~~~~~~~~~~~
		 * The following parts Validates that atleast one record exists for each detail,
		 * When the User Wants to Submit the record Permanently...
		 * ------------------------------------------------------------------------------*/
		if(!found)
		{
			@SuppressWarnings("rawtypes")
			ArrayList userDetailZoneList = ControllerUtil.multiEntryCollectAll("zone_grid_id",request);// M.E. ************************
			if(userDetailZoneList.size() <= 0) 
			{
				try {
					ControllerUtil.setPageErrorMessage(request, "Can't Submit, First Enter Zone Details");
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
									
				ControllerUtil.setActiveTag(request, "1");
				found = true;
			}
			else
			{
				defaultZoneFlag = false;
				noOfDefaultZone = 0;
				for(int ctr = 0;userDetailZoneList != null && ctr < userDetailZoneList.size();ctr++)
				{
					UserDetailZoneEBean userDetailZoneEBean = (UserDetailZoneEBean)userDetailZoneList.get(ctr);
					
					if(userDetailZoneEBean.getDefault_zone().equals("Y"))
					{
						defaultZoneFlag = true;
						noOfDefaultZone++;
					}
				}
				if(!defaultZoneFlag || noOfDefaultZone > 1)
				{
					try {
						ControllerUtil.setPageErrorMessage(request, "Can't Submit, Default Zone must be 'Yes' only for One Zone ");
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
									
					found = true;
					ControllerUtil.setActiveTag(request, "1");
				}
			}
		
		}
		if (found) 
		{		
			String[] gridIds={"zone_grid_id"};
			String[] ebeanClassName={UserDetailZoneEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, "System Administration.Master.User.Add");		
			}
			else
			{
				ControllerUtil.setPageName(request, "System Administration.Master.User.Edit");		
			}
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else 
		{
			return null;
		}//End of If-Else Block.
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			isEmailValid
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		java.lang.String
	* Outputs:				Boolean
	* Purpose:				Validate email address using Java reg ex. 
	* 						This method checks if the input string is a valid email address. 
	* 						@param email String. Email address to validate 
	* 						@return boolean: true if email address is valid, false otherwise.
	********************************************************************/
	
	private boolean isEmailValid(String email)
	{  
		boolean isValid = false;
		/* 
			Email format: A valid email address will have following format: 
			         [\\w\\.-]+: Begins with word characters, (may include periods and hypens). 
			     @: It must have a '@' symbol after initial characters. 
			     ([\\w\\-]+\\.)+: '@' must follow by more alphanumeric characters (may include hypens.). 
			 This part must also have a "." to separate domain and subdomain names. 
			     [A-Z]{2,4}$ : Must end with two to four alaphabets. 
			 (This will allow domain names with 2, 3 and 4 characters e.g pa, com, net, wxyz) 
			  
			 Examples: Following email addresses will pass validation 
			 achintya_dey@yahoo.co.in 
		*/  
		
		//Initialize reg ex for email.  
		String expression = "^[\\w\\.-]+@([\\w\\-]+\\.)+[A-Z]{2,4}$";  
		CharSequence inputStr = email;  
		
		//Make the comparison case-insensitive.  
		Pattern pattern = Pattern.compile(expression,Pattern.CASE_INSENSITIVE);  
		Matcher matcher = pattern.matcher(inputStr);  
		if(matcher.matches())
		{  
			isValid = true;  
		}  
		return isValid;
	}


	/*********************************************************************
	*
	* Method Name:			validateZoneDetailsForAddEdit
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Zone Details Tab of User.  
	*
	********************************************************************/
	
	private Object validateZoneDetailsForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
				
		if (actn != null)
		{			
			bean = ((UserAction) actn).getBean();
			selectedUserDetailZoneEBean = ((UserAction) actn).getSelectedUserDetailZoneEBean();	
		}

		if (selectedUserDetailZoneEBean != null) 
		{
			//Newly Added Code on 08-12-2012
			request.setAttribute("USER_NM_LOV_VISIBLE","Y");
			if(bean.getExt_int_flag().equals("I"))
			{
				request.setAttribute("USER_NM_LOV_VISIBLE","N");
			}
			
			if(selectedUserDetailZoneEBean.getZone_id() == null || selectedUserDetailZoneEBean.getZone_id().length() <= 0)
			{
				addFieldError("selectedUserDetailZoneEBean.zone_id","Zone is required.");
				found = true;
			}			
			
		}	
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found) 
		{		
			String[] gridIds={"zone_grid_id"};
			String[] ebeanClassName={UserDetailZoneEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, "System Administration.Master.User.Add");		
			}
			else
			{
				ControllerUtil.setPageName(request, "System Administration.Master.User.Edit");		
			}
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else 
		{
			return null;
		}//End of If-Else Block.
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			lookupUserName
	* Date of Creation:		22-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the User Name lookup table.
	*
	********************************************************************/
	
	public String lookupUserName(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUserNameLookup(paramLists);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, UserNamePOJO.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			isAlphaNumeric
	* Date of Creation:		24-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		java.lang.String
	* Outputs:				Boolean
	* Purpose:				Checks whether a given String contains any alphanumeric values or not.
	* 						If alphanumeric values found then it returns true; otherwise false.
	********************************************************************/
	private boolean isAlphaNumeric(String str)
	{  
		boolean isValid = false, charPresent = false, numericPresent = false;
		
		str = str.toUpperCase();
		
		for(int ctr = 0; ctr < str.length(); ctr++)
		{
			if(str.charAt(ctr) >= 'A' && str.charAt(ctr) <= 'Z')
				charPresent = true;
				
			if(str.charAt(ctr) >= '0' && str.charAt(ctr) <= '9')
				numericPresent = true;
		}
		if(charPresent && numericPresent)
		{
			isValid = true;
		}
		return isValid;
	}
}//End of Class.
