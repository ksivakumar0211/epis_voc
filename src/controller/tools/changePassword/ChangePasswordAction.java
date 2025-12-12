/*********************************************************************
*
* File  Name:				ChangePasswordAction.java 
* Date of Creation:		    25-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Change Password Page's request 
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

package controller.tools.changePassword;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.systemAdministration.master.user.UserDetailZoneEBean;
import model.systemAdministration.master.user.UserEBean;
import model.tools.changePassword.IChangePasswordSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ChangePasswordAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	IChangePasswordSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> activeFlagDesc,themeDesc,defaultZoneDesc,extIntFlagDesc;
	
	private UserEBean bean;
	private UserDetailZoneEBean selectedUserDetailZoneEBean;
	
	public ChangePasswordAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		25-JUN-2012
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
	* Method Name:			getSBean
	* Date of Creation:		25-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IChangePasswordSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IChangePasswordSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ChangePasswordSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IChangePasswordSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			changePassword
	* Date of Creation:		25-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Change Password page.
	*
	********************************************************************/
	
	public String changePassword(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String userID = sesInfo.getUserInfo().getUser_id();		
				
		UserEBean ret = (UserEBean) objLocalRemote.getByPK(userID);
		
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
			((ChangePasswordAction) actn).setBean(ret);			
		}
		String userNameEqualsPassword = (String)request.getSession().getAttribute("LOGINID_EQUALS_PASSWORD");
		if(!(userNameEqualsPassword.equals("true")))
		{	
			ControllerUtil.setPageName(request, "Tools.Change Password.Execute");
		}
		
		return ControllerUtil.multiEntrySetForward(request, "changePassword");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			changePasswordSave
	* Date of Creation:		25-JUN-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String changePasswordSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((ChangePasswordAction) actn).getBean();			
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
//			ControllerUtil.setPageSuccessMessage(request,
//					"Change Password Successfully");		
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Password Changed Successfully");
			al.add("To take this effect Please logout and then login once again.");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			ArrayList al1 = new ArrayList();
//			al1.add("Password Changed Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
//			return "logout_voc_global";
		} 
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			

		}
				
		ControllerUtil.multiEntryClean(request);
		((ChangePasswordAction) actn).setBean(null);
		
		return changePassword(request,response,actn);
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
		
		String vTask = (String) request.getParameter("task");
		
					/* ****************************************
					 * CHANGE PASSWORD PAGE VALIDATION Starts *
					 * **************************************** */
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("changePasswordSave")) {
			return (validateChangePassword(request, response, atn));
		}
		return null;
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


	public ArrayList<CntCombo> getDefaultZoneDesc() {
		return defaultZoneDesc;
	}


	public void setDefaultZoneDesc(ArrayList<CntCombo> defaultZoneDesc) {
		this.defaultZoneDesc = defaultZoneDesc;
	}


	public ArrayList<CntCombo> getExtIntFlagDesc() {
		return extIntFlagDesc;
	}


	public void setExtIntFlagDesc(ArrayList<CntCombo> extIntFlagDesc) {
		this.extIntFlagDesc = extIntFlagDesc;
	}


	public UserEBean getBean() {
		return bean;
	}


	public void setBean(UserEBean bean) {
		this.bean = bean;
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
	* Method Name:			validateAddEdit
	* Date of Creation:		25-jun-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Change Password.  
	*
	********************************************************************/
	
	private Object validateChangePassword(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((ChangePasswordAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Old Password' Field validation Starts */
			if (bean.getOldPassword() == null || bean.getOldPassword().length() <= 0) {
				addFieldError("bean.oldPassword","Old Password is required.");
				found = true;
			}
			else
			{
				UserEBean oldUserEBean = (UserEBean) objLocalRemote.getByPK(bean.getUser_id());
				
				if(!(objLocalRemote.generateEncryptedPassword(bean.getOldPassword()).equals(oldUserEBean.getLogin_password())))
				{
					addFieldError("bean.oldPassword","Old Password is incorrect.");
					found = true;
				}
			}
			/* 'Old Password' Field validation Ends */
			
			/* 'Re-Enter Password' Field validation Starts */
			if (bean.getReEnterLoginPassword() == null || bean.getReEnterLoginPassword().length() <= 0) {
				addFieldError("bean.reEnterLoginPassword","Re-enter Password is required.");
				found = true;
			}
			/* 'Re-Enter Password' Field validation Ends */
			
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
					
					/* 'Re-Enter Password' Field Conditional validation Starts */
					if (bean.getReEnterLoginPassword() != null && bean.getReEnterLoginPassword().length() > 0) {
					
						if (!(bean.getLogin_password().equals(bean.getReEnterLoginPassword()))) {
							addFieldError("bean.reEnterLoginPassword", "Password and Re-enter Password is not same");
							found = true;
						}
					}
					/* 'Re-Enter Password' Field Conditional validation Ends */				
				}
			}
			/* 'Password' Field validation Ends */
		
			
			//************************************************			
			
			/* 'Email ID' Field validation Starts */
		/*	if (bean.getEmail_id() == null || bean.getEmail_id().length() <= 0) {
				addFieldError("bean.email_id","Email ID is required.");
				found = true;
			}
			else
			{
				boolean isValidEmail = isEmailValid(bean.getEmail_id());
				if(!isValidEmail)
				{
					addFieldError("bean.email_id","Invalid Email ID");
					found = true;				
				}
				else
				{
					Object objArry[] = {
							bean.getEmail_id(),
							bean.getUser_id()
					};
					
					String result = (String)objLocalRemote.checkEmailIdExists(objArry);
				    
					if(result.equals("Exsists"))
				    {
						addFieldError("bean.email_id","Email ID already Exists");
						found = true;
				    }
				}
			}*/
			/* 'Email ID' Field validation Ends */
			
		}// End of If-Block.
				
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
			
			
			String userNameEqualsPassword = (String)request.getSession().getAttribute("LOGINID_EQUALS_PASSWORD");
			if(!(userNameEqualsPassword.equals("true")))
			{	
				ControllerUtil.setPageName(request, "Tools.Change Password.Execute");
			}
			
			
			return (Object) new Object[] { "changePassword", getFieldErrors() };
		} 
		else 
		{
			return null;
		}//End of If-Else Block.
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			isEmailValid
	* Date of Creation:		25-JUN-2012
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
}
