package controller.portOperation.master.permitLicenseTollRate;



import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.mdop.CHLPModeOfOperationEBean;
import model.portOperation.master.permitArea.PermitAreaEBean;
import model.portOperation.master.permitLicenseTollRate.IPermitLicenseTollRateSBeanGeneric;
import model.portOperation.master.permitLicenseTollRate.PermitLicenseTollRateEBean;
import model.portOperation.master.permitLicenseTollRate.TabdetRateViewEBean;
import model.portOperation.master.permitType.PermitTypeEBean;
import model.portOperation.transaction.permitApplication.ModeOfOperation1VWEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class PermitLicenseTollRateAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Application.Permit License Toll Rate.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Application.Permit License Toll Rate.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Application.Permit License Toll Rate.Show";
	//private static final String VIEW_PAGE_NAME ="Port Operation.Application.Permit License Toll Rate.View";
	
	
	IPermitLicenseTollRateSBeanGeneric objLocalRemote = null;
	private PermitLicenseTollRateEBean bean;
	
	
	private ArrayList<CntCombo> passTypeDesc;
		
		public ArrayList<CntCombo> getPassTypeDesc() {
		return passTypeDesc;
	}
	public void setPassTypeDesc(ArrayList<CntCombo> passTypeDesc) {
		this.passTypeDesc = passTypeDesc;
	}
	
	
	public PermitLicenseTollRateEBean getBean() {
		return bean;
	}
	public void setBean(PermitLicenseTollRateEBean bean) {
		this.bean = bean;
	}
	
	
	// Default Constructor
	public PermitLicenseTollRateAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		30-JUL-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		passTypeDesc = new ArrayList<CntCombo>();
		
		passTypeDesc.add(new CntCombo("S", "--Select--"));
		passTypeDesc.add(new CntCombo("P", "Permit"));
		passTypeDesc.add(new CntCombo("L", "License"));
		passTypeDesc.add(new CntCombo("T", "Toll"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		30-JUL-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPermitLicenseTollRateSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PermitLicenseTollRateSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPermitLicenseTollRateSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		30-JUL-2012
	* Author Name:			Prosenjit Dutta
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
	* Method Name:			add
	* Date of Creation:		30-JUL-2012
	* Author Name:			Prosenjit Dutta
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
	* Date of Creation:		30-JUL-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((PermitLicenseTollRateAction) actn).getBean();			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();		
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = null;
//		boolean duplicate = objLocalRemote.duplicateEntry(bean);
//		if(duplicate){
			
			//ArrayList list = (ArrayList)objLocalRemote.checkFromDt(bean);
			
			ret = objLocalRemote.add(bean);
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Permit License Toll Rate Added Successfully");
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error: "
						+ ((Object[]) ret)[1]);			
			}
