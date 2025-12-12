package controller.equipment.transaction.equipmentRentApproval;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.equipment.application.equipmentRentApplication.EquipmentRentApplicationEBean;
import model.equipment.application.equipmentRentApplication.IEquipmentRentApplicationSBeanGeneric;
import model.equipment.application.privateEquipmentApplication.IPvtEqOperationApplicationSBeanGeneric;
import model.equipment.application.privateEquipmentApplication.PvtEqOperationApplicationEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class EquipmentRentApprovalAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;

	IEquipmentRentApplicationSBeanGeneric objLocalRemote = null;
	private EquipmentRentApplicationEBean bean;
	private ArrayList<CntCombo> portAreaFlagDesc;
	private ArrayList<CntCombo> statusDesc;     // Generate Combo for Status Flag	
	private final String SHOW_PAGE = "Equipment.Transaction.Equipment Rent Approval.Show";
	private final String EDIT_PAGE = "Equipment.Transaction.Equipment Rent Approval.Edit";
	

	public EquipmentRentApprovalAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		12-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/


	public String populateDropDown() {	
		
		statusDesc = new ArrayList<CntCombo>();
		statusDesc.add(new CntCombo("A", "APPROVE"));
		statusDesc.add(new CntCombo("R", "REJECT"));

		portAreaFlagDesc = new ArrayList<CntCombo>();
		portAreaFlagDesc.add(new CntCombo("I", "Inside"));
		portAreaFlagDesc.add(new CntCombo("O", "Outside"));	
		
		return null;
	}		
	

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.application.equipmentRentApplication.EquipmentRentApplicationSBean
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/

	private IEquipmentRentApplicationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("EquipmentRentApplicationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IEquipmentRentApplicationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		ControllerUtil.setPageName(request, SHOW_PAGE);
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
				
		EquipmentRentApplicationEBean ret = (EquipmentRentApplicationEBean) objLocalRemote.getByPK(pkValArry[0]);		
		
		
		if (actn != null)
		{
			((EquipmentRentApprovalAction) actn).setBean(ret);			
		}
		 ControllerUtil.setPageName(request, EDIT_PAGE);		 
		 
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		02-JULY-2012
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
			bean = ((EquipmentRentApprovalAction) actn).getBean();
		}
		
		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		bean.setApproved_reject_by(user);
		bean.setApproved_reject_on(new Date());
		
		EquipmentRentApplicationEBean oldBean = (EquipmentRentApplicationEBean) objLocalRemote.getByPK(bean.getEquip_rent_appl_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		String status = "";
		if(bean.getStatus().equals("R"))
		{
			status = "Rejected";
		}else{
			status = "Approved";		
		}
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Equipment Rent Application " + status + " Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		02-JULY-2012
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
	* Date of Creation:		02-JULY-2012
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
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Equipment Rent Approval.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		
		
		if (actn != null)
		{
			bean = ((EquipmentRentApprovalAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */			
			
			
			/* 'Rejection Reason ' Field validation Starts */
			if ((bean.getRejection_reason() == null || bean.getRejection_reason().length() <= 0) && (bean.getStatus().equals("R"))) {
				addFieldError("bean.rejection_reason","Rejection Reason is required.");
				found = true;
			}
		  
			/* 'Rejection Reason ' Field validation Ends */	
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
	}		
		
		
		if (found)
		{	
			try {
			//	showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			 if(pageName.equals("edit"))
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
	* Method Name:			filteredShow
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String appl_date_s= request.getParameter("appl_date_s_rs");		
		String applicant_name= request.getParameter("applicant_name_rs");
		String no_of_equip_req= request.getParameter("no_of_equip_req_rs");
		String equipTypeDesc= request.getParameter("equipTypeDesc_rs");
		String stevedor_agent_name= request.getParameter("stevedor_agent_name_rs");
		String statusDesc= request.getParameter("statusDesc_rs");
				
		if(appl_date_s == null)
		{
			appl_date_s="";
		}
		if(applicant_name == null)
		{
			applicant_name="";
		}
		
		if(no_of_equip_req == null)
		{
			no_of_equip_req="";
		}
		
		if(equipTypeDesc == null)
		{
			equipTypeDesc="";
		}
		
		if(stevedor_agent_name == null)
		{
			stevedor_agent_name="";
		}
		
		if(statusDesc == null)
		{
			statusDesc="";
		}
		
		String[] obArry = {
				appl_date_s,
				applicant_name,
				no_of_equip_req,
				equipTypeDesc,
				stevedor_agent_name,
				statusDesc
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShowAplApproval(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,EquipmentRentApplicationEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE);
		
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	public String lookupAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateAgentLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupEquipmentType
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Equipment Type lookup table.
	*
	********************************************************************/
	
	public String lookupEquipmentType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateEquipmentTypeLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, EquipmentDetailsHeaderEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	
	public EquipmentRentApplicationEBean getBean() {
		return bean;
	}

	public void setBean(EquipmentRentApplicationEBean bean) {
		this.bean = bean;
	}
	
	public ArrayList<CntCombo> getStatusDesc() {
		return statusDesc;
	}

	public void setStatusDesc(ArrayList<CntCombo> statusDesc) {
		this.statusDesc = statusDesc;
	}

	public ArrayList<CntCombo> getPortAreaFlagDesc() {
		return portAreaFlagDesc;
	}

	public void setPortAreaFlagDesc(ArrayList<CntCombo> portAreaFlagDesc) {
		this.portAreaFlagDesc = portAreaFlagDesc;
	}
	
	
}
