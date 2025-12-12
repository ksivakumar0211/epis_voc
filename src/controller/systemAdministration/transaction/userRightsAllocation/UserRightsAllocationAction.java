/*********************************************************************
*
* File Name:				UserRightsAllocationAction.java 
* Date of Creation:		    21-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process User Rights Allocation Page's request 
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

package controller.systemAdministration.transaction.userRightsAllocation;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.systemAdministration.master.accessKey.AccessKeyEBean;
import model.systemAdministration.master.module.ModuleEBean;
import model.systemAdministration.master.page.PageEBean;
import model.systemAdministration.master.user.UserAccessEBean;
import model.systemAdministration.master.user.UserEBean;
import model.systemAdministration.transaction.userRightsAllocation.IUserRightsAllocationSBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class UserRightsAllocationAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	IUserRightsAllocationSBeanGeneric objLocalRemote = null;
	private UserAccessEBean bean;
	
	public UserRightsAllocationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list (Not in Use)
	*
	********************************************************************/
	
	public String populateDropDown() {
			
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IUserRightsAllocationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IUserRightsAllocationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("UserRightsAllocationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IUserRightsAllocationSBeanGeneric) obj;
	}

	/*********************************************************************
	*
	* Method Name:			allocateOrDeallocate
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the allocateOrDeallocate page.
	*
	********************************************************************/
	
	public String allocateOrDeallocate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	

		ControllerUtil.setPageName(request, "System Administration.Transaction.User Rights Allocation.Allocate/De-Allocate");

		return "allocateOrDeallocate";
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		21-MAY-2012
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
	* Date of Creation:		21-MAY-2012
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
		return null;
	}

	public UserAccessEBean getBean() {
		return bean;
	}


	public void setBean(UserAccessEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupEmployee
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the User lookup table.
	*
	********************************************************************/
	
	public String lookupUser(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUserLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, UserEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookupModule
	* Date of Creation:		21-MAY-2012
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
	* Method Name:			lookupPage
	* Date of Creation:		16-MAY-2012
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
	* Method Name:			showAccessKeys
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	public String showAccessKeys(HttpServletRequest request,
			HttpServletResponse response,Object actn) throws Exception {
				
		if (actn != null) {
			bean = ((UserRightsAllocationAction) actn).getBean();			
		}
		
		String obArry[] = {
				bean.getModuleId(),
				bean.getPageId(),
				bean.getUserid(),
				bean.getModuleDesc(),
				bean.getPageName(),
				bean.getUserName(),
				//Newly added codes on 07-12-2012
				bean.getLoginId(),
				bean.getSubModuleId(),
				bean.getSubModuleDesc()
						};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showAccessKeys(obArry);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,AccessKeyEBean.class.getName());
		
		ControllerUtil.setPageName(request, "System Administration.Transaction.User Rights Allocation.Allocate/De-Allocate");

		return "allocateOrDeallocate";
	}
	
	/*********************************************************************
	*
	* Method Name:			allocateUserRights
	* Date of Creation:		22-MAY-2012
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
		
		UserAccessEBean userAccessEBean = new UserAccessEBean();
		
		userAccessEBean.setAccess_key(accessKeyEBean.getAccess_key());
		userAccessEBean.setUserid(param[1]);
		userAccessEBean.setModuleId(param[4]);
		
		//New Code Added on 08-12-2012.
		userAccessEBean.setLoginId(param[8]);
		userAccessEBean.setSubModuleId(param[9]);
		userAccessEBean.setSubModuleDesc(param[10]);
		
		
		ControllerUtil.setAuditInfo(request, userAccessEBean);
		
		Object ret = objLocalRemote.add(userAccessEBean);
		
		if (((String[])ret)[0].equals("success"))
		{
			
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("User Right Allocated Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("User Right");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		
		userAccessEBean.setUserName(param[3]);
		
		
		userAccessEBean.setModuleDesc(param[5]);
		
		userAccessEBean.setPageId(param[6]);
		userAccessEBean.setPageName(param[7]);
		
		if (actn != null) {
			((UserRightsAllocationAction) actn).setBean(userAccessEBean);
			
		}

		return showAccessKeys(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			deAllocateUserRights
	* Date of Creation:		22-MAY-2012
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
		
		Object obParams[] = {param[2],param[4]};
		
		Object ret = objLocalRemote.delete(obParams);
		
		if (((String[])ret)[0].equals("success"))
		{
			
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("User Right De-allocated Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("User Right");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}

		UserAccessEBean userAccessEBean = new UserAccessEBean();
		
		userAccessEBean.setUserid(param[1]);
		userAccessEBean.setUserName(param[3]);
		
		userAccessEBean.setModuleId(param[4]);
		userAccessEBean.setModuleDesc(param[5]);
		
		userAccessEBean.setPageId(param[6]);
		userAccessEBean.setPageName(param[7]);
		
		//New Code Added on 08-12-2012.
		userAccessEBean.setLoginId(param[8]);
		userAccessEBean.setSubModuleId(param[9]);
		userAccessEBean.setSubModuleDesc(param[10]);
				
		
		if (actn != null) {
			((UserRightsAllocationAction) actn).setBean(userAccessEBean);			
		}

		return showAccessKeys(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupSubModule
	* Date of Creation:		07-DEC-2012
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
}// End of Class
