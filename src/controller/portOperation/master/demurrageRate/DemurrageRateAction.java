package controller.portOperation.master.demurrageRate;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.demurrageRate.DemurrageRateEBean;
import model.portOperation.master.demurrageRate.DemurrageRateViewEBean;
import model.portOperation.master.demurrageRate.IDemurrageRateSBeanGeneric;
import model.portOperation.master.permitLicenseTollRate.PermitLicenseTollRateEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class DemurrageRateAction extends CommonActionHandler {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Application.Demurrage Rate.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Application.Demurrage Rate.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Application.Demurrage Rate.Show";
	//private static final String VIEW_PAGE_NAME ="Port Operation.Application.Permit License Toll Rate.View";
	
	
	IDemurrageRateSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> applicationTypeDesc;
	private ArrayList<CntCombo> locInExDesc;
	private ArrayList<CntCombo> actDeactDesc;
	private DemurrageRateEBean bean;
	
	
	
	public ArrayList<CntCombo> getApplicationTypeDesc() {
		return applicationTypeDesc;
	}
	public void setApplicationTypeDesc(ArrayList<CntCombo> applicationTypeDesc) {
		this.applicationTypeDesc = applicationTypeDesc;
	}
	public ArrayList<CntCombo> getLocInExDesc() {
		return locInExDesc;
	}
	public void setLocInExDesc(ArrayList<CntCombo> locInExDesc) {
		this.locInExDesc = locInExDesc;
	}
	public ArrayList<CntCombo> getActDeactDesc() {
		return actDeactDesc;
	}
	public void setActDeactDesc(ArrayList<CntCombo> actDeactDesc) {
		this.actDeactDesc = actDeactDesc;
	}
	public DemurrageRateEBean getBean() {
		return bean;
	}
	public void setBean(DemurrageRateEBean bean) {
		this.bean = bean;
	}
	
	
	// Default Constructor
	public DemurrageRateAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		applicationTypeDesc = new ArrayList<CntCombo>();
		locInExDesc = new ArrayList<CntCombo>();
		actDeactDesc = new ArrayList<CntCombo>();
		
		applicationTypeDesc.add(new CntCombo("I", "Import"));
		applicationTypeDesc.add(new CntCombo("E", "Export"));
		applicationTypeDesc.add(new CntCombo("B", "Both"));
		
		locInExDesc.add(new CntCombo("I", "Include"));
		locInExDesc.add(new CntCombo("E", "Exclude"));
		
		
		actDeactDesc.add(new CntCombo("Y", "Yes"));
		actDeactDesc.add(new CntCombo("N", "No"));
		
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IDemurrageRateSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DemurrageRateSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IDemurrageRateSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		ControllerUtil.setPageName(request, SHOW_PAGE_NAME );
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME );		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		25-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((DemurrageRateAction) actn).getBean();			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();		
		
		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */
		/*bean.setCreated_by("A0001");
		bean.setCreated_on(new Date());*/
		/* Hard Code End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,"Demurrage Rate Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: "+ ((Object[]) ret)[1]);			
		}
		
		((DemurrageRateAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME );
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		DemurrageRateEBean ret = (DemurrageRateEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((DemurrageRateAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME );
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		25-APR-2012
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
			bean = ((DemurrageRateAction) actn).getBean();
			
		}
		DemurrageRateEBean oldBean = (DemurrageRateEBean) objLocalRemote.getByPK(bean.getSor_slab_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Demurrage Rate Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: "+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		30-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				delete specified exemption 
	*
	********************************************************************/
	  /*public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens()) {
			pkValArry[i++] = stPkValues.nextToken();
		}

		Object ob = (Object) strPK;
		Object ret = objLocalRemote.delete(ob);       //ExemptionSBean delete() is invoked
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,"Demurrage Rate Deleted Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		//return editEmployee(request, response, actn, pkValArry[0]);
		return show(request,response,actn);

	}*/
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		27-APR-2012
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
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { 	sesInfo.getUserInfo().getUser_id(),
							sesInfo.getUserInfo().getLastLoginDate() 
							};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,DemurrageRateEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpIMONumber
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
	public String lookUpUOM(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populateUOMLookUp(null);		
		if (ret != null)
			try {	ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());		
			} catch (Exception e) {		e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpZone
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
	public String lookUpZone(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populateZoneLookUp(null);		
		if (ret != null)
			try {	ControllerUtil.setLookupResult(request, response, ret, ZoneEBean.class.getName());	
			} catch (Exception e) {		e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookUpLocation
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
	public String lookUpLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookUp(null);		
		if (ret != null)
			try {	ControllerUtil.setLookupResult(request, response, ret, DemurrageRateViewEBean.class.getName());		
			} catch (Exception e) {		e.printStackTrace();
			}
		return "lookup"; 				// Forward name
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
	* Method Name:			validateAdd
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		
		if (actn != null)
		{
			bean = ((DemurrageRateAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
						
//			/* 'Exemption Code' Field validation Starts */
//			if (bean.getExemp_desc() == null || bean.getExemp_desc().length() <= 0) {
//				addFieldError("bean.exemp_desc","Exemption Description is Required.");
//				found = true;
//			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLow_limit(),"Lower Limit","MPF#10,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.low_limit",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getHigh_limit(),"Higher Limit","MPF#10,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.high_limit",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getUom_cd(),"UOM","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.uom_cd",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRate(),"Rate","MPF#12,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.rate",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEffective_from(),"Effective From","MD",null, null); 
			if (chkFldErrMsg != null) { addFieldError("bean.effective_from_s",chkFldErrMsg);
					found = true;
					}
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			
			
			
//				
			
			/* 'Effective From Date' Existence checking starts */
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
			/* 'Effective From Date' Existence checking ends */
			
			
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
			
			else if(pageName.equals("edit"))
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
	* Method Name:			validateEdit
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
			bean = ((DemurrageRateAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
						
//			/* 'Exemption Code' Field validation Starts */
//			if (bean.getExemp_desc() == null || bean.getExemp_desc().length() <= 0) {
//				addFieldError("bean.exemp_desc","Exemption Description is Required.");
//				found = true;
//			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLow_limit(),"Lower Limit","MPF#10,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.low_limit",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getHigh_limit(),"Higher Limit","MPF#10,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.high_limit",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getUom_cd(),"UOM","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.uom_cd",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRate(),"Rate","MPF#12,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.rate",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEffective_from(),"Effective From","MD",null, null); 
			if (chkFldErrMsg != null) { addFieldError("bean.effective_from_s",chkFldErrMsg);
					found = true;
					}
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			
			
			
//				
			
			/* 'Effective From Date' Existence checking starts */
			/*if (bean.getEffective_from_s() != null && bean.getEffective_from() != null) {				
				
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
			}*/
			/* 'Effective From Date' Existence checking ends */
			
			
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
			
			else if(pageName.equals("edit"))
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
		
		String low =  ControllerUtil.getFieldValueFrmFilteredSearch("low_limit",request);
		String high =  ControllerUtil.getFieldValueFrmFilteredSearch("high_limit",request);
		String uom =  ControllerUtil.getFieldValueFrmFilteredSearch("uomDesc",request);
		String appType =  ControllerUtil.getFieldValueFrmFilteredSearch("applicationTypeDesc",request);
		String zone =  ControllerUtil.getFieldValueFrmFilteredSearch("zoneDesc",request);
		String location =  ControllerUtil.getFieldValueFrmFilteredSearch("locationDesc",request);
		/// Rate field added on 06.09.2012 as instructed by Subhabrata da.
		String rate =  ControllerUtil.getFieldValueFrmFilteredSearch("rate",request);
		/// End of addition.
		String effectFrom =  ControllerUtil.getFieldValueFrmFilteredSearch("effective_from_s",request);		
		String effectTo =  ControllerUtil.getFieldValueFrmFilteredSearch("effective_to_s",request);		
		String actDact =  ControllerUtil.getFieldValueFrmFilteredSearch("actDeactDesc",request);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				low,
				high,
				uom,
				appType,
				zone,
				location,
				rate,
				effectFrom,
				effectTo,
				actDact,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,DemurrageRateEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show";  // Forward name

	}
}
