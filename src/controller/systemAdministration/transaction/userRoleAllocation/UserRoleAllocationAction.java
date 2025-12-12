/*********************************************************************
*
* File Name:				UserRoleAllocationAction.java 
* Date of Creation:		    26-MAR-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process User Role Allocation Page's request 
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


package controller.systemAdministration.transaction.userRoleAllocation;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.systemAdministration.master.user.UserEBean;
import model.systemAdministration.transaction.roleCreation.RoleEBean;
import model.systemAdministration.transaction.userRoleAllocation.IUserRoleAllocationSBeanGeneric;
import model.systemAdministration.transaction.userRoleAllocation.UserRoleAllocationEBean;
import model.systemAdministration.transaction.userRoleAllocation.UserRoleAllocationPK;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class UserRoleAllocationAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	IUserRoleAllocationSBeanGeneric objLocalRemote = null;	
	private UserRoleAllocationEBean bean;
	
	private static final String ALLOCATE_DEALLOCATE_PAGE_NAME = "System Administration.Transaction.User-Role Allocation.Allocate/De-allocate";
	
	public UserRoleAllocationAction() {
		super();
		objLocalRemote = getSBean();
	}
	

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IUserRoleAllocationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IUserRoleAllocationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("UserRoleAllocationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IUserRoleAllocationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			allocateDeallocate
	* Date of Creation:		26-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Allocate/Deallocate page.
	*
	********************************************************************/
	
	public String allocateDeallocate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	

		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ALLOCATE_DEALLOCATE_PAGE_NAME);

		return ControllerUtil.multiEntrySetForward(request, "allocateDeallocate"); // M.E. ************************
	}
	
	
	/*********************************************************************
	*
	* Method Name:			allocateDeallocateSave
	* Date of Creation:		23-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To Save a record in DataBase.
	*
	********************************************************************/
	public String allocateDeallocateSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((UserRoleAllocationAction) actn).getBean();
			
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		
		// Log Sheet List
		@SuppressWarnings("rawtypes")
		ArrayList userList = ControllerUtil.multiEntryCollectAll("user_grid_id",request);// M.E. ************************
		
		
		/********************************
		 * MULTI ENTRY END
		 ********************************/
		if(userList.size() == 0)
		{
			ControllerUtil.setPageErrorMessage(request, "Error: User List Is Empty");
		}
		else{
			Object obArry[] = {bean,userList};
			Object ret = objLocalRemote.add(obArry);
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Users Allocated Successfully");
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);			
			}
		}
		ControllerUtil.setPageName(request, ALLOCATE_DEALLOCATE_PAGE_NAME);
		return populateUsers(request, response, actn);				
	}
	
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}

	public UserRoleAllocationEBean getBean() {
		return bean;
	}

	public void setBean(UserRoleAllocationEBean bean) {
		this.bean = bean;
	}

	/*********************************************************************
	*
	* Method Name:			lookupZones
	* Date of Creation:		13-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Cargo Log Sheet Multi-lookup table.
	*
	********************************************************************/
	
	public String multiLookupUser(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		Object ob = ControllerUtil.adjustMultiEntryLookup("lookup_user", new String[]{"login_id","employee_roll","user_name","designation_name","user_id"},
				UserEBean.class, actn, "user_grid_id", request);
		Object[] obArry = (Object[])ob;
		boolean openLookup = (Boolean)obArry[0];
		
		if(openLookup)
		{
			@SuppressWarnings("rawtypes")
			ArrayList userList = ControllerUtil.multiEntryCollectAll("user_grid_id",request);// M.E. ************************
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.populateUserMultiLookup(userList);
			
			ControllerUtil.setLookupResult(request, response, ret, UserEBean.class.getName());
			return "mlookup";
		} else {
			
			@SuppressWarnings("rawtypes")
			ArrayList resultList = (ArrayList)obArry[1];
			  
			for(int ctr = 0; ctr < resultList.size(); ctr++)
			{
				UserEBean userEBean = (UserEBean)resultList.get(ctr);
				
				UserRoleAllocationEBean userRoleAllocationEBean = new UserRoleAllocationEBean();
				
				userRoleAllocationEBean.setUserid(userEBean.getUser_id());
				userRoleAllocationEBean.setLoginID(userEBean.getLogin_id());
				userRoleAllocationEBean.setUserName(userEBean.getUser_name());
				
				ControllerUtil.multiEntryAddEdit(actn,userRoleAllocationEBean,"user_grid_id",request,
						UserRoleAllocationEBean.class.getName(),null,null,null);// M.E.
				
				Thread.sleep(150);	
			}// End of For Loop
		}
		String[] gridIds={"user_grid_id"};
		String[] ebeanClassName={UserRoleAllocationEBean.class.getName()};
				
			  
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		
		return ControllerUtil.multiEntryGetForward(request);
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


	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String[] strPKs = request.getParameter("pk").split(",");
		if(strPKs.length==2){
			UserRoleAllocationPK pk = new UserRoleAllocationPK(strPKs[0], strPKs[1]);
			Object ret = objLocalRemote.delete(pk);
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"User Deleted Successfully");
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);			
			}
		}
		
		ArrayList<?> list =  ControllerUtil.multiEntryCollectAll("user_grid_id", request);
		for(int i=0;i<list.size();i++){
			UserRoleAllocationEBean bn = (UserRoleAllocationEBean)list.get(i);
			if(bn.getUserid().equals(strPKs[0])){list.remove(i);break;}
		}
		ControllerUtil.multiEntryArrangeAll("user_grid_id", request, list, actn);
		String[] gridIds={"user_grid_id"};
		String[] ebeanClassName={UserRoleAllocationEBean.class.getName()};
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.

		return "allocateDeallocate";
		//return populateUsers(request, response, actn);
	}
	
	public String populateUsers(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {	bean = ((UserRoleAllocationAction) actn).getBean();	}

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUser(bean.getRole_id());
		if (ret != null)
			System.out.println("UserRoleAllocation List Size: " + ret.size());
			try {
				
				ControllerUtil.multiEntryClean(request);
				for(int ctr = 0; ctr < ret.size(); ctr++)
				{
					ControllerUtil.multiEntryAddEdit(actn,ret.get(ctr),"user_grid_id",request,UserRoleAllocationEBean.class.getName(),null,null,null);// M.E.
					Thread.sleep(1);
				}// End of For Loop		
				
				String[] gridIds={"user_grid_id"};
				String[] ebeanClassName={UserRoleAllocationEBean.class.getName()};
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
				
				
			} catch (Exception e) {
				e.printStackTrace();
		}
		return ControllerUtil.multiEntrySetForward(request, "allocateDeallocate");
	}

	
}