//		}
//		else
//			//ControllerUtil.setPageErrorMessage(request, "Error: "	+ ((Object[]) ret)[1]);		
//			ControllerUtil.setPageErrorMessage(request, "Permit License Toll Rate Record Already Exists");
		
		
		
		((PermitLicenseTollRateAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		30-JUL-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		PermitLicenseTollRateEBean ret = (PermitLicenseTollRateEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((PermitLicenseTollRateAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		30-JUL-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((PermitLicenseTollRateAction) actn).getBean();			
		}
		PermitLicenseTollRateEBean oldBean = (PermitLicenseTollRateEBean) objLocalRemote.getByPK(bean.getSor_slab_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Permit License Toll Rate Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		30-JUL-2012
	* Author Name:			Prosenjit Dutta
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
	* Method Name:			showForAdd
	* Date of Creation:		30-JUL-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { sesInfo.getUserInfo().getUser_id(),				
							sesInfo.getUserInfo().getLastLoginDate() };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,PermitLicenseTollRateEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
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
			return validateAdd(request, response, actn, "add");
		}
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateEdit(request, response, actn, "edit");
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	public Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((PermitLicenseTollRateAction) actn).getBean();
		}
		if (bean != null) {
			
			 /***************************************
			 * Mandatory Field Validation Starts 
			 * ***************************************/ 
									
			// 'Pass Type' Field validation Starts 
			if (bean.getPass_type() == null || bean.getPass_type().equals("S")) {
				addFieldError("bean.pass_type","Pass Type is required.");
				found = true;
			}
			// 'Pass Type' Field validation Ends 	
			
			/*if (bean.getDocument_category() == null || bean.getDocument_category().length() <= 0) {
				addFieldError("bean.document_category","Document Category is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getDocument_category(),"Document Category","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.document_category",chkFldErrMsg);
				found = true;
			}
			/*if (bean.getOperation_type() == null || bean.getOperation_type().length() <= 0) {
				addFieldError("bean.operation_type","Operation Type is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getOperation_type(),"Operation Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.operation_type",chkFldErrMsg);
				found = true;
			}
			/*if (bean.getFrequency_type() == null || bean.getFrequency_type().length() <= 0) {
				addFieldError("bean.frequency_type","Frequency Type is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getFrequency_type(),"Frequency Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.frequency_type",chkFldErrMsg);
				found = true;
			}
			
			/*if (bean.getRate() == null || bean.getRate().length() <= 0) {
				addFieldError("bean.rate","Rate is Required.");
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRate(),"Rate","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.rate",chkFldErrMsg);
				found = true;
			} 
			Note:Not requied,because Mandatory+Decimal validation is mentioned underneath*/
			
			// 'Effective From & To Date' field validation starts 
			/*if (bean.getEffective_from()== null || bean.getEffective_from_s()== null || bean.getEffective_from_s().length() <= 0) {
				addFieldError("bean.effective_from_s","Effective From Date is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEffective_from(),"Effective From","MD",null, null);
				if (chkFldErrMsg != null) { 
					addFieldError("bean.effective_from_s",chkFldErrMsg);
					found = true;
			}
			//Other validation if required later=MD$GECD ; Date Filed is Mandatory as well as it should be greater than equal to Current Date.
				
			 //'Effective From & To Date' field validation ends 
			
			
			/* 'Rate' Decimal Field validation Starts */	        
	        	chkFldErrMsg = ValidateUtil.chkFld(bean.getRate(),"Rate","MPF#12,2");
				if (chkFldErrMsg != null) {
					addFieldError("bean.rate",chkFldErrMsg);
					found = true;
				}
	        /* 'Rate' Decimal Field validation ends */
				
	        /** 'Effective From Date' Existence checking starts **/
			if (bean.getEffective_from_s() != null && bean.getEffective_from() != null) {				
				
				@SuppressWarnings("rawtypes")
				ArrayList dupPKYes = (ArrayList)objLocalRemote.checkFromDt(bean);
				
				if (dupPKYes.get(0) !=null && dupPKYes.size() > 0){
				Date d=(Date)dupPKYes.get(0);				
				if(bean.getEffective_from() != null){
					if (bean.getEffective_from().before(d) || bean.getEffective_from_s().equals(ModelUtil.dateYYYYToString(d)) ){
						
						//bean.setPcs_cargo_id(bean.getPcs_cargo_type());
						//ret = objLocalRemote.delete(bean);
						addFieldError("bean.effective_from_s","Please enter later Effective From date");
						found = true;
					}
					}
				}
			}
			/** 'Effective From Date' Existence checking ends **/
	        
	        
	        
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
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
		
	}
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((PermitLicenseTollRateAction) actn).getBean();
		}
		if (bean != null) {
			
			 /***************************************
			 * Mandatory Field Validation Starts 
			 * ***************************************/ 
									
			// 'Pass Type' Field validation Starts 
			if (bean.getPass_type() == null || bean.getPass_type().equals("S")) {
				addFieldError("bean.pass_type","Pass Type is Required.");
				found = true;
			}
			// 'Pass Type' Field validation Ends 	
			chkFldErrMsg = ValidateUtil.chkFld(bean.getDocument_category(),"Document Category","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.document_category",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getOperation_type(),"Operation Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.operation_type",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getFrequency_type(),"Frequency Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.frequency_type",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEffective_from(),"Effective From","MD",null, null);
			if (chkFldErrMsg != null) { 
				addFieldError("bean.effective_from_s",chkFldErrMsg);
				found = true;
			}
			//Other validation if required=MD$GECD ; Date Filed is Mandatory as well as it should be greater than equal to Current Date.
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRate(),"Rate","MPF#12,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.rate",chkFldErrMsg);
				found = true;
			}
	        
	        
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("edit"))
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
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String passType =  ControllerUtil.getFieldValueFrmFilteredSearch("passTypeDesc",request);
		String docCat =  ControllerUtil.getFieldValueFrmFilteredSearch("descript",request);
		String opType =  ControllerUtil.getFieldValueFrmFilteredSearch("operationType",request);
		String freqType =  ControllerUtil.getFieldValueFrmFilteredSearch("frequencyType",request);
		String area =  ControllerUtil.getFieldValueFrmFilteredSearch("permitArea",request);
		String rate =  ControllerUtil.getFieldValueFrmFilteredSearch("rate",request);
		String effectFrom =  ControllerUtil.getFieldValueFrmFilteredSearch("effective_from_s",request);		
		String effectTo =  ControllerUtil.getFieldValueFrmFilteredSearch("effective_to_s",request);		
		String sor_slab_id =  ControllerUtil.getFieldValueFrmFilteredSearch("sor_slab_id_s",request);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				passType,
				docCat,
				opType,
				freqType,
				area,
				rate,
				effectFrom,
				effectTo,
				sor_slab_id,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PermitLicenseTollRateEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show";  // Forward name

	}
	
	
	public String lookUpOperationType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateOperationTypeLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, ModeOfOperation1VWEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	public String lookUpFrequencyType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateFrequencyTypeLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, PermitTypeEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	public String lookUpArea(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateAreaLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, PermitAreaEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpDocumentCat
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Module lookup table.
	*
	********************************************************************/	
	public String lookUpDocumentCat(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
						
		String paramLists = (String) request.getParameter("paramLists");
		paramLists = paramLists+"C";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateDocumentCatLookup(paramLists);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, TabdetRateViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
						
		return "lookup"; // Forward name
	}
	
	

}