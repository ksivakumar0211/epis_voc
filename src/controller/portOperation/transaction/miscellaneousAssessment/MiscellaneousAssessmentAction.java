/*********************************************************************
*
* File  Name:				MiscellaneousAssessmentAction.java 
* Date of Creation:		    05-NOV-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Miscellaneous Assessment Page's request 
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

package controller.portOperation.transaction.miscellaneousAssessment;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.miscellaneousAssessment.GLCodeEBean;
import model.portOperation.transaction.miscellaneousAssessment.IMiscellaneousAssessmentSBeanGeneric;
import model.portOperation.transaction.miscellaneousAssessment.MiscellaneousAssessmentEBean;
import model.util.SessionInfo;
import model.view.PortAssessmentPaymentModeViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class MiscellaneousAssessmentAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	IMiscellaneousAssessmentSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc,drCrFlagDesc,referenceAssesDDCashChqFlgDesc;
	private MiscellaneousAssessmentEBean bean;
	
	private static final String ADD_PAGE_NAME 	= "Port Operation.Transaction.Miscellaneous Assessment.Add";
	private static final String EDIT_PAGE_NAME 	= "Port Operation.Transaction.Miscellaneous Assessment.Edit";
	private static final String VIEW_PAGE_NAME 	= "Port Operation.Transaction.Miscellaneous Assessment.View";
	private static final String SHOW_PAGE_NAME 	= "Port Operation.Transaction.Miscellaneous Assessment.Show";
	
	public MiscellaneousAssessmentAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		05-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		statusFlagDesc = new ArrayList<CntCombo>();
		drCrFlagDesc = new ArrayList<CntCombo>();
		referenceAssesDDCashChqFlgDesc = new ArrayList<CntCombo>(); 
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		drCrFlagDesc.add(new CntCombo("D", "Debit Note"));
		drCrFlagDesc.add(new CntCombo("C", "Credit Note"));
		
		referenceAssesDDCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		referenceAssesDDCashChqFlgDesc.add(new CntCombo("D", "DD"));
		referenceAssesDDCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		05-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IMiscellaneousAssessmentSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IMiscellaneousAssessmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("MiscellaneousAssessmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IMiscellaneousAssessmentSBeanGeneric) obj;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		05-NOV-2012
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
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		05-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
				/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, atn, "add");
		}
		
				/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, atn, "edit");
		}
		
		return null;
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		05-NOV-2012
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
	* Date of Creation:		05-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((MiscellaneousAssessmentAction) actn).getBean();			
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
					"Miscellaneous Assessment Added Successfully - "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((MiscellaneousAssessmentAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}// End of Method.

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
			ControllerUtil.setShowPageGridData(request,null,ret,MiscellaneousAssessmentEBean.class.getName());
		
		return "add"; // Forward name
	}// End of Method.

	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		06-NOV-2012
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
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,MiscellaneousAssessmentEBean.class.getName());
		}

		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}// End of Method.
	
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
				
		MiscellaneousAssessmentEBean ret = (MiscellaneousAssessmentEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((MiscellaneousAssessmentAction) actn).setBean(ret);			
		}		
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when		 * 
		 * Status is not in Draft Mode
		 */
		if(!(ret.getStatus_flag().equals("D")))
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);			
		}
		
		
		return "edit";
	}// End of Method.
	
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
			bean = ((MiscellaneousAssessmentAction) actn).getBean();
		}
		
		MiscellaneousAssessmentEBean oldBean = (MiscellaneousAssessmentEBean) objLocalRemote.getByPK(bean.getMisc_assessment_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Miscellaneous Assessment Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}// End of Method.
	
	public MiscellaneousAssessmentEBean getBean() {
		return bean;
	}

	public void setBean(MiscellaneousAssessmentEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public ArrayList<CntCombo> getDrCrFlagDesc() {
		return drCrFlagDesc;
	}

	public void setDrCrFlagDesc(ArrayList<CntCombo> drCrFlagDesc) {
		this.drCrFlagDesc = drCrFlagDesc;
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		06-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		Object resultObject = ControllerUtil.getFieldValueFrmFilteredSearchMultiple("misc_assessment_no,misc_assessment_date,bill_no,bill_to_party_id,statusFlagDesc,drCrFlagDesc",request);
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(resultObject);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,MiscellaneousAssessmentEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			lookupPaymentMode
	* Date of Creation:		06-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Payment Mode lookup table / view.
	*
	********************************************************************/
	
	public String lookupPaymentMode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePaymentModeLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, PortAssessmentPaymentModeViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			lookupBillToParty
	* Date of Creation:		06-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Bill To Party (Agent Master) lookup table.
	*
	********************************************************************/
	
	public String lookupBillToParty(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateBillToPartyLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			lookupPaymentMode
	* Date of Creation:		06-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Payment Mode lookup table / view.
	*
	********************************************************************/
	public String lookUpGLCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateGLCodeLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, GLCodeEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}// End of Method.
	

	public ArrayList<CntCombo> getReferenceAssesDDCashChqFlgDesc() {
		return referenceAssesDDCashChqFlgDesc;
	}

	public void setReferenceAssesDDCashChqFlgDesc(
			ArrayList<CntCombo> referenceAssesDDCashChqFlgDesc) {
		this.referenceAssesDDCashChqFlgDesc = referenceAssesDDCashChqFlgDesc;
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		07-NOV-2012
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
			al.add("Miscellaneous Assessment Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Miscellaneous Assessment");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);				
		}
		
		return show(request,response,actn);
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		08-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Miscellaneous Assessment.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
			
		if (actn != null)
		{
			bean = ((MiscellaneousAssessmentAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'GL Code' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGl_code_desc(),"GL Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.gl_code",chkFldErrMsg);
				found = true;
			}			
			/* 'GL Code' Field validation Ends */
			
			
			/* 'Assesment Amount' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_amt(),"Assesment Amount","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.ref_assess_amt",chkFldErrMsg);
				found = true;
			}			
			/* 'Assesment Amount' Field validation Ends */
			
			
			/* 'Particulars' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getParticulars(),"Particulars","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.particulars",chkFldErrMsg);
				found = true;
			}			
			/* 'Particulars' Field validation Ends */
			
			/* 'Payment Mode' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPayment_mode(),"Payment Mode","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.payment_mode",chkFldErrMsg);
				found = true;
			}			
			/* 'Payment Mode' Field validation Ends */
			
			/* Conditional Mandatory Starts */
			
			if(bean.getPayment_mode().equals("S") && (bean.getRef_assess_dd_cash_chq_flg().equals("D") || bean.getRef_assess_dd_cash_chq_flg().equals("Q")))
			{
				/* This block excutes only for DD and Cheque Payment */
				
				/* 'Instrument No' Field validation Starts */
				chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_inst_no(),"Instrument No","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.ref_assess_inst_no",chkFldErrMsg);
					found = true;
				}			
				/* 'Instrument No' Field validation Ends */
				
				/* 'Instrument Date' Field validation Starts */
				chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_inst_date(),"Instrument Date","MD",null,null);
				if (chkFldErrMsg != null) {				
					addFieldError("bean.ref_assess_inst_date_s",chkFldErrMsg);
					found = true;
				}			
				/* 'Instrument Date' Field validation Ends */
			}// End of inner-if block.	
			/* Conditional Mandatory Ends */
			
		}// End of If-Block.
				
		
		if (found) 
		{	
//			String[] gridIds={"misc_ass_grid_id"};
//			String[] ebeanClassName={MiscellaneousAssessmentEBean.class.getName()};
//			
//			try {
//				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
//			} catch (Exception e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}		
			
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
		}//End of If-Else Block.
		
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		05-December-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/
	
	public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
				
		request.getSession().setAttribute("PARAM", strPKs);
		return "bill";
	}
	
} // End of Action Class.
