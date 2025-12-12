/*********************************************************************
*
* File Name:				PermitSurrenderAction.java 
* Date of Creation:		    19-JULY-2012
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


package controller.portOperation.transaction.permitSurrender;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.permitApplication.IDProof1VWEBean;
import model.portOperation.transaction.permitApplication.ModeOfOperation1VWEBean;
import model.portOperation.transaction.permitApplication.PartyCode1ViewEBean;
import model.portOperation.transaction.permitApplication.PermitApplicationEBean;
import model.portOperation.transaction.permitApplication.PermitArea1VWEBean;
import model.portOperation.transaction.permitApplication.PermitCategory1ViewEBean;
import model.portOperation.transaction.permitApplication.PermitType1VWEBean;
import model.portOperation.transaction.permitApplication.VehicleType1EBean;
import model.portOperation.transaction.permitSurrender.IPermitSurrenderSBeanGeneric;
import model.portOperation.transaction.permitSurrender.PermitSurrenderViewEBean146;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PermitSurrenderAction extends CommonActionHandler
{
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Permit Surrender.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Permit Surrender.Show";
	
	private static final long serialVersionUID = 1L;
	IPermitSurrenderSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> consFlagDesc,surndrTermDesc;
	
	private PermitApplicationEBean bean;
	
	public PermitSurrenderAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/* Getter and Setter Methods of all Description Variables */

	public ArrayList<CntCombo> getConsFlagDesc() {
		return consFlagDesc;
	}

	public void setConsFlagDesc(ArrayList<CntCombo> consFlagDesc) {
		this.consFlagDesc = consFlagDesc;
	}

	public ArrayList<CntCombo> getSurndrTermDesc() {
		return surndrTermDesc;
	}

	public void setSurndrTermDesc(ArrayList<CntCombo> surndrTermDesc) {
		this.surndrTermDesc = surndrTermDesc;
	}

	public PermitApplicationEBean getBean() {
		return bean;
	}

	public void setBean(PermitApplicationEBean bean) {
		this.bean = bean;
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		consFlagDesc = new ArrayList<CntCombo>();
		surndrTermDesc = new ArrayList<CntCombo>();
				
		consFlagDesc.add(new CntCombo("N", "No"));
		consFlagDesc.add(new CntCombo("Y", "Yes"));
		
		surndrTermDesc.add(new CntCombo("", "--Select--"));
		surndrTermDesc.add(new CntCombo("S", "Surrender"));
		surndrTermDesc.add(new CntCombo("T", "Termination"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.transaction.permitSurrender.IPermitSurrenderSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPermitSurrenderSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PermitSurrenderSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPermitSurrenderSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		19-JULY-2012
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
	* Date of Creation:		19-JULY-2012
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
	* Date of Creation:		19-JULY-2012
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
		if (actn != null)
			((PermitSurrenderAction) actn).setBean(ret);
		
		if(ret.getSurrender_flag()!=null){
			if(ret.getSurrender_flag().equalsIgnoreCase("Y")){
				ret.setTrans_surndr_flag("S");
				ret.setTrans_surndr_date(ret.getSurrender_dt());
				ret.setTrans_surndr_resn(ret.getSurrender_reason());
			}
			else if(ret.getTermination_flag().equalsIgnoreCase("Y")){
				ret.setTrans_surndr_flag("T");
				ret.setTrans_surndr_date(ret.getTermination_dt());
				ret.setTrans_surndr_resn(ret.getTermination_reason());
			}
		}
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		19-JULY-2012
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
			bean = ((PermitSurrenderAction) actn).getBean();
		}
		
		PermitApplicationEBean oldBean = (PermitApplicationEBean) objLocalRemote.getByPK(new String[] {bean.getPermit_document_number(),bean.getPermit_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		//Added for ZONE-Id
		ControllerUtil.setAuditInfo(request, bean);
	
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);		
		//End
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,
					"Permit Surrender Modified Successfully");
		}else{		
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return edit(request, response, actn);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		19-JULY-2012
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
	* Date of Creation:		19-JULY-2012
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
	* Date of Creation:		19-JULY-2012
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
		String surrenderDesc = request.getParameter("surrender_desc_rs");
		String terminationDesc = request.getParameter("termination_desc_rs");
		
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
		if(surrenderDesc == null)
			surrenderDesc ="";
		if(terminationDesc == null)
			terminationDesc ="";
		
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
				surrenderDesc,
				terminationDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
		};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PermitSurrenderViewEBean146.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		19-JULY-2012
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
	* Date of Creation:		19-JULY-2012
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
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateEdit(request, response, atn, "edit");
		}
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateEdit
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Permit Application.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false, emptyDateField, inValidDate, notInRange , nan, wrongFormat;
		
		if (actn != null)
		{
			bean = ((PermitSurrenderAction) actn).getBean();
		}
		if (bean != null){
			
		/* ***************************************
		 * Mandatory Field Validation Starts 
		 * *************************************** */
			if(bean.getTrans_surndr_flag() != null){
				if(bean.getTrans_surndr_flag().equalsIgnoreCase("S")){
					if(bean.getTrans_surndr_date_s() == null || bean.getTrans_surndr_date() == null ){
						addFieldError("bean.trans_surndr_date_s","Surrender Date is required while select \'Surrender\'");
						found = true;
					}else{
						if(bean.getTrans_surndr_date().compareTo(new Date()) > 0 ){
							addFieldError("bean.trans_surndr_date_s","Surrender Date should be less than or equal to Current Date.");
							found = true;
						}
					}
					if(bean.getTrans_surndr_resn() == null || bean.getTrans_surndr_resn().isEmpty() == true || bean.getTrans_surndr_resn().trim().length()<=0){
						addFieldError("bean.trans_surndr_resn","Surrender Reason is required");
						found = true;
					}
				}
				else if(bean.getTrans_surndr_flag().equalsIgnoreCase("T")){
					if(bean.getTrans_surndr_date() == null || bean.getTrans_surndr_date_s() == null ){
						addFieldError("bean.trans_surndr_date_s","Termination Date is required while select \'Termination\'");
						found = true;
					}
					else{
						if(bean.getTrans_surndr_date().compareTo(new Date()) > 0 ){
							addFieldError("bean.trans_surndr_date_s","Termination Date should be less than or equal to Current Date.");
							found = true;
						}
					}
					if(bean.getTrans_surndr_resn() == null || bean.getTrans_surndr_resn().isEmpty() == true || bean.getTrans_surndr_resn().trim().length()<=0){
						addFieldError("bean.trans_surndr_resn","Termination Reason is required");
						found = true;
					}
				}
			}
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		if (found)
		{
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
	* Date of Creation:		19-JULY-2012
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
	* Date of Creation:		19-JULY-2012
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
	* Date of Creation:		19-JULY-2012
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
	* Date of Creation:		19-JULY-2012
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
	* Date of Creation:		19-JULY-2012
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
	* Date of Creation:		19-JULY-2012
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
	* Date of Creation:		19-JULY-2012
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
	
	
}
