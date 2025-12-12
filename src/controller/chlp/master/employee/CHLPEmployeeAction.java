/*********************************************************************
*
* File  Name:				CHLPEmployeeAction.java
* Date of Creation:		    10-MAY-2012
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
package controller.chlp.master.employee;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.department.CHLPDepartmentEBean;
import model.chlp.master.designation.CHLPDesignationEBean;
import model.chlp.master.employee.CHLPEmployeeEBean;
import model.chlp.master.employee.ICHLPEmployeeSBeanGeneric;
import model.util.SessionInfo;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CHLPEmployeeAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1222566351692032962L;
	
	ICHLPEmployeeSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> actDeactFlagDesc;
	private ArrayList<CntCombo> bloodGroupDesc;
	private ArrayList<CntCombo> panelHosDesc;
    private CHLPEmployeeEBean bean;    
	private final String ADD_PAGE = "CHD-Call Point Operation.Master.Employee.Add";
	private final String EDIT_PAGE = "CHD-Call Point Operation.Master.Employee.Edit";
	private final String SHOW_PAGE_NAME = "CHD-Call Point Operation.Master.Employee.Show";

	public CHLPEmployeeAction() {
		// TODO Auto-generated constructor stub
		super();
		populateDropDown();
		objLocalRemote = getSBean();		
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {
		actDeactFlagDesc = new ArrayList<CntCombo>();
		bloodGroupDesc = new ArrayList<CntCombo>();
		panelHosDesc = new ArrayList<CntCombo>();

		actDeactFlagDesc.add(new CntCombo("N", "Yes"));
		actDeactFlagDesc.add(new CntCombo("Y", "No"));
		
		bloodGroupDesc.add(new CntCombo("NA", "Not Available"));
		bloodGroupDesc.add(new CntCombo("A(+ve)", "A ( + ve)"));
		bloodGroupDesc.add(new CntCombo("A(-ve)", "A ( - ve)"));
		bloodGroupDesc.add(new CntCombo("B(+ve)", "B ( + ve)"));
		bloodGroupDesc.add(new CntCombo("B(-ve)", "B ( - ve)"));
		bloodGroupDesc.add(new CntCombo("AB(+ve)", "AB ( + ve)"));
		bloodGroupDesc.add(new CntCombo("AB(-ve)", "AB ( - ve)"));
		bloodGroupDesc.add(new CntCombo("O(+ve)", "O ( + ve)"));
		bloodGroupDesc.add(new CntCombo("O(-ve)", "O ( - ve)"));
		
		panelHosDesc.add(new CntCombo("NA", "Not Available"));
		panelHosDesc.add(new CntCombo("A.V.M Hospital", "A.V.M Hospital"));
		panelHosDesc.add(new CntCombo("Sacred Heart Hospital", "Sacred Heart Hospital"));		

		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.chlp.master.employee
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICHLPEmployeeSBeanGeneric getSBean(){
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHLPEmployeeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHLPEmployeeSBeanGeneric)obj;		
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		10-MAY-2012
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
//			ControllerUtil.setShowPageGridData(request,null,ret,CHLPEmployeeEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name				
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		10-MAY-2012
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
	 * @return the bloodGroupDesc
	 */
	public ArrayList<CntCombo> getBloodGroupDesc() {
		return bloodGroupDesc;
	}

	/**
	 * @param bloodGroupDesc the bloodGroupDesc to set
	 */
	public void setBloodGroupDesc(ArrayList<CntCombo> bloodGroupDesc) {
		this.bloodGroupDesc = bloodGroupDesc;
	}

	/**
	 * @return the panelHosDesc
	 */
	public ArrayList<CntCombo> getPanelHosDesc() {
		return panelHosDesc;
	}

	/**
	 * @param panelHosDesc the panelHosDesc to set
	 */
	public void setPanelHosDesc(ArrayList<CntCombo> panelHosDesc) {
		this.panelHosDesc = panelHosDesc;
	}

	/**
	 * @return the bean
	 */
	public CHLPEmployeeEBean getBean() {
		return bean;
	}

	/**
	 * @param bean the bean to set
	 */
	public void setBean(CHLPEmployeeEBean bean) {
		this.bean = bean;
	}

	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((CHLPEmployeeAction) actn).getBean();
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
					"The specified Employee details already exists with Roll Number : "+ ((Object[]) ret)[1]);
		} else if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,
					"Employee Added Successfully");			
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		((CHLPEmployeeAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE);

		showForAdd(request, response);

		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");
		
		CHLPEmployeeEBean ret = (CHLPEmployeeEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((CHLPEmployeeAction) actn).setBean(ret);
		}
		ControllerUtil.setPageName(request, EDIT_PAGE);
		return "edit";		
	}

	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if(actn != null){
			bean = ((CHLPEmployeeAction) actn).getBean();
		}

		CHLPEmployeeEBean oldBean = (CHLPEmployeeEBean) objLocalRemote.getByPK(bean.getEmployee_roll());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Employee Modified Successfully");
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		return show(request, response, actn);				
	}

	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		10-MAY-2012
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
	* Date of Creation:		10-MAY-2012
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
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		09-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		Object resultObject = ControllerUtil.getFieldValueFrmFilteredSearchMultiple("employee_roll,employee_name,department_name,designation_name,actDeactFlagDesc",request);
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(resultObject);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPEmployeeEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		10-MAY-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPEmployeeEBean.class.getName());
		
		return "add"; // Forward name
	}	

	/*********************************************************************
	 * 
	 * Method Name: 			lookupDepartment
	 * Date of Creation:        10-MAY-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Department.
	 * 
	 ********************************************************************/

	public String lookupDepartment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getDepartmentDetail();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CHLPDepartmentEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

	/*********************************************************************
	 * 
	 * Method Name: 			lookupDesignation
	 * Date of Creation:        10-MAY-2012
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
	* Date of Creation:		10-MAY-2012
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
			bean = ((CHLPEmployeeAction) actn).getBean();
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

			/* 'Employee Name' Field validation Starts */
			if (bean.getEmployee_name() == null || bean.getEmployee_name().length() <= 0) {
				addFieldError("bean.employee_name","Employee Name is required.");
				found = true;
			}
			/* 'Employee Name' Field validation Ends */

			/* 'Department' Field validation Starts */
			if (bean.getDepartment_name() == null || bean.getDepartment_name().length() <= 0) {
				addFieldError("bean.department_name","Department is required.");
				found = true;
			}
			/* 'Department' Field validation Ends */
			
			/* 'Designation' Field validation Starts */
			if (bean.getDesignation_name() == null || bean.getDesignation_name().length() <= 0) {
				addFieldError("bean.designation_name","Designation is required.");
				found = true;
			}
			/* 'Designation' Field validation Ends */

			/* 'Date Of Birth' Field validation Starts */
			if (bean.getDate_of_birth_s() == null || bean.getDate_of_birth_s().equalsIgnoreCase("") || bean.getDate_of_birth_s().length() <= 0) {
				addFieldError("bean.date_of_birth_s","Date Of Birth is required.");
				found = true;
			}else if (bean.getDate_of_birth().after(new Date()) || bean.getDate_of_birth().equals(new Date())){
				addFieldError("bean.date_of_birth_s","Date Of Birth should be before than Current Date.");
				found = true;
			}
			/* 'Date Of Birth' Field validation Ends */

			/* 'Date Of Joining' Field validation Starts */
			if (bean.getDate_of_joining_s() == null || bean.getDate_of_joining_s().equalsIgnoreCase("") || bean.getDate_of_joining_s().length() <= 0) {
				addFieldError("bean.date_of_joining_s","Date Of Joining is required.");
				found = true;
			}
			if(bean.getDate_of_birth_s().isEmpty()== false && bean.getDate_of_joining_s().isEmpty() == false){
			if (bean.getDate_of_joining().before(bean.getDate_of_birth()) || bean.getDate_of_joining().equals(bean.getDate_of_birth())){
				addFieldError("bean.date_of_joining_s","Date Of Joining should not be before than or same with Date Of Birth.");
				found = true;
			}
			}
			/* 'Date Of Joining' Field validation Ends */
			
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
