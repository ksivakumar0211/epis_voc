/*********************************************************************
*
* File Name:				CopyUserRightsAction.java 
* Date of Creation:		    23-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Copy User Rights Page's request 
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


package controller.systemAdministration.transaction.copyUserRights;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.systemAdministration.master.user.UserAccessEBean;
import model.systemAdministration.master.user.UserEBean;
import model.systemAdministration.transaction.copyUserRights.ICopyUserRightsSBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CopyUserRightsAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	ICopyUserRightsSBeanGeneric objLocalRemote = null;
	private UserAccessEBean bean;
	
	public CopyUserRightsAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		23-MAY-2012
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
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IUserRightsAllocationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICopyUserRightsSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CopyUserRightsSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICopyUserRightsSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			copyUserRights
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the execute page.
	*
	********************************************************************/
	
	public String copyUserRights(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	

		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, "System Administration.Transaction.Copy User Rights.Execute");

		return ControllerUtil.multiEntrySetForward(request, "copyUserRights"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupFromUser
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the User lookup table for From User.
	*
	********************************************************************/
	
	public String lookupFromUser(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String params = "FROM_USER_LOV,";
				
		Object []obArry = {params};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUserLookup(obArry);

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
	* Method Name:			lookupToUser
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the User lookup table for To User.
	*
	********************************************************************/
	
	public String lookupToUser(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String paramLists = (String) request.getParameter("paramLists");
				
		String params = "TO_USER_LOV," + paramLists;
		
		@SuppressWarnings("rawtypes")
		ArrayList toUserList = ControllerUtil.multiEntryCollectAll("copy_user_grid_id",request);// M.E. ************************
		
		Object []obArry = {params,toUserList};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUserLookup(obArry);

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
	* Method Name:			execute
	* Date of Creation:		23-MAY-2012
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
	* Date of Creation:		23-MAY-2012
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
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForCopyUserRights")) {
			return (validateToUserList(request, response, atn, "copyUserRights"));
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("copyUserRightsSave")) {
			return (validateFinalSaveToUserList(request, response, atn, "copyUserRights"));
		}		
		return null;
	}


	/*********************************************************************
	*
	* Method Name:			onOkClickForCopyUserRights
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForZoneOnAddPage() and onOkClickForZoneOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
		
	public String onOkClickForCopyUserRights(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntrySetForward(request,"copyUserRights");
		
		bean = ((CopyUserRightsAction) actn).getBean();
		
		
		ControllerUtil.multiEntryAddEdit(actn,bean,"copy_user_grid_id",request,
				UserAccessEBean.class.getName(),null,null,null);// M.E.
						
		UserAccessEBean userAccessEBean = new UserAccessEBean();
		userAccessEBean.setUserid(bean.getUserid());
		userAccessEBean.setUserName(bean.getUserName());
		
		userAccessEBean.setLoginId(bean.getLoginId());
				
		((CopyUserRightsAction) actn).setBean(userAccessEBean);
		
		ControllerUtil.setPageName(request, "System Administration.Transaction.Copy User Rights.Execute");

		return ControllerUtil.multiEntryGetForward(request);//M.E
	}

	/*********************************************************************
	*
	* Method Name:			copyUserRightsSave
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String copyUserRightsSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((CopyUserRightsAction) actn).getBean();
			
		}		
		ControllerUtil.setAuditInfo(request, bean);
		
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		
		// To User List
		@SuppressWarnings("rawtypes")
		ArrayList toUserList = ControllerUtil.multiEntryCollectAll("copy_user_grid_id",request);// M.E. ************************
		
		/********************************
		 * MULTI ENTRY END
		 ********************************/
		Object ob[] = {bean,toUserList};
		
		Object ret = objLocalRemote.copyUserRights(ob);
		
		
		if (((String[])ret)[0].equals("success"))
		{

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("User Rights Copied Successfully");
			al.add(toUserList.size() + " User(s) Affected");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			((CopyUserRightsAction) actn).setBean(null);
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("User Rights");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		return copyUserRights(request,response,actn);		
	}

	public UserAccessEBean getBean() {
		return bean;
	}


	public void setBean(UserAccessEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateToUserList
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Copy User List When OK Button Pressed.  
	*
	********************************************************************/
	
	private Object validateToUserList(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((CopyUserRightsAction) actn).getBean();	
		}
		
		if (bean != null) 
		{
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'From User' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getUserid(),"From User","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.userid",chkFldErrMsg);
				found = true;
			}
			/* 'From User' Field validation Ends */
			
			/* 'To User' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getToUserId(),"To User","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.toUserId",chkFldErrMsg);
				found = true;
			}
			/* 'To User' Field validation Starts */
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		}	
		
		if (found) 
		{		
			String[] gridIds={"copy_user_grid_id"};
			String[] ebeanClassName={UserAccessEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}				
			ControllerUtil.setPageName(request, "System Administration.Transaction.Copy User Rights.Execute");

			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else 
		{
			return null;
		}
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			validateFinalSaveToUserList
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Copy User List When Save Button Pressed.  
	*
	********************************************************************/
	
	private Object validateFinalSaveToUserList(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		@SuppressWarnings("rawtypes")
		ArrayList toUserList = ControllerUtil.multiEntryCollectAll("copy_user_grid_id",request);// M.E. ************************
		int size = toUserList.size();
		if(size <= 0)
		{ /* If No Records Added in the Grid (namely To User). */
			try {
				ControllerUtil.setPageErrorMessage(request, "Can't Submit, First Enter Atleast One Record");
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			finally
			{
				found = true;
			}
		}
		if (found) 
		{		
			String[] gridIds={"copy_user_grid_id"};
			String[] ebeanClassName={UserAccessEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}				
			ControllerUtil.setPageName(request, "System Administration.Transaction.Copy User Rights.Execute");

			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else 
		{
			return null;
		}
	} // End of Method.
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClick
	* Date of Creation:		24-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Last Port Call Tab
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String onGridDeleteClick(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, UserAccessEBean.class, "copy_user_grid_id", "bean", request);//M.E.

		@SuppressWarnings("rawtypes")
		ArrayList al = new ArrayList();
		al.add("User Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);			

		return ControllerUtil.multiEntryGetForward(request);
	}
}
