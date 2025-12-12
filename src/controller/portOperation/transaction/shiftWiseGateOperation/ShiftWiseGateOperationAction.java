package controller.portOperation.transaction.shiftWiseGateOperation;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.shift.CHLPShiftEBean;
import model.portOperation.transaction.shiftWiseGateOperation.GateIDNameViewEBean;
import model.portOperation.transaction.shiftWiseGateOperation.IShiftWiseGateOperationSBeanGeneric;
import model.portOperation.transaction.shiftWiseGateOperation.ShiftWiseGateOperationEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class ShiftWiseGateOperationAction  extends CommonActionHandler{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Transaction.Shift Wise Gate Operation.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Shift Wise Gate Operation.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Shift Wise Gate Operation.Show";
	//private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.Shift Wise Gate Operation.View";	
	
	IShiftWiseGateOperationSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> closureFlagDesc;
	private ShiftWiseGateOperationEBean bean;
	
	public ShiftWiseGateOperationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		27-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		closureFlagDesc = new ArrayList<CntCombo>();
		
		closureFlagDesc.add(new CntCombo("O", "Open"));
		closureFlagDesc.add(new CntCombo("C", "Close")); 
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		27-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IPermitAreaSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IShiftWiseGateOperationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ShiftWiseGateOperationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IShiftWiseGateOperationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-SEP-2012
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
	* Date of Creation:		27-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((ShiftWiseGateOperationAction) actn).getBean();
			
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		/* Set the Selected Zone ID - Start */

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		/* Set the Selected Zone ID - End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request, "Shift Wise Gate Operation Added Successfully - "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);			
		}
		
		((ShiftWiseGateOperationAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-SEP-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,ShiftWiseGateOperationEBean.class.getName());
		
		return "add"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-SEP-2012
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
	* Method Name:			edit
	* Date of Creation:		27-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		ShiftWiseGateOperationEBean ret = (ShiftWiseGateOperationEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((ShiftWiseGateOperationAction) actn).setBean(ret);			
		}		
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when
		 * Status Flag will be
		 * 
		 * S -> Submit 
		 * 
		 * */
//		if(ret.getStatus_flag().equals("S"))
//		{
//			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//			ControllerUtil.enableViewMode(request);				
//		}
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		27-SEP-2012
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
			bean = ((ShiftWiseGateOperationAction) actn).getBean();
		}
		
		ShiftWiseGateOperationEBean oldBean = (ShiftWiseGateOperationEBean) objLocalRemote.getByPK(bean.getGate_operation_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request, 
					"Shift Wise Gate Operation Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}
		
		return filteredShow(request, response, actn);
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		27-SEP-2012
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
	* Method Name:			delete
	* Date of Creation:		27-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
		
		Object ret = objLocalRemote.delete(strPK);
			
		if (((String[])ret)[0].equals("success"))
		{				
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Shift Wise Gate Operation Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Shift Wise Gate Operation");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);				
		}
		
		return filteredShow(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		27-SEP-2012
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
	* Date of Creation:		27-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Gate In.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((ShiftWiseGateOperationAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* ***************************************
			 * Date Field Validation Starts 
			 * *************************************** */
			
			/* 'Gate In Time' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_operation_date(),"Gate Operation Date","MD",null,null);
			if (chkFldErrMsg != null) {				
				addFieldError("bean.gate_operation_date_s",chkFldErrMsg);
				found = true;
			}			
			/* 'Gate In Time' Field validation Ends */	
			/* ***************************************
			 * Date Field Validation Ends 
			 * *************************************** */
			
			/*~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
			
			/* 'Gate ID' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_id_name(),"Gate Name","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.gate_id",chkFldErrMsg);
				found = true;
			}			
			/* 'Gate ID' Field validation Ends */
			
			/* 'Gate Supervisor' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_supervisor(),"Gate Supervisor","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.gate_supervisor",chkFldErrMsg);
				found = true;
			}
			/* 'Gate Supervisor' Field validation Ends */

			/* 'Gate Sentry' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_sentry(),"Gate Sentry","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.gate_sentry",chkFldErrMsg);
				found = true;
			}
			/* 'Gate Sentry' Field validation Ends */	
			
			
			/* 'Shift' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getShift_name(),"Shift","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.shift",chkFldErrMsg);
				found = true;
			}
			/* 'Shift' Field validation Ends */
			
//			/* 'Gate In Contact No' Field validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_in_contact_no(),"Person Contact No","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.gate_in_contact_no",chkFldErrMsg);
//				found = true;
//			}
//			/* 'Gate In Contact No' Field validation Ends */
//			
//			/* 'Purpose Of Visit' Field validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getPurpose_of_visit(),"Purpose Of Visit","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.purpose_of_visit",chkFldErrMsg);
//				found = true;
//			}
			/* 'Purpose Of Visit' Field validation Ends */
			

			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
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
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);		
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
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String gateOPDate = (request.getParameter("gate_operation_date_s_rs") == null)?"" : request.getParameter("gate_operation_date_s_rs");
		//String gateOPDate = (request.getParameter("gate_operation_date_s_rs") == null)? "" : ControllerUtil.getFieldValueFrmFilteredSearch("gate_operation_date_s",request);
		String gateName = (request.getParameter("gate_id_name_rs") == null)? "" : request.getParameter("gate_id_name_rs");
		//String gateName = (request.getParameter("gate_id_name_rs") == null)? "" : ControllerUtil.getFieldValueFrmFilteredSearch("gate_id_name",request);
		String supervisor = (request.getParameter("gate_supervisor_rs") == null)? "" : request.getParameter("gate_supervisor_rs");
		//String supervisor = (request.getParameter("gate_supervisor_rs") == null)? "" : ControllerUtil.getFieldValueFrmFilteredSearch("gate_supervisor",request);
		String sentry = (request.getParameter("gate_sentry_rs") == null)? "" : request.getParameter("gate_sentry_rs");
		//String sentry = (request.getParameter("gate_sentry_rs") == null)? "" : ControllerUtil.getFieldValueFrmFilteredSearch("gate_sentry",request);
		String shft = (request.getParameter("shift_name") == null)? "" : request.getParameter("shift_name_rs");
		//String shft = (request.getParameter("shift_name") == null)? "" : ControllerUtil.getFieldValueFrmFilteredSearch("shift_name",request);
		String closure = (request.getParameter("closureFlagDesc") == null)? "" : request.getParameter("closureFlagDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				gateOPDate,
				gateName,
				supervisor,
				sentry,
				shft,
				closure,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ShiftWiseGateOperationEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	

	public ArrayList<CntCombo> getClosureFlagDesc() {
		return closureFlagDesc;
	}

	public void setClosureFlagDesc(ArrayList<CntCombo> closureFlagDesc) {
		this.closureFlagDesc = closureFlagDesc;
	}

	public ShiftWiseGateOperationEBean getBean() {
		return bean;
	}

	public void setBean(ShiftWiseGateOperationEBean bean) {
		this.bean = bean;
	}
	
	public String lookupGateID(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings(value = "rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateGateID(null);
		
		if (ret != null)
			try {	ControllerUtil.setLookupResult(request, response, ret, GateIDNameViewEBean.class.getName());
			} catch (Exception e) {	e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	public String lookupShift(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings(value = "rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateShift(null);
		
		if (ret != null)
			try {	ControllerUtil.setLookupResult(request, response, ret, CHLPShiftEBean.class.getName());
			} catch (Exception e) {	e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

}
