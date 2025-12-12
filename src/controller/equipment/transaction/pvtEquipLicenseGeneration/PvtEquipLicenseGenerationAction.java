package controller.equipment.transaction.pvtEquipLicenseGeneration;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.transaction.gatepassLicense.GatepassLicenseEBean;
import model.equipment.application.privateEquipmentApplication.PvtEqOperationApplicationEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentEBean;
import model.equipment.transaction.pvtEquipLicenseGeneration.IPvtEquipmentLicenseSBeanGeneric;
import model.equipment.transaction.pvtEquipLicenseGeneration.PvtEquipmentLicenseEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.cargoOperation.transaction.gatepassLicense.GatepassLicenseAction;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PvtEquipLicenseGenerationAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;

	IPvtEquipmentLicenseSBeanGeneric objLocalRemote = null;
	private PvtEquipmentLicenseEBean bean;
	private ArrayList<CntCombo> freshRenewalFlagDesc;
	private ArrayList<CntCombo> statusDesc;     // Generate Combo for Status Flag
	private ArrayList<CntCombo> insideSecurWallDesc;  
	private ArrayList<CntCombo> periodDesc;  
//	private ArrayList<CntCombo> licenChargDesc;  
	private ArrayList<CntCombo> chargebleDesc;  
	private ArrayList<CntCombo> ownershipDocVarifiedDesc;  
	private ArrayList<CntCombo> safetyOfficerFlagDesc; //Added By Rittwika
	private String sysDate = ModelUtil.dateTimeToString(new Date());	
	private final String ADD_PAGE = "Equipment.Transaction.Pvt. Equip License Generation.Add";
	private final String EDIT_PAGE = "Equipment.Transaction.Pvt. Equip License Generation.Edit";
	

	public PvtEquipLicenseGenerationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		18-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/


	public String populateDropDown() {	
		
		statusDesc = new ArrayList<CntCombo>();
		statusDesc.add(new CntCombo("D", "DRAFT"));
		statusDesc.add(new CntCombo("S", "SUBMIT"));

		freshRenewalFlagDesc = new ArrayList<CntCombo>();
		freshRenewalFlagDesc.add(new CntCombo("F", "FRESH"));
		freshRenewalFlagDesc.add(new CntCombo("R", "RENEWAL"));
		
		insideSecurWallDesc = new ArrayList<CntCombo>();
		insideSecurWallDesc.add(new CntCombo("Y", "Yes"));
		insideSecurWallDesc.add(new CntCombo("N", "No"));
		
		periodDesc = new ArrayList<CntCombo>();
		periodDesc.add(new CntCombo("D", "Daily"));
		periodDesc.add(new CntCombo("M", "Monthly"));
		periodDesc.add(new CntCombo("H", "Half Yearly"));
		periodDesc.add(new CntCombo("Y", "Yearly"));
		
		chargebleDesc = new ArrayList<CntCombo>();
		chargebleDesc.add(new CntCombo("Y", "Yes"));
		chargebleDesc.add(new CntCombo("N", "No"));
		
		ownershipDocVarifiedDesc = new ArrayList<CntCombo>();
		ownershipDocVarifiedDesc.add(new CntCombo("Y", "Yes"));
		ownershipDocVarifiedDesc.add(new CntCombo("N", "No"));
		
		 /* Rittwika Start*/
		safetyOfficerFlagDesc = new ArrayList<CntCombo>();
		safetyOfficerFlagDesc.add(new CntCombo("Y", "Yes"));
		safetyOfficerFlagDesc.add(new CntCombo("N", "No"));
		/* Rittwika End */
		
		return null;
	}		
	

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		18-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.transaction.pvtEquipLicenseGeneration.PvtEquipmentLicenseSBean
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/

	private IPvtEquipmentLicenseSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PvtEquipmentLicenseSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPvtEquipmentLicenseSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		18-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt. Equip License Generation.Show");
		return "show"; // Forward name

	}

	/*********************************************************************
	*
	* Method Name:			licesnseGeneration1
	* Date of Creation:		11-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the licesnse Generation1 page.
	*
	********************************************************************/
	
	public String licesnseGeneration1(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
			String strPKs = (String) request.getParameter("pk");
			request.getSession().setAttribute("PARAM", strPKs);
			return "licesnseGeneration1";
	}
	
	/*********************************************************************
	*
	* Method Name:			licesnseGeneration2
	* Date of Creation:		11-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the licesnse Generation1 page.
	*
	********************************************************************/
	
	public String licesnseGeneration2(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
			String strPKs = (String) request.getParameter("pk");
			request.getSession().setAttribute("PARAM", strPKs);
			return "licesnseGeneration2";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		18-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		showForAdd(request, response);
		
		if(actn!=null)
	    {
	    	bean = ((PvtEquipLicenseGenerationAction) actn).getBean();
	    }
	    if(bean==null)
	    {
	    	PvtEquipmentLicenseEBean licBean = new PvtEquipmentLicenseEBean();
	    	((PvtEquipLicenseGenerationAction) actn).setBean(licBean);
	    }

    	bean.setLicense_issue_date_s(ModelUtil.dateTimeYYYYToString(new Date()));
    	
	    ControllerUtil.setPageName(request, ADD_PAGE);
	    return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		18-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((PvtEquipLicenseGenerationAction) actn).getBean();
		}

		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		
		bean.setZone_id(zoneID);
		bean.setAuthorized_by(user);
		/* Set the Selected Zone ID - End */	
		
		ControllerUtil.setAuditInfo(request, bean);		

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Pvt. Equip License Generation(<font color=blue><b> Id : "+((String[])ret)[1]+"</b></font>) Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}

		//((PvtEquipLicenseGenerationAction) actn).setBean(null);

		
		PvtEquipmentLicenseEBean licBean = new PvtEquipmentLicenseEBean();
		licBean.setLicense_issue_date_s(ModelUtil.dateTimeYYYYToString(new Date()));
		((PvtEquipLicenseGenerationAction) actn).setBean(licBean);
		
		ControllerUtil.setPageName(request, ADD_PAGE);
		showForAdd(request, response);

		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		18-JUNE-2012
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
			ControllerUtil.setShowPageGridData(request, null, ret,PvtEquipmentLicenseEBean.class.getName());

		return "add"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		18-JUNE-2012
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
				
		PvtEquipmentLicenseEBean ret = (PvtEquipmentLicenseEBean) objLocalRemote.getByPK(pkValArry[0]);		
		
		
		if (actn != null)
		{
			((PvtEquipLicenseGenerationAction) actn).setBean(ret);			
		}
		
		ControllerUtil.setPageName(request, EDIT_PAGE);	
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		18-JUNE-2012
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
			bean = ((PvtEquipLicenseGenerationAction) actn).getBean();
		}
		
         String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		 bean.setAuthorized_by(user);
				
		
		 PvtEquipmentLicenseEBean oldBean = (PvtEquipmentLicenseEBean) objLocalRemote.getByPK(bean.getLicense_id());
		 ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Pvt. Equip License Generation Modified Successfully");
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
	* Date of Creation:		18-JUNE-2012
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
	* Date of Creation:		13-JUNE-2012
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
	* Date of Creation:		13-JUNE-2012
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
			bean = ((PvtEquipLicenseGenerationAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */			
			
			
			/* 'License Assessment Id' Field validation Starts */
			if (bean.getPriv_eq_lice_assm_id() == null || bean.getPriv_eq_lice_assm_id().length() <= 0) {
				addFieldError("bean.priv_eq_lice_assm_id","License Assessment Id is required.");
				found = true;
			}				
			/* 'License Assessment Id' Field validation Starts */
			

			/* 'License Issue Date' Field validation Starts */
			if (bean.getLicense_issue_date_s() == null || bean.getLicense_issue_date_s().length() <= 0) {
				addFieldError("bean.license_issue_date_s","License Issue Date is required.");
				found = true;
			}				
			/* 'License Issue Date' Field validation Ends */
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
           /* Date Field validation Starts */
			//Date Validation commented by Rittwika Chakraborty on 16-10-2012 as per instruction given by Nirmalenduda
			/*if ((bean.getLicense_valid_from() != null ) && (bean.getLicense_valid_to() != null )) {
				if (bean.getLicense_valid_to().before(bean.getLicense_valid_from()) ){
					addFieldError("bean.license_valid_to_s","License Valid To should not be before License Valid From.");
					found = true;
			    }
			}
			
			if (bean.getLicense_valid_from() != null) {
				if (bean.getLicense_valid_from().before(new Date())){
					addFieldError("bean.license_valid_from_s","License Valid From must be future date.");
					found = true;
			    }
			}
			
			if (bean.getLicense_valid_to() != null) {
				if (bean.getLicense_valid_to().before(new Date()) ){
					addFieldError("bean.license_valid_to_s","License Valid To must be future date.");
					found = true;
			    }
			}*/
			//Date Validation commented by Rittwika Chakraborty on 19-10-2012 as per instruction given by Subjojitda
			/*if ((bean.getLicense_issue_date() != null ) && (bean.getLicense_valid_from() != null )) {
				if (bean.getLicense_valid_from().before(bean.getLicense_issue_date()) ){
					addFieldError("bean.license_valid_from_s","License Valid From should not be before License Issue Date.");
					found = true;
			    }
			}*/
			
			if ((ModelUtil.stringToDateTime(bean.getAppli_recv_date_s()) != null ) && (bean.getPort_insp_date() != null )) {
				if (bean.getPort_insp_date().before(ModelUtil.stringToDateTime(bean.getAppli_recv_date_s())) ){
					addFieldError("bean.port_insp_date_s","Port Inspection Date should not be before Application Receive Date.");
					found = true;
			    }
			}
			
			/* Date Field validation End */
			
			
			
			
			/* ***********************************
			 * Numeric Field Validation Starts 
			 * *********************************** */
			
			nan = false; // Re-initialized flag variables to false.
			
			/* 'Year of Manufacture' Field validation Starts */
			if( bean.getYear_of_manufacture().isEmpty() == false || bean.getYear_of_manufacture().length() > 0)
			{
				/* If 'Year of Manufacture' is not an empty Field... */
				try
				{					
					int yearOfManufacture = Integer.parseInt(bean.getYear_of_manufacture());
					if(yearOfManufacture <= 0)
					{
						addFieldError("bean.year_of_manufacture", "Please Enter a positive 'Year of Manufacture'");
						found = true;
					}
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("bean.year_of_manufacture","Year of Manufacture should be numeric.");
					found = true;			
				}
			}// End Of If Block.
			/* 'Year of Manufacture' Field validation Ends */	
			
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
	* Date of Creation:		13-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String priv_eq_lice_assm_id= request.getParameter("priv_eq_lice_assm_id_rs");		
	//	String applicant_name= request.getParameter("applicant_name_rs");
		String equip_id_no= request.getParameter("equip_id_no_rs");
		String equipTypeDesc= request.getParameter("equipTypeDesc_rs");
		String agentName= request.getParameter("agentName_rs");
		String tot_amount= request.getParameter("amount_rs");
		String license_id= request.getParameter("license_id_rs");
				
		if(priv_eq_lice_assm_id == null)
		{
			priv_eq_lice_assm_id="";
		}
//		if(applicant_name == null)
//		{
//			applicant_name="";
//		}
		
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
		
		if(tot_amount == null)
		{
			tot_amount="";
		}
		
		if(license_id == null)
		{
			license_id="";
		}
		
		String[] obArry = {
				priv_eq_lice_assm_id,
				//applicant_name,
				equip_id_no,
				equipTypeDesc,
				agentName,
				tot_amount,
				license_id
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PvtEquipmentLicenseEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt. Equip License Generation.Show");
		
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		18-JUNE-2012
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
	
		Object ret = objLocalRemote.delete(pk);

		if (((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Pvt. Equip License Generation Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else {
			ArrayList al = new ArrayList();		
			al.add("Pvt. Equip License Generation");
			al.add("Error:" + ((String[]) ret)[1]);
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}	

		return show(request, response, actn);
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		18-JUNE-2012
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
	* Date of Creation:		18-JUNE-2012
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
	* Method Name:			lookupPvtEquipLicenseAssmInfo
	* Date of Creation:		18-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Equipment Type lookup table.
	*
	********************************************************************/
	
	public String lookupPvtEquipLicenseAssmInfo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populatePvtEquipLicenseAssmInfoLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, PvtEqLicenseAssessmentEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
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
	

	public PvtEquipmentLicenseEBean getBean() {
		return bean;
	}

	public void setBean(PvtEquipmentLicenseEBean bean) {
		this.bean = bean;
	}

//	public ArrayList<CntCombo> getLicenChargDesc() {
//		return licenChargDesc;
//	}
//
//	public void setLicenChargDesc(ArrayList<CntCombo> licenChargDesc) {
//		this.licenChargDesc = licenChargDesc;
//	}

	public ArrayList<CntCombo> getChargebleDesc() {
		return chargebleDesc;
	}

	public void setChargebleDesc(ArrayList<CntCombo> chargebleDesc) {
		this.chargebleDesc = chargebleDesc;
	}

	public ArrayList<CntCombo> getOwnershipDocVarifiedDesc() {
		return ownershipDocVarifiedDesc;
	}

	public void setOwnershipDocVarifiedDesc(ArrayList<CntCombo> ownershipDocVarifiedDesc) {
		this.ownershipDocVarifiedDesc = ownershipDocVarifiedDesc;
	}

	public String getSysDate() {
		return sysDate;
	}

	public void setSysDate(String sysDate) {
		this.sysDate = sysDate;
	}
	public ArrayList<CntCombo> getSafetyOfficerFlagDesc() {
		return safetyOfficerFlagDesc;
	}
	public void setSafetyOfficerFlagDesc(ArrayList<CntCombo> safetyOfficerFlagDesc) {
		this.safetyOfficerFlagDesc = safetyOfficerFlagDesc;
	}
	
}
