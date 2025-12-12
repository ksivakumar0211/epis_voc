/*********************************************************************
*
* File Name:				PermitRenewalAction.java 
* Date of Creation:		    09-JULY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Permit Application Page's request 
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
package controller.portOperation.transaction.permitRenewal;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderDetailEBean;
import model.portOperation.transaction.permitApplication.IDProof1VWEBean;
import model.portOperation.transaction.permitApplication.ModeOfOperation1VWEBean;
import model.portOperation.transaction.permitApplication.PartyCode1ViewEBean;
import model.portOperation.transaction.permitApplication.PermitApplicationEBean;
import model.portOperation.transaction.permitApplication.PermitArea1VWEBean;
import model.portOperation.transaction.permitApplication.PermitCategory1ViewEBean;
import model.portOperation.transaction.permitApplication.PermitType1VWEBean;
import model.portOperation.transaction.permitApplication.VehicleType1EBean;
import model.portOperation.transaction.permitRenewal.IPermitRenewalSBeanGeneric;
import model.portOperation.transaction.permitRenewal.PermitRenewalEBean;
import model.portOperation.transaction.permitRenewal.PermitRenewalVW92EBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PermitRenewalAction extends CommonActionHandler
{
	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Permit Renewal.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Permit Renewal.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Permit Renewal.Show";
	
	private static final long serialVersionUID = 1L;
	IPermitRenewalSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc,consFlagDesc,appRejDesc,appRejDtlDesc;
	
	private PermitApplicationEBean bean;
	private PermitRenewalEBean detailBean;
	
	public PermitRenewalAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/* Getter and Setter Methods of all Description Variables */
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public ArrayList<CntCombo> getConsFlagDesc() {
		return consFlagDesc;
	}

	public void setConsFlagDesc(ArrayList<CntCombo> consFlagDesc) {
		this.consFlagDesc = consFlagDesc;
	}
	
	public ArrayList<CntCombo> getAppRejDesc() {
		return appRejDesc;
	}

	public void setAppRejDesc(ArrayList<CntCombo> appRejDesc) {
		this.appRejDesc = appRejDesc;
	}
	
	public ArrayList<CntCombo> getAppRejDtlDesc() {
		return appRejDtlDesc;
	}

	public void setAppRejDtlDesc(ArrayList<CntCombo> appRejDtlDesc) {
		this.appRejDtlDesc = appRejDtlDesc;
	}

	public PermitApplicationEBean getBean() {
		return bean;
	}

	public void setBean(PermitApplicationEBean bean) {
		this.bean = bean;
	}
	
	public PermitRenewalEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(PermitRenewalEBean detailBean) {
		this.detailBean = detailBean;
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		statusFlagDesc = new ArrayList<CntCombo>();
		consFlagDesc = new ArrayList<CntCombo>();
		appRejDesc = new ArrayList<CntCombo>();
		appRejDtlDesc = new ArrayList<CntCombo>();
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		consFlagDesc.add(new CntCombo("N", "No"));
		consFlagDesc.add(new CntCombo("Y", "Yes"));
		
		appRejDesc.add(new CntCombo("A","Approved"));
		appRejDesc.add(new CntCombo("R","Rejected"));
		
		appRejDtlDesc.add(new CntCombo("A","Approved"));
		appRejDtlDesc.add(new CntCombo("R","Rejected"));
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.permitRenewal.IPermitRenewalSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPermitRenewalSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PermitRenewalSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPermitRenewalSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-JULY-2012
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
		
		PermitApplicationEBean ret = (PermitApplicationEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		
		ArrayList permitRenewalList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getPermitRenewalDtl().toArray(), PermitRenewalEBean.class.getName());
		
		ret.setPermitRenewalDtl(null);		
		
		if (ret != null){
			ControllerUtil.setShowPageGridData(request,"permitRenewal_grid_id",permitRenewalList,PermitRenewalEBean.class.getName());
			((PermitRenewalAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("permitRenewal_grid_id", request, permitRenewalList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
					
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		PermitApplicationEBean oldBean = (PermitApplicationEBean) objLocalRemote.getByPK(new String[] {bean.getPermit_document_number(),bean.getPermit_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		// Permit Renewal Detail
		
		ArrayList permitRenewalList = ControllerUtil.multiEntryCollectAll("permitRenewal_grid_id",request);// M.E. ************************
		bean.setPermitRenewalDtl(permitRenewalList);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Permit Renewal Modified Successfully");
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
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		09-JULY-2012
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
	* Method Name:			filteredShow
	* Date of Creation:		06-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String applNo = request.getParameter("application_number_rs");
		String applDt = request.getParameter("application_date_s_rs");
		String applNm = request.getParameter("applicant_name_rs");
		String permitCat = request.getParameter("permit_category_rs");
		String permitTypeId = request.getParameter("permit_type_rs");
		String operationCode = request.getParameter("operation_rs");
		String permitAreaId = request.getParameter("permit_area_id_rs");
		String validFrm = request.getParameter("valid_from_s_rs");
		String validTill = request.getParameter("valid_till_s_rs");
				
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(applNo == null)
			applNo ="";
		if(applDt == null)
			applDt ="";
		if(applNm == null)
			applNm ="";
		if(permitCat == null)
			permitCat ="";
		if(permitTypeId == null)
			permitTypeId ="";
		if(operationCode == null)
			operationCode ="";
		if(permitAreaId == null)
			permitAreaId ="";
		if(validFrm == null)
			validFrm ="";
		if(validTill == null)
			validTill ="";
		
		String[] obArry = {
				applNo,
				applDt,
				applNm,
				permitCat,
				permitTypeId,
				operationCode,
				permitAreaId,
				validFrm,
				validTill,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
		};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PermitRenewalVW92EBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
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
	* Date of Creation:		09-JULY-2012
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
		
		/* *****************************
		 * EDIT PAGE VALIDATION Starts *
		 * *****************************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForPermitRenewalOnEditPage"))
		{
			return validateEditForDtl(request, response, atn, "edit");
		}
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateEdit
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Permit Application.  
	*
	********************************************************************/
	
	private Object validateEditForDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false, emptyDateField, inValidDate, notInRange , nan, wrongFormat;
		
		if (actn != null)
		{
			detailBean = ((PermitRenewalAction) actn).getDetailBean();
		}
		/* ***************************************
		 * Mandatory Field Validation Starts 
		 * *************************************** */
		if (detailBean != null) 
		{
			if (detailBean.getRen_application_number() == null || detailBean.getRen_application_number().length() <= 0) {
				addFieldError("detailBean.ren_application_number","Renewal Application Number is required.");
				found = true;
			}
			else
			{
				/* Duplicate Checking for 'Application Number' */
				Boolean result =  objLocalRemote.checkApplNoForAdd(detailBean); 
				if(result == true)
				{
					addFieldError("detailBean.ren_application_number","Application Number already exists.");
					found = true;
				}
			}
			
			if (detailBean.getRen_application_date_s() == null || detailBean.getRen_application_date_s().length() <= 0) {
				addFieldError("detailBean.ren_application_date_s","Application Date is required.");
				found = true;
			}
			
			if (detailBean.getValid_from_s() == null || detailBean.getValid_from_s().length() <= 0) {
				addFieldError("detailBean.valid_from_s","From Date is required.");
				found = true;
			}
			
			if (detailBean.getValid_till_s() == null || detailBean.getValid_till_s().length() <= 0) {
				addFieldError("detailBean.valid_till_s","To Date is required.");
				found = true;
			}
			
			if(detailBean.getApproval_rejection_flag().equalsIgnoreCase("R"))
			{
				if (detailBean.getRejection_reason() == null || detailBean.getRejection_reason().length() <= 0) {
					addFieldError("detailBean.rejection_reason","Rejection Reason is required.Since Status is in Rejected Mode!");
					found = true;
				}
			}
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
			
		/* Validation Logic:: 
		 * Application Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(detailBean.getRen_application_date_s().isEmpty() == false || detailBean.getRen_application_date_s().length() > 0)
		{
			if(detailBean.getRen_application_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Application Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("detailBean.ren_application_date_s","Application Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Application Date Validation Ends*/
			
		/* Validation Logic:: 
		 * Valid From <= Application Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if((detailBean.getRen_application_date_s().isEmpty() == false || detailBean.getRen_application_date_s().length() > 0) 
				&& (detailBean.getValid_from_s().isEmpty() == false || detailBean.getValid_from_s().length() > 0))
		{
			//if((detailBean.getValid_from().compareTo(detailBean.getRen_application_date()) < 0)) 
			//{
				Object date = objLocalRemote.checkValidFromDt();
				if(date != null)
				{
					Date toDate = (Date)date;
					if((detailBean.getValid_from().compareTo(detailBean.getRen_application_date()) < 0)
							|| (detailBean.getValid_from().compareTo(toDate)) < 0)
						inValidDate = true;
				}
				//inValidDate = true;
			//}
		}
		/* If 'Valid From' is Greater than or equal to Application Date*/
		if(inValidDate)
		{
			addFieldError("detailBean.valid_from_s","Valid From should be Greater than or equal to Application Date and To Date of Last Renewal.");
			found = true;
		}
		/* Valid From Validation Ends*/
			
		/* Validation Logic:: 
		 * Valid Till <= Valid From */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if((detailBean.getRen_application_date_s().isEmpty() == false || detailBean.getRen_application_date_s().length() > 0) && 
				(detailBean.getValid_till_s().isEmpty() == false || detailBean.getValid_till_s().length() > 0))
		{
			if(detailBean.getValid_till().compareTo(detailBean.getValid_from()) <= 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Valid Till' is Greater than or equal to Valid From*/
		if(inValidDate)
		{
			addFieldError("detailBean.valid_till_s","Valid Till should be Greater than Valid From.");
			found = true;
		}
		/* Valid Till Validation Ends*/
		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		ControllerUtil.setActiveTag(request, "1");
		if (found)
		{
			String[] gridIds={"permitRenewal_grid_id"};
			String[] ebeanClassName={PermitRenewalEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
			ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPermitCategory
	* Date of Creation:		06-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPermitCategory(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePermitCategoryLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PermitCategory1ViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPermitTypeID
	* Date of Creation:		06-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPermitTypeID(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePermitTypeIDLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PermitType1VWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupOperationCode
	* Date of Creation:		06-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupOperationCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateOperationCodeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ModeOfOperation1VWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVehicleType
	* Date of Creation:		06-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupVehicleType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateVehicleTypeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VehicleType1EBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupIDProofType
	* Date of Creation:		06-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupIDProofType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateIDProofTypeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, IDProof1VWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPartyCode
	* Date of Creation:		06-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPartyCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePartyCodeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PartyCode1ViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPermitArea
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPermitArea(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePermitAreaLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PermitArea1VWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForPermitRenewalOnEditPage
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Permit Renewal Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForPermitRenewalOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = onOkClickForPermitRenewalDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForPermitRenewalDetail
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a method for onOkClickForPermitRenewalOnEditPage().
	*
	********************************************************************/
	
	private String onOkClickForPermitRenewalDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		detailBean = ((PermitRenewalAction) actn).getDetailBean();
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"permitRenewal_grid_id",request,
				PermitRenewalEBean.class.getName(),null,null,null);// M.E.
		
		((PermitRenewalAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForPermitRenewalOnEditPage
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForPermitRenewalOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return onGridClickForPermitRenewalDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForPermitRenewalDetail
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForPermitRenewalDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((PermitRenewalAction)actn).getDetailBean(), "permitRenewal_grid_id", "bean", "detailBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String docNumber = ((PermitRenewalAction)actn).getDetailBean().getPermit_document_number();
		String ammendmentNo = ((PermitRenewalAction)actn).getDetailBean().getPermit_amendment_number();
		
		String[] pkValArry = new String[2];
		pkValArry[0] = docNumber;
		pkValArry[1] = ammendmentNo;
		
		if((docNumber != null && docNumber.length() > 0) && (ammendmentNo != null && ammendmentNo.length() > 0))
		{
			PermitApplicationEBean ret = (PermitApplicationEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		}
		
		String[] gridIds={"permitRenewal_grid_id"};
		String[] ebeanClassName={PermitRenewalEBean.class.getName()};
		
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
	* Method Name:			onGridDeleteClickForPermitRenewal
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Permit Renewal Detail Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForPermitRenewal(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, PermitRenewalEBean.class, "permitRenewal_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "PermitRenewalEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Permit Renewal Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Permit Renewal");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
}
