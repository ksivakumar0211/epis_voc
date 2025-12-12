package controller.vessel.transaction.tugUtilization;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.transaction.tugUtilization.ITugUtilizationSBeanGeneric;
import model.vessel.transaction.tugUtilization.TugUtilizationEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class TugUtilizationAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Tug Utilization.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Tug Utilization.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Tug Utilization.Show";
	
	ITugUtilizationSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> voyageFlagDesc;
	private ArrayList<CntCombo> tugTypeDesc;
	
	private TugUtilizationEBean bean;
	
	public TugUtilizationAction() {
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
		
		voyageFlagDesc = new ArrayList<CntCombo>();
		
		voyageFlagDesc.add(new CntCombo("F", "Foreign"));
		voyageFlagDesc.add(new CntCombo("C", "Coastal"));
		
		
		tugTypeDesc = new ArrayList<CntCombo>();
		
		tugTypeDesc.add(new CntCombo("", "--Select--"));
		tugTypeDesc.add(new CntCombo("TT", "Tractor Tug"));
		tugTypeDesc.add(new CntCombo("PL", "Pilot Launch"));
		tugTypeDesc.add(new CntCombo("MB", "Mooring Boat"));
		tugTypeDesc.add(new CntCombo("PB", "Patrol Boat"));
		tugTypeDesc.add(new CntCombo("CP", "Crane Pontoon"));
		tugTypeDesc.add(new CntCombo("MT", "Mooring Tug"));
		tugTypeDesc.add(new CntCombo("ML", "Mooring Launch"));
		tugTypeDesc.add(new CntCombo("FC", "Floating Craft"));
			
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
	
	private ITugUtilizationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("TugUtilizationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ITugUtilizationSBeanGeneric) obj;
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
			bean = ((TugUtilizationAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Tug Utilization Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((TugUtilizationAction) actn).setBean(null);
		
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
				
		TugUtilizationEBean ret = (TugUtilizationEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((TugUtilizationAction) actn).setBean(ret);			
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
			bean = ((TugUtilizationAction) actn).getBean();
		}
		TugUtilizationEBean oldBean = (TugUtilizationEBean) objLocalRemote.getByPK(bean.getTug_util_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Tug Utilization Modified Successfully");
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
			ControllerUtil.setShowPageGridData(request,null,ret,TugUtilizationEBean.class.getName());
		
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
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((TugUtilizationAction) actn).getBean();
		}

		if (bean != null) {
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTug_cd(),"Tug Name","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.tugNm",chkFldErrMsg);
				found = true;
			}

			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getStart_time(),"Tug Start Time","MDT",null, null); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.start_time_s",chkFldErrMsg);
				found = true;
			}
			
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEnd_time(),"Tug End Time","MDT$GEUDT",bean.getStart_time(), "Tug Start Time"); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.end_time_s",chkFldErrMsg);
				found = true;
			}
			
			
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
	* Method Name:			filteredShow
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vesselNo= request.getParameter("vessel_no_rs");
		String vesselNm = request.getParameter("vslNm_rs");
		String agentNm= request.getParameter("agentNm_rs");
		String voyageFlag= request.getParameter("voyageFlagDesc_rs");
		String startTime= request.getParameter("start_time_s_rs");
		String endTime= request.getParameter("end_time_s_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo,
				vesselNm,
				agentNm,
				voyageFlag,
				startTime,
				endTime,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,TugUtilizationEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpIndentNo
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpIndentNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		request.setAttribute("AjaxData_NoPrint","Y");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookUpIndentNo(new String[]{zoneID}));
	}
	
	
	public String lookUpIndentNos(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		request.setAttribute("AjaxData_NoPrint","Y");
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookUpIndentNos(new Object[]{request.getParameterMap(),zoneID}));
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpAutoIndentNo
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAutoIndentNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoIndentNo(new String[]{"tug_indent_no",request.getParameter("term")+"%",zoneID}));
		return "ajaxReturn";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpTug
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpTug(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String vslNo=(String) request.getSession().getAttribute("vslNo");
		request.setAttribute("AjaxData_NoPrint","Y");
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookUpTug(null));//(new String[]{vslNo}));
	}
	
	public String lookUpTugs(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		request.setAttribute("AjaxData_NoPrint","Y");
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookUpTugs(request.getParameterMap()));
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAutoTug
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAutoTug(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoTug(new String[]{"tug_nm",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	//////////////////////////////////////////////////////////////////////
	
	
	
	public TugUtilizationEBean getBean() {
		return bean;
	}
	public void setBean(TugUtilizationEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getVoyageFlagDesc() {
		return voyageFlagDesc;
	}
	public void setVoyageFlagDesc(ArrayList<CntCombo> voyageFlagDesc) {
		this.voyageFlagDesc = voyageFlagDesc;
	}
	public ArrayList<CntCombo> getTugTypeDesc() {
		return tugTypeDesc;
	}
	public void setTugTypeDesc(ArrayList<CntCombo> tugTypeDesc) {
		this.tugTypeDesc = tugTypeDesc;
	}
	
	
}// End of Class.