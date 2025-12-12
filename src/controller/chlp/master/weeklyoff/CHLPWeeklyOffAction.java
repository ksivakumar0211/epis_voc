/*********************************************************************
*
* File  Name:				CHLPWeeklyOffAction.java
* Date of Creation:		    15-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Department Page's request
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
package controller.chlp.master.weeklyoff;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.designation.CHLPDesignationEBean;
import model.chlp.master.employee.CHLPEmployeeEBean;
import model.chlp.master.weeklyoff.CHLPWeeklyOffEBean;
import model.chlp.master.weeklyoff.ICHLPWeeklyOffSBeanGeneric;
import model.util.SessionInfo;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class CHLPWeeklyOffAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2140785875552987414L;

	ICHLPWeeklyOffSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> actDeactFlagDesc;
	private ArrayList<CntCombo> dayOfTheWeekDesc;
    private CHLPWeeklyOffEBean bean;
	private final String ADD_PAGE = "CHD-Call Point Operation.Master.WeeklyOff.Add";
	private final String EDIT_PAGE = "CHD-Call Point Operation.Master.WeeklyOff.Edit";
    
	/**
	 * 
	 */
	public CHLPWeeklyOffAction() {
		// TODO Auto-generated constructor stub
		super();
		populateDropDown();
		objLocalRemote = getSBean();		
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {
		actDeactFlagDesc = new ArrayList<CntCombo>();
		dayOfTheWeekDesc = new ArrayList<CntCombo>();

		actDeactFlagDesc.add(new CntCombo("N", "Yes"));
		actDeactFlagDesc.add(new CntCombo("Y", "No"));
		
		dayOfTheWeekDesc.add(new CntCombo("SUNDAY", "SUNDAY"));
		dayOfTheWeekDesc.add(new CntCombo("MONDAY", "MONDAY"));
		dayOfTheWeekDesc.add(new CntCombo("TUESDAY", "TUESDAY"));
		dayOfTheWeekDesc.add(new CntCombo("WEDNESDAY", "WEDNESDAY"));
		dayOfTheWeekDesc.add(new CntCombo("THURSDAY", "THURSDAY"));
		dayOfTheWeekDesc.add(new CntCombo("FRIDAY", "FRIDAY"));
		dayOfTheWeekDesc.add(new CntCombo("SATURDAY", "SATURDAY"));

		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.chlp.master.weeklyoff
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICHLPWeeklyOffSBeanGeneric getSBean(){
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHLPWeeklyOffSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHLPWeeklyOffSBeanGeneric)obj;		
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//
//		String[] obArry = {
//					sesInfo.getUserInfo().getUser_id()
//					  };
//
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry[0]);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,CHLPWeeklyOffEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "CHD-Call Point Operation.Master.WeeklyOff.Show");
		return "show"; // Forward name				
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE);

		return "add";
	}
	
	/**
	 * @return the actDeactFlagDesc
	 */
	public ArrayList<CntCombo> getActDeactFlagDesc() {
		return actDeactFlagDesc;
	}

	/**
	 * @param actDeactFlagDesc the actDeactFlagDesc to set
	 */
	public void setActDeactFlagDesc(ArrayList<CntCombo> actDeactFlagDesc) {
		this.actDeactFlagDesc = actDeactFlagDesc;
	}

	/**
	 * @return the dayOfTheWeekDesc
	 */
	public ArrayList<CntCombo> getDayOfTheWeekDesc() {
		return dayOfTheWeekDesc;
	}

	/**
	 * @param dayOfTheWeekDesc the dayOfTheWeekDesc to set
	 */
	public void setDayOfTheWeekDesc(ArrayList<CntCombo> dayOfTheWeekDesc) {
		this.dayOfTheWeekDesc = dayOfTheWeekDesc;
	}

	/**
	 * @return the bean
	 */
	public CHLPWeeklyOffEBean getBean() {
		return bean;
	}

	/**
	 * @param bean the bean to set
	 */
	public void setBean(CHLPWeeklyOffEBean bean) {
		this.bean = bean;
	}

	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((CHLPWeeklyOffAction) actn).getBean();
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] obArry = {
				 sesInfo.getUserInfo().getUser_id()
				   };		

		ControllerUtil.setAuditInfo(request, bean);

		bean.setCreated_by(obArry[0]);
		bean.setCreated_on(new Date());

		Object ret = objLocalRemote.add(bean);

		if (((String[])ret)[0].equals("duplicate"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"The specified Weekly Off details already exists with Roll Number : "+ ((Object[]) ret)[1]);
		} else if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,
					"Weekly Off Added Successfully");			
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		((CHLPWeeklyOffAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE);

		showForAdd(request, response);

		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");
		
		CHLPWeeklyOffEBean ret = (CHLPWeeklyOffEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((CHLPWeeklyOffAction) actn).setBean(ret);
		}
		ControllerUtil.setPageName(request, EDIT_PAGE);
		return "edit";		
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
//	public String editSave(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//		
//		if(actn != null){
//			bean = ((CHLPWeeklyOffAction) actn).getBean();
//		}
//
//		CHLPWeeklyOffEBean oldBean = (CHLPWeeklyOffEBean) objLocalRemote.getByPK(bean.getEmployee_roll());
//		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
//		
//		Object ret = objLocalRemote.edit(bean);
//		
//		if (((String[])ret)[0].equals("success"))
//		{
//			ControllerUtil.setPageSuccessMessage(request,
//					"Weekly Off Modified Successfully");
//		}
//		else
//		{
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);
//		}
//
//		return show(request, response, actn);				
//	}
	
	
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
	* Date of Creation:		15-MAY-2012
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
//		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
//		{
//			return validateAddEdit(request, response, actn, "edit");
//		}		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		18-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		Object resultObject = ControllerUtil.getFieldValueFrmFilteredSearchMultiple("roll_no,employee_name,designation_name,day_of_the_week,actDeactFlagDesc",request);
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(resultObject);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPWeeklyOffEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "CHD-Call Point Operation.Master.WeeklyOff.Show");
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		15-MAY-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPWeeklyOffEBean.class.getName());
		
		return "add"; // Forward name
	}	

	/*********************************************************************
	 * 
	 * Method Name: 			lookupEmployeeNumber
	 * Date of Creation:        15-MAY-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Designation.
	 * 
	 ********************************************************************/
	public String lookupEmployeeNumber(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getEmployeeNumber();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CHLPEmployeeEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookupDesignation
	 * Date of Creation:        15-MAY-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Designation.
	 * 
	 ********************************************************************/
	public String lookupDesignation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getDesignationDetail();		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CHLPDesignationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		15-MAY-2012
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
		if (actn != null)
		{
			bean = ((CHLPWeeklyOffAction) actn).getBean();
		}
		if (bean != null) {

			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */

			/* 'Employee Roll No' Field validation Starts */
			if (bean.getEmployee_roll() == null || bean.getEmployee_roll().length() <= 0) {
				addFieldError("bean.employee_roll","Employee Roll No is required.");
				found = true;
			}
			/* 'Employee Roll No' Field validation Ends */
			
			/* 'Designation' Field validation Starts */
			if (bean.getDesignation_name() == null || bean.getDesignation_name().length() <= 0) {
				addFieldError("bean.designation_name","Designation is required.");
				found = true;
			}
			/* 'Designation' Field validation Ends */
			
		}
		if (found)
		{
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE);
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE);
			}
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}
	}
	
}
