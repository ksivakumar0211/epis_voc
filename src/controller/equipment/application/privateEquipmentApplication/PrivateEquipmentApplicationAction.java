package controller.equipment.application.privateEquipmentApplication;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.equipment.application.privateEquipmentApplication.IPvtEqOperationApplicationSBeanGeneric;
import model.equipment.application.privateEquipmentApplication.PvtEqOperationApplicationEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PrivateEquipmentApplicationAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;

	IPvtEqOperationApplicationSBeanGeneric objLocalRemote = null;
	private PvtEqOperationApplicationEBean bean;
	private ArrayList<CntCombo> freshRenewalFlagDesc;
	private ArrayList<CntCombo> statusDesc;     // Generate Combo for Status Flag
	private ArrayList<CntCombo> insideSecurWallDesc;  
	private ArrayList<CntCombo> periodDesc;  
	private ArrayList<CntCombo> safetyOfficerFlagDesc;
	private final String ADD_PAGE = "Equipment.Application.Private Equipment License.Add";
	private final String EDIT_PAGE = "Equipment.Application.Private Equipment License.Edit";
	

	public PrivateEquipmentApplicationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/


	public String populateDropDown() {	
		
		statusDesc = new ArrayList<CntCombo>();
		statusDesc.add(new CntCombo("S", "SUBMIT"));
		statusDesc.add(new CntCombo("D", "DRAFT"));
		

		freshRenewalFlagDesc = new ArrayList<CntCombo>();
		freshRenewalFlagDesc.add(new CntCombo("F", "FRESH"));
		freshRenewalFlagDesc.add(new CntCombo("R", "RENEWAL"));
		
		insideSecurWallDesc = new ArrayList<CntCombo>();
		insideSecurWallDesc.add(new CntCombo("Y", "Yes"));
		insideSecurWallDesc.add(new CntCombo("N", "No"));
		
		periodDesc = new ArrayList<CntCombo>();		
		periodDesc.add(new CntCombo("M", "Monthly"));
		periodDesc.add(new CntCombo("H", "Half Yearly"));
		periodDesc.add(new CntCombo("Y", "Yearly"));
	//	periodDesc.add(new CntCombo("D", "Daily"));
		
		safetyOfficerFlagDesc = new ArrayList<CntCombo>();
		safetyOfficerFlagDesc.add(new CntCombo("Y", "Yes"));
		safetyOfficerFlagDesc.add(new CntCombo("N", "No"));
		
		return null;
	}		
	

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.application.privateEquipmentApplication.PvtEqOperationApplicationSBean
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/

	private IPvtEqOperationApplicationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PvtEqOperationApplicationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPvtEqOperationApplicationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

	/*	SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		@SuppressWarnings("unused")
		String[] obArry = {sesInfo.getUserInfo().getUser_id()};

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,PvtEqOperationApplicationEBean.class.getName());
		}*/
		ControllerUtil.setPageName(request, "Equipment.Application.Private Equipment License.Show");
		return "show"; // Forward name

	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		08-JUNE-2012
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
	* Method Name:			addSave
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((PrivateEquipmentApplicationAction) actn).getBean();

		}

		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);
		/* Set the Selected Zone ID - End */	
		
		ControllerUtil.setAuditInfo(request, bean);		

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Private Equipment Operation Application (<font color=blue><b> Application Id : "+((String[])ret)[1]+"</b></font>) Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}

		((PrivateEquipmentApplicationAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE);
		
		showForAdd(request, response);

		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		11-JUNE-2012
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
			ControllerUtil.setShowPageGridData(request, null, ret,PvtEqOperationApplicationEBean.class.getName());

		return "add"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		08-JUNE-2012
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
				
		PvtEqOperationApplicationEBean ret = (PvtEqOperationApplicationEBean) objLocalRemote.getByPK(pkValArry[0]);		
		
		
		if (actn != null)
		{
			((PrivateEquipmentApplicationAction) actn).setBean(ret);			
		}
		 ControllerUtil.setPageName(request, EDIT_PAGE);
		 
		 if(!pkValArry[1].equals("D"))
			{
			 statusDesc.add(new CntCombo("A", "APPROVE"));
			 statusDesc.add(new CntCombo("R", "REJECT"));
			 statusDesc.add(new CntCombo("T", "WANT TO BE CANCELLED"));
			 statusDesc.add(new CntCombo("C", "CANCELLED"));
			 statusDesc.add(new CntCombo("N", "CANCELLE REJECTION"));
			 ControllerUtil.enableViewMode(request);
			}
		 
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		08-JUNE-2012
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
			bean = ((PrivateEquipmentApplicationAction) actn).getBean();
		}
		
		if(bean.getStatus().equals("S"))
		{
			bean.setApplication_date(new Date());
		}
		
		PvtEqOperationApplicationEBean oldBean = (PvtEqOperationApplicationEBean) objLocalRemote.getByPK(bean.getAppl_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Private Equipment Operation Application Modified Successfully");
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
	* Date of Creation:		08-JUNE-2012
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
	* Date of Creation:		08-JUNE-2012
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
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Equipment Usage Rate.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		
		
		if (actn != null)
		{
			bean = ((PrivateEquipmentApplicationAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */			
			
			
			/* 'Applicant Name' Field validation Starts */
			if (bean.getApplicant_name() == null || bean.getApplicant_name().length() <= 0) {
				addFieldError("bean.applicant_name","Applicant Name is required.");
				found = true;
			}				
			/* 'Applicant Name' Field validation Starts */
			
			/* 'Agent' Field validation Starts */
			if (bean.getAgentName() == null || bean.getAgentName().length() <= 0) {
				addFieldError("bean.agentName","Agent is required.");
				found = true;
			}				
			/* 'Agent' Field validation Starts */
			

			/* 'Equipment Details' Field validation Starts */
			if (bean.getEquip_details() == null || bean.getEquip_details().length() <= 0) {
				addFieldError("bean.equip_details","Equipment Details is required.");
				found = true;
			}				
			/* 'Equipment Details' Field validation Starts */
			
			/* 'No of Period' Field validation Starts */
			if (bean.getNo_of_period() == null || bean.getNo_of_period().length() <= 0) {
				addFieldError("bean.no_of_period","No of Period is required.");
				found = true;
			}				
			/* 'No of Period' Field validation Starts */
			
			/* 'Equipment Type' Field validation Starts */
			if (bean.getEquipTypeDesc() == null || bean.getEquipTypeDesc().length() <= 0) {
				addFieldError("bean.equipTypeDesc","Equipment Type is required.");
				found = true;
			}				
			/* 'Equipment Type' Field validation Starts */
			
			/* 'Equipment No' Field validation Starts */
			if (bean.getEquip_no() == null || bean.getEquip_no().length() <= 0) {
				addFieldError("bean.equip_no","Equipment No is required.");
				found = true;
			}				
			/* 'Equipment No' Field validation Starts */
			
			/* 'Chasis No' Field validation Starts */
			if (bean.getChasis_no() == null || bean.getChasis_no().length() <= 0) {
				addFieldError("bean.chasis_no","Chasis No is required.");
				found = true;
			}				
			/* 'Chasis No' Field validation Starts */ 
			
			/* 'Engine No ' Field validation Starts */
			if (bean.getEngine_no() == null || bean.getEngine_no().length() <= 0) {
				addFieldError("bean.engine_no","Engine No is required.");
				found = true;
			}				
			/* 'Engine No ' Field validation Starts */
			
			/* 'Insurance Valid' Field validation Starts */
			if (bean.getInsurance_valid_s() == null || bean.getInsurance_valid_s().length() <= 0) {
				addFieldError("bean.insurance_valid_s","Insurance Valid is required.");
				found = true;
			}				
			/* 'Insurance Valid' Field validation Starts */
			
			if(bean.getEquip_type_cd().equals("C"))
			{
				/* 'Form 2 validity' Field validation Starts */
				if (bean.getForm_2_validity_s() == null || bean.getForm_2_validity_s().length() <= 0) {
					addFieldError("bean.form_2_validity_s","Form 2 validity is required.");
					found = true;
				}				
				/* 'Form 2 validity' Field validation Starts */
				
				/* 'Form 4 validity' Field validation Starts */
				if (bean.getForm_3_validity_s() == null || bean.getForm_3_validity_s().length() <= 0) {
					addFieldError("bean.form_3_validity_s","Form 4 validity is required.");
					found = true;
				}				
				/* 'Form 4 validity' Field validation Starts */
				
				/* 'Form 5 validity' Field validation Starts */
				if (bean.getForm_5_validity_s() == null || bean.getForm_5_validity_s().length() <= 0) {
					addFieldError("bean.form_5_validity_s","Form 5 validity is required.");
					found = true;
				}				
				/* 'Form 5 validity' Field validation Starts */
				
				/* 'Form 6 validity' Field validation Starts */
				if (bean.getForm_6_validity_s() == null || bean.getForm_6_validity_s().length() <= 0) {
					addFieldError("bean.form_6_validity_s","Form 6 validity is required.");
					found = true;
				}				
				/* 'Form 6 validity' Field validation Starts */
				
				/* 'Safety Officer Validity Date' Field validation Starts */
				if (bean.getSafety_officer_validity_date_s() == null || bean.getSafety_officer_validity_date_s().length() <= 0) {
					addFieldError("bean.safety_officer_validity_date_s","Safety Officer Validity Date is required.");
					found = true;
				}				
				/* 'Safety Officer Validity Date' Field validation Starts */
			}
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			/********************* License/BG Date Validation : Soumita ******************************/
			if (bean.getAgent_cd() != null && bean.getAgent_cd().length() > 0) {				
				String isPresent = objLocalRemote.isLicenseOrBGDateAvailable(bean.getAgent_cd(),bean.getAgent_category());
				if (isPresent != null || isPresent.length()>0 ) {
					if(!isPresent.equals("Y")){
						if(isPresent.equals("N")){
							addFieldError("bean.agency_code",
								"Licence Date or BG Date or both are expired");
							found = true;
						}
						else{
							addFieldError("bean.agency_code",isPresent);
							found = true;
						}
					}	
				}
			}
			/********************* License/BG Date Validation : Soumita ******************************/
			
			/* ***********************************
			 * Numeric Field Validation Starts 
			 * *********************************** */
			
			nan = false; // Re-initialized flag variables to false.
			
			/* 'No of Period' Field validation Starts */
			if( bean.getNo_of_period().isEmpty() == false || bean.getNo_of_period().length() > 0)
			{
				/* If 'No of Period' is not an empty Field... */
				try
				{					
					int noOfPeriod = Integer.parseInt(bean.getNo_of_period());
					if(noOfPeriod <= 0)
					{
						addFieldError("bean.no_of_period", "Please Enter a positive 'No of Period'");
						found = true;
					}
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("bean.no_of_period","No of Period should be numeric.");
					found = true;			
				}
			}// End Of If Block.
			/* 'No of Period' Field validation Ends */	
			
			/* ***********************************
			 * Numeric Field Validation Ends 
			 * *********************************** */
			nan = false;
			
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
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String application_date_s= request.getParameter("application_date_s_rs");		
		String applicant_name= request.getParameter("applicant_name_rs");
		String equip_id_no= request.getParameter("equip_id_no_rs");
		String equipTypeDesc= request.getParameter("equipTypeDesc_rs");
		String agentName= request.getParameter("agentName_rs");
		String statusDesc= request.getParameter("statusDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String userId = sesInfo.getUserInfo().getUser_id();
				
		if(application_date_s == null)
		{
			application_date_s="";
		}
		if(applicant_name == null)
		{
			applicant_name="";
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
		
		if(statusDesc == null)
		{
			statusDesc="";
		}
		
		String[] obArry = {
				application_date_s,
				applicant_name,
				equip_id_no,
				equipTypeDesc,
				agentName,
				statusDesc,
				userId
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PvtEqOperationApplicationEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Application.Private Equipment Operation Application.Show");
		
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		13-JUNE-2012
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
		
	if(pkValArry[1].equals("D"))
	{
		Object ret = objLocalRemote.delete(pk);

		if (((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Private Equipment Operation Application Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else {
			ArrayList al = new ArrayList();		
			al.add("Private Equipment Operation Application");
			al.add("Error:" + ((String[]) ret)[1]);
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
	}else{
		ArrayList al = new ArrayList();
		al.add("Can't Delete Private Equipment Operation Application...");
		al.add("Application Status is not in Draft Mode");
		ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
	}

		return show(request, response, actn);
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		11-JUNE-2012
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
			//	ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
				ControllerUtil.setLookupResult(request, response, ret, PvtEqOperationApplicationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupEquipmentType
	* Date of Creation:		11-JUNE-2012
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
	

	public PvtEqOperationApplicationEBean getBean() {
		return bean;
	}

	public void setBean(PvtEqOperationApplicationEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getFreshRenewalFlagDesc() {
		return freshRenewalFlagDesc;
	}

	public void setFreshRenewalFlagDesc(ArrayList<CntCombo> freshRenewalFlagDesc) {
		this.freshRenewalFlagDesc = freshRenewalFlagDesc;
	}
	
	public ArrayList<CntCombo> getStatusDesc() {
		return statusDesc;
	}

	public void setStatusDesc(ArrayList<CntCombo> statusDesc) {
		this.statusDesc = statusDesc;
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

	public ArrayList<CntCombo> getSafetyOfficerFlagDesc() {
		return safetyOfficerFlagDesc;
	}

	public void setSafetyOfficerFlagDesc(ArrayList<CntCombo> safetyOfficerFlagDesc) {
		this.safetyOfficerFlagDesc = safetyOfficerFlagDesc;
	}
}
