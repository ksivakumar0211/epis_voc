/*********************************************************************
*
* File Name:				SubModuleAllocationToRoleAction.java 
* Date of Creation:		    23-MAR-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Sub Module Allocation To Role Page's request 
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

package controller.systemAdministration.transaction.subModuleAllocationToRole;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.systemAdministration.master.module.ModuleEBean;
import model.systemAdministration.master.page.PageEBean;
import model.systemAdministration.transaction.moduleAllocationToRole.ModuleAllocationToRoleEBean;
import model.systemAdministration.transaction.roleCreation.RoleEBean;
import model.systemAdministration.transaction.subModuleAllocationToRole.ISubModuleAllocationToRoleSBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class SubModuleAllocationToRoleAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	ISubModuleAllocationToRoleSBeanGeneric objLocalRemote = null;
	private ModuleAllocationToRoleEBean bean;
	
	private static final String ADD_PAGE_NAME 	= "System Administration.Transaction.Sub Module Allocation To Role.Allocate";	
	private static final String SHOW_PAGE_NAME 	= "System Administration.Transaction.Sub Module Allocation To Role.Show/De-allocate";
		
	
	
	public SubModuleAllocationToRoleAction() {
		super();	
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ISubModuleAllocationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ISubModuleAllocationToRoleSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("SubModuleAllocationToRoleSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ISubModuleAllocationToRoleSBeanGeneric) obj;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		23-MAR-2013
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
	* Date of Creation:		23-MAR-2013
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, atn, "add");
		}
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);

		showForAdd(request, response);
		
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((SubModuleAllocationToRoleAction) actn).getBean();
			
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Sub Module Allocated Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		bean.setModule_id(null);
		bean.setModuleDesc(null);
		
		bean.setParentpageid(null);
		bean.setSubModuleDesc(null);
		
		((SubModuleAllocationToRoleAction) actn).setBean(bean);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
				
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(null);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,ModuleAllocationToRoleEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(null);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,ModuleAllocationEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}

	
	/*********************************************************************
	*
	* Method Name:			lookupRole
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Role lookup table.
	*
	********************************************************************/
	
	public String lookupRole(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateRoleLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, RoleEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupModule
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Module lookup table.
	*
	********************************************************************/
	
	public String lookupModule(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String paramLists = (String) request.getParameter("paramLists");
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateModuleLookup(paramLists);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, ModuleEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookupSubModule
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Sub Module lookup table.
	*
	********************************************************************/
	
	public String lookupSubModule(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String paramLists = (String) request.getParameter("paramLists");
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateSubModuleLookup(paramLists);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, PageEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		Object resultObject = ControllerUtil.getFieldValueFrmFilteredSearchMultiple("roleDesc,moduleDesc,subModuleDesc",request);
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(resultObject);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ModuleAllocationToRoleEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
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

		ret = objLocalRemote.delete(pkValArry);
			
		if (((String[])ret)[0].equals("success"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Sub Module De-allocated Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);	
		} else {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Sub Module Allocation");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);				
		}
		
		
		return filteredShow(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn,String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((SubModuleAllocationToRoleAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Role' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRole_id(),"Role","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.role_id",chkFldErrMsg);
				found = true;
			}
			/* 'Role' Field validation Ends */	
			
			/* 'Module' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getModule_id(),"Module","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.module_id",chkFldErrMsg);
				found = true;
			}
			/* 'Module' Field validation Ends */
			
			/* 'Sub Module' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getParentpageid(),"Sub Module","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.parentpageid",chkFldErrMsg);
				found = true;
			}
			/* 'Sub Module' Field validation Ends */
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);

			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	public ModuleAllocationToRoleEBean getBean() {
		return bean;
	}

	public void setBean(ModuleAllocationToRoleEBean bean) {
		this.bean = bean;
	}

}// End of Action Class
