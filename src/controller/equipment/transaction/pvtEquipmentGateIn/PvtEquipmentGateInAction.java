package controller.equipment.transaction.pvtEquipmentGateIn;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.equipment.application.privateEquipmentApplication.PvtEqOperationApplicationEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentEBean;
import model.equipment.transaction.pvtEquipLicenseGeneration.IPvtEquipmentLicenseSBeanGeneric;
import model.equipment.transaction.pvtEquipLicenseGeneration.PvtEquipmentLicenseEBean;
import model.equipment.transaction.pvtEquipmentGateIn.IPvtEquipmentInOutSBeanGeneric;
import model.equipment.transaction.pvtEquipmentGateIn.PvtEquipmentInOutEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.location.LocationEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PvtEquipmentGateInAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;

	IPvtEquipmentInOutSBeanGeneric objLocalRemote = null;
	private PvtEquipmentInOutEBean bean;
	private ArrayList<CntCombo> insideSecurWallDesc;  
	private ArrayList<CntCombo> periodDesc; 
	private ArrayList<CntCombo> equipVehicleFlagDesc;  
	
	private String sysDate = ModelUtil.dateTimeToString(new Date());	
	private final String ADD_PAGE = "Equipment.Transaction.Pvt. Equipment Gate In.Add";
	private final String EDIT_PAGE = "Equipment.Transaction.Pvt. Equipment Gate In.Edit";
	private final String ADD_PAGE_BACK_DATE = "Equipment.Transaction.Back Dated Entry of Equipment Gate In.Add";
	

	public PvtEquipmentGateInAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/


	public String populateDropDown() {

		equipVehicleFlagDesc = new ArrayList<CntCombo>();
		equipVehicleFlagDesc.add(new CntCombo("E", "Equipment"));
		equipVehicleFlagDesc.add(new CntCombo("V", "Vehicle"));
		
		insideSecurWallDesc = new ArrayList<CntCombo>();
		insideSecurWallDesc.add(new CntCombo("Y", "Yes"));
		insideSecurWallDesc.add(new CntCombo("N", "No"));
		
		periodDesc = new ArrayList<CntCombo>();
		periodDesc.add(new CntCombo("D", "Daily"));
		periodDesc.add(new CntCombo("M", "Monthly"));
		periodDesc.add(new CntCombo("H", "Half Yearly"));
		periodDesc.add(new CntCombo("Y", "Yearly"));
		
		
		return null;
	}		
	

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.transaction.pvtEquipmentGateIn.PvtEquipmentInOutSBean
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/

	private IPvtEquipmentInOutSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PvtEquipmentInOutSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPvtEquipmentInOutSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt. Equipment Gate In.Show");
		return "show"; // Forward name

	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE);
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addBackDated
	* Date of Creation:		10-JUNE-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/

	public String addBackDated(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		showForAddBackDated(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_BACK_DATE);
		return "addBackDated";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((PvtEquipmentGateInAction) actn).getBean();
		}

		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();	
		bean.setZone_id(zoneID);		
		/* Set the Selected Zone ID - End */	
		
		ControllerUtil.setAuditInfo(request, bean);		

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Pvt. Equipment Gate In Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}

		((PvtEquipmentGateInAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE);
		
		showForAdd(request, response);

		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			addSaveBackDated
	* Date of Creation:		10-JUNE-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSaveBackDated(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((PvtEquipmentGateInAction) actn).getBean();
		}

		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();	
		bean.setZone_id(zoneID);		
		/* Set the Selected Zone ID - End */	
		
		ControllerUtil.setAuditInfo(request, bean);		

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Pvt. Equipment Gate In Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}

		((PvtEquipmentGateInAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE_BACK_DATE);
		
		showForAddBackDated(request, response);

		return "addBackDated"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		20-JUNE-2012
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
				sesInfo.getUserInfo().getLastLoginDate() };		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);

		if (ret != null)
			ControllerUtil.setShowPageGridData(request, null, ret,PvtEquipmentInOutEBean.class.getName());

		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAddBackDated
	* Date of Creation:		10-JUNE-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAddBackDated(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { 
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() };		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);

		if (ret != null)
			ControllerUtil.setShowPageGridData(request, null, ret,PvtEquipmentInOutEBean.class.getName());

		return "addBackDated"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		20-JUNE-2012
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
				
		PvtEquipmentInOutEBean ret = (PvtEquipmentInOutEBean) objLocalRemote.getByPK(pkValArry[0]);		
		
		
		if (actn != null)
		{
			((PvtEquipmentGateInAction) actn).setBean(ret);			
		}
		 ControllerUtil.setPageName(request, EDIT_PAGE);
		 
	   if(ret.getOut_date() != null)
		{
		 ControllerUtil.enableViewMode(request);
		}
		 
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		20-JUNE-2012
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
			bean = ((PvtEquipmentGateInAction) actn).getBean();
		}		
		
		PvtEquipmentInOutEBean oldBean = (PvtEquipmentInOutEBean) objLocalRemote.getByPK(bean.getPriv_equip_in_out_id());
		 ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Pvt. Equipment Gate In Modified Successfully");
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
	* Date of Creation:		20-JUNE-2012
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
	* Date of Creation:		20-JUNE-2012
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
		
		/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSaveBackDated")) 
		{
			return validateAddEdit(request, response, actn, "addBackDated");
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
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Pvt. Equipment Gate In.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		
		
		if (actn != null)
		{
			bean = ((PvtEquipmentGateInAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */			
			
			
			/* 'License Id' Field validation Starts */
			if (bean.getLicense_id() == null || bean.getLicense_id().length() <= 0) {
				addFieldError("bean.license_id","License Id is required.");
				found = true;
			}				
			/* 'License  Id' Field validation Starts */
			

			/* 'In Date' Field validation Starts */
			if (bean.getIn_date_s() == null || bean.getIn_date_s().length() <= 0) {
				addFieldError("bean.in_date_s","In Date is required.");
				found = true;
			}				
			/* 'In Date' Field validation Ends */
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
            /* Date Field validation Starts */	
			
			if (bean.getIn_date() != null) {
				if (!bean.getIn_date().before(new Date()) ){
					addFieldError("bean.in_date_s","In Date can not be future date.");
					found = true;
			    }
			}
			
			
			if ((ModelUtil.stringToDateTime(bean.getLicense_valid_from_s()) != null ) && (bean.getIn_date() != null )) {
				if (bean.getIn_date().before(ModelUtil.stringToDateTime(bean.getLicense_valid_from_s())) ){
					addFieldError("bean.in_date_s","In Date should not be before License Valid From.");
					found = true;
			    }
			}
			
			if ((bean.getIn_date() != null ) && (ModelUtil.stringToDateTime(bean.getLicense_valid_to_s()) != null )) {
				if (bean.getIn_date().after(ModelUtil.stringToDateTime(bean.getLicense_valid_to_s())) ){
					addFieldError("bean.in_date_s","In Date should not be after License Valid To.");
					found = true;
			    }
			}
			
			/* Date Field validation End */
						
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
			  ControllerUtil.setPageName(request, ADD_PAGE);
			}
			else if(pageName.equals("edit"))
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
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String license_id= request.getParameter("license_id_rs");
		String equip_id_no= request.getParameter("equip_id_no_rs");
		String equipTypeDesc= request.getParameter("equipTypeDesc_rs");
		String agentName= request.getParameter("agentName_rs");
		String in_date_s= request.getParameter("in_date_s_rs");
		String out_date_s= request.getParameter("out_date_s_rs");
		String priv_equip_in_out_id= request.getParameter("priv_equip_in_out_id_rs");
				
		if(license_id == null)
		{
			license_id="";
		}
		
		if(equip_id_no == null)
		{
			equip_id_no="";
		}
		
		if(equipTypeDesc == null)
		{
			equipTypeDesc="";
		}
		
		if(agentName == null)
		{
			agentName="";
		}
		
		if(in_date_s == null)
		{
			in_date_s="";
		}
		
		if(out_date_s == null)
		{
			out_date_s="";
		}
		
		if(priv_equip_in_out_id == null)
		{
			priv_equip_in_out_id="";
		}
		
		String[] obArry = {
				license_id,				
				equip_id_no,
				equipTypeDesc,
				agentName,
				in_date_s,
				out_date_s,
				priv_equip_in_out_id
				  };
	
//		@SuppressWarnings("rawtypes")  OFF for pagination
//		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> ret = (ArrayList<Object>) objLocalRemote.filteredShow( ControllerUtil.getShowPageRangeParam(obArry,request) );
		ControllerUtil.setPagination(ret, request);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PvtEquipmentInOutEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt. Equipment Gate In.Show");
		
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while(stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();			
		}
		
		String[] pk = {pkValArry[0]};
		
		if(pkValArry[1] == null)
		{
	
			Object ret = objLocalRemote.delete(pk);
		
			if (((String[]) ret)[0].equals("success")) {
				ArrayList al = new ArrayList();
				al.add("Pvt. Equipment Gate In Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response, al,
						ControllerUtil.POPUP_MESSAGE_SUCCESS);
			} else {
				ArrayList al = new ArrayList();		
				al.add("Pvt. Equipment Gate In");
				al.add("Error:" + ((String[]) ret)[1]);
				ControllerUtil.setPopupMessage(request, response, al,
						ControllerUtil.POPUP_MESSAGE_ERROR);
			}	
			
		}else{
			ArrayList al = new ArrayList();		
			al.add("Can not delete Pvt. Equipment which have already left out");			
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}

		return show(request, response, actn);
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		20-JUNE-2012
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
	* Method Name:			lookupEquipmentType
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Equipment Type lookup table.
	*
	********************************************************************/
	
	public String lookupEquipmentType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateEquipmentTypeLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, EquipmentDetailsHeaderEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLocation
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Location lookup table.
	*
	********************************************************************/
	
	public String lookupLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPvtEquipLicenseInfo
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the License Generation lookup table.
	*
	********************************************************************/
	
	public String lookupPvtEquipLicenseInfo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populatePvtEquipLicenseGentInfoLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, PvtEquipmentLicenseEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPvtEquipLicenseInfo
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the License Generation lookup table.
	*
	********************************************************************/
	
	public String lookupPvtEquipLicenseInfoBackDated(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String paramLists = (String) request.getParameter("paramLists");
		StringTokenizer stPkValues = new StringTokenizer(paramLists, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];		
		
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}

		ArrayList ret = (ArrayList) objLocalRemote.populatePvtEquipLicenseGentInfoBackDatedLookup(pkValArry[0]);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, PvtEquipmentLicenseEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}	
	
	
	public String lookupLocationAuto(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.populateLocationLookupAuto(new String[]{"location_name",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	public String lookupPvtEquipLicenseInfoAuto(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.populatePvtEquipLicenseGentInfoLookupAuto(new String[]{"equip_no",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	public String lookupPvtEquipLicenseInfoBackDatedAuto(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.populatePvtEquipLicenseGentInfoBackdatedAuto(new String[]{"equip_no",request.getParameter("term")+"%","inDate",request.getParameter("bean.in_date_s")}));
		return "ajaxReturn";
	}
	
	public String lookupEqTypeAuto(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.populateEqTypeLookupAuto(new String[]{"EqType_name",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}

	public ArrayList<CntCombo> getInsideSecurWallDesc() {
		return insideSecurWallDesc;
	}

	public void setInsideSecurWallDesc(ArrayList<CntCombo> insideSecurWallDesc) {
		this.insideSecurWallDesc = insideSecurWallDesc;
	}

	public ArrayList<CntCombo> getPeriodDesc() {
		return periodDesc;
	}

	public void setPeriodDesc(ArrayList<CntCombo> periodDesc) {
		this.periodDesc = periodDesc;
	}	

	public PvtEquipmentInOutEBean getBean() {
		return bean;
	}

	public void setBean(PvtEquipmentInOutEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getEquipVehicleFlagDesc() {
		return equipVehicleFlagDesc;
	}

	public void setEquipVehicleFlagDesc(ArrayList<CntCombo> equipVehicleFlagDesc) {
		this.equipVehicleFlagDesc = equipVehicleFlagDesc;
	}

	public String getSysDate() {
		return sysDate;
	}

	public void setSysDate(String sysDate) {
		this.sysDate = sysDate;
	}
	
	
}
