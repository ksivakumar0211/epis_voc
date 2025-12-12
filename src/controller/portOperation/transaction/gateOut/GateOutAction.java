/*********************************************************************
*
* File  Name:				GateOutAction.java 
* Date of Creation:		    03-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Gate Out Page's request 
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

package controller.portOperation.transaction.gateOut;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.gateIn.GateInModeOfOperationViewEBean;
import model.portOperation.transaction.gateIn.GateInPartyViewEBean;
import model.portOperation.transaction.gateIn.GateInVehicleTypeViewEBean;
import model.portOperation.transaction.gateOut.GateOutEBean;
import model.portOperation.transaction.gateOut.GateOutViewEBean;
import model.portOperation.transaction.gateOut.IGateOutSBeanGeneric;

import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class GateOutAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	IGateOutSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc;
	private GateOutEBean bean;
	
	public GateOutAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		statusFlagDesc = new ArrayList<CntCombo>();
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit")); 
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IPermitAreaSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IGateOutSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("GateOutSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IGateOutSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Port Operation.Master.Gate Out.Add");		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((GateOutAction) actn).getBean();
			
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
			ControllerUtil.setPageSuccessMessage(request,
					"Gate Out Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((GateOutAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Port Operation.Master.Gate Out.Add");		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		03-JUL-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,GateOutEBean.class.getName());
		
		return "add"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-JUL-2012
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
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,GateInViewEBean.class.getName());
//		}

		
		ControllerUtil.setPageName(request, "Port Operation.Master.Gate Out.Show");
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		GateOutEBean ret = (GateOutEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((GateOutAction) actn).setBean(ret);			
		}		
		
		ControllerUtil.setPageName(request, "Port Operation.Master.Gate Out.Edit");
		
		/* Open Edit Page in View Mode Only when		 * 
		 * Status Flag will be
		 * 
		 * S -> Submit 
		 * 
		 * */
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, "Port Operation.Master.Gate Out.View");
			ControllerUtil.enableViewMode(request);				
		}
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		03-JUL-2012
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
			bean = ((GateOutAction) actn).getBean();
		}
		
		GateOutEBean oldBean = (GateOutEBean) objLocalRemote.getByPK(bean.getGate_out_document_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Gate Out Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return filteredShow(request, response, actn);
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		03-JUL-2012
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
	* Date of Creation:		03-JUL-2012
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

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public GateOutEBean getBean() {
		return bean;
	}

	public void setBean(GateOutEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupOperationCode
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Operation lookup table/view.
	*
	********************************************************************/
	
	public String lookupOperationCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateOperationCodeLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, GateInModeOfOperationViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVechileType
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Vehicle lookup table/view.
	*
	********************************************************************/
	
	public String lookupVehicleType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVehicleTypeLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, GateInVehicleTypeViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPartyCode
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Party lookup table/view.
	*
	********************************************************************/
	
	public String lookupPartyCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePartyCodeLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, GateInPartyViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Gate In.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,emptyDateField = false,inValidDate = false;
		
		if (actn != null)
		{
			bean = ((GateOutAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* ***************************************
			 * Date Field Validation Starts 
			 * *************************************** */
			
			/* 'Gate In Time' Field validation Starts */
			
			emptyDateField = inValidDate = false;// Initialized flag variables to false.
			if(bean.getGate_out_time_s().isEmpty())
			{
				emptyDateField = true;
			}
			else
			{				
				if(bean.getGate_out_time().compareTo(new Date()) > 0)
				{
					inValidDate = true;
				}				
			}
			if(emptyDateField || inValidDate)
			{
				addFieldError("bean.gate_out_time_s","Gate Out Time can't be empty and should be less than Current DateTime.");
				found = true;
			}
			/* 'Gate Out Time' Field validation Ends */	
			/* ***************************************
			 * Date Field Validation Ends 
			 * *************************************** */
			
			/*~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
			
			/* 'Gate ID' Field validation Starts */
			if (bean.getGate_id() == null || bean.getGate_id().length() <= 0) {
				addFieldError("bean.gate_id","Gate ID is required.");
				found = true;
			}
			/* 'Gate ID' Field validation Ends */
			
			/* 'Gate Supervisor' Field validation Starts */
			if (bean.getGate_supervisor() == null || bean.getGate_supervisor().length() <= 0) {
				addFieldError("bean.gate_supervisor","Gate Supervisor is required.");
				found = true;
			}
			/* 'Gate Supervisor' Field validation Ends */

			/* 'Gate Sentry' Field validation Starts */
			if (bean.getGate_sentry() == null || bean.getGate_sentry().length() <= 0) {
				addFieldError("bean.gate_sentry","Gate Sentry is required.");
				found = true;
			}
			/* 'Gate Sentry' Field validation Ends */	
			
			/* 'Operation Type' Field validation Starts */
			if (bean.getOperation_code() == null || bean.getOperation_code().length() <= 0) {
				addFieldError("bean.operation_code","Operation Type is required.");
				found = true;
			}
			/* 'Operation Type' Field validation Ends */
			
			/* 'Gate Out Person' Field validation Starts */
			if (bean.getGate_out_person() == null || bean.getGate_out_person().length() <= 0) {
				addFieldError("bean.gate_out_person","Person Name is required.");
				found = true;
			}
			/* 'Gate Out Person' Field validation Ends */
			
			/* 'Gate Out Contact No' Field validation Starts */
			if (bean.getGate_out_contact_no() == null || bean.getGate_out_contact_no().length() <= 0) {
				addFieldError("bean.gate_out_contact_no","Person Contact No is required.");
				found = true;
			}
			/* 'Gate Out Contact No' Field validation Ends */
			
			/* 'Purpose Of Visit' Field validation Starts */
			if (bean.getPurpose_of_visit()== null || bean.getPurpose_of_visit().length() <= 0) {
				addFieldError("bean.purpose_of_visit","Purpose Of Visit is required.");
				found = true;
			}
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
				ControllerUtil.setPageName(request, "Port Operation.Master.Gate Out.Add");		
			}
			else
			{
				ControllerUtil.setPageName(request, "Port Operation.Master.Gate Out.Edit");		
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
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String gateId = (request.getParameter("gate_id_rs") == null)?"" : request.getParameter("gate_id_rs");
		String gateInPerson = (request.getParameter("gate_out_person_rs") == null)?"" : request.getParameter("gate_out_person_rs");
		String purposeOfVisit = (request.getParameter("purpose_of_visit_rs") == null)?"" : request.getParameter("purpose_of_visit_rs");
		String gateInTime_s = (request.getParameter("gate_out_time_s_rs") == null)?"" : request.getParameter("gate_out_time_s_rs");
		String operation_s = (request.getParameter("operation_rs") == null)?"" : request.getParameter("operation_rs");

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				gateId,
				gateInPerson,
				purposeOfVisit,
				gateInTime_s,
				operation_s,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,GateOutViewEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Port Operation.Master.Gate Out.Show");
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		26-JUL-2011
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
			al.add("Gate Out Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Gate Out");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);				
		}
		
		return filteredShow(request,response,actn);
	}
}// End of Action Class.
