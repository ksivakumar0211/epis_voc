package controller.equipment.transaction.pvtEquipLicenseAssmt;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.equipment.application.privateEquipmentApplication.PvtEqOperationApplicationEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.equipment.master.licenseRate.LicenseRateEBean;
import model.equipment.transaction.equipmentHireCharges.EquipmentHireAssessmentDetailEBean;
import model.equipment.transaction.pvtEquipLicenseAssmt.IPvtEqLicenseAssessmentSBeanGeneric;
import model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentEBean;
import model.equipment.transaction.pvtEquipLicenseGeneration.PvtEquipmentLicenseEBean;
import model.railwayOperation.transaction.rakeDeparture.RakeDepartureDetailEBean;
import model.railwayOperation.transaction.rakeDeparture.RakeDepartureVesselDetailEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonsReadyForDepartureViewEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.location.LocationEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PvtEquipLicenseAssmtAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;

	IPvtEqLicenseAssessmentSBeanGeneric objLocalRemote = null;
	private PvtEqLicenseAssessmentEBean bean;
	private PvtEqLicenseAssessmentEBean beanAss;
	private ArrayList<CntCombo> freshRenewalFlagDesc;
	private ArrayList<CntCombo> statusDesc;     // Generate Combo for Status Flag
	private ArrayList<CntCombo> insideSecurWallDesc;  
	private ArrayList<CntCombo> periodDesc;  
	private ArrayList<CntCombo> licenChargDesc;  
	private ArrayList<CntCombo> locationDesc;
	
	/* Achintya Start - 04102012; for EDI */
	private ArrayList<CntCombo> paymentModeDesc;
	/* Achintya End - 04102012; */
	
	private ArrayList<CntCombo> paymentModeDescDaily;
	
	private final String ADD_PAGE = "Equipment.Transaction.Pvt. Equip License Assessment.Add";
	private final String EDIT_PAGE = "Equipment.Transaction.Pvt. Equip License Assessment.Edit";
	private final String ADD_DAILY_PAGE = "Equipment.Transaction.Pvt. Equip Daily License Assessment.Add";
	
	/* Achintya Start - 18102012; for View Page */
	private final String VIEW_PAGE = "Equipment.Transaction.Pvt. Equip License Assessment.View";
	/* Achintya Start - 18102012; for View Page */	

	public PvtEquipLicenseAssmtAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		13-JUNE-2012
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
		
		licenChargDesc = new ArrayList<CntCombo>();
		licenChargDesc.add(new CntCombo("Y", "Yes"));
		licenChargDesc.add(new CntCombo("N", "No"));
		
		locationDesc = new ArrayList<CntCombo>();	
		locationDesc.add(new CntCombo("GG", "Green Gatepass Section"));
		locationDesc.add(new CntCombo("CP", "Checkpost Pass Section"));
		locationDesc.add(new CntCombo("CT", "Container Pass Section"));
		locationDesc.add(new CntCombo("VP", "Visitor Pass Section"));
		
		/* Achintya Start - 04102012; for EDI */
		
		paymentModeDesc = new ArrayList<CntCombo>();
		paymentModeDesc.add(new CntCombo("P", "PCS"));		
	//	paymentModeDesc.add(new CntCombo("S", "Counter"));
	//	paymentModeDesc.add(new CntCombo("E", "EDI"));
	//	paymentModeDesc.add(new CntCombo("S", "DD/Cheque"));
		
		paymentModeDescDaily = new ArrayList<CntCombo>();
		paymentModeDescDaily.add(new CntCombo("S", "Cash"));
		paymentModeDescDaily.add(new CntCombo("E", "EDI"));
		
		
		/* Achintya End - 04102012 */
		
		return null;
	}		
	

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		13-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentSBean
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/

	private IPvtEqLicenseAssessmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PvtEqLicenseAssessmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPvtEqLicenseAssessmentSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		13-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt. Equip License Assessment.Show");
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			showDaily
	* Date of Creation:		13-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String showDaily(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt. Equip Daily License Assessment.Show");
		return "showDailyLicn"; // Forward name

	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		13-JUNE-2012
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
	* Method Name:			addDaily
	* Date of Creation:		14-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/

	public String addDaily(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_DAILY_PAGE);
		return "addDailyLicn";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		13-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((PvtEquipLicenseAssmtAction) actn).getBean();

		}

		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		
		bean.setZone_id(zoneID);
		bean.setAuthorized_by(user);
		
		if(bean.getLicen_charg().equals("N"))
		{
			bean.setPayment_mode("S");
		}
		/* Set the Selected Zone ID - End */	
		
		ControllerUtil.setAuditInfo(request, bean);		

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Pvt. Equip License Assessment (<font color=blue><b> CFS No. : "+((String[])ret)[1]+"</b></font>) Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}

		((PvtEquipLicenseAssmtAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE);
		
		showForAdd(request, response);
		
		 return "add"; // Forward name		
	}
		
	
	/*********************************************************************
	*
	* Method Name:			addDailyLicnSave
	* Date of Creation:		14-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addDailyLicnSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((PvtEquipLicenseAssmtAction) actn).getBean();

		}

		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		
		bean.setZone_id(zoneID);
		bean.setAuthorized_by(user);
		/* Set the Selected Zone ID - End */	
		
		if(bean.getLicen_charg().equals("N"))
		{
			bean.setPayment_mode("S");
		}
		
		ControllerUtil.setAuditInfo(request, bean);		

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Pvt. Equip License Daily Assessment (<font color=blue><b> CFS No. : "+((String[])ret)[1]+"</b></font>) Added Successfully");
		
			ArrayList ret1 = getCorospondingLicenseIdForDailyPass(((String[])ret)[1]);
			PvtEquipmentLicenseEBean tempPvtEquipmentLicenseEBean = new PvtEquipmentLicenseEBean();
			tempPvtEquipmentLicenseEBean = (PvtEquipmentLicenseEBean)ret1.get(0);
			bean.setLicense_valid_from_s(tempPvtEquipmentLicenseEBean.getLicense_valid_from_s());
			bean.setLicense_valid_to_s(tempPvtEquipmentLicenseEBean.getLicense_valid_to_s());
			bean.setLicense_id(tempPvtEquipmentLicenseEBean.getLicense_id());
			bean.setPriv_eq_lice_assm_id(tempPvtEquipmentLicenseEBean.getPriv_eq_lice_assm_id());
			
			request.setAttribute("GatePass", bean);		
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}
		
		
		
		System.out.println("License Id="+bean.getLicense_id());
		System.out.println("CFS No.="+bean.getPriv_eq_lice_assm_id());
		System.out.println("CFS Date="+bean.getCreated_on_s());
		System.out.println("Agent="+bean.getAgentName());
		System.out.println("Inside/Outside="+bean.getInsideSecurWallDesc());
		System.out.println("Equipment No.="+bean.getEquip_no());
		System.out.println("Rate="+bean.getRate_value());
		System.out.println("Amount="+bean.getAmount());
		System.out.println("Service Tax="+bean.getService_tax());
		System.out.println("Total Amount="+bean.getTot_amount());
		System.out.println("Location="+bean.getLocationDesc());
		System.out.println("Valid From="+bean.getLicense_valid_from_s());
		System.out.println("Valid To="+bean.getLicense_valid_to_s());
		

		((PvtEquipLicenseAssmtAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_DAILY_PAGE);
		
		showForAdd(request, response);
		
		return "addDailyLicn"; // Forward name		
}
	
	/*********************************************************************
	*
	* Method Name:			addExtraChargesSave
	* Date of Creation:		13-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addExtraChargesSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			beanAss = ((PvtEquipLicenseAssmtAction) actn).getBeanAss();

		}

		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		
		beanAss.setZone_id(zoneID);
		beanAss.setAuthorized_by(user);
		/* Set the Selected Zone ID - End */	
		
		ControllerUtil.setAuditInfo(request, beanAss);		

		Object ret = objLocalRemote.add(beanAss);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Pvt. Equip License Assessment Added Successfully");
			/* Achintya Start - 26102012 */
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE);
			/* Achintya End - 26102012 */
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
			/* Achintya Start - 26102012 */
			ControllerUtil.setPageName(request, ADD_PAGE);
			/* Achintya End - 26102012 */
		}

		/* Achintya Start - 26102012;
		 * Type of Change: Block the following block of Codes and alter the page re-direction. */
		
