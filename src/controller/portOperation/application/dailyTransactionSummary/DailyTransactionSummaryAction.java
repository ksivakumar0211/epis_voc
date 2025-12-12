
/*********************************************************************
*
* File Name:				DailyTransactionSummaryAction.java 
* Date of Creation:		    17-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Daily Transaction Summary Page's request 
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
package controller.portOperation.application.dailyTransactionSummary;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.dailyTransactionSummary.DailyTransactionSummaryDtlEBean;
import model.portOperation.application.dailyTransactionSummary.DailyTransactionSummaryHdrEBean;
import model.portOperation.application.dailyTransactionSummary.IDailyTransactionSummarySBeanGeneric;
import model.portOperation.application.dailyTransactionSummary.VesProCalINVEBean;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.port.PortEBean;//Used for the look up
import model.agent.master.registration.AgentRegistrationEBean;//Used for the look up
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class DailyTransactionSummaryAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	IDailyTransactionSummarySBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc,transactionTypeDesc;
	
	private DailyTransactionSummaryHdrEBean bean;
	private DailyTransactionSummaryDtlEBean detailBean;
	
	private static final String ADD_PAGE_NAME = "Port Operation.Application.Daily Transaction Summary.Add";
	private static final String EDIT_PAGE_NAME = "Port Operation.Application.Daily Transaction Summary.Edit";	
	private static final String SHOW_PAGE_NAME = "Port Operation.Application.Daily Transaction Summary.Show";
	private static final String VIEW_PAGE_NAME = "Port Operation.Application.Daily Transaction Summary.View";
	private static final String UPLOAD_PAGE_NAME = "Port Operation.Application.Daily Transaction Summary.Upload";
	
	public DailyTransactionSummaryAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/* Getter and Setter Methods of all Description Variables */
	/*Drop Down Getter Setters Start */
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	public ArrayList<CntCombo> getTransactionTypeDesc() {
		return transactionTypeDesc;
	}

	public void setTransactionTypeDesc(ArrayList<CntCombo> transactionTypeDesc) {
		this.transactionTypeDesc = transactionTypeDesc;
	}
	/*Drop Down Getter Setters End */

	public DailyTransactionSummaryHdrEBean getBean() {
		return bean;
	}

	public void setBean(DailyTransactionSummaryHdrEBean bean) {
		this.bean = bean;
	}

	public DailyTransactionSummaryDtlEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(DailyTransactionSummaryDtlEBean detailBean) {
		this.detailBean = detailBean;
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		statusFlagDesc = new ArrayList<CntCombo>();
						
		/*Detail Tab Drop Down Starts Here*/
		transactionTypeDesc = new ArrayList<CntCombo>();
		
		/*Detail Tab Drop Down Ends Here*/
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		/*Detail Tab Drop Down Starts Here*/
		transactionTypeDesc.add(new CntCombo("C", "Credit"));
		transactionTypeDesc.add(new CntCombo("D", "Debit"));
		
		/*Detail Tab Drop Down Ends Here*/
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IDailyTransactionSummarySBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DailyTransactionSummarySBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IDailyTransactionSummarySBeanGeneric) obj;

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		17-MAY-2012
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
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		//System.out.println("++++++++++++++++++++++");
		if (actn != null) {
			bean = ((DailyTransactionSummaryAction) actn).getBean();
		}
		// Daily Transaction Summary Detail
		
				@SuppressWarnings("rawtypes")
				ArrayList dailyTransactionSummaryDtlList = ControllerUtil.multiEntryCollectAll("dailyTransactionSummaryDtl_grid_id",request);// M.E. ************************
				bean.setDailyTransactionSummaryDtl(dailyTransactionSummaryDtlList);
