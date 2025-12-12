/*********************************************************************
*
* File  Name:				ResetPasswordAction.java 
* Date of Creation:		    15-JUN-2012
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

package controller.systemAdministration.transaction.resetPassword;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.systemAdministration.master.user.UserEBean;
import model.systemAdministration.transaction.resetPassword.IResetPasswordSBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ResetPasswordAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	IResetPasswordSBeanGeneric objLocalRemote = null;

	public ResetPasswordAction() {
		super();
		objLocalRemote = getSBean();
	}

	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IResetPasswordSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IResetPasswordSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ResetPasswordSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IResetPasswordSBeanGeneric) obj;
	}

	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		15-JUN-2012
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
	* Date of Creation:		15-JUN-2012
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

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		16-JUN-2012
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
//			ControllerUtil.setShowPageGridData(request,null,ret,UserEBean.class.getName());
//		}
	
		
		ControllerUtil.setPageName(request, "System Administration.Transaction.Reset Password.Execute");
		
		return "show"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			resetPassword
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To reset the Password of a record in DataBase.
	*
	********************************************************************/
	public String resetPassword(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String strPK = (String) request.getParameter("pk");
		
		UserEBean userEBean = (UserEBean) objLocalRemote.getByPK(strPK);
		
		Object ret = objLocalRemote.edit(userEBean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Reset Password Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String loginID = ControllerUtil.getFieldValueFrmFilteredSearch("login_id", request);
		String userName = ControllerUtil.getFieldValueFrmFilteredSearch("user_name", request);
		String emailID = ControllerUtil.getFieldValueFrmFilteredSearch("email_id", request);
		String themeDesc = ControllerUtil.getFieldValueFrmFilteredSearch("themeDesc", request);
		String activeFlagDesc = ControllerUtil.getFieldValueFrmFilteredSearch("activeFlagDesc", request);
				
		String[] obArry = {
				loginID,
				userName,
				emailID,
				themeDesc,
				activeFlagDesc
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,UserEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, "System Administration.Transaction.Reset Password.Execute");
		
		return "show"; // Forward name

	}
}// End of Action Class.