//		((PvtEquipLicenseAssmtAction) actn).setBean(null);		
//		ControllerUtil.setPageName(request, ADD_PAGE);		
//		showForAdd(request, response);
		
//		return "add"; // Forward name
		return "extraAssCharge"; // Forward name
		
		/* Achintya End - 26102012 */
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		13-JUNE-2012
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
			ControllerUtil.setShowPageGridData(request, null, ret,PvtEqLicenseAssessmentEBean.class.getName());

		return "add"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		13-JUNE-2012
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
				
		PvtEqLicenseAssessmentEBean ret = (PvtEqLicenseAssessmentEBean) objLocalRemote.getByPK(pkValArry[0]);		
		
		
		if (actn != null)
		{
			((PvtEquipLicenseAssmtAction) actn).setBean(ret);			
		}
		
		/* Achintya Start - 18102012; for View Page */		
		ControllerUtil.enableViewMode(request);
		ControllerUtil.setPageName(request, VIEW_PAGE);	
		/* Achintya End - 18102012; for View Page */		
		
//		ControllerUtil.setPageName(request, EDIT_PAGE);
		 
		return "edit";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			editDaily
	* Date of Creation:		14-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String editDaily(HttpServletRequest request, HttpServletResponse response,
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
				
		PvtEqLicenseAssessmentEBean ret = (PvtEqLicenseAssessmentEBean) objLocalRemote.getByPK(pkValArry[0]);		
		
		
		if (actn != null)
		{
			((PvtEquipLicenseAssmtAction) actn).setBean(ret);		
			
			ArrayList ret1 = getCorospondingLicenseIdForDailyPass(ret.getPriv_eq_lice_assm_id());
			PvtEquipmentLicenseEBean tempPvtEquipmentLicenseEBean = new PvtEquipmentLicenseEBean();
			tempPvtEquipmentLicenseEBean = (PvtEquipmentLicenseEBean)ret1.get(0);
			bean.setLicense_valid_from_s(tempPvtEquipmentLicenseEBean.getLicense_valid_from_s());
			bean.setLicense_valid_to_s(tempPvtEquipmentLicenseEBean.getLicense_valid_to_s());
			bean.setLicense_id(tempPvtEquipmentLicenseEBean.getLicense_id());
		//	bean.setPriv_eq_lice_assm_id(tempPvtEquipmentLicenseEBean.getPriv_eq_lice_assm_id());
			
			request.setAttribute("GatePass", bean);	
		}
		
		/* Achintya Start - 18102012; for View Page */		
		ControllerUtil.enableViewMode(request);
		ControllerUtil.setPageName(request, VIEW_PAGE);	
		/* Achintya End - 18102012; for View Page */		
		
//		ControllerUtil.setPageName(request, EDIT_PAGE);
		 
		return "editDailyLicn";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		13-JUNE-2012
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
			bean = ((PvtEquipLicenseAssmtAction) actn).getBean();
		}
		
         String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		 bean.setAuthorized_by(user);
				
		
		PvtEqLicenseAssessmentEBean oldBean = (PvtEqLicenseAssessmentEBean) objLocalRemote.getByPK(bean.getPriv_eq_lice_assm_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Pvt. Equip License Assessment Modified Successfully");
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
	* Date of Creation:		13-JUNE-2012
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
		
		/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addDailyLicnSave")) 
		{
			return validateAddEdit(request, response, actn, "addDailyLicn");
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
		String bankStatus = "Y";
		
		
		if (actn != null)
		{
			bean = ((PvtEquipLicenseAssmtAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */			
			
			
			/* 'Application Id' Field validation Starts */
		//	if (bean.getAppl_id() == null || bean.getAppl_id().length() <= 0) {
		    if ((bean.getAppl_id() == null || bean.getAppl_id().length() <= 0) && (bean.getDirct_assm().equals("N"))) {
				addFieldError("bean.appl_id","Application Id is required.");
				found = true;
			}				
			/* 'Application Id' Field validation Starts */
			
			/* 'Agent' Field validation Starts */
			if ((bean.getAgentName() == null || bean.getAgentName().length() <= 0) && (bean.getDirct_assm().equals("Y"))) {
				addFieldError("bean.agentName","Agent is required.");
				found = true;
			}				
			/* 'Agent' Field validation Ends */
			
			/* 'Equipment No' Field validation Starts */
			
			if(!bean.getEquip_type_cd().equals("O"))
			{
				if ((bean.getEquip_no() == null || bean.getEquip_no().length() <= 0) && (bean.getDirct_assm().equals("Y"))) {
					addFieldError("bean.equip_no","Equipment No is required.");
					found = true;
				}	
			}
			/* 'Equipment Id No' Field validation Ends */
			
         if(bean.getLicen_charg().equals("Y"))
         {
			/* 'Rate Details' Field validation Starts */
			if (bean.getRateDesc() == null || bean.getRateDesc().length() <= 0) {
				addFieldError("bean.rateDesc","Rate Details is required.");
				found = true;
			}				
			/* 'Rate Details' Field validation Ends */
         }
			
			/* 'No of Period' Field validation Starts */
			if (bean.getNo_of_period() == null || bean.getNo_of_period().length() <= 0) {
				addFieldError("bean.no_of_period","No of Period is required.");
				found = true;
			}				
			/* 'No of Period' Field validation Ends */
			
			if(bean.getDirct_assm().equals("Y"))
			{
				/* 'Location' Field validation Starts */
				if (bean.getLocation().equals("S")) {
					addFieldError("bean.location","Location is required.");
					found = true;
				}				
				/* 'Location' Field validation Ends */
				
				/* 'Equipment Type' Field validation Starts */				
				if (bean.getEquip_type_cd() == null || bean.getEquip_type_cd().length() <= 0) {
					addFieldError("bean.equipTypeDesc","Equipment Type is required.");
					found = true;
				}				
				/* 'Equipment Type' Field validation Ends */
			}
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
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
			
			
           /* 'Agent Bank Information Checking'  validation Starts */	
			
			if( bean.getAgent_cd().isEmpty() == false || bean.getAgent_cd().length() > 0)		
			{
			  bankStatus = (String)objLocalRemote.getAccountCheck(bean.getAgent_cd(),bean.getAgent_category());
			}
			
			/* 'Agent Bank Information Checking'  validation Ends */
			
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
			else if(pageName.equals("addDailyLicn"))
			{
			  ControllerUtil.setPageName(request, ADD_DAILY_PAGE);
			}
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} else if (!bankStatus.equals("Y") && bean.getPayment_mode().equals("E")){			
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE);
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE);
			}
			else if(pageName.equals("addDailyLicn"))
			{
			  ControllerUtil.setPageName(request, ADD_DAILY_PAGE);
			}			
			
			try {
				ControllerUtil.setPageErrorMessage(request, "Error:Can Not Save Equipment License Assessment Due to Non-Availability of Agent Bank Information");
//					ArrayList al = new ArrayList();
//					al.add("Can Not Save Equipment License Assessment Due to Non-Availability of Agent Bank Information");
//					
//					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);	
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}	
				
			return (Object) new Object[] { pageName, getFieldErrors() };		
			
		}else{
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
		
		String application_id= request.getParameter("appl_id_rs");		
	//	String applicant_name= request.getParameter("applicant_name_rs");
		String equip_id_no= request.getParameter("equip_id_no_rs");
		String equipTypeDesc= request.getParameter("equipTypeDesc_rs");
		String agentName= request.getParameter("agentName_rs");
		String tot_amount= request.getParameter("tot_amount_rs");
		String priv_eq_lice_assm_id= request.getParameter("priv_eq_lice_assm_id_rs");
				
		if(application_id == null)
		{
			application_id="";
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
		
		if(priv_eq_lice_assm_id == null)
		{
			priv_eq_lice_assm_id="";
		}
		
		String[] obArry = {
				application_id,
				//applicant_name,
				equip_id_no,
				equipTypeDesc,
				agentName,
				tot_amount,
				priv_eq_lice_assm_id
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PvtEqLicenseAssessmentEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt. Equip License Assessment.Show");
		
		return "show"; // Forward name

	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShowForDaily
	* Date of Creation:		14-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShowForDaily(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String application_id= request.getParameter("appl_id_rs");		
	//	String applicant_name= request.getParameter("applicant_name_rs");
		String equip_id_no= request.getParameter("equip_id_no_rs");
		String equipTypeDesc= request.getParameter("equipTypeDesc_rs");
		String agentName= request.getParameter("agentName_rs");
		String tot_amount= request.getParameter("tot_amount_rs");
		String priv_eq_lice_assm_id= request.getParameter("priv_eq_lice_assm_id_rs");
				
		if(application_id == null)
		{
			application_id="";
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
		
		if(priv_eq_lice_assm_id == null)
		{
			priv_eq_lice_assm_id="";
		}
		
		String[] obArry = {
				application_id,
				//applicant_name,
				equip_id_no,
				equipTypeDesc,
				agentName,
				tot_amount,
				priv_eq_lice_assm_id
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShowForDaily(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PvtEqLicenseAssessmentEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt.Equip Daily License Assessment.Show");
		
		return "showDailyLicn"; // Forward name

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
	
		Object ret = objLocalRemote.delete(pk);

		if (((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Pvt. Equip License Assessment Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else {
			ArrayList al = new ArrayList();		
			al.add("Pvt. Equip License Assessment");
			al.add("Error:" + ((String[]) ret)[1]);
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}	

		return show(request, response, actn);
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		13-JUNE-2012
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
				// ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
				ControllerUtil.setLookupResult(request, response, ret, PvtEqOperationApplicationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpMultiLocation
	* Date of Creation:		26-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpMultiLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		Object ob = ControllerUtil.adjustMultiEntryLookup("lookUpLocation", new String[]{"location_name","location_cd"},
				LocationEBean.class, actn, "xxxx", request);

		Object[] obArry = (Object[])ob;
		boolean openLookup = (Boolean)obArry[0];
	//	System.out.println(" openLookup-------> "+openLookup);
		
		if(openLookup)
		{
			
			@SuppressWarnings("rawtypes")			
			ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookup();			
			
			ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
			return "mlookup";
		}else {
			
			@SuppressWarnings("rawtypes")
			ArrayList resultList = (ArrayList)obArry[1];
			
			String locName = "";
			  
			for(int ctr = 0; ctr < resultList.size(); ctr++)
			{
				LocationEBean locationEBean = (LocationEBean)resultList.get(ctr);
				
				locName = locName + locationEBean.getLocation_name() + ",";
				
				Thread.sleep(50);	
			}// End of For Loop
			locName = locName.substring(0, locName.length()-1);
			bean.setPerm_loc_desc(locName); 
		//	System.out.println("***************locName="+locName);
		}
		
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupEquipmentType
	* Date of Creation:		13-JUNE-2012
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
	* Method Name:			lookupPvtEquipApplInformation
	* Date of Creation:		14-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Equipment Type lookup table.
	*
	********************************************************************/
	
	public String lookupPvtEquipApplInformation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populatePvtEquipApplInformationLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, PvtEqOperationApplicationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			getCorospondingLicenseIdForDailyPass
	* Date of Creation:		04-APR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Equipment Type lookup table.
	*
	********************************************************************/
	
	public ArrayList getCorospondingLicenseIdForDailyPass(String licenseAssessmentId) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.getCorospondingLicenseId(licenseAssessmentId);

		
		return ret; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupRateInformation
	* Date of Creation:		15-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Rate Code lookup table.
	*
	********************************************************************/
	
	public String lookupRateInformation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((PvtEquipLicenseAssmtAction) actn).getBean();			
		}
		String paramLists = (String) request.getParameter("paramLists");
		StringTokenizer stPkValues = new StringTokenizer(paramLists, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		
		// added on 23rd July for Penalty calculation
		
		String penaltyExist = "N";
		
		if(pkValArry[6].equals("R"))
		{
			// penaltyExist = objLocalRemote.checkPenalty(pkValArry[5],pkValArry[7]);
			if(ModelUtil.stringToDate(pkValArry[9]).after(ModelUtil.stringToDate(pkValArry[8])))
			{
				penaltyExist = "Y";
			}else{
				penaltyExist = "N";
			}
		}
		 
		ArrayList ret = (ArrayList) objLocalRemote.populateRateInformationLookup(pkValArry[0],pkValArry[1],pkValArry[2],pkValArry[4]);
		/* Rittwika Starts */
		double serviceTaxRate = objLocalRemote.getServiceTax();          // Now it getting only Service Tax on 10/12/2012
		double tdsRate = objLocalRemote.getTds();
		/* Rittwika Ends */
		if (ret != null)
			try {
				DecimalFormat dec = new DecimalFormat("########0.00"); 

				 for(int i= 0; i<ret.size(); i++)
				 {
					 LicenseRateEBean tempLicenseRateEBean = (LicenseRateEBean)ret.get(i);
					 tempLicenseRateEBean.setAmount(String.valueOf(dec.format(Float.parseFloat(tempLicenseRateEBean.getRate_value()) * Integer.parseInt(pkValArry[3]))));
					 //tempLicenseRateEBean.setServiceTax(String.valueOf(dec.format(Float.parseFloat(tempLicenseRateEBean.getAmount())* .1)));
					 /* Rittwika Starts for Tds Calculation*/
					 Double amt = Math.ceil(Double.parseDouble(tempLicenseRateEBean.getAmount()));
					 Double serviceTax = (double) Math.ceil((amt * serviceTaxRate)/100);
					 
					 Double eduCessTax = (double) Math.ceil(serviceTax * Float.parseFloat(ModelUtil.getDataFromSystemParam("eq.ass.edu_cess_on_st"))/100);
						
					 Double higherEduCessTax = (double) Math.round(serviceTax * Float.parseFloat(ModelUtil.getDataFromSystemParam("eq.ass.higher_edu_cess_on_st"))/100);
						
					 serviceTax = serviceTax + eduCessTax + higherEduCessTax;
					 
					 tempLicenseRateEBean.setAmount(String.valueOf(amt));
					 tempLicenseRateEBean.setServiceTax(String.valueOf(dec.format(serviceTax)));
					
					// Double tds = ((amt+serviceTax)* tdsRate)/100;
					 Double tds = 0.00;
					 String tdsAmt = String.valueOf(dec.format(tds));
					 tempLicenseRateEBean.setTdsAmt(tdsAmt);
					// String totAmt = String.valueOf(dec.format(Math.ceil((amt+serviceTax)-tds)));
					 
					 //Added on 24th July 2013 for adding Penalty
					 Double penaltyAmount = 0.00;
					 
					 if(penaltyExist.equals("Y"))
					 {
						 penaltyAmount = (double)Math.round(((amt + serviceTax) * 10)/100);
					 }
					 //tempLicenseRateEBean.setPenaltyAmount(String.valueOf(dec.format(penaltyAmount)));*/// Commented by Soumita on 18-04-2018 for GST
					 
					// String totAmt = String.valueOf(dec.format((amt+serviceTax)-tds));
					 
					 double penaltyAmountGST = objLocalRemote.getPenaltyAmount(penaltyAmount,pkValArry[9]);
					 tempLicenseRateEBean.setPenaltyAmount(String.valueOf(dec.format(penaltyAmountGST)));
					 
					 String totAmt = String.valueOf(dec.format((amt+serviceTax+penaltyAmount)-tds));
					 tempLicenseRateEBean.setTotalAmount(totAmt);
					 /* Rittwika Ends */
				 } 
				 
				ControllerUtil.setLookupResult(request, response, ret, LicenseRateEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		07-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/
	
	public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		request.getSession().setAttribute("PARAM", strPKs);
		return "bill";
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

	public PvtEqLicenseAssessmentEBean getBean() {
		return bean;
	}

	public void setBean(PvtEqLicenseAssessmentEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getLicenChargDesc() {
		return licenChargDesc;
	}

	public void setLicenChargDesc(ArrayList<CntCombo> licenChargDesc) {
		this.licenChargDesc = licenChargDesc;
	}

	public PvtEqLicenseAssessmentEBean getBeanAss() {
		return beanAss;
	}

	public void setBeanAss(PvtEqLicenseAssessmentEBean beanAss) {
		this.beanAss = beanAss;
	}

	public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}

	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
	
	/*********************************************************************
	*
	* Method Name:			openReport
	* Date of Creation:		07-February-2013
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/	
	public String openReport(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
				
		//request.getSession().setAttribute("PARAM", strPKs.split(",")[0]);
		request.getSession().setAttribute("PARAM", strPKs);
		return "report";
	}

	public ArrayList<CntCombo> getPaymentModeDescDaily() {
		return paymentModeDescDaily;
	}

	public void setPaymentModeDescDaily(ArrayList<CntCombo> paymentModeDescDaily) {
		this.paymentModeDescDaily = paymentModeDescDaily;
	}

	public ArrayList<CntCombo> getLocationDesc() {
		return locationDesc;
	}

	public void setLocationDesc(ArrayList<CntCombo> locationDesc) {
		this.locationDesc = locationDesc;
	}
	
	
	
}
