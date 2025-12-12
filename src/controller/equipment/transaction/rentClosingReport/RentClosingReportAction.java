package controller.equipment.transaction.rentClosingReport;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.equipment.application.equipRentClosingAppl.IRentCloseApplicationSBeanGeneric;
import model.equipment.application.equipRentClosingAppl.RentCloseApplicationEBean;
import model.equipment.application.equipRentClosingAppl.RentOrderCloseViewEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class RentClosingReportAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;

	IRentCloseApplicationSBeanGeneric objLocalRemote = null;
	private RentCloseApplicationEBean bean;
	private ArrayList<CntCombo> payFlagDesc;
	private ArrayList<CntCombo> bankFlagDesc;
	private ArrayList<CntCombo> statusDesc;     // Generate Combo for Status Flag	
	private final String SHOW_PAGE = "Equipment.Transaction.Rent Closing Report.Show";	
	private final String EDIT_PAGE = "Equipment.Transaction.Rent Closing Report.Edit";
	

	public RentClosingReportAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		17-JULY-2012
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
		
		bankFlagDesc = new ArrayList<CntCombo>();		
		bankFlagDesc.add(new CntCombo("N", "No"));
		bankFlagDesc.add(new CntCombo("Y", "Yes"));

		payFlagDesc = new ArrayList<CntCombo>();
		payFlagDesc.add(new CntCombo("N", "Not Applicable"));
		payFlagDesc.add(new CntCombo("P", "Pending Payment"));
		payFlagDesc.add(new CntCombo("R", "Refund"));
		
		
		return null;
	}		
	

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		17-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.application.equipRentClosingAppl.RentCloseApplicationSBean
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/

	private IRentCloseApplicationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RentCloseApplicationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRentCloseApplicationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		17-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

	/*	SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		@SuppressWarnings("unused")
		String[] obArry = {sesInfo.getUserInfo().getUser_id()};

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,PvtEqOperationApplicationEBean.class.getName());
		}*/
		
		ControllerUtil.setPageName(request, SHOW_PAGE);
		return "show"; // Forward name

	}

	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		17-JULY-2012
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
				
		RentCloseApplicationEBean ret = (RentCloseApplicationEBean) objLocalRemote.getByPK(pkValArry[0]);		
		
		
		if (actn != null)
		{
			((RentClosingReportAction) actn).setBean(ret);			
		}
		 ControllerUtil.setPageName(request, EDIT_PAGE);		
		 
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		17-JULY-2012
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
			bean = ((RentClosingReportAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String userId = sesInfo.getUserInfo().getUser_id();	
		
		bean.setClosed_by(userId);		
		
		RentCloseApplicationEBean oldBean = (RentCloseApplicationEBean) objLocalRemote.getByPK(bean.getRent_close_appl_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Rent Closed Successfully");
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
	* Date of Creation:		17-JULY-2012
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
	* Date of Creation:		17-JULY-2012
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
	* Date of Creation:		17-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Rent Close.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		
		
		if (actn != null)
		{
			bean = ((RentClosingReportAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */		
//			if(bean.getStatus().equals("R"))
//			{	
			/* 'Rent Close Date' Field validation Starts */
			if (bean.getRent_close_date() == null) {
				addFieldError("bean.rent_close_date_s","Rent Close Date is required.");
				found = true;
			}				
			/* 'Rent Close Date' Field validation Starts */
		//	}
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */			
			
			nan = false;	
			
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
	* Date of Creation:		17-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String close_appl_date_s= request.getParameter("close_appl_date_s_rs");
		String equip_rent_order_no= request.getParameter("equip_rent_order_no_rs");
		String rent_order_srl_no= request.getParameter("rent_order_srl_no_rs");
		String applicant_name= request.getParameter("applicant_name_rs");
		String statusDesc= request.getParameter("statusDesc_rs");		
				
		if(close_appl_date_s == null)
		{
			close_appl_date_s="";
		}
				
		if(equip_rent_order_no == null)
		{
			equip_rent_order_no="";
		}
		
		if(rent_order_srl_no == null)
		{
			rent_order_srl_no="";
		}
		
		if(applicant_name == null)
		{
			applicant_name="";
		}
		
		if(statusDesc == null)
		{
			statusDesc="";
		}
		
		String[] obArry = {
				close_appl_date_s,
				equip_rent_order_no,
				rent_order_srl_no,				
				applicant_name,
				statusDesc
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShowRentClose(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,RentCloseApplicationEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE);
		
		return "show"; // Forward name

	}
		
		
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		17-JULY-2012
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
	* Method Name:			lookupRentOrderNo
	* Date of Creation:		17-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Rent Order No lookup table.
	*
	********************************************************************/
	
	public String lookupRentOrderNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String userId = sesInfo.getUserInfo().getUser_id();

		ArrayList ret = (ArrayList) objLocalRemote.populateRentOrderNoLookup(userId);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, RentOrderCloseViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}	
		
	public ArrayList<CntCombo> getStatusDesc() {
		return statusDesc;
	}

	public void setStatusDesc(ArrayList<CntCombo> statusDesc) {
		this.statusDesc = statusDesc;
	}

	public RentCloseApplicationEBean getBean() {
		return bean;
	}

	public void setBean(RentCloseApplicationEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getPayFlagDesc() {
		return payFlagDesc;
	}

	public void setPayFlagDesc(ArrayList<CntCombo> payFlagDesc) {
		this.payFlagDesc = payFlagDesc;
	}

	public ArrayList<CntCombo> getBankFlagDesc() {
		return bankFlagDesc;
	}

	public void setBankFlagDesc(ArrayList<CntCombo> bankFlagDesc) {
		this.bankFlagDesc = bankFlagDesc;
	}
	
    
}
