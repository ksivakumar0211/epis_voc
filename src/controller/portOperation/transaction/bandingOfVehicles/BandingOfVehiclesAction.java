package controller.portOperation.transaction.bandingOfVehicles;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.bandingOfVehicles.BandingOfVehiclesEBean;
import model.portOperation.transaction.bandingOfVehicles.IBandingOfVehiclesSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class BandingOfVehiclesAction  extends CommonActionHandler{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	IBandingOfVehiclesSBeanGeneric objLocalRemote = null;
	
	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Banning Of Person & Vehicles.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Banning Of Person & Vehicles.Edit";	
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Banning Of Person & Vehicles.Show";		
	
	private ArrayList<CntCombo> bandingTypeDesc;
	private BandingOfVehiclesEBean bean;
	
	
	public IBandingOfVehiclesSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}
	public void setObjLocalRemote(IBandingOfVehiclesSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}
	public ArrayList<CntCombo> getBandingTypeDesc() {
		return bandingTypeDesc;
	}
	public void setBandingTypeDesc(ArrayList<CntCombo> bandingTypeDesc) {
		this.bandingTypeDesc = bandingTypeDesc;
	}
	public BandingOfVehiclesEBean getBean() {
		return bean;
	}
	public void setBean(BandingOfVehiclesEBean bean) {
		this.bean = bean;
	}
	
	
	// Default Constructor
	public BandingOfVehiclesAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		bandingTypeDesc = new ArrayList<CntCombo>();
		
		bandingTypeDesc.add(new CntCombo("S", "--Select--"));
		bandingTypeDesc.add(new CntCombo("P", "Person"));
		bandingTypeDesc.add(new CntCombo("V", "Vehicle"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IBandingOfVehiclesSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("BandingOfVehiclesSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBandingOfVehiclesSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		19-SEP-2012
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
	* Date of Creation:		19-SEP-2012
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
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((BandingOfVehiclesAction) actn).getBean();			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		//String portID = sesInfo.getUserInfo().getSelectedZoneID();		
		
		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,"Banning Of Person & Vehicles Added Successfully - "+((String[])ret)[1]);
		} 
		else 
		{
			/*if (((String[])ret)[1].equals("org.hibernate.exception.ConstraintViolationException: Could not execute JDBC batch update"))
				ControllerUtil.setPageErrorMessage(request, "Error : Duplicate Package Code");
			else*/
			ControllerUtil.setPageErrorMessage(request, "Error: "+ ((Object[]) ret)[1]);			
		}
		
		((BandingOfVehiclesAction) actn).setBean(null);		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		BandingOfVehiclesEBean ret = (BandingOfVehiclesEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((BandingOfVehiclesAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		19-SEP-2012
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
			bean = ((BandingOfVehiclesAction) actn).getBean();
		}
		BandingOfVehiclesEBean oldBean = (BandingOfVehiclesEBean) objLocalRemote.getByPK(bean.getBanding_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Banning Of Person & Vehicles Modified Successfully");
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
	* Date of Creation:		19-SEP-2012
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
		Object ret = objLocalRemote.delete(ob);       //PackageCodeSBean delete() is invoked
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Package Code Deleted Successfully ");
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
	* Date of Creation:		19-SEP-2012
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
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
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
			ControllerUtil.setShowPageGridData(request,null,ret,BandingOfVehiclesEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		19-SEP-2012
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
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((BandingOfVehiclesAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			/*  'Ban Type' Field validation Starts */
			if(bean.getBanding_type() != null && bean.getBanding_type().equalsIgnoreCase("S")){
				addFieldError("bean.banding_type","Ban Type is required.");
				found = true;
			}
			/*  'Ban Type' Field validation Ends */
			
			/* 'Magic Div' part fields validation Starts */
			
			if(bean.getBanding_type() != null && bean.getBanding_type().equalsIgnoreCase("P")){
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getBanned_person_nm(),"Person Name","M");
				if (chkFldErrMsg != null) {
					addFieldError("bean.banned_person_nm",chkFldErrMsg);
					found = true;
				}
				chkFldErrMsg = ValidateUtil.chkFld(bean.getBannded_person_id_type(),"Person Id Type","M");
				if (chkFldErrMsg != null) {
					addFieldError("bean.bannded_person_id_type",chkFldErrMsg);
					found = true;
				}
				chkFldErrMsg = ValidateUtil.chkFld(bean.getBannded_person_id(),"Person Id","M");
				if (chkFldErrMsg != null) {
					addFieldError("bean.bannded_person_id",chkFldErrMsg);
					found = true;
				}
				
			}
			
			if(bean.getBanding_type() != null && bean.getBanding_type().equalsIgnoreCase("V")){
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getBanned_vech_no(),"Vehicle Number","M");
				if (chkFldErrMsg != null) {
					addFieldError("bean.banned_vech_no",chkFldErrMsg);
					found = true;
				}
				chkFldErrMsg = ValidateUtil.chkFld(bean.getBanned_vech_engine_no(),"Vehicle Engine Number","M");
				if (chkFldErrMsg != null) {
					addFieldError("bean.banned_vech_engine_no",chkFldErrMsg);
					found = true;
				}
				chkFldErrMsg = ValidateUtil.chkFld(bean.getBanned_vech_chassis_no(),"Vehicle Chassis Number","M");
				if (chkFldErrMsg != null) {
					addFieldError("bean.banned_vech_chassis_no",chkFldErrMsg);
					found = true;
				}
				
			}
			/* 'Magic Div' part fields validation Ends */
			/* 'Banned By' fields validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getBanded_by(),"Banned By","M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.banded_by",chkFldErrMsg);
				found = true;
			}
			
			/* 'Banned By' fields validation Ends */
			
			/* 'Package Code' Field validation Starts */
			/*if (bean.getPackage_code() == null || bean.getPackage_code().length() <= 0) {
				addFieldError("bean.package_code","Package Code is Required.");
				found = true;
			}
			else{				
				Boolean dupPKYes = objLocalRemote.duplicatePK(bean);
				if (dupPKYes){					
					addFieldError("bean.ctr_load_cd","Package Code already exists.");
					found = true;
				}
			}*/
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getPackage_code(),"Package Code","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.package_code",chkFldErrMsg);
//				found = true;
//			}else{
//				Boolean val = objLocalRemote.duplicatePackageCode(bean);
//				if(val){
//					String str = ValidateUtil.getValidateErrorMessage(bean.getPackage_code(), "Package Code", "UNIQUE");
//					addFieldError("bean.package_code", str);
//					found = true;
//				}
//			}
			/* 'Package Code' Field Uniqueness validation Ends */	
			
			
			
			/* ***************************************
			 * Date Field Validation Starts 
			 * *************************************** */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getBanned_from_dt(),"Banned From Date","MD$LUD",bean.getBanned_to_dt(),"Banned To Date"); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.banned_from_dt_s",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getBanned_to_dt_s(),"Banned To Date","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.banned_to_dt_s",chkFldErrMsg);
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
	* Date of Creation:		22-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String banType =  ControllerUtil.getFieldValueFrmFilteredSearch("bandingTypeDesc",request);
		String name =  ControllerUtil.getFieldValueFrmFilteredSearch("banned_person_nm",request);
		String idType =  ControllerUtil.getFieldValueFrmFilteredSearch("bannded_person_id_type",request);
		String id =  ControllerUtil.getFieldValueFrmFilteredSearch("bannded_person_id",request);
		String vechNo =  ControllerUtil.getFieldValueFrmFilteredSearch("banned_vech_no",request);
		String vechEngineNo =  ControllerUtil.getFieldValueFrmFilteredSearch("banned_vech_engine_no",request);
		String chassisNo =  ControllerUtil.getFieldValueFrmFilteredSearch("banned_vech_chassis_no",request);
		String fromdt =  ControllerUtil.getFieldValueFrmFilteredSearch("banned_from_dt_s",request);
		String todt =  ControllerUtil.getFieldValueFrmFilteredSearch("banned_to_dt_s",request);
		String bannedBy =  ControllerUtil.getFieldValueFrmFilteredSearch("banded_by",request);
		String revokedBy =  ControllerUtil.getFieldValueFrmFilteredSearch("banned_revoked_by",request);
		String remark =  ControllerUtil.getFieldValueFrmFilteredSearch("banding_remarks",request);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				banType,
				name,
				idType,
				id,
				vechNo,
				vechEngineNo,
				chassisNo,
				fromdt,
				todt,
				bannedBy,
				revokedBy,
				remark,
				
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,BandingOfVehiclesEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}

}
