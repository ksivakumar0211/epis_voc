/*********************************************************************
*
* File Name:				PageLevelRoleAllocationAction.java 
* Date of Creation:		    22-MAR-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Page Level Role Allocation Page's request 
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


package controller.systemAdministration.transaction.pageLevelRoleAllocation;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.systemAdministration.master.accessKey.AccessKeyEBean;
import model.systemAdministration.master.module.ModuleEBean;
import model.systemAdministration.master.page.PageEBean;
import model.systemAdministration.transaction.pageLevelRoleAllocation.IPageLevelRoleAllocationSBeanGeneric;
import model.systemAdministration.transaction.roleCreation.RoleEBean;
import model.systemAdministration.transaction.userRoleAllocation.RoleAccessEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class PageLevelRoleAllocationAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	IPageLevelRoleAllocationSBeanGeneric objLocalRemote = null;
	private RoleAccessEBean bean;
	
	private static final String  ALLOCATE_DEALLOCATE_PAGE_NAME = "System Administration.Transaction.Page Level Role Allocation.Allocate/De-Allocate";
	
	public PageLevelRoleAllocationAction() {
		super();		
		objLocalRemote = getSBean();
	}
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		29-MAR-2013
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("showAccessKeys")) 
		{
			return validateAllocateDeallocate(request, response, actn, "allocateOrDeallocate");
		}
		return null;		
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		22-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IPageLevelRoleAllocationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPageLevelRoleAllocationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PageLevelRoleAllocationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPageLevelRoleAllocationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			allocateOrDeallocate
	* Date of Creation:		22-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the allocateOrDeallocate page.
	*
	********************************************************************/
	
	public String allocateOrDeallocate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	

		ControllerUtil.setPageName(request, ALLOCATE_DEALLOCATE_PAGE_NAME);

		return "allocateOrDeallocate";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupRole
	* Date of Creation:		22-MAR-2013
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
	* Date of Creation:		22-MAR-2013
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
	* Method Name:			showAccessKeys
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String showAccessKeys(HttpServletRequest request,
			HttpServletResponse response,Object actn) throws Exception {
				
		if (actn != null) {
			bean = ((PageLevelRoleAllocationAction) actn).getBean();			
		}
//		
		String onlookup = request.getParameter("onlookup");
//		System.out.println("onlookup="+onlookup);
		
		String rights = request.getParameter("rights");
		
		int alloc = 0, dealloc =0;
		if(rights!=null && rights.length()>0){
				System.out.println("Allocating Deallocating Rights: "+rights);
				String[] rightsArray = rights.split(",");
				
				for(int i=0;i<rightsArray.length;i++){
					String[] rightArray = rightsArray[i].split(":");
					if(rightArray[1].equals("null") && rightArray[2].equals("Y")){
						bean.setAccess_key(rightArray[0]);
						ControllerUtil.setAuditInfo(request, bean);
						objLocalRemote.add(bean);
						alloc++;
					}
					if(!rightArray[1].equals("null") && rightArray[2].equals("N")){
						objLocalRemote.delete(new Object[]{rightArray[1],bean.getModuleID()});
						dealloc++;
					}
				}
		}
		@SuppressWarnings("rawtypes")
		ArrayList al = new ArrayList();
		al.add("Page Level Role Allocated:"+alloc+", De-allocated:"+dealloc+" Successfully");
		
		if(onlookup.equals("N"))
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);

		String obArry[] = {
				bean.getRole_id(),
				bean.getModuleID(),
				bean.getPageId(),
				bean.getSubModuleId(),				
				bean.getRoleDesc(),
				bean.getModuleDesc(),
				bean.getPageName(),
				bean.getSubModuleDesc()
						};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showAccessKeys(obArry);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,AccessKeyEBean.class.getName());
		
		ControllerUtil.setPageName(request, ALLOCATE_DEALLOCATE_PAGE_NAME);

		return "allocateOrDeallocate";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupSubModule
	* Date of Creation:		22-MAR-2013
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
	* Method Name:			lookupPage
	* Date of Creation:		22-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Page lookup table.
	*
	********************************************************************/
	
	public String lookupPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePageLookup(paramLists);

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
	* Method Name:			allocateUserRights
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String allocateUserRights(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

				
		String strPK = (String) request.getParameter("pk");
		
		String param[] = strPK.split(",");
		
		
		AccessKeyEBean accessKeyEBean = (AccessKeyEBean) objLocalRemote.getAccessKeyEBeanByPK(param[0]);
		
		RoleAccessEBean roleAccessEBean = new RoleAccessEBean();
		
		roleAccessEBean.setAccess_key(accessKeyEBean.getAccess_key());
		roleAccessEBean.setRole_id(param[1]);
		roleAccessEBean.setModuleID(param[2]);
		roleAccessEBean.setPageId(param[3]);
		roleAccessEBean.setSubModuleId(param[4]);
		roleAccessEBean.setRoleDesc(param[5]);		
		roleAccessEBean.setModuleDesc(param[6]);
		roleAccessEBean.setPageName(param[7]);
		roleAccessEBean.setSubModuleDesc(param[8]);
		
		ControllerUtil.setAuditInfo(request, roleAccessEBean);
		
		Object ret = objLocalRemote.add(roleAccessEBean);
		
		if (((String[])ret)[0].equals("success"))
		{
			
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Page Level Role Allocated Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Page Level Role Allocation");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
						
		if (actn != null) {
			((PageLevelRoleAllocationAction) actn).setBean(roleAccessEBean);
			
		}

		return showAccessKeys(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			deAllocateUserRights
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To Delete a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String deAllocateUserRights(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

				
		String strPK = (String) request.getParameter("pk");
		
		String param[] = strPK.split(",");
		
		Object obParams[] = {param[9],param[2]};
		
		Object ret = objLocalRemote.delete(obParams);
		
		if (((String[])ret)[0].equals("success"))
		{
			
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Page Level Role De-allocated Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Page Level Role De-allocation");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}

		RoleAccessEBean roleAccessEBean = new RoleAccessEBean();
		
		roleAccessEBean.setRole_id(param[1]);
		roleAccessEBean.setModuleID(param[2]);
		roleAccessEBean.setPageId(param[3]);
		roleAccessEBean.setSubModuleId(param[4]);
		roleAccessEBean.setRoleDesc(param[5]);		
		roleAccessEBean.setModuleDesc(param[6]);
		roleAccessEBean.setPageName(param[7]);
		roleAccessEBean.setSubModuleDesc(param[8]);
		
		if (actn != null) {
			((PageLevelRoleAllocationAction) actn).setBean(roleAccessEBean);			
		}

		return showAccessKeys(request,response,actn);
	}

	public RoleAccessEBean getBean() {
		return bean;
	}

	public void setBean(RoleAccessEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAllocateDeallocate
	* Date of Creation:		29-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Allocate/De-allocate Page of Page Level Role Allocation.  
	*
	********************************************************************/
	
	private Object validateAllocateDeallocate(HttpServletRequest request,
			HttpServletResponse response, Object actn,String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null) {
			bean = ((PageLevelRoleAllocationAction) actn).getBean();			
		}
		
		String onlookup = request.getParameter("onlookup");
		System.out.println("onlookup="+onlookup);
		
		String rights = request.getParameter("rights");
		
		/* Achintya Start - 29032013 
		 * Reason: Mandatory Validation Added. */
		if(onlookup.equals("N") && rights.length() == 0)
		{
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
				chkFldErrMsg = ValidateUtil.chkFld(bean.getModuleID(),"Module","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.moduleID",chkFldErrMsg);
					found = true;
				}
				/* 'Module' Field validation Ends */
				
				/* 'Sub Module' Field validation Starts */
				chkFldErrMsg = ValidateUtil.chkFld(bean.getSubModuleId(),"Sub Module","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.subModuleId",chkFldErrMsg);
					found = true;
				}
				/* 'Sub Module' Field validation Ends */
				
				/* 'Page' Field validation Starts */
				chkFldErrMsg = ValidateUtil.chkFld(bean.getPageId(),"Page","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.pageId",chkFldErrMsg);
					found = true;
				}
				/* 'Page' Field validation Ends */
			}
			if (found)
			{	
				ControllerUtil.setPageName(request, ALLOCATE_DEALLOCATE_PAGE_NAME);
	
				return (Object) new Object[] { pageName, getFieldErrors() };
			}
			
		}
		return null;
	}
	

	
}
