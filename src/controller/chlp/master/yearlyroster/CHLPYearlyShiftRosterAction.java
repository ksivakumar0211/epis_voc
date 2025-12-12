/*********************************************************************
*
* File Name:				CHLPYearlyShiftRosterAction.java
* Date of Creation:		    12-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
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
package controller.chlp.master.yearlyroster;


import java.util.ArrayList;
import java.util.Calendar;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.yearlyroster.CHLPYearlyShiftRosterDetailEBean;
import model.chlp.master.yearlyroster.ICHLPYearlyShiftRosterSBeanGeneric;
import model.util.SessionInfo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CHLPYearlyShiftRosterAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1145099777351776084L;
	
	ICHLPYearlyShiftRosterSBeanGeneric objLocalRemote = null;
	private final String ADD_PAGE = "CHD-Call Point Operation.Transaction.Yearly Shift Roster.Process";
	private final String SHOW_PAGE_NAME = "CHD-Call Point Operation.Transaction.Yearly Shift Roster.Show";
	private String currentYear;

	/**
	 * 
	 */
	public CHLPYearlyShiftRosterAction() {
		// TODO Auto-generated constructor stub
		super();
		objLocalRemote = getSBean();
    	Calendar cal = Calendar.getInstance();
    	int year = cal.get(Calendar.YEAR);
		
		currentYear = String.valueOf(year);
	}
    
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		12-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.chlp.master.yearlyroster.ICHLPYearlyShiftRosterSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICHLPYearlyShiftRosterSBeanGeneric getSBean(){
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHLPYearlyShiftRosterSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHLPYearlyShiftRosterSBeanGeneric)obj;
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		12-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, ADD_PAGE);
		return "add";
	}

	/**
	 * @return the currentYear
	 */
	public String getCurrentYear() {
		return currentYear;
	}

	/**
	 * @param currentYear the currentYear to set
	 */
	public void setCurrentYear(String currentYear) {
		this.currentYear = currentYear;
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
		
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(param);
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,BerthWiseGangAllotmentHeaderEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		14-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String employeeRoll= request.getParameter("roll_no_rs");
		String currentShiftDate= request.getParameter("current_shift_date_s_rs");
		String shift= request.getParameter("shift_name_rs");
		String weeklyOff= request.getParameter("is_weekly_off_day_rs");
		String designation= request.getParameter("designation_name_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				employeeRoll,
				currentShiftDate,
				shift,
				weeklyOff,
				designation
				  };
		
		if (obArry[0].length()>2 || obArry[1].length()>2)
		{		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPYearlyShiftRosterDetailEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
		}
		else {
			ControllerUtil.setPageErrorMessage(request, "Please Enter any one search criteria");	
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			return "show"; // Forward name
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		12-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			currentYear = ((CHLPYearlyShiftRosterAction) actn).getCurrentYear();
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String user = sesInfo.getUserInfo().getUser_id();
		String rosterStartDate = "16-AUG-" + currentYear;
		
		Object ret = objLocalRemote.processYearlyShiftRoster(currentYear,rosterStartDate,user);

        if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,
					"Yearly Shift Roster generated Successfully for Year: " + ((Object[]) ret)[1]);
			((CHLPYearlyShiftRosterAction) actn).setCurrentYear(null);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			((CHLPYearlyShiftRosterAction) actn).setCurrentYear(currentYear);
		}		

		ControllerUtil.setPageName(request, ADD_PAGE);

		return "add"; // Forward name
	}
	
	/* (non-Javadoc)
	 * @see controller.util.CommonActionHandler#execute(javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		12-JUN-2012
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
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.
	*
	********************************************************************/
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub

		boolean found = false;
		if (actn != null) {
			currentYear = ((CHLPYearlyShiftRosterAction) actn).getCurrentYear();
		}
		if (currentYear == null || currentYear.length() <= 0) {

			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */

				addFieldError("currentYear","Yearly Shift Roster Cannot be processed Twice in a Year.");
				found = true;

			
			/* ***************************************
			 * Mandatory Field Validation Ends
			 * *************************************** */
		}
		if (found)
		{
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE);
			}			
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}
	}
	
}
