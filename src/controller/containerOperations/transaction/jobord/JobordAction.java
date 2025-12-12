/*********************************************************************
*
* File  Name:				JobordAction.java 
* Date of Creation:		    16-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Jobord  Page's request 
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


package controller.containerOperations.transaction.jobord;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.containerOperations.transaction.jobord.IJobOrderSBeanGeneric;
import model.containerOperations.transaction.jobord.JobOrderDtlEBean;
import model.containerOperations.transaction.jobord.JobOrderEBean;
import model.containerOperations.transaction.jobord.JobordVcnVWEBean;

import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class JobordAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	IJobOrderSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc;
	private JobOrderEBean bean;
	private JobOrderDtlEBean jobOrderDtlEBean;
	private static final String ADD_PAGE_NAME="ContainerOperations.Transaction.Jobord.Add";
	private static final String EDIT_PAGE_NAME="ContainerOperations.Transaction.Jobord.Edit";
	private static final String SHOW_PAGE_NAME="ContainerOperations.Transaction.Jobord.Show";
	private static final String VIEW_PAGE_NAME="ContainerOperations.Transaction.Jobord.View";
	private static final String XML_UPLOAD_PAGE_NAME="ContainerOperations.Transaction.Jobord.XMLUpload";
	
	public JobordAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		16-JUL-2012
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
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.containerOperations.transaction.jobord.IJobOrderSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IJobOrderSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("JobOrderSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IJobOrderSBeanGeneric) obj;
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		16-JUL-2012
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
	* Date of Creation:		16-JUL-2012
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
			bean = ((JobordAction) actn).getBean();			
		}		
		
		ControllerUtil.setAuditInfo(request, bean);
		
		/* Set the Selected Zone ID - Start */

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);
		
		/* Set the Selected Zone ID - End */
		
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		
		// Detail List
		@SuppressWarnings("rawtypes")
		ArrayList detailList = ControllerUtil.multiEntryCollectAll("jobordDetail_grid_id",request);// M.E. ************************
		bean.setJobOrderDtlEBeanList(detailList);
		
		/********************************
		 * MULTI ENTRY END
		 ********************************/
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Job Order Added Successfully");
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
	* Date of Creation:		16-JUL-2012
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
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       		
		String strPKs = (String) request.getParameter("pk");
		
		String[] pkValArry = strPKs.split(",");
		JobOrderEBean ret = (JobOrderEBean) objLocalRemote.getByPK(pkValArry);
		
		@SuppressWarnings("rawtypes")
		ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getJobOrderDtlEBeanList().toArray(), JobOrderDtlEBean.class.getName());
		
		ret.setJobOrderDtlEBeanList(null);
		
		if (ret != null) 
		{			
			ControllerUtil.setShowPageGridData(request,"jobordDetail_grid_id",detailList,JobOrderDtlEBean.class.getName());			
			
		}
		ControllerUtil.multiEntryArrangeAll("jobordDetail_grid_id", request, detailList,actn);// M.E. ************************
						
		if (actn != null)
		{
			((JobordAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);		
		
		/* Open Edit Page in View Mode Only when		 * 
		 * Status Flag will be
		 * 
		 * S -> Submit 
		 * 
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
	* Date of Creation:		16-JUL-2011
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
			bean = ((JobordAction) actn).getBean();			
		}

		JobOrderEBean oldBean = (JobOrderEBean) objLocalRemote.getByPK(new String[]{bean.getJobord_document_number(),bean.getJobord_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
				
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		
		// Zone List
		@SuppressWarnings("rawtypes")
		ArrayList detailList = ControllerUtil.multiEntryCollectAll("jobordDetail_grid_id",request);// M.E. ************************
		bean.setJobOrderDtlEBeanList(detailList);
		
		/********************************
		 * MULTI ENTRY END
		 ********************************/
				
		Object ret = objLocalRemote.edit(bean);
		
				
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Job Order Modified Successfully");		
		} 
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);		
			
			return "edit"; // Forward name
		}
				
		ControllerUtil.multiEntryClean(request);
		((JobordAction) actn).setBean(null);
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		17-JUL-2012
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
	* Date of Creation:		17-JUL-2012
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
		
							/* ****************************
							 * ADD PAGE VALIDATION Starts *
							 * ****************************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
		return (validateAddEdit(request, response, actn, "add"));
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForDtlOnAddPage")) {
		return (validateDetailForAddEdit(request, response, actn, "add"));
		}		
							/* ****************************
							 * ADD PAGE VALIDATION Ends *
							 * ****************************/
		/* ********************************************************************************************* */
							/* ****************************
							 * EDIT PAGE VALIDATION Starts *
							 * ****************************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
		return (validateAddEdit(request, response, actn, "edit"));
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForDetailOnEditPage")) {
		return (validateDetailForAddEdit(request, response, actn, "edit"));
		}		
							/* ****************************
							 * EDIT PAGE VALIDATION Starts *
							 * ****************************/
		
		return null;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	
	
	public JobOrderEBean getBean() {
		return bean;
	}

	public void setBean(JobOrderEBean bean) {
		this.bean = bean;
	}

	public JobOrderDtlEBean getJobOrderDtlEBean() {
		return jobOrderDtlEBean;
	}

	public void setJobOrderDtlEBean(JobOrderDtlEBean jobOrderDtlEBean) {
		this.jobOrderDtlEBean = jobOrderDtlEBean;
	}


	
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDetailAddPage
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForDetailAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		
		return onGridClickForDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDetailEditPage
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForDetailEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);		
				
		return onGridClickForDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDetail
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((JobordAction)actn).getJobOrderDtlEBean(), "jobordDetail_grid_id", "bean", "jobOrderDtlEBean", request);
		ControllerUtil.setActiveTag(request, "1");		
		
		String[] gridIds={"jobordDetail_grid_id"};
		String[] ebeanClassName={JobOrderDtlEBean.class.getName()};
								
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String strPKs = (String) request.getParameter("pk");
		
		String[] pkValArry = strPKs.split(",");
		
		
		if(pkValArry.length > 1)
		{
			JobOrderEBean jobOrderEBean = (JobOrderEBean) objLocalRemote.getByPK(pkValArry);
			
			/* Open Edit Page in View Mode Only when		 * 
			 * Status Flag will be
			 * 
			 * S -> Submit 
			 * 
			 * */
			if(jobOrderEBean.getStatus_flag().equals("S"))
			{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);				
			}			
		}
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForDtlOnAddPage
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Detail Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		String ret = onOkClickForDetail(request,response,actn);
		return ret;
		
	}

	/*********************************************************************
	*
	* Method Name:			onOkClickForDetailOnEditPage
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);		
		String ret = onOkClickForDetail(request,response,actn);
		return ret;
		
	}

	/*********************************************************************
	*
	* Method Name:			onOkClickForDetail
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForDtlOnAddPage() and onOkClickForDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
		
	private String onOkClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		jobOrderDtlEBean = ((JobordAction) actn).getJobOrderDtlEBean();
		
		ControllerUtil.multiEntryAddEdit(actn,jobOrderDtlEBean,"jobordDetail_grid_id",request,
				JobOrderDtlEBean.class.getName(),null,null,null);// M.E.
						
		((JobordAction) actn).setJobOrderDtlEBean(null);
		
		ControllerUtil.setActiveTag(request, "1");
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.			
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Jobord.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((JobordAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			
			
			
			/* 'Vcn number' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVcn(),"VCN Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.vcn",chkFldErrMsg);
				found = true;
			}
			/* 'Vcn number' Field validation Ends */

						
			/* 'Port Code' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPort_code(),"Port Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.port_code",chkFldErrMsg);
				found = true;
			}
			/* 'Port Code' Field validation Ends */
			
			/* 'terminal_op_code' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTerminal_op_code(),"Terminal Operator Code/Dock Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.terminal_op_code",chkFldErrMsg);
				found = true;
			}
			/* 'terminal_op_code' Field validation Ends */
			/* 'Job Order number' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getJob_order_no(),"Job Order Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.job_order_no",chkFldErrMsg);
				found = true;
			}
			/* 'Job Order number' Field validation Ends */
			/* 'cfs_code' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCfs_code(),"CFS code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.cfs_code",chkFldErrMsg);
				found = true;
			}
			/* 'cfs_code' Field validation Ends */
			
			
			

		
			
			
		}
		/*if (found)
		{				
			String[] gridIds={"jobordDetail_grid_id"};
			String[] ebeanClassName={JobOrderDtlEBean.class.getName()};
			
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
		}*/
		if (found) 
		{		
			String[] gridIds={"jobordDetail_grid_id"};
			String[] ebeanClassName={JobOrderDtlEBean.class.getName()};
			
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
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateDetailForAddEdit
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Detail Tab of job order.  
	*
	********************************************************************/
	
	private Object validateDetailForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false, nan = false, notInRange = false;
				
		if (actn != null)
		{			
			jobOrderDtlEBean = ((JobordAction) actn).getJobOrderDtlEBean();
		}

		if (jobOrderDtlEBean != null) 
		{
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Contaner Number' Field validation Starts */
			if (jobOrderDtlEBean.getCont_no().equalsIgnoreCase("") || jobOrderDtlEBean.getCont_no() == null || jobOrderDtlEBean.getCont_no().length() <= 0) {
				addFieldError("jobOrderDtlEBean.cont_no","Contaner Number is required.");
				found = true;
			}
			/* 'Contaner Number' Field validation Ends */
			
			/* 'Container Type Classification Code' Field validation Starts */
			if (jobOrderDtlEBean.getCont_type_code().equalsIgnoreCase("") ||jobOrderDtlEBean.getCont_type_code() == null || jobOrderDtlEBean.getCont_type_code().length() <= 0) {
				
				addFieldError("jobOrderDtlEBean.cont_type_code","Container Type Classification Code is required.");
				found = true;
			}
			/* 'Container Type Classification Code' Field validation Ends */
			
			/* 'Scanning Status' Field validation Starts */
			if (jobOrderDtlEBean.getScanning_status().equalsIgnoreCase("") || jobOrderDtlEBean.getScanning_status() == null || jobOrderDtlEBean.getScanning_status().length() <= 0) {
				addFieldError("jobOrderDtlEBean.scanning_status","Scanning Status is required.");
				found = true;
			}
			/* 'Scanning Status' Field validation Ends */
			
			/* ***************************************
			 * Date Field Validation Starts 
			 * *************************************** */
			
			/* 'Date of Issue/Movement' Field validation Starts */		
			/*String chkFldErrMsg = null;
			chkFldErrMsg = ValidateUtil.chkFld(jobOrderDtlEBean.getIssue_move_date(),"Date of Issue/Movement","MD$LCD",null,null);
			if (chkFldErrMsg != null) {	*/	
			if(jobOrderDtlEBean.getIssue_move_date()==null){
				addFieldError("jobOrderDtlEBean.issue_move_date_s","Date of Issue/Movement is required");
				found = true;
			}		
			/* 'Date of Issue/Movement' Field validation Ends */	
			
			
			/* 'Date of Shifting' Field validation Starts */		
			
			/*chkFldErrMsg = ValidateUtil.chkFld(jobOrderDtlEBean.getDate_of_shifting(),"Date of Shifting","MD$LCD",null,null);
			if (chkFldErrMsg != null) {	*/
			if(jobOrderDtlEBean.getDate_of_shifting()==null){
				addFieldError("jobOrderDtlEBean.date_of_shifting_s","Date of Shifting is required");
				found = true;
			}		
			/* 'Date of Shifting' Field validation Ends */	
			
			/* ***************************************
			 * Date Field Validation Ends 
			 * *************************************** */
			
			
			
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		}	
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found) 
		{		
			String[] gridIds={"jobordDetail_grid_id"};
			String[] ebeanClassName={JobOrderDtlEBean.class.getName()};
			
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
	* Method Name:			delete
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		
		String[] pkValArry = strPKs.split(",");
		
		Object ret = objLocalRemote.delete(pkValArry);
			
		if (((String[])ret)[0].equals("success"))
		{				
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Job Order Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
		} else {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Job order");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
		}		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForDetailOnAddPage
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Detail Tab on Add Page
	*
	********************************************************************/
		
	public String onGridDeleteClickForDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		
		return onGridDeleteClickForDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForDetailOnEditPage
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Detail Tab on Edit Page
	*
	********************************************************************/
		
	public String onGridDeleteClickForDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);		
		
		return onGridDeleteClickForDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForDetail
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Detail Tab
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String onGridDeleteClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, JobOrderDtlEBean.class, "jobordDetail_grid_id", "bean", request);//M.E.
		
		String strPKs = (String) request.getParameter("pk");
		
		String[] pkValArry = strPKs.split(",");
		
		Object ret = null;
		
		if(pkValArry.length > 1)
		{				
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
	}// End of Method	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
			
		String jobord_document_number =  ControllerUtil.getFieldValueFrmFilteredSearch("jobord_document_number",request);
		String jobord_amendment_number =  ControllerUtil.getFieldValueFrmFilteredSearch("jobord_amendment_number",request);
		String vcn =  ControllerUtil.getFieldValueFrmFilteredSearch("vcn",request);
		String port_code =  ControllerUtil.getFieldValueFrmFilteredSearch("port_code",request);
		String terminal_op_code =  ControllerUtil.getFieldValueFrmFilteredSearch("terminal_op_code",request);		
		String cfs_code =  ControllerUtil.getFieldValueFrmFilteredSearch("cfs_code",request);
		String statusFlagDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("statusFlagDesc",request);		
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				jobord_document_number,
				jobord_amendment_number,
				vcn,
				port_code,
				terminal_op_code,
				cfs_code,
				statusFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,JobOrderEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);		
		
		return "show"; // Forward name
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		27-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
	
	public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, XML_UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		27-JUNE-2012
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
			bean = ((JobordAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			//Procedure Call
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
			}
			//Procedure Call
			ControllerUtil.setPageSuccessMessage(request,"Uploaded Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "upload";
		}
		
		((JobordAction) actn).setBean(null);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		27-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Procedure Call To Insert data from ST to LT table.
	 * @throws SQLException 
	*
	********************************************************************/
	
	public Object procCall() throws SQLException {
		// TODO Auto-generated method stub
		Connection conn =null;
		try {
			
			//try {
				conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('JobOrder')}");
				cs.execute();
				//conn.close();

				return new String[] { "success",""};
			
		}
		catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		catch(Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
			return new String[] { "err", e.getMessage() };
		}
		finally{
			conn.close();
		}
	}// End of Method.
	//XML Upload ends
	/*********************************************************************
	*
	* Method Name:			lookupVcn
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Operation lookup table/view.
	*
	********************************************************************/
	
	public String lookupVcn(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVcnDetails(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, JobordVcnVWEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
}// End of Action Class.
