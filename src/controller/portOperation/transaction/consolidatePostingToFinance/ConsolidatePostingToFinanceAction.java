/*********************************************************************
*
* File  Name:				ConsolidatePostingToFinanceAction.java 
* Date of Creation:		    27-OCT-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Consolidate Posting To Finance Page's request 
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


package controller.portOperation.transaction.consolidatePostingToFinance;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.consolidatePostingToFinance.ConsolidatePostingToFinanceDetailEBean;
import model.portOperation.transaction.consolidatePostingToFinance.ConsolidatePostingToFinanceHeaderEBean;
import model.portOperation.transaction.consolidatePostingToFinance.ConsolidatePostingToFinanceViewEBean;
import model.portOperation.transaction.consolidatePostingToFinance.IConsolidatePostingToFinanceSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class ConsolidatePostingToFinanceAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	IConsolidatePostingToFinanceSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc,referenceDDCashChqFlgDesc,applCategoryDesc;
	private ConsolidatePostingToFinanceHeaderEBean bean;
	private ConsolidatePostingToFinanceDetailEBean selectedDtlEBean;
	
	private static final String ADD_PAGE_NAME 	= "Port Operation.Transaction.Consolidate Posting To Finance.Add";
	private static final String EDIT_PAGE_NAME 	= "Port Operation.Transaction.Consolidate Posting To Finance.Edit";
	private static final String VIEW_PAGE_NAME 	= "Port Operation.Transaction.Consolidate Posting To Finance.View";
	private static final String SHOW_PAGE_NAME 	= "Port Operation.Transaction.Consolidate Posting To Finance.Show";
	
	
	public ConsolidatePostingToFinanceAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		27-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/	
	public String populateDropDown() {
		
		statusFlagDesc = new ArrayList<CntCombo>();
		referenceDDCashChqFlgDesc = new ArrayList<CntCombo>();
		applCategoryDesc = new ArrayList<CntCombo>();
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		referenceDDCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		referenceDDCashChqFlgDesc.add(new CntCombo("D", "DD"));
		referenceDDCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
				
		applCategoryDesc.add(new CntCombo("P", "Permit"));
		applCategoryDesc.add(new CntCombo("L", "Gate Pass License"));
		applCategoryDesc.add(new CntCombo("T", "Toll"));
		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		27-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IConsolidatePostingToFinanceSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IConsolidatePostingToFinanceSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ConsolidatePostingToFinanceSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IConsolidatePostingToFinanceSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
				
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		27-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((ConsolidatePostingToFinanceAction) actn).getBean();			
		}		
		
		ControllerUtil.setAuditInfo(request, bean);
		
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		
		// Detail List
		@SuppressWarnings("rawtypes")
		ArrayList detailList = ControllerUtil.multiEntryCollectAll("detail_grid_id",request);// M.E. ************************
		bean.setConsolidatePostingToFinanceDetails(detailList);
		
		/********************************
		 * MULTI ENTRY END
		 ********************************/
		
		/* Set the Selected Zone ID - Start */

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);
		
		/* Set the Selected Zone ID - End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Consolidate Posting To Finance Added Successfully - "+((String[])ret)[1]);
			return show(request,response,actn);			

		} else {			
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return "add"; // Forward name
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(null);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ConsolidatePostingToFinanceHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		ConsolidatePostingToFinanceHeaderEBean ret = (ConsolidatePostingToFinanceHeaderEBean) objLocalRemote.getByPK(strPK);
		
		@SuppressWarnings("rawtypes")
		ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getConsolidatePostingToFinanceDetails().toArray(), ConsolidatePostingToFinanceDetailEBean.class.getName());
		
		ret.setConsolidatePostingToFinanceDetails(null);
		
		if (ret != null) 
		{			
			ControllerUtil.setShowPageGridData(request,"detail_grid_id",detailList,ConsolidatePostingToFinanceDetailEBean.class.getName());			
			
		}
		ControllerUtil.multiEntryArrangeAll("detail_grid_id", request, detailList,actn);// M.E. ************************
						
		if (actn != null)
		{
			((ConsolidatePostingToFinanceAction) actn).setBean(ret);			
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
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		09-MAY-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((ConsolidatePostingToFinanceAction) actn).getBean();			
		}

		ConsolidatePostingToFinanceHeaderEBean oldBean = (ConsolidatePostingToFinanceHeaderEBean) objLocalRemote.getByPK(bean.getReference_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
				
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		
		// Detail List
		@SuppressWarnings("rawtypes")
		ArrayList detailList = ControllerUtil.multiEntryCollectAll("detail_grid_id",request);// M.E. ************************
		bean.setConsolidatePostingToFinanceDetails(detailList);
				
		/********************************
		 * MULTI ENTRY END
		 ********************************/
				
		Object ret = objLocalRemote.edit(bean);
		
				
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Consolidate Posting To Finance Modified Successfully");		
		} 
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			
			return "edit"; // Forward name
		}
				
		ControllerUtil.multiEntryClean(request);
		((ConsolidatePostingToFinanceAction) actn).setBean(null);
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		03-NOV-2011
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
		
		
		Object ret = objLocalRemote.delete(new String[]{strPK});
			
		if (((String[])ret)[0].equals("success"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Consolidate Posting To Finance Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Consolidate Posting To Finance");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
		}
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		27-OCT-2012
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
	* Date of Creation:		27-OCT-2012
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
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForDtlOnAddPage")) 
		{
			return validateDetailForAddEdit(request, response, atn, "add");
		}
				/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, atn, "edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForDtlOnEditPage")) 
		{
			return validateDetailForAddEdit(request, response, atn, "edit");
		}
		
		return null;
	}

	public ConsolidatePostingToFinanceHeaderEBean getBean() {
		return bean;
	}

	public void setBean(ConsolidatePostingToFinanceHeaderEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public ArrayList<CntCombo> getReferenceDDCashChqFlgDesc() {
		return referenceDDCashChqFlgDesc;
	}

	public void setReferenceDDCashChqFlgDesc(
			ArrayList<CntCombo> referenceDDCashChqFlgDesc) {
		this.referenceDDCashChqFlgDesc = referenceDDCashChqFlgDesc;
	}

	public ArrayList<CntCombo> getApplCategoryDesc() {
		return applCategoryDesc;
	}

	public void setApplCategoryDesc(ArrayList<CntCombo> applCategoryDesc) {
		this.applCategoryDesc = applCategoryDesc;
	}

	public ConsolidatePostingToFinanceDetailEBean getSelectedDtlEBean() {
		return selectedDtlEBean;
	}

	public void setSelectedDtlEBean(
			ConsolidatePostingToFinanceDetailEBean selectedDtlEBean) {
		this.selectedDtlEBean = selectedDtlEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupBillToParty
	* Date of Creation:		31-OCT-2012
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
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupApplicationType
	* Date of Creation:		31-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Application Type lookup table.
	*
	********************************************************************/
	
	public String lookupApplicationType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
				
		@SuppressWarnings("rawtypes")
		ArrayList detailList = ControllerUtil.multiEntryCollectAll("detail_grid_id",request);// M.E. ************************
		
		Object[] obj = {
						paramLists,
						detailList
						};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateApplicationTypeLookup(obj);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, ConsolidatePostingToFinanceViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForDtlOnAddPage
	* Date of Creation:		31-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onOkClickForDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return onOkClickForDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForDtlOnEditPage
	* Date of Creation:		31-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onOkClickForDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return onOkClickForDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForDtl
	* Date of Creation:		31-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page (Common method for onOkClickForDtlOnAddPage & onOkClickForDtlOnEditPage respectively).
	*
	********************************************************************/
		
	public String onOkClickForDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		selectedDtlEBean = ((ConsolidatePostingToFinanceAction) actn).getSelectedDtlEBean();
		
		ControllerUtil.multiEntryAddEdit(actn,selectedDtlEBean,"detail_grid_id",request,
				ConsolidatePostingToFinanceDetailEBean.class.getName(),null,null,null);// M.E.
						
		((ConsolidatePostingToFinanceAction) actn).setSelectedDtlEBean(null);
		
		ControllerUtil.setActiveTag(request, "1");
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.	
	}

	/*********************************************************************
	*
	* Method Name:			onGridClickForDtlOnAddPage
	* Date of Creation:		31-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return onGridClickForDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDtlOnEditPage
	* Date of Creation:		31-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Block - Start
		 * This part is for open edit page in View Mode; iff the record Set is not in Draft Mode. */
		String strPK = (String) request.getParameter("pk");
		String strPkArry[] = strPK.split(",");
		
		if(strPkArry[0] != null && strPkArry[0].length() > 0) /* Here strPkArry[0] holds Reference No. */
		{
			ConsolidatePostingToFinanceHeaderEBean headerEBean = (ConsolidatePostingToFinanceHeaderEBean) objLocalRemote.getByPK(strPkArry[0]);
			
			/* Open Edit Page in View Mode Only when		 * 
			 * Status is not in Draft Mode
			 */
			if(!(headerEBean.getStatus_flag().equals("D")))
			{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);			
			}		
		}
		/* Block-End */
		
		return onGridClickForDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDtl
	* Date of Creation:		31-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page (Common method for onGridClickForDtlOnAddPage & onGridClickForDtlOnEditPage respectively).
	*
	********************************************************************/
		
	public String onGridClickForDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((ConsolidatePostingToFinanceAction)actn).getSelectedDtlEBean(), "detail_grid_id", "bean", "selectedDtlEBean", request);
		ControllerUtil.setActiveTag(request, "1");		
		
		String[] gridIds={"detail_grid_id"};
		String[] ebeanClassName={ConsolidatePostingToFinanceDetailEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		01-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Consolidate Posting To Finance.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
			
		if (actn != null)
		{
			bean = ((ConsolidatePostingToFinanceAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* Conditional Mandatory Starts */
			if(bean.getReference_dd_cash_chq_flg().equals("D") || bean.getReference_dd_cash_chq_flg().equals("Q"))
			{
				/* This block excutes only for DD and Cheque Payment */
				
				/* 'Instrument No' Field validation Starts */
				chkFldErrMsg = ValidateUtil.chkFld(bean.getReference_inst_no(),"Instrument No","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.reference_inst_no",chkFldErrMsg);
					found = true;
				}			
				/* 'Instrument No' Field validation Ends */
				
				/* 'Instrument Date' Field validation Starts */
				chkFldErrMsg = ValidateUtil.chkFld(bean.getReference_dt(),"Instrument Date","MD",null,null);
				if (chkFldErrMsg != null) {				
					addFieldError("bean.reference_inst_date_s",chkFldErrMsg);
					found = true;
				}			
				/* 'Instrument Date' Field validation Ends */
			}// End of if block.	
			/* Conditional Mandatory Ends */
			
		}// End of If-Block.
		
		/* ~~~~~~~~~~~~~~~~~~~~~
		 * Detail Validations :: 
		 * ~~~~~~~~~~~~~~~~~~~~~
		 * The following parts Validates that atleast one record exists for each detail,
		 * When the User Wants to Submit the record Permanently...
		 * ------------------------------------------------------------------------------*/
		if(!found)
		{
			@SuppressWarnings("rawtypes")
			ArrayList detailList = ControllerUtil.multiEntryCollectAll("detail_grid_id",request);// M.E. ************************
			if(detailList.size() <= 0) 
			{
				try {
					ControllerUtil.setPageErrorMessage(request, ValidateUtil.getValidateErrorMessage("","Detail","M1DTL"));
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
									
				ControllerUtil.setActiveTag(request, "1");
				found = true;
			}
		}
		if (found) 
		{		
			String[] gridIds={"detail_grid_id"};
			String[] ebeanClassName={ConsolidatePostingToFinanceDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Method Name:			validateDetailForAddEdit
	* Date of Creation:		01-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Detail Tab of Consolidate Posting To Finance.  
	*
	********************************************************************/
	
	private Object validateDetailForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
			
		if (actn != null)
		{
			selectedDtlEBean = ((ConsolidatePostingToFinanceAction) actn).getSelectedDtlEBean();
		}

		if (selectedDtlEBean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
				
			/* 'Application Category' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(selectedDtlEBean.getAppl_type(),"Application Category","M");
			if (chkFldErrMsg != null) {				
				addFieldError("selectedDtlEBean.appl_type",chkFldErrMsg);
				found = true;
			}			
			/* 'Application Category' Field validation Ends */
						
		}// End of If-Block.
				
		if (found) 
		{		
			String[] gridIds={"detail_grid_id"};
			String[] ebeanClassName={ConsolidatePostingToFinanceDetailEBean.class.getName()};
			
			ControllerUtil.setActiveTag(request, "1");
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Method Name:			onGridDeleteClickDetailOnAddPage
	* Date of Creation:		03-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Detail Tab on Add Page
	*
	********************************************************************/
	
	public String onGridDeleteClickDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return onGridDeleteClickDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickDetailOnEditPage
	* Date of Creation:		03-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Detail Tab on Edit Page
	*
	********************************************************************/
	
	public String onGridDeleteClickDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
				
		return onGridDeleteClickDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickDetail
	* Date of Creation:		03-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Detail Tab (Common method for onGridDeleteClickDetailOnAddPage & onGridDeleteClickDetailOnEditPage respectively).
	*
	********************************************************************/	
	@SuppressWarnings("unchecked")
	public String onGridDeleteClickDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, ConsolidatePostingToFinanceDetailEBean.class, "detail_grid_id", "bean", request);//M.E.
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
			ret = objLocalRemote.delete(pkValArry);
		}

		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);			
		}
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		05-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		Object resultObject = ControllerUtil.getFieldValueFrmFilteredSearchMultiple("reference_no,reference_dt,reference_amt,reference_st,reference_edu_cess,reference_h_edu_cess,reference_tds,reference_tot_amt,agent_customer_name,statusFlagDesc",request);
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(resultObject);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ConsolidatePostingToFinanceHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
}