//				/* Hard Code Start */
//				bean.setCreated_by("A0001");
//				bean.setCreated_on(new Date());
//				/* Hard Code End */
				
				ControllerUtil.setAuditInfo(request, bean);
				
				Object ret = objLocalRemote.add(bean);
				
				if (((String[])ret)[0].equals("success"))
				{	
					ControllerUtil.setPageSuccessMessage(request,
							"Daily Transaction Summary Added Successfully "+((String[])ret)[1]);
				} else {
					ControllerUtil.setPageErrorMessage(request, "Error:"
							+ ((Object[]) ret)[1]);	
					return "add";
				}
				
				ControllerUtil.multiEntryClean(request);
				((DailyTransactionSummaryAction) actn).setBean(null);
				
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
				return show( request, response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		17-MAY-2012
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
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		DailyTransactionSummaryHdrEBean ret = (DailyTransactionSummaryHdrEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		
		ArrayList dailyTransactionSummaryDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getDailyTransactionSummaryDtl().toArray(), DailyTransactionSummaryDtlEBean.class.getName());
		
		ret.setDailyTransactionSummaryDtl(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"dailyTransactionSummaryDtl_grid_id",dailyTransactionSummaryDtlList,DailyTransactionSummaryDtlEBean.class.getName());
			((DailyTransactionSummaryAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("dailyTransactionSummaryDtl_grid_id", request, dailyTransactionSummaryDtlList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when		  
		 * Status Flag will be S -> Submit
		 * */
		
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null)
		{
			bean = ((DailyTransactionSummaryAction) actn).getBean();
		}
		
		DailyTransactionSummaryHdrEBean oldBean = (DailyTransactionSummaryHdrEBean) objLocalRemote.getByPK(new String[] {bean.getDlysum_document_number(),bean.getDlysum_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Daily Transaction Summary Order Detail
		
		ArrayList dailyTransactionSummaryDtlList = ControllerUtil.multiEntryCollectAll("dailyTransactionSummaryDtl_grid_id",request);// M.E. ************************
		bean.setDailyTransactionSummaryDtl(dailyTransactionSummaryDtlList);
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Daily Transaction Summary Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();			
		}		
		
		String[] pk = {pkValArry[0],pkValArry[1]};
		
		if(pkValArry[2].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				ArrayList al = new ArrayList();
				al.add("Daily Transaction Summary Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Daily Transaction Summary");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			ArrayList al = new ArrayList();
			al.add("Can't Delete Daily Transaction Summary Application...");
			al.add("Daily Transaction Summary is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/*
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {	sesInfo.getUserInfo().getUser_id()};
		
		String user = sesInfo.getUserInfo().getUser_id();
		String zoneId = sesInfo.getUserInfo().getDefaultZoneID();
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(user);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,DailyTransactionSummaryHdrEBean.class.getName());
		}*/
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		07-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To upload an xml in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
	
	public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
	}	
	
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		07-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				view as String
	* Purpose:				print various error messages on the screen.
	*
	********************************************************************/

	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((DailyTransactionSummaryAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {

			//Procedure Call
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
				ControllerUtil.setPageSuccessMessage(request,"Uploaded Successfully ");
			}
			//Procedure Call
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "upload";
		}
		
		((DailyTransactionSummaryAction) actn).setBean(null);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Procedure Call To Insert data from ST to LT table.
	*
	********************************************************************/
	
	public Object procCall() {
		// TODO Auto-generated method stub
		try {
			
			try {
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('DLYSUM')}");
				cs.execute();
				conn.close();

				return new String[] { "success",""};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
				return new String[] { "err", e.getMessage() };
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}// End of Method.
	//XML Upload ends
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
				
		String bankCode= request.getParameter("bank_code_rs");
		String portCode= request.getParameter("port_code_rs");
		String portAccntNo= request.getParameter("port_accnt_no_rs");
		String creditedAmt= request.getParameter("credited_amt_rs");
		String debitedAmt= request.getParameter("debited_amt_rs");
		String balanceAmt= request.getParameter("balance_amt_rs");
		String chequeDepositeNotCredit= request.getParameter("cheque_deposite_not_credite_rs");
		String dateOfTrans= request.getParameter("date_of_trans_s_rs");
		String msgGenerationDate= request.getParameter("msg_generation_date_s_rs");
		String msgGenerationTime= request.getParameter("msg_generation_time_s_rs");		
		String statusFlag= request.getParameter("statusFlagDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(bankCode == null)
		{
			bankCode = "";
		}
		if(portCode == null)
		{
			portCode = "";
		}
		
		if(portAccntNo == null)
		{
			portAccntNo = "";
		}
		
		if(creditedAmt == null)
		{
			creditedAmt = "";
		}
		
		if(debitedAmt == null)
		{
			debitedAmt = "";
		}
		
		if(balanceAmt == null)
		{
			balanceAmt = "";
		}
		if(chequeDepositeNotCredit == null)
		{
			chequeDepositeNotCredit = "";
		}
		if(dateOfTrans == null)
		{
			dateOfTrans = "";
		}
		if(msgGenerationDate == null)
		{
			msgGenerationDate = "";
		}
		if(msgGenerationTime == null)
		{
			msgGenerationTime = "";
		}
		if(statusFlag == null)
		{
			statusFlag = "";
		}
		
		String[] obArry = {
				bankCode,
				portCode,
				portAccntNo,
				creditedAmt,
				debitedAmt,
				balanceAmt,
				chequeDepositeNotCredit,
				dateOfTrans,
				msgGenerationDate,
				msgGenerationTime,
				statusFlag,				
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,DailyTransactionSummaryHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		17-MAY-2012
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
	* Date of Creation:		17-MAY-2012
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
		
		/* ****************************
		 * ADD PAGE VALIDATION Starts *
		 * ****************************/

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, atn, "add");
		}
		
		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForDailyTransactionSummaryDtlOnAddPage")) 
		{
			return validateDailyTransactionSummaryDtlForAddEdit(request, response, atn, "add");
		}
		/* ADD PAGE :: DETAIL VALIDATION ENDS */
		
		/* *****************************
		 * EDIT PAGE VALIDATION Starts *
		 * *****************************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, atn, "edit");
		}
		
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForDailyTransactionSummaryDtlOnEditPage"))
		{
			return validateDailyTransactionSummaryDtlForAddEdit(request, response, atn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION ENDS */
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Daily Transaction Summary.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false, emptyDateField, inValidDate, notInRange=false , nan=false;
		
		if (actn != null)
		{
			bean = ((DailyTransactionSummaryAction) actn).getBean();
		}

		if (bean != null) 
		{
		/* ***************************************
		 * Mandatory & Duplicate Field Validation Starts 
		 * *************************************** */
			
			/* 'Record Type' Field validation Starts */
			/*if (bean.getRecord_type() == null || bean.getRecord_type().length() <= 0) {
				addFieldError("bean.record_type","Record Type is required.");
				found = true;
			}*/
			/* 'Record Type' Field validation Ends */
			
			/* 'Bank Code' Field validation Starts */
			if (bean.getBank_code() == null || bean.getBank_code().length() <= 0) {
				addFieldError("bean.bank_code","Bank Code is required.");
				found = true;
			}
			/* 'Bank Code' Field validation Ends */
			
			/* 'Port Code/Terminal Code' Field validation Starts */
			if (bean.getPort_code() == null || bean.getPort_code().length() <= 0) {
				addFieldError("bean.port_code","Port Code/Terminal Code is required.");
				found = true;
			}
			/* 'Port Code/Terminal Code' Field validation Ends */
			
			/* 'Port Account Number' Field validation Starts */
			if (bean.getPort_accnt_no() == null || bean.getPort_accnt_no().length() <= 0) {
				addFieldError("bean.port_accnt_no","Port Account Number is required.");
				found = true;
			}
			/* 'Port Account Number' Field validation Ends */
			
					
			/* 'Amount To Be Credited' Field validation Starts */
			if (bean.getCredited_amt() == null || bean.getCredited_amt().length() <= 0) {
				addFieldError("bean.credited_amt","Amount To Be Creditet is required.");
				found = true;
			}
			
			/* 'Amount To Be Credited' Field validation Ends */
			
			/* 'Amount To Be Debited' Field validation Starts */
			if (bean.getDebited_amt() == null || bean.getDebited_amt().length() <= 0) {
				addFieldError("bean.debited_amt","Amount To Be Debited is required.");
				found = true;
			}
			
			/* 'Amount To Be Credited' Field validation Ends */
			
			/* 'Balance Amount' Field validation Starts */
			if (bean.getBalance_amt() == null || bean.getBalance_amt().length() <= 0) {
				addFieldError("bean.balance_amt","Balance Amount is required.");
				found = true;
			}
			
			/* 'Balance Amount' Field validation Ends */
			
			/* 'Transaction Date' Field validation Starts */
			if (bean.getDate_of_trans_s() == null || bean.getDate_of_trans_s().length() <= 0) {
				addFieldError("bean.date_of_trans_s","Transaction Date is required.");
				found = true;
			}
			/* 'Transaction Date' Field validation Ends */
			
			/* 'Message Generation Date' Field validation Starts */
			if (bean.getMsg_generation_date_s() == null || bean.getMsg_generation_date_s().length() <= 0) {
				addFieldError("bean.msg_generation_date_s","Message Generation Date is required.");
				found = true;
			}
			/* 'Message Generation Date' Field validation Ends */
			
			/* 'Message Generation Time' Field validation Starts */
			if (bean.getMsg_generation_time_s() == null || bean.getMsg_generation_time_s().length() <= 0) {
				addFieldError("bean.msg_generation_time_s","Message Generation Time is required");
				found = true;
			}
			/* 'Message Generation Time' Field validation Ends */
			
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		
		//nan = false; // Re-initialized flag variables to false.
		
		/* 'Port Account' Field validation Starts */
		if( bean.getPort_accnt_no().isEmpty() == false || bean.getPort_accnt_no().length() > 0)
		{
			 //Iff 'Port Account' is not an empty Field... 
			try
			{					
				
				if(Double.parseDouble(bean.getPort_accnt_no()) > 999999999.99999 || Double.parseDouble(bean.getPort_accnt_no()) < 0)
				{
					notInRange = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if (nan || notInRange) {
				addFieldError("bean.port_accnt_no","Port Account No should be between 0 to 999999999.99999");
				found = true;
			}
		}nan = false;notInRange=false;//End of If Block
		/* 'Port Account' Field validation Ends */
		
		/* 'Amount To Be Credited' Field validation Starts */

		if( bean.getCredited_amt().isEmpty() == false || bean.getCredited_amt().length() > 0 )
		{
			/* Iff 'Amount To Be Credited' is not an empty Field... */
			try
			{					
				
				if(Double.parseDouble(bean.getCredited_amt()) > 999999999.99999 || Double.parseDouble(bean.getCredited_amt()) < 0)
				{
					notInRange = true;
				}
				
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if (nan || notInRange) {
				addFieldError("bean.credited_amt","Credit Amount should be between 0 to 999999999.99999");
				found = true;
			}
			
		}nan = false;notInRange=false;// End Of If Block.
		/* 'Amount To Be Credited' Field validation Ends */
		
		if( bean.getDebited_amt().isEmpty() == false || bean.getDebited_amt().length() > 0)
		{
			 //Iff 'Amount To Be Debited' is not an empty Field... 
			try
			{					
				
				if(Double.parseDouble(bean.getDebited_amt()) > 999999999.99999 || Double.parseDouble(bean.getDebited_amt()) < 0)
				{
					notInRange = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if (nan || notInRange) {
				addFieldError("bean.debited_amt","Debit Amount should be between 0 to 999999999.99999");
				found = true;
			}
			
		}nan = false;notInRange=false;// End Of If Block.
		/* 'Amount To Be Debited' Field validation Ends */
		
		/* 'Balance Amount' Field validation Starts */
		if( bean.getBalance_amt().isEmpty() == false || bean.getBalance_amt().length() > 0)
		{
			/* Iff 'Balance Amount' is not an empty Field... */
			try
			{					
				
				if(Double.parseDouble(bean.getBalance_amt()) > 999999999.99999 || Double.parseDouble(bean.getBalance_amt()) < 0)
				{
					notInRange = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if (nan || notInRange) {
				addFieldError("bean.balance_amt","Balance Amount should be between 0 to 999999999.99999");
				found = true;
			}
			
		}nan = false;notInRange=false;// End Of If Block.
		
		/* 'Cheque Deposit Field' Field validation Starts */
		if( bean.getCheque_deposite_not_credite().isEmpty() == false || bean.getCheque_deposite_not_credite().length() > 0)
		{
			/* Iff 'Balance Amount' is not an empty Field... */
			try
			{					
				Integer.parseInt(bean.getCheque_deposite_not_credite());
				//Double.parseDouble(bean.getCheque_deposite_not_credite());
				//Long l = Long.parseLong(bean.getCheque_deposite_not_credite());
				if(Integer.parseInt(bean.getCheque_deposite_not_credite()) > 999999999 || Integer.parseInt(bean.getCheque_deposite_not_credite()) < 0)
				{
					notInRange = true;
				}
					
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if (nan || notInRange) {
				addFieldError("bean.salvage_qty","Salvage Qty should be between 0 to 999999999.99999");
				found = true;
			}
		}nan = false;notInRange=false;// End Of If Block.
		/* 'Cheque Deposit Field' Field validation Ends */
		
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		
		/* Validation Logic:: 
		 * Transaction Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getDate_of_trans_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getDate_of_trans().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Transaction Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.date_of_trans_s","Date Of Transaction should be less than or equal to Current Date.");
			found = true;
		}
		/* Transaction Date Validation Ends*/
		
		
		/* Validation Logic:: 
		 * Message Generation Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getMsg_generation_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getMsg_generation_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Message Generation Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.msg_generation_date_s","Message Generation Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Message Generation Date Validation Ends*/		
		
		/* Validation Logic:: 
		 * Message Generation Time <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getMsg_generation_time_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getMsg_generation_time().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Message Generation Time' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.msg_generation_time_s","Message Generation Time should be less than or equal to Current Date.");
			found = true;
		}
		/* Message Generation Time Validation Ends*/
		
		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, "Port Operation.Application.Daily Transaction Summary.Add");
		else
			ControllerUtil.setPageName(request, "Port Operation.Application.Daily Transaction Summary.Edit");
		
		
		
		if (found)
		{		
			String[] gridIds={"dailyTransactionSummaryDtl_grid_id"};
			String[] ebeanClassName={DailyTransactionSummaryDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Method Name:			validateDailyTransactionSummaryDtlForAddEdit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Detail of Daily Transaction Summary.  
	*
	********************************************************************/
	
	private Object validateDailyTransactionSummaryDtlForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan=false,notInRange=false,emptyDateField = false, inValidDate = false;
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, "Port Operation.Application.Daily Transaction Summary.add");
		else
			ControllerUtil.setPageName(request, "Port Operation.Application.Daily Transaction Summary.edit");
		
		if (actn != null)
		{
			detailBean = ((DailyTransactionSummaryAction) actn).getDetailBean();
		}
		
		/* ***************************************
		 * Mandatory Field Validation Starts 
		 * *************************************** */
		if (detailBean != null) {
			
			/* 'Bill Number' Field validation Starts */
			if (detailBean.getBill_no() == null || detailBean.getBill_no().length() <= 0) {
				addFieldError("detailBean.bill_no","Bill Number is required.");
				found = true;
			}
			/* 'Bill Number' Field validation Ends */
			
			/* 'Bill Date/Reference Date' Field validation Starts */
			if (detailBean.getBill_date_s() == null || detailBean.getBill_date_s().length() <= 0) {
				addFieldError("detailBean.bill_date_s","Bill Date/Reference Date is required.");
				found = true;
			}
			/* 'Bill Date/Reference Date' Field validation Ends */
			
						
			/* 'Transaction Type' Field validation Starts */
			if (detailBean.getTransaction_type() == null || detailBean.getTransaction_type().length() <= 0) {
				addFieldError("detailBean.transaction_type","Transaction Type is required.");
				found = true;
			}
			/* 'Transaction Type' Field validation Ends */
			
			/* 'Party Code' Field validation Starts */
			if (detailBean.getParty_code() == null || detailBean.getParty_code().length() <= 0) {
				addFieldError("detailBean.party_code","Party Code is required.");
				found = true;
			}
			/* 'Party Code' Field validation Ends */
			
			/* 'Total Amount' Field validation Starts */
			if (detailBean.getTotal_amt() == null || detailBean.getTotal_amt().length() <= 0) {
				addFieldError("detailBean.total_amt","Total Amount is required.");
				found = true;
			}
			/* 'Total Amount' Field validation Ends */
			
			/* 'Mode of Transaction' Field validation Starts */
			if (detailBean.getMode_of_transaction() == null || detailBean.getMode_of_transaction().length() <= 0) {
				addFieldError("detailBean.mode_of_transaction","Mode of Transaction is required.");
				found = true;
			}
			/* 'Mode of Transaction' Field validation Ends */
			
			/* 'Bank Scroll Number' Field validation Starts */
			if (detailBean.getBank_scroll_no() == null || detailBean.getBank_scroll_no().length() <= 0) {
				addFieldError("detailBean.bank_scroll_no","Bank Scroll Number is required.");
				found = true;
			}
			/* 'Bank Scroll Number' Field validation Ends */
			
			/* 'Bank Scroll Date' Field validation Starts */
			if (detailBean.getBank_scroll_date_s() == null || detailBean.getBank_scroll_date_s().length() <= 0) {
				addFieldError("detailBean.bank_scroll_date_s","Bank Scroll Date is required.");
				found = true;
			}
			/* 'Bank Scroll Date' Field validation Ends */
			
			/* 'Date of Payment' Field validation Starts */
			if (detailBean.getPayment_date_s() == null || detailBean.getPayment_date_s().length() <= 0) {
				addFieldError("detailBean.payment_date_s","Date of Payment is required.");
				found = true;
			}
			/* 'Date of Payment' Field validation Ends */
		}
		
		
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		nan = false;
		notInRange = false; // Re-initialized flag variables to false.
		
		/* 'Total Amount' Field validation Starts */
		if( detailBean.getTotal_amt().isEmpty() == false || detailBean.getTotal_amt().length() > 0)
		{
			 //Iff 'Total Amount' is not an empty Field... 
			try
			{					
				
				if(Double.parseDouble(detailBean.getTotal_amt()) > 999999999.99999 || Double.parseDouble(detailBean.getTotal_amt()) < 0)
				{
					notInRange = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if (nan || notInRange) {
				addFieldError("detailBean.total_amt","Total Amount No should be between 0 to 999999999.99999");
				found = true;
			}
		}nan = false;notInRange=false;//End of If Block
	
		/* 'Total Amount' Field validation Ends */
		
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		
		/* Validation Logic:: 
		 * Bill Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(detailBean.getBill_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(detailBean.getBill_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Bill Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("detailBean.bill_date_s","Bill Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Bill Date Validation Ends*/
		
		/* Validation Logic:: 
		 * DD/Cheque Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(detailBean.getDd_cheque_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(detailBean.getDd_cheque_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'DD/Cheque Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("detailBean.dd_cheque_date_s","DD/Cheque Date should be less than or equal to Current Date.");
			found = true;
		}
		/* DD/Cheque Date Validation Ends*/
		
		/* Validation Logic:: 
		 * Bank Scroll Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(detailBean.getBank_scroll_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(detailBean.getBank_scroll_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Bank Scroll Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("detailBean.bank_scroll_date_s","Bank Scroll Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Bank Scroll Date Validation Ends*/
		
		/* Validation Logic:: 
		 * Date Of Payment <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(detailBean.getPayment_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(detailBean.getPayment_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Date Of Payment' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("detailBean.payment_date_s","Bank Scroll Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Date Of Payment Validation Ends*/
		
		
		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"dailyTransactionSummaryDtl_grid_id"};
			String[] ebeanClassName={DailyTransactionSummaryDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Method Name:			onOkClickForDailyTransactionSummaryDtlOnAddPage
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForDailyTransactionSummaryDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "PortOperation.Application.Daily Transaction Summary.Add");
		String ret = onOkClickForDailyTransactionSummaryDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForDailyTransactionSummaryDtlOnEditPage
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Daily Transaction Summary Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForDailyTransactionSummaryDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "PortOperation.Application.Daily Transaction Summary.Edit");
		String ret = onOkClickForDailyTransactionSummaryDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForDailyTransactionSummaryDtl
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForDailyTransactionSummaryDtlOnAddPage() and onOkClickForDailyTransactionSummaryDtlOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForDailyTransactionSummaryDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		detailBean = ((DailyTransactionSummaryAction) actn).getDetailBean();
		String calinv_vcn = detailBean.getCalinv_vcn();
		String imo_number = detailBean.getImo_number();
		/*detailBean.setVcn(calinv_vcn);
		detailBean.setImo_no(imo_number);*/
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"dailyTransactionSummaryDtl_grid_id",request,
				DailyTransactionSummaryDtlEBean.class.getName(),null,null,null);// M.E.
		
		((DailyTransactionSummaryAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDailyTransactionSummaryOnAddPage
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForDailyTransactionSummaryOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "PortOperation.Application.Daily Transaction Summary.Add");
		
		return onGridClickForDailyTransactionSummary(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDailyTransactionSummaryOnEditPage
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForDailyTransactionSummaryOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "PortOperation.Application.Daily Transaction Summary.Edit");
		
		return onGridClickForDailyTransactionSummary(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDailyTransactionSummary
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForDailyTransactionSummary(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((DailyTransactionSummaryAction)actn).getDetailBean(), "dailyTransactionSummaryDtl_grid_id", "bean", "detailBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String docNumber = ((DailyTransactionSummaryAction)actn).getDetailBean().getDlysum_document_number();
		String ammendmentNo = ((DailyTransactionSummaryAction)actn).getDetailBean().getDlysum_amendment_number();
		
		String[] pkValArry = new String[2];
		pkValArry[0] = docNumber;
		pkValArry[1] = ammendmentNo;
		
		if((docNumber != null && docNumber.length() > 0) && (ammendmentNo != null && ammendmentNo.length() > 0))
		{
			DailyTransactionSummaryHdrEBean ret = (DailyTransactionSummaryHdrEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
			
			/* Open Edit Page in View Mode Only when		  
			 * Status Flag will be S -> Submit
			 * */
			
			if(ret.getStatus_flag().equals("S"))
			{
				ControllerUtil.setPageName(request, "PortOperation.Application.Daily Transaction Summary.View");
				ControllerUtil.enableViewMode(request);				
			}
		}
		
		String[] gridIds={"dailyTransactionSummaryDtl_grid_id"};
		String[] ebeanClassName={DailyTransactionSummaryDtlEBean.class.getName()};
		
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
	* Method Name:			onGridDeleteClickForDailyTransactionSummary
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Daily Transaction Summary Detail Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForDailyTransactionSummary(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, DailyTransactionSummaryDtlEBean.class, "dailyTransactionSummaryDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "DailyTransactionSummaryDtlEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Daily Transaction Summary Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Daily Transaction Summary Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpPortCode
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpPortCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPortCode(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVcn
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpVcn(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVcn(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesProCalINVEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpPartyCode
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpPartyCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPartyCode(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
}
