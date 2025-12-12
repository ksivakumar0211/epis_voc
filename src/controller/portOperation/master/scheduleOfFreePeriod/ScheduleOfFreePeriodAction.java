package controller.portOperation.master.scheduleOfFreePeriod;

import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.configuration.TabDetPCSEBean;
import model.portOperation.master.scheduleOfFreePeriod.IScheduleOfFreePeriodSBeanGeneric;
import model.portOperation.master.scheduleOfFreePeriod.ScheduleOfFreePeriodEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class ScheduleOfFreePeriodAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	private static final String ADD_PAGE_NAME="Port Operation.Master.Schedule Of Free Period.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Master.Schedule Of Free Period.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Master.Schedule Of Free Period.Show";
	
	private ArrayList<CntCombo> cargoIncludeExcludeFlagDesc;
	private ArrayList<CntCombo> activeDeactiveFlagDesc;
	private ArrayList<CntCombo> applicationTypeDesc;
	
	IScheduleOfFreePeriodSBeanGeneric objLocalRemote = null;
	
	private ScheduleOfFreePeriodEBean bean;
	
	public ScheduleOfFreePeriodAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		cargoIncludeExcludeFlagDesc = new ArrayList<CntCombo>();
		cargoIncludeExcludeFlagDesc.add(new CntCombo("", "Select"));
		cargoIncludeExcludeFlagDesc.add(new CntCombo("I", "Include"));
		cargoIncludeExcludeFlagDesc.add(new CntCombo("E", "Exclude"));		
		
		activeDeactiveFlagDesc = new ArrayList<CntCombo>();
		activeDeactiveFlagDesc.add(new CntCombo("Y", "Yes"));
		activeDeactiveFlagDesc.add(new CntCombo("N", "No"));
		
		applicationTypeDesc = new ArrayList<CntCombo>();
		applicationTypeDesc.add(new CntCombo("", "Both"));
		applicationTypeDesc.add(new CntCombo("I", "Import"));
		applicationTypeDesc.add(new CntCombo("E", "Export"));		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IScheduleOfFreePeriodSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ScheduleOfFreePeriodSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IScheduleOfFreePeriodSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		20-APR-2012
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
					sesInfo.getUserInfo().getUser_id(),
//					sesInfo.getUserInfo().getSelectedZoneID()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ScheduleOfFreePeriodEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((ScheduleOfFreePeriodAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();

		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Schedule Of Free Period Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((ScheduleOfFreePeriodAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		ScheduleOfFreePeriodEBean ret = (ScheduleOfFreePeriodEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((ScheduleOfFreePeriodAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		20-APR-2012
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
			bean = ((ScheduleOfFreePeriodAction) actn).getBean();
		}
		ScheduleOfFreePeriodEBean oldBean = (ScheduleOfFreePeriodEBean) objLocalRemote.getByPK(bean.getSor_slab_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Schedule Of Free Period Modified Successfully");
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
	* Date of Creation:		20-APR-2012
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
	* Date of Creation:		20-APR-2012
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
	* Method Name:			showForAdd
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = {
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() 
						};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,ScheduleOfFreePeriodEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		20-APR-2012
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
		boolean nan = false;//for number validation
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((ScheduleOfFreePeriodAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'ScheduleOfFreePeriod' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getFreePeriodCargoDesc(),"Free Period Cargo","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.freePeriodCargoDesc",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getFree_period_days(),"Free Period Days","MPI#5");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.free_period_days",chkFldErrMsg);
				found = true;
			}
			
			/* 'ScheduleOfFreePeriod' Field validation Ends */	
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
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
	* Method Name:			lookUpFreePeriodCargo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpFreePeriodCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpFreePeriodCargo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, TabDetPCSEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpZone
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpZone(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpZone(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ZoneEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	public ArrayList<CntCombo> getCargoIncludeExcludeFlagDesc() {
		return cargoIncludeExcludeFlagDesc;
	}
	public void setCargoIncludeExcludeFlagDesc(
			ArrayList<CntCombo> cargoIncludeExcludeFlagDesc) {
		this.cargoIncludeExcludeFlagDesc = cargoIncludeExcludeFlagDesc;
	}
	public ScheduleOfFreePeriodEBean getBean() {
		return bean;
	}
	public void setBean(ScheduleOfFreePeriodEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getActiveDeactiveFlagDesc() {
		return activeDeactiveFlagDesc;
	}
	public void setActiveDeactiveFlagDesc(ArrayList<CntCombo> activeDeactiveFlagDesc) {
		this.activeDeactiveFlagDesc = activeDeactiveFlagDesc;
	}
	public ArrayList<CntCombo> getApplicationTypeDesc() {
		return applicationTypeDesc;
	}
	public void setApplicationTypeDesc(ArrayList<CntCombo> applicationTypeDesc) {
		this.applicationTypeDesc = applicationTypeDesc;
	}
	
}// End of Class.
