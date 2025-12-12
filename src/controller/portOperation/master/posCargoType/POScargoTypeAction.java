package controller.portOperation.master.posCargoType;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.configuration.TabDetPCSEBean;
import model.portOperation.master.posCargoType.GroupDescViewEBean;
import model.portOperation.master.posCargoType.IPOScargoTypeSBeanGeneric;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class POScargoTypeAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;

	IPOScargoTypeSBeanGeneric objLocalRemote = null;
	private POScargoTypeEBean bean;
	
	private static final String ADD_PAGE_NAME="Port Operation.Master.Wharfage Group Details.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Master.Wharfage Group Details.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Master.Wharfage Group Details.Show";	
	private static final String VIEW_PAGE_NAME="Port Operation.Master.Wharfage Group Details.View";
	private ArrayList<CntCombo> delFlagDesc;
	
	public POScargoTypeAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		25-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		delFlagDesc = new ArrayList<CntCombo>();
		
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No")); 
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		25-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPOScargoTypeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("POScargoTypeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPOScargoTypeSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		25-APR-2012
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
	* Date of Creation:		25-APR-2012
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
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of POS Cargo Type Master Application.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((POScargoTypeAction) actn).getBean();
		}
		
		String pk="";
		if (bean.getCargo_type_cd().trim() == null || bean.getCargo_type_cd().trim().equals("") || bean.getCargo_type_cd().trim().length() <= 0) 
		{
			addFieldError("bean.cargo_type_cd","Cargo Type Code is required");
			found = true;
		}
		else
			pk=bean.getCargo_type_cd();
		
		if (bean.getCargo_type_desc().trim() == null || bean.getCargo_type_desc().trim().equals("") || bean.getCargo_type_desc().trim().length() <= 0) 
		{
			addFieldError("bean.cargo_type_desc","Cargo Type Description is required");
			found = true;
		}
		else
		{
			Boolean ret = (Boolean) objLocalRemote.checkDuplicateDescription(new Object[]{pk,bean.getCargo_type_desc()});
			if(ret)
			{
				addFieldError("bean.cargo_type_desc","Sub Group Description Already exist");
				found = true;
			}
		}
		
/*		if(bean.getCmb_srl_no().length() > 0)
		{
			try {
				int i=Integer.parseInt(bean.getCmb_srl_no());
				if(i<0)
				{
					addFieldError("bean.cmb_srl_no","Priority squence is a Positive Numaric field");
					found = true;
				}
			} catch (NumberFormatException e) {
				addFieldError("bean.cmb_srl_no","Priority squence is a Positive Numaric field");
				found = true;
			}
		}*/
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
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
		Object[] user = { //sesInfo.getUserInfo().getUser_id(),
				/* Hard Code Start */
				"A0001",
				/* Hard Code Start */
				
				sesInfo.getUserInfo().getLastLoginDate() };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,POScargoTypeEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		25-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception 
	{	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		25-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null){ 
			bean = ((POScargoTypeAction) actn).getBean();
		}
		
		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */
		bean.setCreated_by("A0001");
		bean.setCreated_on(new Date());
		/* Hard Code End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,"POS Cargo Type Master Application Added Successfully");
		} 
		else 
		{
			if (((String[])ret)[1].equals("org.hibernate.exception.ConstraintViolationException: Could not execute JDBC batch update"))
				ControllerUtil.setPageErrorMessage(request, "Sub Group Code Already Exists");
			else
				ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);			
		}
		
		((POScargoTypeAction) actn).setBean(null);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		showForAdd(request, response);
		
		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		25-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception 
	{
       
		String strPK = (String) request.getParameter("pk");
				
		POScargoTypeEBean ret = (POScargoTypeEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((POScargoTypeAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if(ret.getDel_flag() != null){
			if(ret.getDel_flag().equals("Y"))
			{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);				
			}
		}
		return "edit";
		
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		25-APR-2012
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
			bean = ((POScargoTypeAction) actn).getBean();
		}
		POScargoTypeEBean oldBean = (POScargoTypeEBean) objLocalRemote.getByPK(bean.getCargo_type_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"POS Cargo Type Master Application Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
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
			HttpServletResponse response, Object actn) throws Exception 
	{
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(null);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,POScargoTypeEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpConfig
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpConfig(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpConfig(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, GroupDescViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public POScargoTypeEBean getBean() {
		return bean;
	}

	public void setBean(POScargoTypeEBean bean) {
		this.bean = bean;
	}
}
