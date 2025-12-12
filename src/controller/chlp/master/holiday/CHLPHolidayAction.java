/*********************************************************************
*
* File  Name:				CHLPHolidayAction.java
* Date of Creation:		    11-MAY-2012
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


package controller.chlp.master.holiday;

import java.util.ArrayList;
import java.util.Date;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.chlp.master.holiday.CHLPHolidayEBean;
import model.chlp.master.holiday.ICHLPHolidaySBeanGeneric;
import model.util.SessionInfo;
import controller.chlp.master.designation.CHLPDesignationAction;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class CHLPHolidayAction extends CommonActionHandler{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5558439637165936207L;
	
	ICHLPHolidaySBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> actDeactFlagDesc;
	private ArrayList<CntCombo> holidayTypeDesc;
	private CHLPHolidayEBean bean;
	private final String ADD_PAGE = "CHD-Call Point Operation.Master.Holiday.Add";
	private final String EDIT_PAGE = "CHD-Call Point Operation.Master.Holiday.Edit";	
	private final String UPLOAD_PAGE_NAME="CHD-Call Point Operation.Master.Holiday.Upload";
	
	// Default Constructor
	public CHLPHolidayAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		actDeactFlagDesc = new ArrayList<CntCombo>();
		holidayTypeDesc = new ArrayList<CntCombo>();
		
		actDeactFlagDesc.add(new CntCombo("N", "Yes"));
		actDeactFlagDesc.add(new CntCombo("Y", "No"));
		
		holidayTypeDesc.add(new CntCombo("N", "National"));
		holidayTypeDesc.add(new CntCombo("F", "Festival"));
		holidayTypeDesc.add(new CntCombo("C", "Closed"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.chlp.master.holiday
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICHLPHolidaySBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHLPHolidaySBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHLPHolidaySBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry[0]);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPHolidayEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "CHD-Call Point Operation.Master.Holiday.Show");
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		11-MAY-2012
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
	 * @return the bean
	 */
	public CHLPHolidayEBean getBean() {
		return bean;
	}
	/**
	 * @param bean the bean to set
	 */
	public void setBean(CHLPHolidayEBean bean) {
		this.bean = bean;
	}
	/**
	 * @return the holidayTypeDesc
	 */
	public ArrayList<CntCombo> getHolidayTypeDesc() {
		return holidayTypeDesc;
	}
	/**
	 * @param holidayTypeDesc the holidayTypeDesc to set
	 */
	public void setHolidayTypeDesc(ArrayList<CntCombo> holidayTypeDesc) {
		this.holidayTypeDesc = holidayTypeDesc;
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((CHLPHolidayAction) actn).getBean();			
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
					"The specified Holiday details already exists!");
		} else if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,
					"Holiday Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);			
		}
		
		((CHLPHolidayAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE);
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		CHLPHolidayEBean ret = (CHLPHolidayEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((CHLPHolidayAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((CHLPHolidayAction) actn).getBean();
		}
		
		CHLPHolidayEBean oldBean = (CHLPHolidayEBean) objLocalRemote.getByPK(bean.getHoliday_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Holiday Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		11-MAY-2012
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
	* Method Name:			showForAdd
	* Date of Creation:		11-MAY-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPHolidayEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		11-MAY-2012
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
	* Method Name:			validateAddEdit
	* Date of Creation:		11-MAY-2012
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
			bean = ((CHLPHolidayAction) actn).getBean();
		}
		if (bean != null) {

			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */

			/* 'Holiday Name' Field validation Starts */
			if (bean.getHoliday_name() == null || bean.getHoliday_name().length() <= 0) {
				addFieldError("bean.holiday_name","Holiday Name is required.");
				found = true;
			}
			/* 'Holiday Name' Field validation Ends */

			/* 'Holiday Date' Field validation Starts */
			if (bean.getHoliday_date_s() == null || bean.getHoliday_date_s().equalsIgnoreCase("") || bean.getHoliday_date_s().length() <= 0) {
				addFieldError("bean.holiday_date_s","Holiday Date is required.");
				found = true;
			}
			/* 'Holiday Date' Field validation Ends */
			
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
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		06-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
	
	public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return "upload";
	}	
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		06-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				String
	* Purpose:				Call session Bean method
	*
	********************************************************************/

	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((CHLPHolidayAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "upload";
		}
		
		((CHLPHolidayAction) actn).setBean(null);
		return show(request,response,actn);
	}

}

